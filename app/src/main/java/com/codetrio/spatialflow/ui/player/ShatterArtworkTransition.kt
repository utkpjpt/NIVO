package com.codetrio.spatialflow.ui.player

import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import coil.imageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.codetrio.spatialflow.model.SongItem
import com.codetrio.spatialflow.ui.explore.ImageSemanticSize
import com.codetrio.spatialflow.ui.explore.SpatialImage
import com.codetrio.spatialflow.ui.player.canvas.CanvasArtwork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Lightweight, zero-allocation 3D Shatter Wave artwork transition (inspired by Baobei).
 * Active ONLY when full-screen album art is off, keeping GPU/CPU/RAM usage minimal.
 */
@Composable
fun ShatterArtworkTransition(
    currentSong: SongItem,
    context: Context,
    modifier: Modifier = Modifier,
    showAnimatedArt: Boolean = false,
    allowCanvas: Boolean = false,
    activeCanvasArtwork: CanvasArtwork? = null,
    onSwipeNext: (() -> Unit)? = null,
    onSwipePrevious: (() -> Unit)? = null,
) {
    val grid = 5 // 25 lightweight cells — zero per-frame allocations, smooth 90–120fps
    val shatterProgress = remember { Animatable(1f) }
    var outgoingBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var currentBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var lastSongId by remember { mutableStateOf<Long?>(null) }

    LaunchedEffect(currentSong.id, currentSong.thumbnailUrl) {
        val loaded = withContext(Dispatchers.IO) {
            runCatching {
                val req = ImageRequest.Builder(context)
                    .data(currentSong.thumbnailUrl)
                    .size(512)
                    .allowHardware(false)
                    .build()
                val res = context.imageLoader.execute(req)
                ((res as? SuccessResult)?.drawable as? BitmapDrawable)?.bitmap
            }.getOrNull()
        }
        if (lastSongId != null && lastSongId != currentSong.id && currentBitmap != null) {
            outgoingBitmap = currentBitmap
            currentBitmap = loaded
            shatterProgress.snapTo(0f)
            shatterProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
            )
            outgoingBitmap = null
        } else {
            currentBitmap = loaded
            shatterProgress.snapTo(1f)
        }
        lastSongId = currentSong.id
    }

    var dragAccum = 0f
    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .pointerInput(onSwipeNext, onSwipePrevious) {
                if (onSwipeNext == null && onSwipePrevious == null) return@pointerInput
                detectHorizontalDragGestures(
                    onDragStart = { dragAccum = 0f },
                    onHorizontalDrag = { _, dragAmount -> dragAccum += dragAmount },
                    onDragEnd = {
                        when {
                            dragAccum < -90f -> onSwipeNext?.invoke()
                            dragAccum > 90f -> onSwipePrevious?.invoke()
                        }
                        dragAccum = 0f
                    },
                )
            },
        contentAlignment = Alignment.Center,
    ) {
        val outBmp = outgoingBitmap
        val progress = shatterProgress.value
        if (outBmp != null && progress < 0.999f) {
            // Incoming crisp artwork beneath
            SpatialImage(
                model = currentSong.thumbnailUrl,
                contentDescription = currentSong.title,
                size = ImageSemanticSize.Hero,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            // 3D Shatter Wave tiles breaking away diagonally
            val imgBmp = remember(outBmp) { outBmp.asImageBitmap() }
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cellW = size.width / grid
                val cellH = size.height / grid
                val srcCellW = imgBmp.width / grid
                val srcCellH = imgBmp.height / grid
                val maxDist = (grid - 1) * 2f

                for (row in 0 until grid) {
                    for (col in 0 until grid) {
                        val diag = (row + col) / maxDist
                        val localP = ((progress - diag * 0.38f) / 0.62f).coerceIn(0f, 1f)
                        if (localP >= 0.99f) continue

                        val eased = localP * localP
                        val seed = ((row * 31 + col * 17) % 11) - 5
                        val cx = col * cellW + cellW / 2f
                        val cy = row * cellH + cellH / 2f
                        val tx = cx + sin((row + col + seed).toFloat()) * eased * size.width * 0.34f
                        val ty = cy + (cos(seed.toFloat()) * 0.25f - 0.15f) * eased * size.height * 0.45f
                        val scale = (1f - eased * 0.42f).coerceAtLeast(0.05f)
                        val alpha = (1f - eased).coerceIn(0f, 1f)
                        val rot = seed * eased * 24f

                        withTransform({
                            translate(left = tx, top = ty)
                            rotate(degrees = rot)
                            scale(scaleX = scale, scaleY = scale)
                            translate(left = -cellW / 2f, top = -cellH / 2f)
                        }) {
                            drawImage(
                                image = imgBmp,
                                srcOffset = IntOffset(col * srcCellW, row * srcCellH),
                                srcSize = IntSize(srcCellW, srcCellH),
                                dstOffset = IntOffset.Zero,
                                dstSize = IntSize(cellW.roundToInt() + 1, cellH.roundToInt() + 1),
                                alpha = alpha,
                            )
                        }
                    }
                }
            }
        } else {
            SpatialImage(
                model = currentSong.thumbnailUrl,
                contentDescription = currentSong.title,
                size = ImageSemanticSize.Hero,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

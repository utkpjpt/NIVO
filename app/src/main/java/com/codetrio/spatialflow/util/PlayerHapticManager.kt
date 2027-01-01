package com.codetrio.spatialflow.util

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.HapticFeedbackConstants
import android.view.View

import com.codetrio.spatialflow.domain.error.HapticError
import com.codetrio.spatialflow.domain.error.Result as AppResult

data class DeviceHapticCapabilities(
    val hasVibrator: Boolean = false,
    val hasAmplitudeControl: Boolean = false,
    val supportsCompositionPrimitives: Boolean = false,
    val supportsWaveforms: Boolean = false,
    val isLraActuator: Boolean = false,
    val resonantFrequencyHz: Float = 0f,
    val supportedPrimitivesList: List<String> = emptyList(),
)

/**
 * Local implementation replacing the omitted upstream PlayerHapticManager.
 * Leaves the lossless audio pipeline completely untouched.
 */
class PlayerHapticManager(private val context: Context) {

    @Volatile var isHapticsEnabled: Boolean = false
        private set
    @Volatile var isVisualizerTapActive: Boolean = false
    @Volatile var batterySaverEnabled: Boolean = false
    @Volatile var pauseInBackgroundEnabled: Boolean = false
    @Volatile var playbackSpeedFactor: Float = 1f
    @Volatile var eqBassTransientMultiplier: Float = 1f
    @Volatile var eqMidTransientMultiplier: Float = 1f
    @Volatile var loudnessTransientMultiplier: Float = 1f
    var onHapticsEnabledChangedListener: ((Boolean) -> Unit)? = null

    fun setHapticsEnabled(enabled: Boolean) {
        isHapticsEnabled = enabled
        onHapticsEnabledChangedListener?.invoke(enabled)
    }

    fun attachView(view: View?) {}
    fun detachView() {}
    fun resetPlayoutState() {}
    fun stopAllHaptics() {}
    fun release() {}

    fun ingestPcmBlock(
        buffer: ByteArray,
        bytesRead: Int,
        sampleRate: Int,
        channelCount: Int,
        encoding: Int = 2,
    ) {}

    fun ingestVisualizerPcm(
        samples: FloatArray,
        count: Int,
        sampleRate: Int,
        hasSignal: Boolean = false,
        rms: Float = 0f,
    ) {}

    fun ingestPcmBlock(
        samples: ShortArray,
        length: Int,
        sampleRate: Int,
        channelCount: Int = 1,
    ) {}

    fun ingestPcmBlock(
        samples: FloatArray,
        length: Int,
        sampleRate: Int,
        channelCount: Int = 1,
    ) {}

    companion object {
        const val KEY_HAPTICS_ENABLED = "haptics_enabled"

        fun shouldBlockForPower(
            pauseInBackground: Boolean = false,
            batterySaver: Boolean = false,
            isInteractive: Boolean = true,
            isPowerSaveMode: Boolean = false,
        ): Boolean = false

        fun hasVibrator(context: Context): Boolean {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            return vibrator?.hasVibrator() == true
        }

        suspend fun getDeviceCapabilitiesAsync(context: Context): DeviceHapticCapabilities =
            DeviceHapticCapabilities()

        fun triggerInteractionHaptic(context: Context, key: String, view: View? = null) {
            triggerSliderTick(context)
        }

        fun triggerSliderTick(context: Context) {
            try {
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    vibrator?.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_TICK))
                }
            } catch (_: Exception) {}
        }

        fun triggerTestKick(context: Context, view: View?): AppResult<Unit, HapticError> {
            view?.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
            return AppResult.Success(Unit)
        }

        fun triggerTestBeatPattern(context: Context, view: View?): AppResult<Unit, HapticError> {
            view?.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            return AppResult.Success(Unit)
        }

        fun triggerTestSliderTick(context: Context, view: View?): AppResult<Unit, HapticError> {
            triggerSliderTick(context)
            return AppResult.Success(Unit)
        }
    }
}

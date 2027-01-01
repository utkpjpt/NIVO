package com.codetrio.spatialflow.data.muzo

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * Clean no-op stubs for the omitted upstream `data.muzo` private module.
 * Lossless pipeline (`monochrome`, `sourcepool`, audio engine) is untouched.
 */
enum class MuzoStreamPref(val key: String, val label: String) {
    AUTO("auto", "Auto"),
    LOSSLESS_FLAC("flac", "Lossless FLAC"),
    M4A_320K("m4a", "M4A 320 kbps"),
}

data class MuzoUserUsage(
    val status: String = "",
    val validityLabel: String = "",
    val usageToday: Int = 0,
    val dailyLimit: Int = 0,
    val remainingToday: Int = 0,
    val quotaUsed: Int = 0,
    val quotaLimit: Int = 0,
    val quotaRemaining: Int = 0,
)

data class MuzoUserProfile(
    val id: String = "",
    val username: String = "",
    val email: String = "",
    val avatarUrl: String? = null,
    val displayTitle: String = "",
    val validityLabel: String = "",
    val expiresAt: Long? = null,
    val allowedIps: List<String> = emptyList(),
    val allowedOrigins: List<String> = emptyList(),
)

data class MuzoUserAccount(
    val id: String = "",
    val email: String = "",
    val username: String = "",
    val name: String = "",
    val avatarUrl: String? = null,
    val bestName: String = "",
    val bestAvatar: String? = null,
    val validityLabel: String = "",
    val expiresAt: String? = null,
    val usageToday: Int = 0,
    val dailyLimit: Int = 0,
    val remainingToday: Int = 0,
    val quotaUsed: Int = 0,
    val quotaLimit: Int = 0,
    val quotaRemaining: Int = 0,
    val status: String = "",
    val allowedIps: List<String> = emptyList(),
    val allowedOrigins: List<String> = emptyList(),
)

data class MuzoStatsResponse(
    val playlistsCount: Int = 0,
    val favoritesCount: Int = 0,
    val historyCount: Int = 0,
    val followedCount: Int = 0,
    val totalRequests: Long = 0L,
    val activeUsers: Int = 0,
)

data class MuzoPromoCheckResult(
    val valid: Boolean = false,
    val success: Boolean = false,
    val code: String? = null,
    val message: String = "Not available in this build",
    val alreadyRedeemed: Boolean = false,
    val remainingUses: Int = 0,
    val dailyLimit: Int = 0,
    val ttlHours: Int = 0,
)

data class MuzoEdgeNodeStatus(
    val hostname: String = "",
    val label: String = "",
    val pingMs: Long = -1L,
    val isOnline: Boolean = false,
    val online: Boolean = false,
)

data class MuzoSandboxResult(
    val success: Boolean = false,
    val isSuccess: Boolean = false,
    val statusCode: Int = 0,
    val latencyMs: Long = 0L,
    val message: String = "Not available in this build",
    val name: String? = null,
    val artist: String? = null,
    val url: String = "",
    val losslessUrl: String = "",
    val m4aUrl: String = "",
    val canvasUrl: String = "",
    val losslessUrls: List<String> = emptyList(),
    val m4aUrls: List<String> = emptyList(),
    val canvasUrls: List<String> = emptyList(),
    val hasCanvas: Boolean = false,
    val hasWordSync: Boolean = false,
    val syllables: List<MuzoLyricSyllable> = emptyList(),
    val lines: List<MuzoLyricLine> = emptyList(),
    val plain: String? = null,
)

data class MuzoLyricSyllable(
    val text: String = "",
    val atMs: Long = 0L,
)

data class MuzoLyricLine(
    val text: String = "",
    val atMs: Long = 0L,
    val syllables: List<MuzoLyricSyllable> = emptyList(),
)

data class WorkosCallbackResult(
    val success: Boolean = false,
    val message: String = "",
    val email: String = "",
    val userId: String = "",
)

sealed class WorkosPanelState {
    data object Idle : WorkosPanelState()
    data object Loading : WorkosPanelState()
    data class Error(val message: String) : WorkosPanelState()
    data class Success(val message: String = "") : WorkosPanelState()
}

object MuzoAccountManager {
    private val _account = MutableStateFlow<MuzoUserAccount?>(null)
    val account: StateFlow<MuzoUserAccount?> = _account
    val userAccount: StateFlow<MuzoUserAccount?> = _account
    val userProfile: StateFlow<MuzoUserProfile?> = MutableStateFlow(null)
    val userUsage: StateFlow<MuzoUserUsage?> = MutableStateFlow(null)
    val apiKey: StateFlow<String> = MutableStateFlow("")
    val canvasEnabled: StateFlow<Boolean> = MutableStateFlow(false)
    val streamPref: StateFlow<MuzoStreamPref> = MutableStateFlow(MuzoStreamPref.AUTO)
    val isLoggedIn: StateFlow<Boolean> = MutableStateFlow(false)
    val isConfigured: StateFlow<Boolean> = MutableStateFlow(false)
    val quotaLimit: StateFlow<Int> = MutableStateFlow(0)
    val quotaUsed: StateFlow<Int> = MutableStateFlow(0)
    val quotaRemaining: StateFlow<Int> = MutableStateFlow(0)
    val isLyricsQuotaEnabled: StateFlow<Boolean> = MutableStateFlow(false)
    val isSignedIn: Boolean get() = false

    fun init(context: Context) {}
    fun ensureInitialized(context: Context) {}
    fun hasKey(): Boolean = false
    fun isLyricsQuotaEnabled(): Boolean = false
    fun signOut() {}
    fun clearAccount() { _account.value = null }
    fun clearAccount(context: Context) { _account.value = null }
    fun clearPendingConnect(context: Context) {}
    fun launchConnectFlow(context: Context) {}
    suspend fun completeConnectFlow(context: Context, code: String, state: String): Result<String> =
        Result.failure(UnsupportedOperationException("Omitted upstream module"))
    fun getToken(): String? = null
    fun getApiKey(): String = ""
    fun setApiKey(key: String) {}
    fun setApiKey(context: Context, key: String) {}
    fun setCanvasEnabled(enabled: Boolean) {}
    fun setCanvasEnabled(context: Context, enabled: Boolean) {}
    fun setLyricsQuotaEnabled(enabled: Boolean) {}
    fun setLyricsQuotaEnabled(context: Context, enabled: Boolean) {}
    fun setStreamPref(pref: MuzoStreamPref) {}
    fun setStreamPref(context: Context, pref: MuzoStreamPref) {}
    fun setAccount(account: MuzoUserAccount?) { _account.value = account }
    fun isMuzoDataCdnUrl(url: String?): Boolean = false
    fun isMuzoMediaHost(host: String?, apiUrl: String? = null): Boolean = false
    fun isMuzoMediaUrl(url: String?): Boolean = false
    fun resolveMediaRequestHeaders(url: String?): Map<String, String> = emptyMap()
}

object MuzoApiClient {
    val baseUrl: String get() = ""

    fun configuredEdgeNodes(): List<MuzoEdgeNodeStatus> = emptyList()
    fun isConfigured(): Boolean = false
    fun addTracksToCatalog(videoIds: List<String>) {}

    suspend fun fetchGlobalStats(): MuzoStatsResponse? = null

    suspend fun fetchAccount(): Result<MuzoUserAccount> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun fetchUserProfile(): Result<MuzoUserProfile> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun fetchUserUsage(): Result<MuzoUserUsage> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun regenerateApiKey(): Result<String> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun updateSecurityAllowlists(ips: List<String>, origins: List<String>): Result<Boolean> =
        Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun checkPromo(code: String): Result<MuzoPromoCheckResult> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun checkPromoCode(code: String): Result<MuzoPromoCheckResult> = checkPromo(code)
    suspend fun redeemPromo(code: String): Result<MuzoPromoCheckResult> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun redeemPromoCode(code: String): Result<MuzoPromoCheckResult> = redeemPromo(code)
    suspend fun fetchEdgeNodes(): List<MuzoEdgeNodeStatus> = emptyList()
    suspend fun pingEdgeNodes(): List<MuzoEdgeNodeStatus> = emptyList()
    suspend fun testSandbox(query: String): Result<MuzoSandboxResult> = Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun testEndpoint(endpoint: String, videoId: String): MuzoSandboxResult = MuzoSandboxResult()
    suspend fun submitSocialPost(postUrl: String): Result<String> =
        Result.failure(UnsupportedOperationException("Omitted upstream module"))
    suspend fun resolveLyrics(
        videoId: String,
        title: String = "",
        artist: String = "",
        durationSeconds: Long? = null,
    ): MuzoSandboxResult? = null
    suspend fun resolveLosslessStream(vararg args: Any?): MuzoSandboxResult? = null
    suspend fun resolveAacStream(vararg args: Any?): MuzoSandboxResult? = null
    suspend fun resolveCombinedStream(vararg args: Any?): MuzoSandboxResult? = null
    suspend fun resolveCanvas(vararg args: Any?): MuzoSandboxResult? = null
    suspend fun fetchLyrics(vararg args: Any?): MuzoSandboxResult? = null
}

object MuzoWorkos {
    val state: StateFlow<WorkosPanelState> = MutableStateFlow(WorkosPanelState.Idle)
    fun init(context: Context) {}
    fun startSignIn(context: Context) {}
    fun handleCallback(url: String): WorkosCallbackResult = WorkosCallbackResult()
    fun signOut() {}
}

object MuzoWorkosCore {
    fun buildAuthUrl(): String = ""
    fun isCallbackUrl(url: String): Boolean = false
}

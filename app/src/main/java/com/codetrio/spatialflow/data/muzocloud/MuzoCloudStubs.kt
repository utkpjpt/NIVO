package com.codetrio.spatialflow.data.muzocloud

import android.content.Context
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * Clean no-op stubs for the omitted upstream `data.muzocloud` private module.
 * Lossless audio pipeline is completely untouched.
 */
enum class WsConnectionState { DISCONNECTED, CONNECTING, CONNECTED }

data class MuzoCloudUser(
    val id: Long = 0L,
    val username: String = "",
    val name: String = "",
    val email: String = "",
    val avatarUrl: String? = null,
    val bestName: String = "",
    val bestAvatar: String? = null,
    val displayTitle: String = "",
    val user: MuzoPublicUser? = null,
)

data class MuzoNowPlaying(
    val title: String = "",
    val artist: String = "",
    val thumbnail: String? = null,
)

data class MuzoProfileCounts(
    val followers: Int = 0,
    val following: Int = 0,
    val friends: Int = 0,
)

data class MuzoPublicUser(
    val id: Long = 0L,
    val username: String = "",
    val name: String = "",
    val avatarUrl: String? = null,
    val bestName: String = "",
    val bestAvatar: String? = null,
    val displayTitle: String = "",
    val relationship: String = "",
    val isFollowing: Boolean = false,
    val nowPlaying: MuzoNowPlaying? = null,
    val isOnline: Boolean = false,
    val online: Boolean = false,
)

data class MuzoPublicProfile(
    val id: Long = 0L,
    val username: String = "",
    val name: String = "",
    val bestAvatar: String? = null,
    val displayTitle: String = "",
    val online: Boolean = false,
    val nowPlaying: MuzoNowPlaying? = null,
    val user: MuzoPublicUser = MuzoPublicUser(),
    val playlists: List<MuzoCloudPlaylist> = emptyList(),
    val favorites: List<MuzoCloudSong> = emptyList(),
    val counts: MuzoProfileCounts = MuzoProfileCounts(),
    val relationship: String = "",
    val isFollowing: Boolean = false,
    val isOwner: Boolean = false,
)

data class MuzoCloudSong(
    val id: String = "",
    val videoId: String = "",
    val title: String = "",
    val artist: String = "",
    val albumName: String? = null,
    val channelName: String? = null,
    val thumbnail: String? = null,
    val cover: String? = null,
    val duration: Int? = 0,
    val atMs: Long = 0L,
)

data class MuzoCloudPlaylist(
    val id: Long = 0L,
    val name: String = "",
    val title: String = "",
    val description: String = "",
    val cover: String? = null,
    val songCount: Int = 0,
    val songs: List<MuzoCloudSong> = emptyList(),
    val isPublic: Boolean = false,
    val isOwner: Boolean = false,
    val shareCode: String? = null,
)

data class MuzoBulkPlaylistInput(
    val name: String = "",
    val description: String = "",
    val cover: String? = null,
    val isPublic: Boolean = false,
    val songs: List<MuzoCloudSong> = emptyList(),
)

data class MuzoPublicPlaylistResult(
    val playlist: MuzoCloudPlaylist = MuzoCloudPlaylist(),
    val user: MuzoPublicUser = MuzoPublicUser(),
)

data class MuzoPrivacySettings(
    val shareListeningActivity: Boolean = false,
    val showListeningStats: Boolean = false,
    val isPublic: Boolean = false,
)

data class MuzoPresence(
    val userId: String = "",
    val isOnline: Boolean = false,
    val online: Boolean = false,
    val nowPlaying: MuzoNowPlaying? = null,
)

data class MuzoFriendItem(
    val id: Long = 0L,
    val userId: Long = 0L,
    val friendId: Long = 0L,
    val user: MuzoPublicUser = MuzoPublicUser(),
    val friend: MuzoPublicUser = MuzoPublicUser(),
    val isOnline: Boolean = false,
    val online: Boolean = false,
    val nowPlaying: MuzoNowPlaying? = null,
)

data class MuzoFriendRequestEntry(
    val id: String = "",
    val user: MuzoPublicUser = MuzoPublicUser(),
    val from: MuzoPublicUser = MuzoPublicUser(),
    val fromUser: MuzoPublicUser = MuzoPublicUser(),
    val status: String = "",
)

data class MuzoFriendRequestsResponse(
    val incoming: List<MuzoFriendRequestEntry> = emptyList(),
    val results: List<MuzoFriendRequestEntry> = emptyList(),
)

data class MuzoChatReplyTo(
    val id: String = "",
    val messageId: String = "",
    val text: String = "",
    val bestName: String = "",
    val deleted: Boolean = false,
    val mediaUrl: String? = null,
    val mediaType: String? = null,
    val fromUser: MuzoPublicUser? = null,
)

data class MuzoWorldChatReactionResponse(
    val messageId: String = "",
    val reactions: Map<String, List<Long>> = emptyMap(),
)

data class MuzoChatConversation(
    val id: String = "",
    val friendId: Long = 0L,
    val user: MuzoPublicUser = MuzoPublicUser(),
    val friend: MuzoPublicUser? = null,
    val last: MuzoChatMessage? = null,
    val unread: Int = 0,
    val message: String = "",
    val sentAt: Long = 0L,
)

data class MuzoChatMessage(
    val id: String = "",
    val messageId: String = "",
    val from: Long = 0L,
    val to: Long = 0L,
    val text: String = "",
    val message: String = "",
    val mediaType: String? = null,
    val mediaUrl: String? = null,
    val replyTo: MuzoChatReplyTo? = null,
    val reactions: Map<String, List<Long>> = emptyMap(),
    val sentAt: Long = 0L,
    val seq: Long = 0L,
    val editedAt: Long? = null,
    val deleted: Boolean = false,
    val fromUser: MuzoPublicUser? = null,
)

data class MuzoWorldChatMessage(
    val id: String = "",
    val messageId: String = "",
    val userId: Long = 0L,
    val username: String = "",
    val avatarUrl: String? = null,
    val text: String = "",
    val bestName: String = "",
    val mediaType: String? = null,
    val mediaUrl: String? = null,
    val channelName: String = "",
    val user: MuzoPublicUser = MuzoPublicUser(),
    val replyTo: MuzoChatReplyTo? = null,
    val sentAt: Long = 0L,
    val seq: Long = 0L,
    val reactions: Map<String, List<Long>> = emptyMap(),
)

data class ChatMediaResult(
    val success: Boolean = false,
    val url: String? = null,
    val mediaUrl: String? = null,
    val mediaType: String? = null,
    val sizeBytes: Long? = 0L,
    val message: String = "",
)

data class WorldChatMemoryInfo(
    val memoryBytes: Long = 0L,
    val maxMemoryBytes: Long = 0L,
    val size: Long = 0L,
    val ttlHours: Int = 24,
    val expiresAt: Long = 0L,
)

data class MuzoPublicPlaylistSearchResponse(
    val results: List<MuzoPublicPlaylistResult> = emptyList(),
)

data class MuzoVerifyDeleteOtpResponse(
    val message: String = "",
    val dataSummary: DeleteSummaryData = DeleteSummaryData(),
)

data class MuzoWorldChatHistoryResponse(
    val messages: List<MuzoWorldChatMessage> = emptyList(),
    val ttlHours: Int = 24,
    val expiresAt: Long = 0L,
    val memoryBytes: Long = 0L,
    val maxMemoryBytes: Long = 0L,
)

data class MuzoFriendMessagesResponse(
    val messages: List<MuzoChatMessage> = emptyList(),
    val hasMore: Boolean = false,
)

data class DeleteSummaryData(
    val deleted: Boolean = false,
    val dataSummary: String = "",
    val playlistsCount: Int = 0,
    val historyCount: Int = 0,
    val favoritesCount: Int = 0,
    val followedCount: Int = 0,
)

data class WorkosCallbackResult(
    val success: Boolean = false,
    val message: String = "",
    val email: String = "",
    val userId: Long = 0L,
)

sealed class WorkosPanelState {
    data object Idle : WorkosPanelState()
    data class Working(val message: String = "") : WorkosPanelState()
    data class Problem(val message: String = "") : WorkosPanelState()
    data object Loading : WorkosPanelState()
    data class Error(val message: String) : WorkosPanelState()
    data class Success(val message: String = "") : WorkosPanelState()
}

object MuzoWorkos {
    val state: StateFlow<WorkosPanelState> = MutableStateFlow(WorkosPanelState.Idle)
    val panelState: StateFlow<WorkosPanelState> = state
    val loginUrl: String get() = ""
    fun init(context: Context) {}
    fun startSignIn(context: Context) {}
    fun refreshSession(): Result<Boolean> = Result.success(false)
    fun setProblem(message: String) {}
    suspend fun completeSignIn(vararg args: Any?): Result<MuzoCloudUser> =
        Result.failure(UnsupportedOperationException("Disabled"))
    fun handleCallback(url: String): WorkosCallbackResult = WorkosCallbackResult()
    fun signOut() {}
}

object MuzoWorkosCore {
    val baseUrl: String get() = ""
    fun loginUrl(baseUrl: String = ""): String = ""
    fun parseWorkosCallback(url: String?): WorkosCallbackResult? = null
    fun buildAuthUrl(): String = ""
    fun isCallbackUrl(url: String): Boolean = false
}

data class MuzoStatsResponse(
    val playlistsCount: Int = 0,
    val favoritesCount: Int = 0,
    val historyCount: Int = 0,
    val followedCount: Int = 0,
)

data class MuzoUserDataBundle(
    val user: MuzoCloudUser = MuzoCloudUser(),
    val playlists: List<MuzoCloudPlaylist> = emptyList(),
    val favorites: List<MuzoCloudSong> = emptyList(),
    val history: List<MuzoCloudSong> = emptyList(),
    val conversations: List<MuzoChatConversation> = emptyList(),
    val messages: List<MuzoChatMessage> = emptyList(),
    val hasMore: Boolean = false,
)

sealed class RealtimeChatEvent {
    data class Connected(val status: String = "") : RealtimeChatEvent()
    data class MessageReceived(val message: MuzoChatMessage = MuzoChatMessage(), val fromUser: MuzoPublicUser? = null) : RealtimeChatEvent()
    data class MessageEcho(val message: MuzoChatMessage = MuzoChatMessage()) : RealtimeChatEvent()
    data class MessageUpdated(val message: MuzoChatMessage = MuzoChatMessage()) : RealtimeChatEvent()
    data class MessagesSynced(val messages: List<MuzoChatMessage> = emptyList()) : RealtimeChatEvent()
    data class ChatCleared(val friendId: String = "") : RealtimeChatEvent()
    data class ChatSeen(val friendId: String = "") : RealtimeChatEvent()
    data class FriendEvent(val friendId: String = "", val status: String = "") : RealtimeChatEvent()
}

sealed class RealtimeWorldChatEvent {
    data class Connected(val status: String = "") : RealtimeWorldChatEvent()
    data class MessageAdded(val message: MuzoWorldChatMessage = MuzoWorldChatMessage()) : RealtimeWorldChatEvent()
    data class ReactionUpdated(val messageId: String = "", val reactions: Map<String, List<Long>> = emptyMap()) : RealtimeWorldChatEvent()
    data class MediaCleared(val channelName: String = "") : RealtimeWorldChatEvent()
    data object ChatCleared : RealtimeWorldChatEvent()
}

data class MuzoConversationsResponse(
    val conversations: List<MuzoChatConversation> = emptyList(),
)

object MuzoCloudClient {
    val baseUrl: String get() = ""
    val isAuthenticated: Boolean get() = false
    val isLoggedIn: StateFlow<Boolean> = MutableStateFlow(false)
    val unreadCounts: StateFlow<Map<String, Int>> = MutableStateFlow(emptyMap())
    val currentUser: StateFlow<MuzoCloudUser?> = MutableStateFlow(null)

    fun init(context: Context) {}
    fun ensureInitialized(context: Context) {}
    fun signOut() {}
    suspend fun login(email: String, password: String): Result<MuzoCloudUser> = Result.failure(UnsupportedOperationException("Disabled"))
    fun logout() {}
    suspend fun forgotPassword(email: String): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun requestDeleteOtp(vararg args: Any?): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun verifyDeleteOtp(vararg args: Any?): Result<MuzoVerifyDeleteOtpResponse> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun confirmDelete(vararg args: Any?): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun getUserData(): Result<MuzoUserDataBundle> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun fetchGlobalStats(): Result<MuzoStatsResponse> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun getPrivacy(): Result<MuzoPrivacySettings> = Result.success(MuzoPrivacySettings())
    suspend fun updatePrivacy(showStats: Boolean, shareActivity: Boolean): Result<MuzoPrivacySettings> =
        Result.success(MuzoPrivacySettings(shareListeningActivity = shareActivity, showListeningStats = showStats))
    suspend fun getPublicProfile(vararg args: Any?): Result<MuzoPublicProfile> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun searchUsers(query: String): Result<List<MuzoPublicUser>> = Result.success(emptyList())
    suspend fun searchPublicPlaylists(query: String, vararg args: Any?): Result<MuzoPublicPlaylistSearchResponse> =
        Result.success(MuzoPublicPlaylistSearchResponse())
    suspend fun followUser(vararg args: Any?): Result<Boolean> = Result.success(false)
    suspend fun unfollowUser(vararg args: Any?): Result<Boolean> = Result.success(false)
    suspend fun followers(vararg args: Any?): Result<List<MuzoPublicUser>> = Result.success(emptyList())
    suspend fun following(vararg args: Any?): Result<List<MuzoPublicUser>> = Result.success(emptyList())
    suspend fun getFriends(): Result<List<MuzoFriendItem>> = Result.success(emptyList())
    suspend fun getFriendRequests(): Result<MuzoFriendRequestsResponse> = Result.success(MuzoFriendRequestsResponse())
    suspend fun sendFriendRequest(vararg args: Any?): Result<String> = Result.success("")
    suspend fun acceptFriendRequest(vararg args: Any?): Result<String> = Result.success("")
    suspend fun declineFriendRequest(vararg args: Any?): Result<String> = Result.success("")
    suspend fun unfriend(vararg args: Any?): Result<String> = Result.success("")
    suspend fun getConversations(): Result<MuzoConversationsResponse> = Result.success(MuzoConversationsResponse())
    suspend fun getFriendMessages(
        friendId: Long,
        before: Long? = null,
        limit: Int = 50,
    ): Result<MuzoFriendMessagesResponse> = Result.success(MuzoFriendMessagesResponse())
    suspend fun sendChatMessage(vararg args: Any?): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun sendMessage(
        friendId: Long,
        text: String,
        clientId: String = "",
        replyToId: String? = null,
        mediaUrl: String? = null,
        mediaType: String? = null,
    ): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun editChatMessage(vararg args: Any?): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun editMessage(vararg args: Any?): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun deleteChatMessage(vararg args: Any?): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun deleteMessage(friendId: Long, messageId: String): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun markMessagesRead(friendId: Long, upTo: Long = 0L): Result<Boolean> = Result.success(false)
    suspend fun getWorldChatHistory(vararg args: Any?): Result<MuzoWorldChatHistoryResponse> =
        Result.success(MuzoWorldChatHistoryResponse())
    suspend fun sendWorldChatMessage(
        text: String?,
        mediaUrl: String? = null,
        mediaType: String? = null,
        replyToId: String? = null,
    ): Result<MuzoWorldChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun toggleWorldChatReaction(vararg args: Any?): Result<MuzoWorldChatReactionResponse> =
        Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun uploadChatMedia(vararg args: Any?): Result<ChatMediaResult> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun createPlaylist(
        name: String,
        description: String? = null,
        isPublic: Boolean = false,
        initialSongs: List<MuzoCloudSong> = emptyList(),
    ): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun renamePlaylist(vararg args: Any?): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun deletePlaylist(vararg args: Any?): Result<String> = Result.success("")
    suspend fun togglePlaylistVisibility(identifier: String): Result<String> = Result.success("")
    suspend fun addSongToPlaylist(playlist: MuzoCloudPlaylist, song: MuzoCloudSong): Result<String> = Result.success("")
    suspend fun removeSongFromPlaylist(vararg args: Any?): Result<String> = Result.success("")
    suspend fun savePublicPlaylist(vararg args: Any?): Result<String> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun bulkSyncPlaylists(playlists: List<MuzoBulkPlaylistInput>): Result<Int> = Result.success(0)
    suspend fun bulkSyncHistory(songs: List<MuzoCloudSong>): Result<Int> = Result.success(0)
    suspend fun addTracksToCatalog(songs: List<MuzoCloudSong>): Result<Boolean> = Result.success(false)
    suspend fun submitSocialPost(vararg args: Any?): Result<Boolean> = Result.success(false)
}

object MuzoChatNotificationManager {
    var activeChatFriendId: Long? = null
    val unreadCounts: StateFlow<Map<Long, Int>> = MutableStateFlow(emptyMap())
    fun start(context: Context) {}
    fun stop() {}
    fun cancelForFriend(context: Context, friendId: Long) {}
}

object MuzoRealtimeClient {
    var activeChatFriendId: Long? = null
    val connectionState: StateFlow<WsConnectionState> = MutableStateFlow(WsConnectionState.DISCONNECTED)
    val unreadCounts: StateFlow<Map<Long, Int>> = MutableStateFlow(emptyMap())
    val chatEvents: SharedFlow<RealtimeChatEvent> = MutableSharedFlow()
    val worldChatEvents: SharedFlow<RealtimeWorldChatEvent> = MutableSharedFlow()
    val friendPresence: StateFlow<Map<Long, MuzoPresence>> = MutableStateFlow(emptyMap())
    val typingByFriend: StateFlow<Map<Long, Long>> = MutableStateFlow(emptyMap())
    val seenByFriend: StateFlow<Map<Long, Long>> = MutableStateFlow(emptyMap())

    fun connectIfAuthenticated() {}
    fun disconnect() {}
    fun sendTyping(vararg args: Any?) {}
    fun sendChatRead(friendId: Long, upTo: Long = 0L) {}
    fun sendMessage(vararg args: Any?) {}
    suspend fun sendChatMessage(
        toUserId: Long,
        text: String,
        clientId: String = "",
        replyToId: String? = null,
        mediaUrl: String? = null,
        mediaType: String? = null,
    ): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun editChatMessage(vararg args: Any?): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    suspend fun deleteChatMessage(messageId: String): Result<MuzoChatMessage> = Result.failure(UnsupportedOperationException("Disabled"))
    fun editMessage(vararg args: Any?) {}
    fun deleteMessage(vararg args: Any?) {}
}

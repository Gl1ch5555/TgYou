# function / network (2499 методов)

## `org.telegram.messenger.MessagesController`
- `addDialogAction(long did, boolean clean)` -> `void`
- `addDialogToFolder(long dialogId, int folderId, int pinnedNum, long taskId)` -> `int`
- `addDialogToFolder(ArrayList<Long> dialogIds, int folderId, int pinnedNum, ArrayList<TLGen_InputFolderPeer> peers, long taskId)` -> `int`
- `addFilter(DialogFilter filter, boolean atBegin)` -> `void`
- `addOfferToSuggestedMessage(MessageObject msg, TLGen_SuggestedPost suggestedPost)` -> `void`
- `addSupportUser()` -> `void`
- `addToPollsQueue(long dialogId, ArrayList<MessageObject> visibleObjects)` -> `void`
- `addToViewsQueue(MessageObject messageObject)` -> `void`
- `addUserToChat(long chatId, TLGen_User user, int forwardCount, String botHash, BaseFragment fragment, Runnable onFinishRunnable)` -> `void`
- `addUserToChat(long chatId, TLGen_User user, int forwardCount, String botHash, BaseFragment fragment, boolean ignoreIfAlreadyExists, Runnable onFinishRunnable, ErrorDelegate onError)` -> `void`
- `addUserToChat(long chatId, TLGen_User user, int forwardCount, String botHash, BaseFragment fragment, boolean ignoreIfAlreadyExists, Runnable onFinishRunnable, ErrorDelegate onError, Utilities.Callback<TLGen_messages_InvitedUsers> processInvitedUsers)` -> `void`
- `addUserToChat(long chatId, TLGen_User user, int forwardCount, String botHash, BaseFragment fragment, boolean ignoreIfAlreadyExists, Runnable onFinishRunnable, ErrorDelegate onError, Utilities.Callback<TLGen_messages_InvitedUsers> processInvitedUsers, boolean forNews)` -> `void`
- `addUsersToChannel(long chatId, ArrayList<TLGen_InputUser> users, BaseFragment fragment)` -> `void`
- `addUsersToChat(TLGen_Chat currentChat, BaseFragment baseFragment, ArrayList<TLGen_User> users, int fwdCount, Consumer<TLGen_User> onAddUser, Consumer<TLGen_User> onRestricted, Runnable onComplete)` -> `void`
- `addWebBrowserException(String url, boolean open_external_browser)` -> `void`
- `approveSuggestedMessage(long dialogId, int messageId, int scheduleDate)` -> `void`
- `beginSelfEdit()` -> `void`
- `blockPeer(long id)` -> `void`
- `buildCommunityPeers(long communityId)` -> `CommunityPeersDialog`
- `callsTabShown()` -> `boolean`
- `canAddToForward(TLGen_Dialog d)` -> `boolean`
- `canFilterBeUnreadOnly(DialogFilter filter)` -> `boolean`
- `cancelLoadFullChat(long chatId)` -> `void`
- `cancelLoadFullUser(long userId)` -> `void`
- `cancelTyping(int action, long dialogId, long threadMsgId)` -> `void`
- `cancelUploadWallpaper()` -> `void`
- `changeChatAvatar(long chatId, TLGen_InputChatPhoto_inputChatPhoto oldPhoto, TLGen_InputFile inputPhoto, TLGen_InputFile inputVideo, TLRPC.VideoSize emojiMarkup, double videoStartTimestamp, String videoPath, TLRPC.FileLocation smallSize, TLRPC.FileLocation bigSize, Runnable callback)` -> `void`
- `changeChatTitle(long chatId, String title)` -> `void`
- `changeChatTitle(long chatId, String title, Runnable callback)` -> `void`
- `checkArchiveFolder()` -> `void`
- `checkCanOpenChat(Bundle bundle, BaseFragment fragment)` -> `boolean`
- `checkCanOpenChat(Bundle bundle, BaseFragment fragment, MessageObject originalMessage)` -> `boolean`
- `checkCanOpenChat(Bundle bundle, BaseFragment fragment, MessageObject originalMessage, Browser.Progress progress)` -> `boolean`
- `checkChatInviter(long chatId, boolean _createMessage)` -> `void`
- `checkChatlistFolderUpdate(int filterId, boolean invalidate)` -> `void`
- `checkDialogReplied(long dialogId, ArrayList<MessageObject> messages)` -> `void`
- `checkDialogRepliedMessages(long dialogId, ArrayList<TLRPC.Message> messages)` -> `void`
- `checkEmailSuggestion()` -> `int`
- `checkIfFolderEmpty(int folderId)` -> `void`
- `checkIsInChat(boolean tryCacheFirst, TLGen_Chat chat, TLGen_User user, IsInChatCheckedCallback callback)` -> `void`
- `checkLastDialogMessage(TLGen_Dialog dialog, TLGen_InputPeer peer, long taskId)` -> `void`
- `checkPeerColors(boolean force)` -> `void`
- `checkPromoInfo(final boolean reset)` -> `void`
- `checkSensitive(BaseFragment fragment, long did, Runnable done, Runnable canceled)` -> `void`
- `checkUnreadPollVotes(long dialogId, long topicId, SparseBooleanArray unreadPollVotes)` -> `void`
- `checkUnreadReactions(long dialogId, long topicId, SparseBooleanArray unreadReactions)` -> `void`
- `cleanup()` -> `void`
- `clearAllWebBrowserExceptions()` -> `void`
- `clearFullUsers()` -> `void`
- `clearQueryTime()` -> `void`
- `clearSendAsPeers()` -> `void`
- `completeDialogsReset(final TLGen_messages_Dialogs dialogsRes, int messagesCount, int seq, int newPts, int date, int qts, LongSparseArray<TLGen_Dialog> new_dialogs_dict, LongSparseArray<ArrayList<MessageObject>> new_dialogMessage, TLRPC.Message lastMessage)` -> `void`
- `convertToGigaGroup(final Context context, TLGen_Chat chat, BaseFragment fragment, MessagesStorage.BooleanCallback convertRunnable)` -> `void`
- `convertToMegaGroup(Context context, long chatId, BaseFragment fragment, MessagesStorage.LongCallback convertRunnable)` -> `void`
- `convertToMegaGroup(Context context, long chatId, BaseFragment fragment, MessagesStorage.LongCallback convertRunnable, Runnable errorRunnable)` -> `void`
- `createChat(String title, ArrayList<Long> selectedContacts, String about, int type, boolean forImport, Location location, String locationAddress, int ttlPeriod, BaseFragment fragment)` -> `int`
- `createCommunity(String title, long dialogId, boolean hidden, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `createDeleteShowOnceTask(long dialogId, int mid)` -> `long`
- `deleteAllReactionsFrom(long dialogId, long fromId)` -> `void`
- `deleteDialog(final long did, int onlyHistory)` -> `void`
- `deleteDialog(final long did, int onlyHistory, boolean revoke)` -> `void`
- `deleteDialog(long did, int first, int onlyHistory, int max_id, boolean revoke, TLGen_InputPeer peer, long taskId)` -> `void`
- `deleteEphemeralMessage(long dialogId, int topicId, MessageObject ephemeralMessage)` -> `void`
- `deleteMessages(ArrayList<Integer> messages, ArrayList<Long> randoms, TLRPC.EncryptedChat encryptedChat, long dialogId, int topicId, boolean forAll, int mode)` -> `void`
- `deleteMessages(ArrayList<Integer> messages, ArrayList<Long> randoms, TLRPC.EncryptedChat encryptedChat, long dialogId, int topicId, boolean forAll, int mode, boolean cacheOnly)` -> `void`
- `deleteMessages(ArrayList<Integer> messages, ArrayList<Long> randoms, TLRPC.EncryptedChat encryptedChat, long dialogId, boolean forAll, int mode, boolean cacheOnly, long taskId, TLObject taskRequest, int topicId)` -> `void`
- `deleteMessages(ArrayList<Integer> messages, ArrayList<Long> randoms, TLRPC.EncryptedChat encryptedChat, long dialogId, boolean forAll, int mode, boolean cacheOnly, long taskId, TLObject taskRequest, int topicId, boolean movedToScheduled, int movedToScheduledMessageId)` -> `void`
- `deleteMessagesByPush(long dialogId, ArrayList<Integer> ids, long channelId)` -> `void`
- `deleteMessagesRange(long dialogId, long channelId, int minDate, int maxDate, boolean forAll, Runnable callback)` -> `void`
- `deleteParticipantFromChat(long chatId, TLGen_User user)` -> `void`
- `deleteParticipantFromChat(long chatId, TLGen_InputPeer peer)` -> `void`
- `deleteParticipantFromChat(long chatId, TLGen_InputPeer peer, boolean forceDelete, boolean revoke)` -> `void`
- `deleteParticipantFromChat(long chatId, TLGen_InputPeer peer, boolean forceDelete, boolean revoke, Runnable whenDone)` -> `void`
- `deleteParticipantFromChat(long chatId, TLGen_User user, TLGen_Chat chat, boolean forceDelete, boolean revoke)` -> `void`
- `deleteReactionsFromMessage(long dialogId, long fromId, int messageId)` -> `void`
- `deleteSavedDialog(long did)` -> `void`
- `deleteSavedDialog(long did, TLGen_InputPeer monoForumPeer)` -> `void`
- `deleteSavedDialog(long did, int input_max_id, TLGen_InputPeer monoForumPeer)` -> `void`
- `deleteUserChannelAllReactions(TLGen_Chat currentChat, TLGen_User fromUser, TLGen_Chat fromChat)` -> `void`
- `deleteUserChannelHistory(TLGen_Chat currentChat, TLGen_User fromUser, TLGen_Chat fromChat, int offset)` -> `void`
- `deleteUserPhoto(TLGen_InputPhoto photo)` -> `void`
- `dialogsListsHideRead()` -> `boolean`
- `didAddedNewTask(int minDate, long dialogId, SparseArray<ArrayList<Integer>> mids)` -> `void`
- `didPressTranscribeButtonEnough()` -> `boolean`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `disableAds(boolean send)` -> `void`
- `doDeleteShowOnceTask(long taskId, long dialogId, int mid)` -> `void`
- `static emojiStatusCollectibleFromGift(TL_stars.TL_starGiftUnique gift)` -> `TLRPC.TL_emojiStatusCollectible`
- `endSelfEdit()` -> `void`
- `ensureFolderDialogExists(int folderId, boolean[] folderCreated)` -> `TLGen_Dialog_dialogFolder`
- `ensureMessagesLoaded(long dialogId, int messageId, MessagesLoadedCallback callback)` -> `Runnable`
- `static equals(TLRPC.MessageMedia a, TLRPC.MessageMedia b)` -> `boolean`
- `static extendChatsFromMessage(long dialogId, ArrayList<TLGen_Chat> chats, ArrayList<TLRPC.Message> messages)` -> `void`
- `static extendUserChatFromMessage(long dialogId, TLObject userOrChat, ArrayList<TLRPC.Message> messages)` -> `void`
- `static extendUsersFromMessage(long dialogId, ArrayList<TLGen_User> users, ArrayList<TLRPC.Message> messages)` -> `void`
- `fetchChatsToAddToCommunity(Utilities.Callback2<ArrayList<TLGen_Chat>, TLRPC.TL_error> callback)` -> `int`
- `fetchCommunityJoinedChats(long communityId, long dialogId, Utilities.Callback2<TLGen_communities_ParticipantJoinedChats, TLRPC.TL_error> callback)` -> `int`
- `fetchCommunityPendingJoinRequests(long communityId, String nextOffset, Utilities.Callback2<TLGen_communities_PeerLinkRequests, TLRPC.TL_error> callback)` -> `void`
- `fetchJoinedCommunities(Utilities.Callback<ArrayList<TLGen_Chat>> callback, int guid)` -> `void`
- `filterHidesRead(DialogFilter filter)` -> `boolean`
- `filterPremiumStickers(ArrayList<TLRPC.TL_messages_stickerSet> stickerSets)` -> `ArrayList<TLRPC.TL_messages_stickerSet>`
- `filterPremiumStickers(TLRPC.TL_messages_stickerSet stickerSet)` -> `TLRPC.TL_messages_stickerSet`
- `findCommunityLastMessage(long communityId)` -> `MessageObject`
- `static findUpdateFirst(TLGen_Updates updates, Class<T> clazz)` -> `T`
- `static findUpdates(TLGen_Updates updates, Class<T> clazz)` -> `ArrayList<T>`
- `static findUpdatesAndRemove(TLGen_Updates updates, Class<T> clazz)` -> `ArrayList<T>`
- `forceNoReload(long dialogId, int mode)` -> `void`
- `forceResetDialogs()` -> `void`
- `generateJoinMessage(long chatId, boolean ignoreLeft)` -> `void`
- `getAboutLimit()` -> `int`
- `getActiveGroupCalls()` -> `ArrayList<Long>`
- `getAdminInChannel(long uid, long chatId)` -> `TLRPC.ChannelParticipant`
- `getAdminRank(long chatId, long uid)` -> `String`
- `getAgentController()` -> `AgentController`
- `getAllDialogs()` -> `ArrayList<TLGen_Dialog>`
- `getAllFoldersDialogsCount()` -> `int`
- `getAvailableEffects()` -> `TLGen_messages_AvailableEffects`
- `getBlockedPeers(boolean reset)` -> `void`
- `getBoostsController()` -> `ChannelBoostsController`
- `getCacheByChatsController()` -> `CacheByChatsController`
- `getCachedChannelRecommendations(long dialogId)` -> `ChannelRecommendations`
- `getCachedContactToken()` -> `TLGen_ExportedContactToken`
- `getCaptionMaxLengthLimit()` -> `int`
- `getChannelDifference(long channelId, int newDialogType, long taskId, TLGen_InputChannel inputChannel)` -> `void`
- `getChannelParticipant(TLGen_Chat chat, TLGen_User user, Utilities.Callback<TLRPC.ChannelParticipant> callback)` -> `void`
- `getChannelRecommendations(long dialogId)` -> `ChannelRecommendations`
- `getChat(Long id)` -> `TLGen_Chat`
- `getChatAdminRightsCached(TLGen_Chat chat, TLGen_User user)` -> `TLRPC.TL_chatAdminRights`
- `getChatFull(long chatId)` -> `TLGen_ChatFull`
- `getChatMaxUniqReactions(long dialogId)` -> `int`
- `getChatPendingRequestsOnClosed(long chatId)` -> `int`
- `getChatReactionsCount()` -> `int`
- `getChatlistFolderUpdates(int filterId)` -> `TLGen_chatlists_ChatlistUpdates`
- `getChats()` -> `ConcurrentHashMap<Long, TLGen_Chat>`
- `getCommonChats(long dialogId)` -> `CommonChatsList`
- `getCommonChats(long dialogId, boolean create)` -> `CommonChatsList`
- `getCommunityUnreadCount(long communityId)` -> `UnreadCounts`
- `getContentSettings()` -> `TLGen_account_ContentSettings`
- `getContentSettings(Utilities.Callback<TLGen_account_ContentSettings> whenReceived)` -> `void`
- `getDialog(long did)` -> `TLGen_Dialog`
- `getDialogFilters()` -> `ArrayList<DialogFilter>`
- `getDialogPhotos(long dialogId)` -> `DialogPhotos`
- `getDialogUnreadCount(TLGen_Dialog d)` -> `int`
- `getDialogs(int folderId)` -> `ArrayList<TLGen_Dialog>`
- `getDialogsByCommunity(long communityId)` -> `ArrayList<TLGen_Dialog>`
- `getDifference()` -> `void`
- `getDifference(int pts, int date, int qts, boolean slice)` -> `void`
- `getEffect(long id)` -> `TLGen_AvailableEffect`
- `getEffectDocument(long documentId)` -> `TLRPC.Document`
- `static getEmojiSettings(int account)` -> `SharedPreferences`
- `getEncryptedChat(Integer id)` -> `TLRPC.EncryptedChat`
- `getEncryptedChatDB(int chatId, boolean created)` -> `TLRPC.EncryptedChat`
- `getExportedInvite(long chatId)` -> `TLGen_ExportedChatInvite`
- `getFilterIdByDialogsType(int dialogsType)` -> `int`
- `getFirstWelcomeMessageText(long dialogId)` -> `String`
- `getForumLastTopicId(long chatId)` -> `long`
- `getFullName(long dialogId)` -> `String`
- `static getGlobalEmojiSettings()` -> `SharedPreferences`
- `static getGlobalMainSettings()` -> `SharedPreferences`
- `static getGlobalNotificationsSettings()` -> `SharedPreferences`
- `getGroupCall(long chatId, boolean load)` -> `ChatObject.Call`
- `getGroupCall(long chatId, boolean load, Runnable onLoad)` -> `ChatObject.Call`
- `static getInputChannel(TLGen_Chat chat)` -> `TLGen_InputChannel`
- `static getInputChannel(TLGen_InputPeer peer)` -> `TLGen_InputChannel`
- `getInputChannel(long chatId)` -> `TLGen_InputChannel`
- `getInputDocument(TLRPC.Document document)` -> `TLGen_InputDocument`
- `static getInputMessage(int id)` -> `TLGen_InputMessage`
- `static getInputMessages(ArrayList<Integer> ids)` -> `ArrayList<TLGen_InputMessage>`
- `getInputPeer(TLGen_Peer peer)` -> `TLGen_InputPeer`
- `getInputPeer(long id)` -> `TLGen_InputPeer`
- `static getInputPeer(TLGen_Chat chat)` -> `TLGen_InputPeer`
- `static getInputPeer(TLGen_User user)` -> `TLGen_InputPeer`
- `static getInputPeer(TLObject userOrChat)` -> `TLGen_InputPeer`
- `getInputUser(TLGen_User user)` -> `TLGen_InputUser`
- `getInputUser(TLGen_InputPeer peer)` -> `TLGen_InputUser`
- `getInputUser(long userId)` -> `TLGen_InputUser`
- `static getInputWallpaper(Theme.OverrideWallpaperInfo info)` -> `TLGen_InputWallPaper`
- `static getInstance(int num)` -> `MessagesController`
- `getJoinedCommunities()` -> `ArrayList<TLGen_Chat>`
- `getMainSettings()` -> `SharedPreferences`
- `static getMainSettings(int account)` -> `SharedPreferences`
- `getMaxMessageLength()` -> `int`
- `getMaxUserReactionsCount()` -> `int`
- `getMonoForumLinkedChat(long chatId)` -> `TLGen_Chat`
- `getMutedString(long dialogId, long topicId)` -> `String`
- `getNewDeleteTask(LongSparseArray<ArrayList<Integer>> oldTask, LongSparseArray<ArrayList<Integer>> oldTaskMedia)` -> `void`
- `getNextPollVotesMention(long dialogId, long topicId, int count, Consumer<Integer> callback)` -> `void`
- `getNextReactionMention(long dialogId, long topicId, int count, Consumer<Integer> callback)` -> `void`
- `static getNotificationsSettings(int account)` -> `SharedPreferences`
- `getPaidReactionsDialogId()` -> `Long`
- `getParticipant(long chatId, long uid)` -> `TLObject`
- `getPeer(long id)` -> `TLGen_Peer`
- `static getPeerFromInputPeer(TLGen_InputPeer peer)` -> `TLGen_Peer`
- `getPeerName(long dialogId)` -> `String`
- `getPeerName(long dialogId, boolean firstName)` -> `String`
- `getPeerSettings(long dialogId)` -> `TLGen_PeerSettings`
- `getPrintingString(long dialogId, long threadId, boolean isDialog)` -> `CharSequence`
- `getPrintingStringType(long dialogId, long threadId)` -> `Integer`
- `getRestrictionReason(ArrayList<TLGen_RestrictionReason> reasons)` -> `String`
- `getSavedMessagesController()` -> `SavedMessagesController`
- `getSavedMusicIds()` -> `SavedMusicIds`
- `getSavedReactionTags(long topic_id)` -> `TLGen_messages_SavedReactionTags_savedReactionTags`
- `getSavedReactionTags(long topic_id, boolean force)` -> `TLGen_messages_SavedReactionTags_savedReactionTags`
- `getSavedTagCount(long topic_id, ReactionsLayoutInBubble.VisibleReaction reaction)` -> `int`
- `getSavedTagName(ReactionsLayoutInBubble.VisibleReaction reaction)` -> `String`
- `getSavedTagName(TLRPC.Reaction reaction)` -> `String`
- `getSelfStateVersion()` -> `int`
- `getSendAsPeers(long dialogId)` -> `TLGen_channels_SendAsPeers`
- `getSendAsPeers(long dialogId, boolean live_stories)` -> `TLGen_channels_SendAsPeers`
- `getSendAsSelectedPeer(long dialogId)` -> `TLGen_Peer`
- `getSendPaidMessagesStars(long did)` -> `long`
- `getSponsoredMessages(long dialogId)` -> `SponsoredMessagesInfo`
- `getStoriesController()` -> `StoriesController`
- `getTonesController()` -> `AiTonesController`
- `getTopicsController()` -> `TopicsController`
- `getTotalDialogsCount()` -> `int`
- `getTranslateController()` -> `TranslateController`
- `getUnconfirmedAuthController()` -> `UnconfirmedAuthController`
- `static getUpdateChannelId(TLGen_Update update)` -> `long`
- `getUpdatesStartTime(int type)` -> `long`
- `getUser(Long id)` -> `TLGen_User`
- `getUser(String username)` -> `TLGen_User`
- `getUserFull(long uid)` -> `TLGen_UserFull`
- `getUserNameResolver()` -> `UserNameResolver`
- `getUserOrChat(long dialogId)` -> `TLObject`
- `getUserOrChat(String username)` -> `TLObject`
- `getUsers()` -> `ConcurrentHashMap<Long, TLGen_User>`
- `static getWallpaperSetting(Theme.OverrideWallpaperInfo info)` -> `TLGen_WallPaperSettings`
- `getWebBrowserExceptionsList(boolean externalExceptions)` -> `List<TLGen_WebDomainException>`
- `giftAuctionUpdateWasRecently()` -> `boolean`
- `hasAvailableEffects()` -> `boolean`
- `hasHiddenArchive()` -> `boolean`
- `hasSetupEmailSuggestion()` -> `boolean`
- `hidePeerSettingsBar(final long dialogId, TLGen_User currentUser, TLGen_Chat currentChat)` -> `void`
- `hidePromoDialog()` -> `void`
- `incrementMoveCaptionHint()` -> `void`
- `installTheme(Theme.ThemeInfo themeInfo, Theme.ThemeAccent accent, boolean night)` -> `void`
- `isAdmin(long chatId, long uid)` -> `boolean`
- `isAllChatsUnreadOnly()` -> `boolean`
- `isChannelAdminsLoaded(long chatId)` -> `boolean`
- `isChatNoForwards(TLGen_Chat chat)` -> `boolean`
- `isChatNoForwards(long chatId)` -> `boolean`
- `isClearingDialog(long did)` -> `boolean`
- `isCommunity(long dialogId)` -> `boolean`
- `isDialogMuted(long dialogId, long topicId)` -> `boolean`
- `isDialogMuted(long dialogId, long topicId, TLGen_Chat chat)` -> `boolean`
- `isDialogNotificationsSoundEnabled(long dialogId, long topicId)` -> `boolean`
- `isDialogSpam(long dialogId)` -> `boolean`
- `isDialogUnreadForList(TLGen_Dialog d)` -> `boolean`
- `isDialogVisible(long dialogId, boolean scheduled)` -> `boolean`
- `isDialogsEndReached(int folderId)` -> `boolean`
- `isFilterUnreadOnly(DialogFilter filter)` -> `boolean`
- `isForum(long dialogId)` -> `boolean`
- `isForum(MessageObject msg)` -> `boolean`
- `isForum(TLRPC.Message msg)` -> `boolean`
- `isFrozen()` -> `boolean`
- `isHiddenByUndo(long did)` -> `boolean`
- `isInChatCached(TLGen_Chat chat, TLGen_User user)` -> `boolean`
- `isJoiningChannel(long chatId)` -> `boolean`
- `isLoadingDialogs(int folderId)` -> `boolean`
- `isMonoForum(long dialogId)` -> `boolean`
- `isMonoForumWithManageRights(long dialogId)` -> `boolean`
- `isNewsOnlyDialog(long dialogId)` -> `boolean`
- `isOwner(long chatId, long uid)` -> `boolean`
- `isPeerNoForwards(long dialogId)` -> `boolean`
- `isPremiumUser(TLGen_User currentUser)` -> `boolean`
- `isPromoDialog(long did, boolean checkLeft)` -> `boolean`
- `isReadDialogKept(long dialogId)` -> `boolean`
- `isSendingSuggestedMessageApproval(long dialogId, int messageId, boolean isApprove)` -> `boolean`
- `isSensitive(ArrayList<TLGen_RestrictionReason> reasons)` -> `boolean`
- `isServerDialogsEndReached(int folderId)` -> `boolean`
- `isSponsoredDisabled()` -> `boolean`
- `static isStoryQualityFull()` -> `boolean`
- `isStoryQualityFullOnAccount()` -> `boolean`
- `static isSupportUser(TLGen_User user)` -> `boolean`
- `isSuspiciousPeer(long dialogId)` -> `boolean`
- `isTranslationsAutoEnabled()` -> `boolean`
- `isTranslationsManualEnabled()` -> `boolean`
- `isUntrustedDialog(long dialogId)` -> `boolean`
- `isUserContactBlocked(long userId)` -> `TLGen_RequirementToContact`
- `isUserContactBlocked(long userId, boolean cache)` -> `TLGen_RequirementToContact`
- `isUserNoForwards(long userId)` -> `boolean`
- `isUserNoForwards(TLGen_UserFull userFull)` -> `boolean`
- `isWebBrowserExceptionsLimitReached(boolean externalExceptions)` -> `boolean`
- `isWebBrowserInAppEnabled()` -> `boolean`
- `isWebBrowserOpenInApp(String url)` -> `boolean`
- `isWebBrowserUseCustomTabs()` -> `boolean`
- `linkCommunity(long dialogId, long communityId, boolean hidden, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `loadAppConfig()` -> `void`
- `loadAppConfig(boolean force)` -> `void`
- `loadAppConfigBeforeLogin()` -> `void`
- `loadChannelAdmins(long chatId, boolean cache)` -> `void`
- `loadChannelParticipants(Long chatId)` -> `void`
- `loadChannelParticipants(Long chatId, Utilities.Callback<TLGen_channels_ChannelParticipants_channelParticipants> whenDone, int count)` -> `void`
- `loadCurrentState()` -> `void`
- `loadDialogs(final int folderId, int offset, int count, boolean fromCache)` -> `void`
- `loadDialogs(final int folderId, int offset, int count, boolean fromCache, Runnable onEmptyCallback)` -> `void`
- `loadFilterPeers(HashMap<Long, TLGen_InputPeer> dialogsToLoadMap, HashMap<Long, TLGen_InputPeer> usersToLoadMap, HashMap<Long, TLGen_InputPeer> chatsToLoadMap, TLGen_messages_Dialogs pinnedDialogs, TLGen_messages_Dialogs pinnedRemoteDialogs, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats, ArrayList<DialogFilter> filtersToSave, SparseArray<DialogFilter> filtersToDelete, ArrayList<Integer> filtersOrder, HashMap<Integer, HashSet<Long>> filterDialogRemovals, HashSet<Integer> filtersUnreadCounterReset, Runnable onDone)` -> `void`
- `loadFullChat(long chatId, int classGuid, boolean force)` -> `void`
- `loadFullUser(final TLGen_User user, int classGuid, boolean force)` -> `void`
- `loadFullUser(final TLGen_User user, int classGuid, boolean force, Utilities.Callback<TLGen_UserFull> whenReceivedFullUser)` -> `void`
- `loadGlobalNotificationsSettings()` -> `void`
- `loadHintDialogs()` -> `void`
- `loadMessages(long dialogId, long mergeDialogId, boolean loadInfo, int count, int max_id, int offset_date, boolean fromCache, int midDate, int classGuid, int load_type, int last_message_id, int mode, long threadMessageId, int replyFirstUnread, int loadIndex, boolean isTopic)` -> `void`
- `loadMessages(long dialogId, long mergeDialogId, boolean loadInfo, int count, int max_id, int offset_date, boolean fromCache, int midDate, int classGuid, int load_type, int last_message_id, int mode, long threadMessageId, int loadIndex, int first_unread, int unread_count, int last_date, boolean queryFromServer, int mentionsCount, boolean isTopic)` -> `void`
- `loadPeerSettings(TLGen_User currentUser, TLGen_Chat currentChat)` -> `void`
- `loadPeerSettings(TLGen_User currentUser, TLGen_Chat currentChat, boolean force)` -> `void`
- `loadPinnedDialogs(final int folderId, long newDialogId, ArrayList<Long> order)` -> `void`
- `loadRemoteFilters(boolean force)` -> `void`
- `loadRemoteFilters(boolean force, Utilities.Callback<Boolean> whenDone)` -> `void`
- `loadSignUpNotificationsSettings()` -> `void`
- `loadStakeDiceInfo(Utilities.Callback<Boolean> isAvailable)` -> `void`
- `loadSuggestedFilters()` -> `void`
- `loadUnknownChannel(final TLGen_Chat channel, long taskId)` -> `void`
- `loadUnknownDialog(final TLGen_InputPeer peer, long taskId)` -> `void`
- `loadUnreadDialogs()` -> `void`
- `loadUserInfo(TLGen_User user, boolean force, int classGuid)` -> `void`
- `loadUserInfo(TLGen_User user, boolean force, int classGuid, int fromMessageId)` -> `void`
- `loadWebBrowserConfig()` -> `void`
- `loadWebBrowserConfig(boolean force)` -> `void`
- `lockFiltersInternal()` -> `void`
- `markAllTopicsAsRead(long did)` -> `void`
- `markDialogAsRead(long dialogId, int maxPositiveId, int maxNegativeId, int maxDate, boolean popup, long threadId, int countDiff, boolean readNow, int scheduledCount)` -> `void`
- `markDialogAsReadNow(long dialogId, long replyId)` -> `void`
- `markDialogAsUnread(long dialogId, TLGen_InputPeer peer, long taskId)` -> `void`
- `markDialogMessageAsDeleted(long dialogId, ArrayList<Integer> messages)` -> `void`
- `markEmailSuggestionAsShown()` -> `void`
- `markMentionMessageAsRead(int mid, long channelId, long did)` -> `void`
- `markMentionsAsRead(long dialogId, long topicId)` -> `void`
- `markMessageAsRead(long dialogId, long randomId, int ttl)` -> `void`
- `markMessageAsRead2(long dialogId, int mid, TLGen_InputChannel inputChannel, int ttl, long taskId)` -> `void`
- `markMessageAsRead2(long dialogId, int mid, TLGen_InputChannel inputChannel, int ttl, long taskId, boolean createDeleteTask)` -> `void`
- `markMessageContentAsRead(MessageObject messageObject)` -> `void`
- `markPollVotesAsRead(long dialogId, long topicId)` -> `void`
- `markReactionsAsRead(long dialogId, long topicId)` -> `void`
- `markSponsoredAsRead(long dialog_id, MessageObject object)` -> `void`
- `matchesAdminRights(TLGen_Chat chat, TLGen_User user, TLRPC.TL_chatAdminRights rights)` -> `boolean`
- `newsFeedAllowed()` -> `boolean`
- `newsNeighborsTranslationAllowed()` -> `boolean`
- `newsTranslationAllowed()` -> `boolean`
- `onFilterUpdate(DialogFilter filter)` -> `void`
- `onFolderEmpty(int folderId)` -> `void`
- `openApp(TLGen_User bot, int classGuid)` -> `void`
- `openApp(BaseFragment _fragment, TLGen_User bot, String param, int classGuid, Browser.Progress progress)` -> `void`
- `openApp(BaseFragment _fragment, TLGen_User bot, String param, int classGuid, Browser.Progress progress, boolean botCompact, boolean botFullscreen)` -> `void`
- `openByUserName(String username, BaseFragment fragment, int type)` -> `void`
- `openByUserName(String username, BaseFragment fragment, int type, Browser.Progress progress)` -> `void`
- `openChatOrProfileWith(TLGen_User user, TLGen_Chat chat, BaseFragment fragment, int type, boolean closeLast)` -> `void`
- `performLogout(int type)` -> `void`
- `pinDialog(long dialogId, boolean pin, TLGen_InputPeer peer, long taskId)` -> `boolean`
- `pinMessage(TLGen_Chat chat, TLGen_User user, int id, boolean unpin, boolean oneSide, boolean notify)` -> `void`
- `premiumFeaturesBlocked()` -> `boolean`
- `premiumPurchaseBlocked()` -> `boolean`
- `pressTranscribeButton()` -> `void`
- `processChatInfo(long chatId, TLGen_ChatFull info, ArrayList<TLGen_User> usersArr, ArrayList<TLGen_Chat> chatsArr, boolean fromCache, boolean force, boolean byChannelUsers, ArrayList<Integer> pinnedMessages, HashMap<Integer, MessageObject> pinnedMessagesMap, int totalPinnedCount, boolean pinnedEndReached)` -> `void`
- `processDeletedReactionTags(TLRPC.Message message)` -> `boolean`
- `processDialogsUpdate(final TLGen_messages_Dialogs dialogsRes, ArrayList<TLRPC.EncryptedChat> encChats, boolean fromCache)` -> `void`
- `processDialogsUpdateRead(final LongSparseIntArray dialogsToUpdate, LongSparseIntArray dialogsMentionsToUpdate)` -> `void`
- `processLoadedAdminsResponse(long chatId, TLGen_channels_ChannelParticipants_channelParticipants participants)` -> `void`
- `processLoadedChannelAdmins(final LongSparseArray<TLRPC.ChannelParticipant> array, long chatId, boolean cache)` -> `void`
- `processLoadedDeleteTask(int taskTime, LongSparseArray<ArrayList<Integer>> task, LongSparseArray<ArrayList<Integer>> taskMedia)` -> `void`
- `processLoadedDialogFilters(ArrayList<DialogFilter> filters, TLGen_messages_Dialogs pinnedDialogs, TLGen_messages_Dialogs pinnedRemoteDialogs, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats, ArrayList<TLRPC.EncryptedChat> encryptedChats, int remote, Runnable onDone)` -> `void`
- `processLoadedDialogs(final TLGen_messages_Dialogs dialogsRes, ArrayList<TLRPC.EncryptedChat> encChats, ArrayList<TLGen_UserFull> fullUsers, int folderId, int offset, int count, int loadType, boolean resetEnd, boolean migrate, boolean fromCache)` -> `void`
- `processLoadedMessages(TLGen_messages_Messages messagesRes, int resCount, long dialogId, long mergeDialogId, int count, int max_id, int offset_date, boolean isCache, int classGuid, int first_unread, int last_message_id, int unread_count, int last_date, int load_type, boolean isEnd, int mode, long threadMessageId, int loadIndex, boolean queryFromServer, int mentionsCount, boolean needProcess, boolean isTopic, Timer loaderLogger)` -> `void`
- `processNewChannelDifferenceParams(int pts, int pts_count, long channelId)` -> `void`
- `processNewDifferenceParams(int seq, int pts, int date, int pts_count)` -> `void`
- `processUpdateArray(ArrayList<TLGen_Update> updates, ArrayList<TLGen_User> usersArr, ArrayList<TLGen_Chat> chatsArr, boolean fromGetDifference, int date)` -> `boolean`
- `processUpdates(final TLGen_Updates updates, boolean fromQueue)` -> `void`
- `processUserInfo(TLGen_User user, TLGen_UserFull info, boolean fromCache, boolean force, int classGuid, ArrayList<Integer> pinnedMessages, HashMap<Integer, MessageObject> pinnedMessagesMap, int totalPinnedCount, boolean pinnedEndReached)` -> `void`
- `putAllNeededDraftDialogs()` -> `void`
- `putChat(final TLGen_Chat chat, boolean fromCache)` -> `void`
- `putChatFull(TLGen_ChatFull chatFull)` -> `void`
- `putChats(ArrayList<TLGen_Chat> chats, boolean fromCache)` -> `void`
- `putDialogsEndReachedAfterRegistration()` -> `void`
- `putDraftDialogIfNeed(long dialogId, TLGen_DraftMessage draftMessage)` -> `void`
- `putEncryptedChat(TLRPC.EncryptedChat encryptedChat, boolean fromCache)` -> `void`
- `putEncryptedChats(ArrayList<TLRPC.EncryptedChat> encryptedChats, boolean fromCache)` -> `void`
- `putGroupCall(long chatId, ChatObject.Call call)` -> `void`
- `putLastGiftAuctionUpdate()` -> `void`
- `putMonoForumLinkedChat(long chatId, long monoForumChatId)` -> `void`
- `putUser(TLGen_User user, boolean fromCache)` -> `boolean`
- `putUser(TLGen_User user, boolean fromCache, boolean force)` -> `boolean`
- `putUsers(ArrayList<TLGen_User> users, boolean fromCache, int selfStateVersion)` -> `void`
- `putUsers(ArrayList<TLGen_User> users, boolean fromCache)` -> `void`
- `registerForPush(@PushListenerController.PushType int pushType, String regid)` -> `void`
- `rejectSuggestedMessage(long dialogId, int messageId, String reason)` -> `void`
- `releaseReadDialog(long dialogId)` -> `void`
- `reloadFullUserIfOutdated(TLGen_User user, int classGuid, long maxAge)` -> `void`
- `reloadMentionsCountForChannel(TLGen_InputPeer peer, long taskId)` -> `void`
- `reloadMentionsCountForChannels(final ArrayList<Long> arrayList)` -> `void`
- `reloadReactionsNotifySettings()` -> `void`
- `reloadUser(long userId)` -> `void`
- `reloadWebPages(final long dialogId, HashMap<String, ArrayList<MessageObject>> webpagesToReload, int mode)` -> `void`
- `removeDeletedMessagesFromArray(final long dialogId, ArrayList<TLRPC.Message> messages)` -> `void`
- `removeDialogAction(long did, boolean clean, boolean apply)` -> `void`
- `removeDraftDialogIfNeed(long dialogId)` -> `void`
- `removeFilter(DialogFilter filter)` -> `void`
- `removeFolderTemporarily(final int filterId, final ArrayList<Long> chats)` -> `Pair<Runnable, Runnable>`
- `removeSuggestion(long did, String suggestion)` -> `void`
- `removeWebBrowserException(String url)` -> `void`
- `renameSavedReactionTag(ReactionsLayoutInBubble.VisibleReaction reaction, String name)` -> `void`
- `reorderPinnedDialogs(int folderId, ArrayList<TLGen_InputDialogPeer> order, long taskId)` -> `void`
- `reportMessageDelivery(long dialogId, int messageId, boolean push)` -> `void`
- `reportNotSpam(long dialogId, Utilities.Callback2<Boolean, TLRPC.TL_error> done)` -> `void`
- `reportSpam(final long dialogId, TLGen_User currentUser, TLGen_Chat currentChat, TLRPC.EncryptedChat currentEncryptedChat, boolean geo)` -> `void`
- `requestContactToken(Utilities.Callback<TLGen_ExportedContactToken> callback)` -> `void`
- `requestContactToken(long minDuration, Utilities.Callback<TLGen_ExportedContactToken> callback)` -> `void`
- `resolveCommunityAllJoinPendingRequests(long communityId, boolean reject, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `resolveCommunityJoinPendingRequest(long communityId, long dialogId, boolean reject, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `retainReadDialog(long dialogId)` -> `boolean`
- `revertWelcomeEphemeralMessage(MessageObject ephemeralMessage)` -> `void`
- `richEditorAllowed()` -> `boolean`
- `richEditorAvailable()` -> `boolean`
- `saveGif(Object parentObject, TLRPC.Document document)` -> `void`
- `saveRecentSticker(Object parentObject, TLRPC.Document document, boolean asMask)` -> `void`
- `saveTheme(Theme.ThemeInfo themeInfo, Theme.ThemeAccent accent, boolean night, boolean unsave)` -> `void`
- `saveThemeToServer(Theme.ThemeInfo themeInfo, Theme.ThemeAccent accent)` -> `void`
- `saveWallpaperToServer(File path, Theme.OverrideWallpaperInfo info, boolean install, long taskId)` -> `void`
- `selectDialogFilter(DialogFilter filter, int index)` -> `void`
- `sendBotStart(final TLGen_User user, String botHash)` -> `void`
- `sendTyping(long dialogId, long threadMsgId, int action, int classGuid)` -> `boolean`
- `sendTyping(long dialogId, long threadMsgId, int action, String emojicon, int classGuid)` -> `boolean`
- `setBoostsToUnblockRestrictions(long chatId, int boosts)` -> `void`
- `setChannelSlowMode(long chatId, int seconds)` -> `void`
- `setChatPendingRequestsOnClose(long chatId, int count)` -> `void`
- `setChatReactions(long chatId, int type, List<String> reactions)` -> `void`
- `setContentSettings(boolean showSensitiveContent)` -> `void`
- `setCustomChatReactions(long chatId, int type, List<TLRPC.Reaction> reactions, int reactionsCount, Boolean allow_paid, Utilities.Callback<TLRPC.TL_error> onError, Runnable onSuccess)` -> `void`
- `setDefaultBannedRole(long chatId, TLRPC.TL_chatBannedRights rights, boolean isChannel, BaseFragment parentFragment)` -> `void`
- `setDefaultSendAs(long chatId, long newPeer)` -> `void`
- `setDialogHistoryTTL(long did, int ttl)` -> `void`
- `setDialogsInTransaction(boolean transaction)` -> `void`
- `setFilterUnreadOnly(DialogFilter filter, boolean unreadOnly)` -> `void`
- `setFolderTags(boolean value)` -> `void`
- `setForumLastTopicId(long chatId, long topicId)` -> `void`
- `setLastCreatedDialogId(final long dialogId, boolean scheduled, boolean set)` -> `void`
- `setLastVisibleDialogId(final long dialogId, boolean scheduled, boolean set)` -> `void`
- `setParticipantBannedRole(long chatId, TLGen_User user, TLGen_Chat chat, TLRPC.TL_chatBannedRights rights, boolean isChannel, BaseFragment parentFragment)` -> `void`
- `setParticipantBannedRole(long chatId, TLGen_User user, TLGen_Chat chat, TLRPC.TL_chatBannedRights rights, boolean isChannel, BaseFragment parentFragment, Runnable whenDone)` -> `void`
- `setReferer(String referer)` -> `void`
- `setSavedViewAs(boolean chats)` -> `void`
- `setSkipPeerDialogOnLoad(int classGuid, boolean skip)` -> `void`
- `setStoryQuality(boolean full)` -> `void`
- `setUserAdminRole(long chatId, TLGen_User user, TLRPC.TL_chatAdminRights rights, String rank, boolean isChannel, BaseFragment parentFragment, boolean addingNew, boolean forceAdmin, String botHash, Runnable onSuccess)` -> `void`
- `setUserAdminRole(long chatId, TLGen_User user, TLRPC.TL_chatAdminRights rights, String rank, boolean isChannel, BaseFragment parentFragment, boolean addingNew, boolean forceAdmin, String botHash, Runnable onSuccess, ErrorDelegate onError)` -> `void`
- `shouldShowMoveCaptionHint()` -> `boolean`
- `static showCantOpenAlert(BaseFragment fragment, String reason)` -> `void`
- `showSensitiveContent()` -> `boolean`
- `sortDialogs(LongSparseArray<TLGen_Chat> chatsDict)` -> `void`
- `sortDialogsList(ArrayList<TLGen_Dialog> dialogs)` -> `void`
- `speechToTextAllowed()` -> `boolean`
- `starsPurchaseAvailable()` -> `boolean`
- `startShortPoll(TLGen_Chat chat, int guid, boolean stop)` -> `void`
- `startShortPoll(TLGen_Chat chat, int guid, boolean stop, Consumer<Boolean> needPollConsumer)` -> `void`
- `storiesEnabled()` -> `boolean`
- `storyEntitiesAllowed()` -> `boolean`
- `storyEntitiesAllowed(TLGen_User user)` -> `boolean`
- `static toInputDocument(TLRPC.Document document)` -> `TLGen_InputDocument`
- `static toInputMedia(TLRPC.MessageMedia media)` -> `TLRPC.InputMedia`
- `toggleChannelForum(long chatId, boolean enabled, boolean tabsEnabled, boolean sidebarEnabled)` -> `void`
- `toggleChannelInvitesHistory(long chatId, boolean enabled)` -> `void`
- `toggleChannelSignatures(long chatId, boolean signaturesEnabled, boolean profilesEnabled)` -> `void`
- `toggleChatJoinRequest(long chatId, boolean enabled, Runnable onSuccess, Runnable onError)` -> `void`
- `toggleChatJoinRequest(long chatId, long guardBotId, boolean enabled, boolean applyToInvites, boolean applyGuardBot, Runnable onSuccess, Runnable onError)` -> `void`
- `toggleChatJoinToSend(long chatId, boolean enabled, Runnable onSuccess, Runnable onError)` -> `void`
- `toggleChatNoForwards(long dialogId, boolean enabled)` -> `void`
- `toggleChatNoForwards(long dialogId, int msgId, boolean enabled, Utilities.Callback2<Integer, TLRPC.TL_error> callback)` -> `void`
- `toggleCommunityCollapsedInDialogs(long communityId, boolean collapsed)` -> `int`
- `toggleCommunityParticipantBanned(long communityId, long dialogId, boolean banned, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `toggleWebBrowserInAppEnabled()` -> `void`
- `toggleWebBrowserUseCustomTabs(boolean useCustomTabs)` -> `void`
- `unblockPeer(long id)` -> `void`
- `unblockPeer(long id, Runnable callback)` -> `void`
- `unlinkCommunity(long dialogId, long communityId, Utilities.Callback2<TLEnumObject<TLGen_Bool>, TLRPC.TL_error> callback)` -> `int`
- `unpinAllMessages(TLGen_Chat chat, TLGen_User user)` -> `void`
- `unregistedPush()` -> `void`
- `updateChannelUserName(BaseFragment fragment, long chatId, String userName, Runnable runnable, Runnable onError)` -> `void`
- `updateChatAbout(long chatId, String about, TLGen_ChatFull info)` -> `void`
- `updateConfig(final TLGen_Config config)` -> `void`
- `updateEmojiStatus(TLRPC.EmojiStatus newStatus)` -> `void`
- `updateEmojiStatus(TLRPC.EmojiStatus newStatus, TL_stars.StarGift gift)` -> `void`
- `updateEmojiStatus(long dialogId, TLRPC.EmojiStatus newStatus, TL_stars.StarGift gift)` -> `void`
- `updateEmojiStatus(long dialogId, TLRPC.EmojiStatus newStatus, TL_stars.StarGift gift, Runnable onDone)` -> `void`
- `updateEmojiStatusUntil()` -> `void`
- `updateEmojiStatusUntilUpdate(long dialogId, TLRPC.EmojiStatus status)` -> `void`
- `updateFilterDialogs(DialogFilter filter)` -> `void`
- `updateInterfaceWithMessages(long dialogId, ArrayList<MessageObject> messages, int mode)` -> `boolean`
- `updatePremium(boolean premium)` -> `void`
- `updateRank(long chatId, long uid, String rank)` -> `void`
- `updateSavedReactionTags(long topic_id, ReactionsLayoutInBubble.VisibleReaction reaction, boolean add, boolean update)` -> `boolean`
- `updateSavedReactionTags(HashSet<Long> topic_ids)` -> `void`
- `updateSavedReactionTags(long topic_id)` -> `void`
- `updateTimerProc()` -> `void`
- `updateTranscribeAudioTrialCooldownUntil(int until)` -> `void`
- `updateTranscribeAudioTrialCurrentNumber(int num)` -> `void`
- `updateUsernameActiveness(TLObject object, String username, boolean active)` -> `void`
- `uploadAndApplyUserAvatar(TLRPC.FileLocation location)` -> `void`

## `org.telegram.messenger.MessagesController$ChannelRecommendations`
- `static hasRecommendations(ChannelRecommendations rec)` -> `boolean`
- `static hasRecommendations(int currentAccount, long dialogId)` -> `boolean`

## `org.telegram.messenger.MessagesController$CommonChatsList`
- `cancel()` -> `void`
- `getCount()` -> `int`
- `load()` -> `void`

## `org.telegram.messenger.MessagesController$CommunityPeersDialog`
- `getDialogsCount()` -> `int`

## `org.telegram.messenger.MessagesController$DialogFilter`
- `alwaysShow(int currentAccount, TLGen_Dialog dialog)` -> `boolean`
- `includesDialog(AccountInstance accountInstance, long dialogId)` -> `boolean`
- `includesDialog(AccountInstance accountInstance, long dialogId, TLGen_Dialog d)` -> `boolean`
- `includesDialog(AccountInstance accountInstance, long dialogId, TLGen_Dialog d, boolean ignoreRead)` -> `boolean`
- `isChatlist()` -> `boolean`
- `isDefault()` -> `boolean`
- `isMyChatlist()` -> `boolean`

## `org.telegram.messenger.MessagesController$DialogPhotos`
- `addPhotoAtStart(TLRPC.Photo photo)` -> `void`
- `getCount()` -> `int`
- `load(int offset, int count)` -> `void`
- `loadAfter(int position, boolean after)` -> `void`
- `loadCache()` -> `void`
- `moveToStart(int index)` -> `void`
- `removePhoto(long photoId)` -> `void`
- `reset()` -> `void`

## `org.telegram.messenger.MessagesController$DiceFrameSuccess`
- `equals(Object obj)` -> `boolean`

## `org.telegram.messenger.MessagesController$EmojiSound`
- `equals(Object obj)` -> `boolean`

## `org.telegram.messenger.MessagesController$FaqSearchResult`
- `equals(Object obj)` -> `boolean`
- `toString()` -> `String`

## `org.telegram.messenger.MessagesController$SavedMusicIds`
- `load()` -> `void`
- `update(long doc_id, boolean saved)` -> `void`

## `org.telegram.messenger.MessagesController$SavedMusicList`
- `add(TLRPC.Document document)` -> `void`
- `getFirstDocument()` -> `TLRPC.Document`
- `load()` -> `void`
- `move(int fromPosition, int toPosition)` -> `void`
- `remove(MessageObject messageObject)` -> `void`
- `setup(TLRPC.Document document)` -> `void`
- `toMessageObject(TLRPC.Document document)` -> `MessageObject`
- `updateFirstMusic()` -> `void`

## `org.telegram.messenger.MessagesStorage`
- `static addLoadPeerInfo(TLGen_Peer peer, ArrayList<Long> usersToLoad, ArrayList<Long> chatsToLoad)` -> `void`
- `addRecentLocalFile(String imageUrl, String localUrl, TLRPC.Document document)` -> `void`
- `static addReplyMessages(TLRPC.Message message, LongSparseArray<SparseArray<ArrayList<TLRPC.Message>>> replyMessageOwners, LongSparseArray<ArrayList<Integer>> dialogReplyMessagesIds)` -> `void`
- `static addUsersAndChatsFromMessage(TLRPC.Message message, ArrayList<Long> usersToLoad, ArrayList<Long> chatsToLoad, ArrayList<Long> emojiToLoad)` -> `void`
- `applyPhoneBookUpdates(String adds, String deletes)` -> `void`
- `cancelTasksForGuid(int guid)` -> `void`
- `checkIfFolderEmpty(int folderId)` -> `void`
- `checkLoadedRemoteFilters(ArrayList<TLGen_DialogFilter> vector, Runnable onDone)` -> `void`
- `checkMessageByRandomId(long random_id)` -> `boolean`
- `checkMessageId(long dialogId, int mid)` -> `boolean`
- `checkSQLException(Throwable e)` -> `void`
- `cleanup(boolean isLogin)` -> `void`
- `clearDatabaseValues()` -> `void`
- `clearDownloadQueue(int type)` -> `void`
- `clearLocalDatabase()` -> `void`
- `clearSentMedia()` -> `void`
- `clearUserPhoto(long dialogId, long pid)` -> `void`
- `clearUserPhotos(long dialogId)` -> `void`
- `clearWidgetDialogs(int widgetId)` -> `void`
- `clearWidgetHeights()` -> `void`
- `closeHolesInMedia(long did, int minId, int maxId, int type, long topicId)` -> `void`
- `completeTaskForGuid(Runnable runnable, int guid)` -> `void`
- `containsLocalDialog(long did)` -> `boolean`
- `static createFirstHoles(long did, SQLitePreparedStatement state5, SQLitePreparedStatement state6, int messageId, long topicId)` -> `void`
- `createLoadStoriesCursor(long dialogId, int albumId, int type)` -> `SQLiteCursor`
- `createPendingTask(NativeByteBuffer data)` -> `long`
- `static createTables(SQLiteDatabase database)` -> `void`
- `createTaskForMid(long dialogId, int messageId, int time, int readTime, int ttl, boolean inner)` -> `void`
- `createTaskForSecretChat(int chatId, int time, int readTime, int isOut, ArrayList<Long> random_ids)` -> `void`
- `static createVideoCaptions(SQLiteDatabase database)` -> `void`
- `debugShowMigrationHint(long durationMs)` -> `void`
- `deleteAllReactionsFromChat(long dialogId, long fromId, int msgId)` -> `void`
- `deleteAllStoryPushMessages()` -> `void`
- `deleteAllStoryReactionPushMessages()` -> `void`
- `deleteContacts(ArrayList<Long> uids)` -> `void`
- `deleteDialog(long did, int messagesOnly)` -> `void`
- `deleteDialogFilter(MessagesController.DialogFilter filter)` -> `void`
- `deleteEphemeralMessages(long dialogId, int messageId)` -> `void`
- `deleteEphemeralMessages(LongSparseArray<ArrayList<Integer>> messages, boolean withTransaction)` -> `void`
- `deleteLocalVoiceTranscriptions(Utilities.Callback<Integer> done)` -> `void`
- `deleteMessagesUpTo(long dialogId, long channelId, int topicId, int maxId)` -> `ArrayList<Integer>`
- `deletePushMessages(long dialogId, ArrayList<Integer> messages)` -> `void`
- `deleteSavedDialog(long did)` -> `void`
- `deleteStoryPushMessage(long dialogId)` -> `void`
- `deleteUserChatHistory(long dialogId, long fromId)` -> `void`
- `deleteWallpaper(long id)` -> `void`
- `doneHolesInMedia(long did, int max_id, int type, long thread_message_id)` -> `void`
- `emptyMessagesMedia(long dialogId, ArrayList<Integer> mids)` -> `void`
- `fixNotificationSettings()` -> `void`
- `fullReset()` -> `void`
- `getAnimatedEmoji(String join, ArrayList<TLRPC.Document> documents)` -> `void`
- `getArchiveUnreadCount()` -> `int`
- `getBotCache(String key, RequestDelegate requestDelegate)` -> `void`
- `getCachedMessagesInRange(long dialogId, int minDate, int maxDate)` -> `ArrayList<Integer>`
- `getCachedPhoneBook(boolean byError)` -> `void`
- `getChannelPtsSync(long channelId)` -> `int`
- `getChat(long chatId)` -> `TLGen_Chat`
- `getChatSync(long chatId)` -> `TLGen_Chat`
- `getChats(ArrayList<Long> dids)` -> `ArrayList<TLGen_Chat>`
- `getChatsInternal(String chatsToLoad, ArrayList<TLGen_Chat> result)` -> `void`
- `getContacts()` -> `void`
- `getDatabase()` -> `SQLiteDatabase`
- `getDatabaseFiles()` -> `ArrayList<File>`
- `getDatabaseSize()` -> `long`
- `getDialogFolderId(long dialogId, IntCallback callback)` -> `void`
- `getDialogMaxMessageId(long dialog_id, IntCallback callback)` -> `void`
- `getDialogReadMax(boolean outbox, long dialog_id)` -> `int`
- `getDialogReadMaxSync(boolean outbox, long dialog_id)` -> `int`
- `getDialogUnsentMessages(long dialogId, long topicId, Utilities.Callback<TLGen_messages_Messages_messages> callback)` -> `void`
- `getDialogs(int folderId, int offset, int count, boolean loadDraftsPeersAndFolders)` -> `void`
- `getDownloadQueue(int type)` -> `void`
- `getEncryptedChat(long chatId, CountDownLatch countDownLatch, ArrayList<TLObject> result)` -> `void`
- `getEncryptedChat(long chatId)` -> `TLRPC.EncryptedChat`
- `getEncryptedChatsInternal(String chatsToLoad, ArrayList<TLRPC.EncryptedChat> result, ArrayList<Long> usersToLoad)` -> `void`
- `getEphemeralMessages(long dialogId, long topicId, Utilities.Callback<ArrayList<TLGen_EphemeralMessage>> callback)` -> `void`
- `getEphemeralMessagesInternal(long dialogId, ArrayList<Integer> ids)` -> `ArrayList<TLGen_EphemeralMessage>`
- `static getInstance(int num)` -> `MessagesStorage`
- `getLastDateValue()` -> `int`
- `getLastPtsValue()` -> `int`
- `getLastQtsValue()` -> `int`
- `getLastSecretVersion()` -> `int`
- `getLastSeqValue()` -> `int`
- `getMainUnreadCount()` -> `int`
- `getMessage(long dialogId, long msgId)` -> `TLRPC.Message`
- `getMessageMediaType(TLRPC.Message message)` -> `int`
- `getMessageWithCustomParamsOnlyInternal(int messageId, long dialogId)` -> `TLRPC.Message`
- `getMessages(long dialogId, long mergeDialogId, boolean loadInfo, int count, int max_id, int offset_date, int minDate, int classGuid, int load_type, int mode, long replyMessageId, int loadIndex, boolean processMessages, boolean isTopic, Timer loaderLogger)` -> `void`
- `getMessagesCount(long dialog_id, IntCallback callback)` -> `void`
- `getMessagesInternal(long dialogId, long mergeDialogId, int count, int max_id, int offset_date, int minDate, int classGuid, int load_type, int mode, long threadMessageId, int loadIndex, boolean processMessages, boolean isTopic, Timer loaderLogger)` -> `Runnable`
- `getNewTask(LongSparseArray<ArrayList<Integer>> oldTask, LongSparseArray<ArrayList<Integer>> oldTaskMedia)` -> `void`
- `getNewsFeedCache(int feedType, Utilities.Callback<NewsFeedCache> callback)` -> `void`
- `getOnchainOfferIntent(String slug, long amount, int duration, long ttlMs, long newRandomId, Utilities.Callback<Long> done)` -> `void`
- `getSavedDialogMaxMessageId(long dialog_id, IntCallback callback)` -> `void`
- `getSecretG()` -> `int`
- `getSecretPBytes()` -> `byte[]`
- `getSentFile(String path, int type)` -> `Object[]`
- `getSmallGroupsParticipantsCount()` -> `HashMap<Long, Integer>`
- `getStorageQueue()` -> `DispatchQueue2`
- `getUnreadMention(long dialog_id, long topicId, IntCallback callback)` -> `void`
- `getUnsentMessages(int count)` -> `void`
- `getUser(long userId)` -> `TLGen_User`
- `getUserSync(long userId)` -> `TLGen_User`
- `getUsers(ArrayList<Long> uids)` -> `ArrayList<TLGen_User>`
- `getUsersInternal(ArrayList<Long> userIds, ArrayList<TLGen_User> result)` -> `void`
- `getUsersInternal(ArrayList<Long> userIds, ArrayList<TLGen_User> result, boolean putUnknown)` -> `void`
- `getUsersInternal(HashSet<Long> userIds, ArrayList<TLGen_User> result)` -> `void`
- `getWallpapers()` -> `void`
- `getWidgetDialogIds(int widgetId, int type, ArrayList<Long> dids, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats, boolean edit)` -> `void`
- `getWidgetDialogs(int widgetId, int type, ArrayList<Long> dids, LongSparseArray<TLGen_Dialog> dialogs, LongSparseArray<TLRPC.Message> messages, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats)` -> `void`
- `getWidgetState(long dialogId, int messageId)` -> `Object[]`
- `hasAuthMessage(int date)` -> `boolean`
- `hasInviteMeMessage(long chatId)` -> `boolean`
- `isDatabaseMigrationInProgress()` -> `boolean`
- `isDialogHasTopMessage(long did, Runnable onDontExist)` -> `void`
- `isMigratedChat(long chatId)` -> `boolean`
- `static isValidKeyboardToSave(TLRPC.Message message)` -> `boolean`
- `loadChannelAdmins(long chatId)` -> `void`
- `loadChatInfo(long chatId, boolean isChannel, CountDownLatch countDownLatch, boolean force, boolean byChannelUsers)` -> `TLGen_ChatFull`
- `loadChatInfo(long chatId, boolean isChannel, CountDownLatch countDownLatch, boolean force, boolean byChannelUsers, int fromMessageId)` -> `TLGen_ChatFull`
- `loadChatInfoInQueue(long chatId, boolean isChannel, boolean force, boolean byChannelUsers, int fromMessageId)` -> `TLGen_ChatFull`
- `loadFilterCachedDialogs(HashSet<Long> excludeDialogIds)` -> `void`
- `loadGiftChatTheme(Utilities.Callback<List<TLGen_ChatTheme_chatThemeUniqueGift>> callback)` -> `void`
- `loadGroupedMessagesForTopicUpdates(ArrayList<TopicsController.TopicUpdate> topics)` -> `void`
- `loadGroupedMessagesForTopics(long dialogId, ArrayList<TLRPC.TL_forumTopic> topics)` -> `void`
- `loadMessageAttachPaths(ArrayList<MessageObject> messageObjects, Runnable done)` -> `void`
- `loadReplyMessages(LongSparseArray<SparseArray<ArrayList<TLRPC.Message>>> replyMessageOwners, LongSparseArray<ArrayList<Integer>> dialogReplyMessagesIds, ArrayList<Long> usersToLoad, ArrayList<Long> chatsToLoad, int mode)` -> `void`
- `loadStoryAlbumsCache(long dialogId, Consumer<List<StoriesController.StoryAlbum>> callback)` -> `void`
- `loadTopics(long dialogId, Consumer<ArrayList<TLRPC.TL_forumTopic>> callback)` -> `void`
- `loadUnreadMessages()` -> `void`
- `loadUserInfo(TLGen_User user, boolean force, int classGuid, int fromMessageId)` -> `void`
- `loadUserInfos(HashSet<Long> uids)` -> `ArrayList<TLGen_UserFull>`
- `loadVideoCaptions(long dialogId, int mid, long document, Utilities.Callback<ArrayList<org.telegram.ui.Stories.recorder.StoryCaptions.Kept>> done)` -> `void`
- `localSearch(int dialogsType, String query, ArrayList<Object> resultArray, ArrayList<CharSequence> resultArrayNames, ArrayList<TLGen_User> encUsers, ArrayList<Long> onlyDialogIds, int folderId)` -> `void`
- `markMentionMessageAsRead(long dialogId, int messageId, long did)` -> `void`
- `markMessageAsMention(long dialogId, int mid)` -> `void`
- `markMessageAsSendError(TLRPC.Message message, int _mode)` -> `void`
- `markMessageAsSendErrorWithParams(TLRPC.Message msg, long errorAllowedPriceStars, long errorNewPriceStars)` -> `void`
- `markMessagePollVotesAsRead(long dialogId, long topicId, int messageId)` -> `void`
- `markMessageReactionsAsRead(long dialogId, long topicId, int messageId)` -> `void`
- `markMessagesAsDeleted(long dialogId, ArrayList<Integer> messages, boolean useQueue, boolean deleteFiles, int mode, int topicId)` -> `ArrayList<Long>`
- `markMessagesAsDeleted(long channelId, int mid, boolean useQueue, boolean deleteFiles)` -> `ArrayList<Long>`
- `markMessagesAsDeletedByRandoms(ArrayList<Long> messages)` -> `void`
- `markMessagesAsRead(LongSparseIntArray inbox, LongSparseIntArray outbox, SparseIntArray encryptedMessages, boolean useQueue)` -> `void`
- `markMessagesContentAsRead(long dialogId, ArrayList<Integer> mids, int currentDate, int readDate)` -> `void`
- `markVoiceMessageContentAsRead(long dialogId, ArrayList<Integer> mids)` -> `void`
- `moveWidgetState(long dialogId, int oldId, int newId)` -> `void`
- `onDatabaseMigrationEnabled()` -> `void`
- `onDeleteQueryComplete(long did)` -> `void`
- `openDatabase(int openTries)` -> `void`
- `overwriteChannel(long channelId, TLGen_updates_ChannelDifference_channelDifferenceTooLong difference, int newDialogType, Runnable onDone)` -> `void`
- `processAnchoredEphemeralMessages(ArrayList<TLGen_EphemeralMessage> messages, Runnable callback)` -> `void`
- `processEphemeralEditedMessages(ArrayList<TLGen_EphemeralMessage> messages, Runnable callback)` -> `void`
- `processEphemeralMessages(ArrayList<TLGen_EphemeralMessage> messages, Runnable callback)` -> `void`
- `processLoadedFilterPeers(TLGen_messages_Dialogs pinnedDialogs, TLGen_messages_Dialogs pinnedRemoteDialogs, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats, ArrayList<MessagesController.DialogFilter> filtersToSave, SparseArray<MessagesController.DialogFilter> filtersToDelete, ArrayList<Integer> filtersOrder, HashMap<Integer, HashSet<Long>> filterDialogRemovals, HashSet<Integer> filtersUnreadCounterReset, Runnable onDone)` -> `void`
- `processPendingRead(long dialogId, int maxPositiveId, int maxNegativeId, int scheduledCount)` -> `void`
- `putCachedPhoneBook(HashMap<String, ContactsController.Contact> contactHashMap, boolean migrate, boolean delete)` -> `void`
- `putChannelAdmins(long chatId, LongSparseArray<TLRPC.ChannelParticipant> ids)` -> `void`
- `putChannelViews(LongSparseArray<SparseIntArray> channelViews, LongSparseArray<SparseIntArray> channelForwards, LongSparseArray<SparseArray<TLGen_MessageReplies>> channelReplies, boolean addReply)` -> `void`
- `putContacts(ArrayList<TLGen_Contact> contacts, boolean deleteAll)` -> `void`
- `putDialogs(TLGen_messages_Dialogs dialogs, int check)` -> `void`
- `putEncryptedChat(TLRPC.EncryptedChat chat, TLGen_User user, TLGen_Dialog dialog)` -> `void`
- `putEphemeralMessages(ArrayList<TLGen_EphemeralMessage> messages, boolean withTransaction)` -> `void`
- `putGiftChatTheme(TLGen_ChatTheme theme)` -> `void`
- `putGiftChatThemes(List<TLGen_ChatTheme> themes)` -> `void`
- `putMessages(ArrayList<TLRPC.Message> messages, boolean withTransaction, boolean useQueue, boolean doNotUpdateDialogDate, int downloadMask, int mode, long threadMessageId)` -> `void`
- `putMessages(ArrayList<TLRPC.Message> messages, boolean withTransaction, boolean useQueue, boolean doNotUpdateDialogDate, int downloadMask, boolean ifNoLastMessage, int mode, long threadMessageId)` -> `void`
- `putMessages(TLGen_messages_Messages messages, long dialogId, int load_type, int max_id, boolean createDialog, int mode, long threadMessageId)` -> `void`
- `putNewsFeedCache(int feedType, ArrayList<TLRPC.Message> messages, TLGen_FeedPosition offset, TLGen_FeedPosition readPosition)` -> `void`
- `putPushMessage(MessageObject message)` -> `void`
- `putSentFile(String path, TLObject file, int type, String parent)` -> `void`
- `putStoryPushMessage(NotificationsController.StoryNotification push)` -> `void`
- `putUsersAndChats(List<TLGen_User> users, List<TLGen_Chat> chats, boolean withTransaction, boolean useQueue)` -> `void`
- `putWallpapers(ArrayList<TLGen_WallPaper> wallPapers, int action)` -> `void`
- `putWebPages(LongSparseArray<TLGen_WebPage> webPages)` -> `void`
- `putWidgetDialogs(int widgetId, ArrayList<TopicKey> dids)` -> `void`
- `putWidgetHeight(long dialogId, int messageId, int width, int height, int anchor, int keep)` -> `void`
- `putWidgetStorage(long dialogId, int messageId, String local)` -> `void`
- `readAllDialogs(int folderId)` -> `void`
- `removeAllTopics(long dialogId)` -> `void`
- `removeFromDownloadQueue(long id, int type, boolean move)` -> `void`
- `removeOnchainOfferIntents(String slug)` -> `void`
- `removePendingTask(long id)` -> `void`
- `removeTopic(long dialogId, long topicId)` -> `void`
- `removeTopics(long dialogId, ArrayList<Long> topicIds)` -> `void`
- `replaceMessageIfExists(TLRPC.Message message, ArrayList<TLGen_User> users, ArrayList<TLGen_Chat> chats, boolean broadcast)` -> `void`
- `reset()` -> `void`
- `resetAllUnreadCounters(boolean muted)` -> `void`
- `resetDialogs(TLGen_messages_Dialogs dialogsRes, int messagesCount, int seq, int newPts, int date, int qts, LongSparseArray<TLGen_Dialog> new_dialogs_dict, LongSparseArray<ArrayList<MessageObject>> new_dialogMessage, TLRPC.Message lastMessage, int dialogsCount)` -> `void`
- `resetMentionsCount(long did, long topicId, int count)` -> `void`
- `saveBotCache(String key, TLObject result)` -> `void`
- `saveChannelPts(long channelId, int pts)` -> `void`
- `saveChatInviter(long chatId, long inviterId)` -> `void`
- `saveChatLinksCount(long chatId, int linksCount)` -> `void`
- `saveDialogFilter(MessagesController.DialogFilter filter, boolean atBegin, boolean peers)` -> `void`
- `saveDialogFilterCache(int filterId, ArrayList<Pair<Long, Integer>> dialogDates)` -> `void`
- `saveDialogFiltersOrder()` -> `void`
- `saveDialogFiltersOrderInternal()` -> `void`
- `saveDiffParams(int seq, int pts, int date, int qts)` -> `void`
- `saveSecretParams(int lsv, int sg, byte[] pbytes)` -> `void`
- `saveStoryAlbumsCache(long dialog_id, List<StoriesController.StoryAlbum> albums)` -> `void`
- `saveTopics(long dialogId, List<TLRPC.TL_forumTopic> topics, boolean replace, boolean useQueue, int date)` -> `void`
- `saveVideoCaption(long dialogId, int mid, long document, org.telegram.ui.Stories.recorder.StoryCaptions.Kept k)` -> `void`
- `searchSavedByTag(TLRPC.Reaction tag, long topic_id, String query, int limit, int offset, Utilities.Callback4<ArrayList<MessageObject>, ArrayList<TLGen_User>, ArrayList<TLGen_Chat>, ArrayList<TLRPC.Document>> done, boolean includeGroups)` -> `void`
- `setDialogFlags(long did, long flags)` -> `void`
- `setDialogPinned(long did, int pinned)` -> `void`
- `setDialogTtl(long did, int ttl)` -> `void`
- `setDialogUnread(long did, boolean unread)` -> `void`
- `setDialogViewThreadAsMessages(long did, boolean enabled)` -> `void`
- `setDialogsFolderId(ArrayList<TLGen_FolderPeer> peers, ArrayList<TLGen_InputFolderPeer> inputPeers, long dialogId, int folderId)` -> `void`
- `setDialogsPinned(ArrayList<Long> dids, ArrayList<Integer> pinned)` -> `void`
- `setLastDateValue(int value)` -> `void`
- `setLastPtsValue(int value)` -> `void`
- `setLastQtsValue(int value)` -> `void`
- `setLastSecretVersion(int value)` -> `void`
- `setLastSeqValue(int value)` -> `void`
- `setMessageSeq(int mid, int seq_in, int seq_out)` -> `void`
- `setSecretG(int value)` -> `void`
- `setSecretPBytes(byte[] value)` -> `void`
- `toggleTodo(long dialogId, int messageId, int taskId, boolean enable, long send_as)` -> `void`
- `unpinAllDialogsExceptNew(ArrayList<Long> dids, int folderId)` -> `void`
- `updateChannelUsers(long channelId, ArrayList<TLRPC.ChannelParticipant> participants)` -> `void`
- `updateChatDefaultBannedRights(long chatId, TLRPC.TL_chatBannedRights rights, int version)` -> `void`
- `updateChatInfo(TLGen_ChatFull info, boolean ifExist)` -> `void`
- `updateChatInfo(long chatId, long userId, int what, long invited_id, int version)` -> `void`
- `updateChatOnlineCount(long channelId, int onlineCount)` -> `void`
- `updateChatParticipants(TLGen_ChatParticipants participants)` -> `void`
- `updateDialogData(TLGen_Dialog dialog)` -> `void`
- `updateDialogUnreadPollVotes(long dialogId, long topicId, int newUnreadCount, boolean increment)` -> `void`
- `updateDialogUnreadReactions(long dialogId, long topicId, int newUnreadCount, boolean increment)` -> `void`
- `updateDialogsWithDeletedMessages(long dialogId, long channelId, ArrayList<Integer> messages, ArrayList<Long> additionalDialogsToUpdate)` -> `void`
- `updateDialogsWithReadMessages(LongSparseIntArray inbox, LongSparseIntArray outbox, LongSparseArray<ArrayList<Integer>> mentions, LongSparseIntArray stillUnread, boolean useQueue)` -> `void`
- `updateEncryptedChat(TLRPC.EncryptedChat chat)` -> `void`
- `updateEncryptedChatLayer(TLRPC.EncryptedChat chat)` -> `void`
- `updateEncryptedChatSeq(TLRPC.EncryptedChat chat, boolean cleanup)` -> `void`
- `updateEncryptedChatTTL(TLRPC.EncryptedChat chat)` -> `void`
- `updateMessageCustomParams(long dialogId, TLRPC.Message saveFromMessage)` -> `void`
- `updateMessagePollResults(long pollId, TLGen_Poll poll, TLGen_PollResults results)` -> `void`
- `updateMessageReactions(long dialogId, int msgId, TLGen_MessageReactions reactions)` -> `void`
- `updateMessageStateAndId(long random_id, long dialogId, Integer _oldId, int newId, int date, boolean useQueue, int scheduled, int topicId)` -> `long[]`
- `updateMessageTopicId(long dialogId, long messageId, int newTopicId)` -> `void`
- `updateMessageVerifyFlags(ArrayList<TLRPC.Message> messages)` -> `void`
- `updateMessageVoiceTranscription(long dialogId, int messageId, String text, long transcriptionId, boolean isFinal)` -> `void`
- `updateMessageVoiceTranscription(long dialogId, int messageId, String text, TLRPC.Message saveFromMessage)` -> `void`
- `updateMessageVoiceTranscriptionOpen(long dialogId, int msgId, TLRPC.Message saveFromMessage)` -> `void`
- `updateMessageWidgetData(long dialogId, int msgId, String publicData, long publicDataHash, String chatData)` -> `void`
- `updateMutedDialogsFiltersCounters()` -> `void`
- `updateNewsFeedState(int feedType, TLGen_FeedPosition offset, TLGen_FeedPosition readPosition)` -> `void`
- `updatePinnedMessages(long dialogId, ArrayList<Integer> ids, boolean pin, int totalCount, int maxId, boolean end, HashMap<Integer, MessageObject> messages)` -> `void`
- `updateRanksInLastMessages(long dialogId, long userId, String rank)` -> `void`
- `updateRepliesCount(long chatId, int mid, ArrayList<TLGen_Peer> repliers, int maxId, int count)` -> `void`
- `updateRepliesMaxReadId(long chatId, long mid, int readMaxId, int unreadCount, boolean useQueue)` -> `void`
- `updateTopicData(long dialogId, TLRPC.TL_forumTopic fromTopic, int flags)` -> `void`
- `updateTopicData(long dialogId, TLRPC.TL_forumTopic fromTopic, int flags, int date)` -> `void`
- `updateTopicsWithReadMessages(HashMap<TopicKey, Integer> topicsReadOutbox)` -> `void`
- `updateUnreadPollVotesCount(long dialogId, long topicId, int count)` -> `void`
- `updateUnreadPollVotesCount(long dialogId, long topicId, int count, boolean increment)` -> `void`
- `updateUnreadReactionsCount(long dialogId, long topicId, int count)` -> `void`
- `updateUnreadReactionsCount(long dialogId, long topicId, int count, boolean increment)` -> `void`
- `updateUserInfo(TLGen_UserFull info, boolean ifExist)` -> `void`
- `updateUserInfoContactBlocked(long userId, TLGen_RequirementToContact value)` -> `void`
- `updateUsers(ArrayList<TLGen_User> users, boolean onlyStatus, boolean withTransaction, boolean useQueue)` -> `void`

## `org.telegram.messenger.MessagesStorage$TopicKey`
- `equals(Object o)` -> `boolean`
- `hashCode()` -> `int`
- `static of(long dialogId, long topicId)` -> `TopicKey`
- `toString()` -> `String`

## `org.telegram.messenger.SavedMessagesController`
- `checkSavedDialogCount(long dialogId)` -> `void`
- `cleanup()` -> `void`
- `containsDialog(long dialogId)` -> `boolean`
- `deleteAllDialogs()` -> `void`
- `deleteDialog(long did)` -> `void`
- `deleteDialogs(ArrayList<Long> dids)` -> `void`
- `findSavedDialog(long did)` -> `SavedDialog`
- `findSavedDialog(ArrayList<SavedDialog> dialogs, long did)` -> `SavedDialog`
- `getAllCount()` -> `int`
- `getLoadedCount()` -> `int`
- `getMessagesCount(long dialogId)` -> `int`
- `getPinnedCount()` -> `int`
- `hasDialogs()` -> `boolean`
- `hasSavedMessages(long did, Utilities.Callback<Boolean> whenDone)` -> `void`
- `isLoading()` -> `boolean`
- `loadDialogs(boolean onlyCache)` -> `void`
- `static openSavedMessages()` -> `void`
- `static openSavedMessagesReminders()` -> `void`
- `preloadDialogs(boolean cache)` -> `void`
- `processUpdate(TLGen_Update update)` -> `void`
- `searchDialogs(String q)` -> `ArrayList<SavedDialog>`
- `update(long dialogId, TLGen_messages_Messages messagesRes)` -> `void`
- `update()` -> `void`
- `updateDeleted(LongSparseArray<ArrayList<Integer>> messageIds)` -> `void`
- `updatePinned(ArrayList<Long> dialogIds, boolean pin, boolean toServer)` -> `boolean`
- `updatePinnedOrder(ArrayList<Long> newOrder)` -> `boolean`
- `updateSavedDialog(TLRPC.Message message)` -> `boolean`
- `updateSavedDialogs(ArrayList<TLRPC.Message> inputMessages)` -> `boolean`
- `updatedDialogCount(long dialogId, int messagesCount)` -> `boolean`
- `updatedDialogCount(long dialogId, int messagesCount, boolean forceIfCountNotLoaded)` -> `boolean`

## `org.telegram.messenger.SavedMessagesController$SavedDialog`
- `static fromMessage(int currentAccount, TLRPC.Message message, boolean isSavedMessage)` -> `SavedDialog`
- `static fromTL(int currentAccount, TLGen_SavedDialog tl, ArrayList<TLRPC.Message> messages, boolean isSavedMessage)` -> `SavedDialog`
- `getDate()` -> `int`
- `isHidden()` -> `boolean`

## `org.telegram.tgnet.AbstractSerializedData`
- `getDataSourceType()` -> `TLDataSourceType`
- `setDataSourceType(TLDataSourceType dataSourceType)` -> `void`

## `org.telegram.tgnet.ConnectionsManager`
- `applyDatacenterAddress(int datacenterId, String ipAddress, int port)` -> `void`
- `cancelRequest(int token, boolean notifyServer)` -> `void`
- `cancelRequest(int token, boolean notifyServer, Runnable onCancelled)` -> `void`
- `cancelRequestsForGuid(int guid)` -> `void`
- `checkConnection()` -> `void`
- `checkProxy(ProxySettings settings, RequestTimeDelegate requestTimeDelegate)` -> `long`
- `cleanup(boolean resetKeys)` -> `void`
- `failNotRunningRequest(int requestToken)` -> `void`
- `static generateClassGuid()` -> `int`
- `getConnectionState()` -> `int`
- `getCurrentAuthKeyId()` -> `long`
- `getCurrentDatacenterId()` -> `int`
- `getCurrentTime()` -> `int`
- `getCurrentTimeMillis()` -> `long`
- `static getInitFlags()` -> `int`
- `static getInstance(int num)` -> `ConnectionsManager`
- `getIpStrategy()` -> `byte`
- `getPauseTime()` -> `long`
- `getTimeDifference()` -> `int`
- `init(int version, int layer, int apiId, String deviceModel, String systemVersion, String appVersion, String langCode, String systemLangCode, String configPath, String logPath, String regId, String cFingerprint, int timezoneOffset, long userId, boolean userPremium, boolean enablePushConnection)` -> `void`
- `isPushConnectionEnabled()` -> `boolean`
- `isTestBackend()` -> `boolean`
- `static onBytesReceived(int amount, int networkType, final int currentAccount)` -> `void`
- `static onBytesSent(int amount, int networkType, final int currentAccount)` -> `void`
- `static onCaptchaCheck(final int currentAccount, final int requestToken, final int generation, final String action, final String key_id)` -> `void`
- `static onConnectionStateChanged(final int state, final int currentAccount)` -> `void`
- `static onIntegrityCheckClassic(final int currentAccount, final int requestToken, final String project, final String nonce)` -> `void`
- `static onInternalPushReceived(final int currentAccount)` -> `void`
- `static onLogout(final int currentAccount)` -> `void`
- `static onPremiumFloodWait(final int currentAccount, final int requestToken, boolean isUpload)` -> `void`
- `static onRequestClear(int currentAccount, int requestToken, boolean cancelled)` -> `void`
- `static onRequestComplete(int currentAccount, int requestToken, long response, int errorCode, String errorText, int networkType, long timestamp, long requestMsgId, int dcId)` -> `void`
- `static onRequestNewServerIpAndPort(final int second, final int currentAccount)` -> `void`
- `static onRequestQuickAck(int currentAccount, int requestToken)` -> `void`
- `static onRequestServerError(final int currentAccount, final int requestToken, final int code, final String text, final long requestMsgId)` -> `void`
- `static onRequestWriteToSocket(int currentAccount, int requestToken)` -> `void`
- `static onSessionCreated(final int currentAccount)` -> `void`
- `static onUnparsedMessageReceived(long address, final int currentAccount, long messageId)` -> `void`
- `static onUpdate(final int currentAccount)` -> `void`
- `static onUpdateConfig(long address, final int currentAccount)` -> `void`
- `resumeNetworkMaybe()` -> `void`
- `sendRequest(TLMethod<?> object, RequestDelegate completionBlock)` -> `int`
- `sendRequest(TLMethod<?> object, RequestDelegate completionBlock, int flags)` -> `int`
- `sendRequest(TLMethod<?> object, RequestDelegate completionBlock, int flags, int connectionType)` -> `int`
- `sendRequest(TLMethod<?> object, RequestDelegateTimestamp completionBlock, int flags, int connectionType, int datacenterId)` -> `int`
- `sendRequest(TLMethod<?> object, RequestDelegate completionBlock, QuickAckDelegate quickAckBlock, int flags)` -> `int`
- `sendRequest(final TLMethod<?> object, final RequestDelegate onComplete, final QuickAckDelegate onQuickAck, final WriteToSocketDelegate onWriteToSocket, final int flags, final int datacenterId, final int connectionType, final boolean immediate)` -> `int`
- `sendRequest(final TLMethod<?> object, final RequestDelegate onComplete, final RequestDelegateTimestamp onCompleteTimestamp, final QuickAckDelegate onQuickAck, final WriteToSocketDelegate onWriteToSocket, final int flags, final int datacenterId, final int connectionType, final boolean immediate)` -> `int`
- `sendRequestSync(final TLMethod<?> object, final RequestDelegate onComplete, final QuickAckDelegate onQuickAck, final WriteToSocketDelegate onWriteToSocket, final int flags, final int datacenterId, final int connectionType, final boolean immediate)` -> `int`
- `sendRequestTyped(TLMethod<T> method, Utilities.Callback2<T, TLRPC.TL_error> completionBlock)` -> `int`
- `sendRequestTyped(TLMethod<T> method, Executor executor, Utilities.Callback2<T, TLRPC.TL_error> completionBlock)` -> `int`
- `sendRequestTyped(TLMethod<T> method, Executor executor, Utilities.Callback2<T, TLRPC.TL_error> completionBlock, int requestFlags)` -> `int`
- `sendRequestTyped(TLMethod<T> method, Executor executor, Utilities.Callback2<T, TLRPC.TL_error> completionBlock, int dcId, int requestFlags)` -> `int`
- `sendRequestTypedAndProcessUpdates(TLMethod<TLGen_Updates> method, Executor executor, Utilities.Callback2<TLGen_Updates, TLRPC.TL_error> completionBlock)` -> `int`
- `sendRequestTypedAndProcessUpdates(TLMethod<TLGen_Updates> method, Executor executor, Utilities.Callback2<TLGen_Updates, TLRPC.TL_error> completionBlock, int dcId, int requestFlags)` -> `int`
- `setAppPaused(final boolean value, final boolean byScreenState)` -> `void`
- `setDefaultDatacenterId(int dcId)` -> `void`
- `setForceTryIpV6(boolean forceTryIpV6)` -> `void`
- `setIsUpdating(final boolean value)` -> `void`
- `static setLangCode(String langCode)` -> `void`
- `static setProxySettings(boolean enabled, ProxySettings settings)` -> `void`
- `setPushConnectionEnabled(boolean value)` -> `void`
- `static setRegId(String regId, @PushListenerController.PushType int type, String status)` -> `void`
- `static setSystemLangCode(String langCode)` -> `void`
- `setUserId(long id)` -> `void`
- `switchBackend(boolean restart)` -> `void`
- `updateDcSettings()` -> `void`

## `org.telegram.tgnet.ConnectionsManager$GoogleDnsLoadTask`
- `doInBackground(Void... voids)` -> `NativeByteBuffer`
- `onPostExecute(final NativeByteBuffer result)` -> `void`

## `org.telegram.tgnet.ConnectionsManager$MozillaDnsLoadTask`
- `doInBackground(Void... voids)` -> `NativeByteBuffer`
- `onPostExecute(final NativeByteBuffer result)` -> `void`

## `org.telegram.tgnet.ConnectionsManager$RequestException`
- `getMessage()` -> `String`

## `org.telegram.tgnet.NativeByteBuffer`
- `capacity()` -> `int`
- `compact()` -> `void`
- `finalize()` -> `void`
- `getIntFromByte(byte b)` -> `int`
- `getPosition()` -> `int`
- `hasRemaining()` -> `boolean`
- `hex()` -> `String`
- `length()` -> `int`
- `limit()` -> `int`
- `limit(int limit)` -> `void`
- `position()` -> `int`
- `position(int position)` -> `void`
- `put(ByteBuffer buff)` -> `void`
- `readBool(boolean exception)` -> `boolean`
- `readByte(boolean exception)` -> `byte`
- `readByteArray(boolean exception)` -> `byte[]`
- `readByteBuffer(boolean exception)` -> `NativeByteBuffer`
- `readBytes(byte[] b, boolean exception)` -> `void`
- `readBytes(byte[] b, int offset, int count, boolean exception)` -> `void`
- `readData(int count, boolean exception)` -> `byte[]`
- `readDouble(boolean exception)` -> `double`
- `readFloat(boolean exception)` -> `float`
- `readInt32(boolean exception)` -> `int`
- `readInt64(boolean exception)` -> `long`
- `readString(boolean exception)` -> `String`
- `remaining()` -> `int`
- `reuse()` -> `void`
- `rewind()` -> `void`
- `skip(int count)` -> `void`
- `static wrap(long address)` -> `NativeByteBuffer`
- `writeBool(boolean value)` -> `void`
- `writeByte(int i)` -> `void`
- `writeByte(byte b)` -> `void`
- `writeByteArray(byte[] b, int offset, int count)` -> `void`
- `writeByteArray(byte[] b)` -> `void`
- `writeByteBuffer(NativeByteBuffer b)` -> `void`
- `writeBytes(byte[] b)` -> `void`
- `writeBytes(byte[] b, int offset, int count)` -> `void`
- `writeBytes(NativeByteBuffer b)` -> `void`
- `writeDouble(double d)` -> `void`
- `writeFloat(float f)` -> `void`
- `writeInt32(int x)` -> `void`
- `writeInt64(long x)` -> `void`
- `writeString(String s)` -> `void`

## `org.telegram.tgnet.SerializedData`
- `cleanup()` -> `void`
- `getPosition()` -> `int`
- `length()` -> `int`
- `readBool(boolean exception)` -> `boolean`
- `readByte(boolean exception)` -> `byte`
- `readByteArray(boolean exception)` -> `byte[]`
- `readByteBuffer(boolean exception)` -> `NativeByteBuffer`
- `readBytes(byte[] b, boolean exception)` -> `void`
- `readData(int count, boolean exception)` -> `byte[]`
- `readDouble(boolean exception)` -> `double`
- `readFloat(boolean exception)` -> `float`
- `readInt32(boolean exception)` -> `int`
- `readInt64(boolean exception)` -> `long`
- `readString(boolean exception)` -> `String`
- `remaining()` -> `int`
- `set(byte[] newData)` -> `void`
- `skip(int count)` -> `void`
- `toByteArray()` -> `byte[]`
- `writeBool(boolean value)` -> `void`
- `writeByte(int i)` -> `void`
- `writeByte(byte b)` -> `void`
- `writeByteArray(byte[] b)` -> `void`
- `writeByteArray(byte[] b, int offset, int count)` -> `void`
- `writeByteBuffer(NativeByteBuffer buffer)` -> `void`
- `writeBytes(byte[] b)` -> `void`
- `writeBytes(byte[] b, int offset, int count)` -> `void`
- `writeDouble(double d)` -> `void`
- `writeFloat(float d)` -> `void`
- `writeInt32(int x)` -> `void`
- `writeInt64(long i)` -> `void`
- `writeString(String s)` -> `void`

## `org.telegram.tgnet.TLClassStore`
- `static Instance()` -> `TLClassStore`
- `TLdeserialize(NativeByteBuffer stream, int constructor, boolean exception)` -> `TLObject`

## `org.telegram.tgnet.TLEnum`
- `is(TLObject response)` -> `default boolean`

## `org.telegram.tgnet.TLEnumObject`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception, Vector.TLDeserializer<T> deserializer)` -> `TLEnumObject<T>`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLMethod`
- `toString()` -> `String`

## `org.telegram.tgnet.TLObject`
- `static TLdeserialize(Class<T> tClass, T object, InputSerializedData stream, int constructor, boolean exception)` -> `T`
- `static TLdeserialize(String name, T object, InputSerializedData stream, int constructor, boolean exception)` -> `T`
- `static deepCopy(T tlObject, Vector.TLDeserializer<T> deserializer)` -> `T`
- `freeResources()` -> `void`
- `getName()` -> `String`
- `getObjectSize()` -> `int`
- `static hasFlag(int flags, int flag)` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `static setFlag(int flags, int flag, boolean value)` -> `int`

## `org.telegram.tgnet.TLParseException`
- `static doThrowOrLog(InputSerializedData stream, String tlTypeName, int constructorId, boolean throwEnabled)` -> `void`

## `org.telegram.tgnet.TLRPC`
- `static deserialize(T object, InputSerializedData stream, boolean exception)` -> `T`

## `org.telegram.tgnet.TLRPC$BroadcastRevenueBalances`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `BroadcastRevenueBalances`

## `org.telegram.tgnet.TLRPC$ChannelParticipant`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ChannelParticipant`

## `org.telegram.tgnet.TLRPC$ChatParticipant`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ChatParticipant`
- `setRank(long userId, String rank)` -> `void`

## `org.telegram.tgnet.TLRPC$ChatPhoto`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ChatPhoto`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception, boolean allowStripedThumb)` -> `ChatPhoto`

## `org.telegram.tgnet.TLRPC$ContactLink_layer101`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ContactLink_layer101`

## `org.telegram.tgnet.TLRPC$DecryptedMessage`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `DecryptedMessage`

## `org.telegram.tgnet.TLRPC$DecryptedMessageAction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `DecryptedMessageAction`

## `org.telegram.tgnet.TLRPC$DecryptedMessageMedia`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `DecryptedMessageMedia`

## `org.telegram.tgnet.TLRPC$Document`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Document`

## `org.telegram.tgnet.TLRPC$DocumentAttribute`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `DocumentAttribute`

## `org.telegram.tgnet.TLRPC$EmojiStatus`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `EmojiStatus`

## `org.telegram.tgnet.TLRPC$EncryptedChat`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `EncryptedChat`

## `org.telegram.tgnet.TLRPC$FileLocation`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `FileLocation`

## `org.telegram.tgnet.TLRPC$ForumTopic`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_forumTopic`
- `static fromConstructor(int constructor)` -> `TL_forumTopic`

## `org.telegram.tgnet.TLRPC$InputMedia`
- `static TLdeserialize(InputSerializedData stream, boolean exception)` -> `InputMedia`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `InputMedia`

## `org.telegram.tgnet.TLRPC$Message`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Message`
- `readAttachPath(InputSerializedData stream, long currentUserId)` -> `void`
- `writeAttachPath(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$MessageEntity`
- `static TLJsonDeserialize(TLJsonParser parser)` -> `MessageEntity`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `MessageEntity`

## `org.telegram.tgnet.TLRPC$MessageMedia`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `MessageMedia`

## `org.telegram.tgnet.TLRPC$MessageReplyHeader`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `MessageReplyHeader`

## `org.telegram.tgnet.TLRPC$Photo`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Photo`

## `org.telegram.tgnet.TLRPC$PhotoSize`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PhotoSize`
- `static TLdeserialize(long photo_id, long document_id, long sticker_set_id, InputSerializedData stream, int constructor, boolean exception)` -> `PhotoSize`

## `org.telegram.tgnet.TLRPC$PollAnswer`
- `static TLdeserialize(InputSerializedData stream, boolean exception)` -> `PollAnswer`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PollAnswer`

## `org.telegram.tgnet.TLRPC$Reaction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Reaction`
- `equals(@Nullable Reaction other)` -> `boolean`

## `org.telegram.tgnet.TLRPC$ReactionCount`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ReactionCount`

## `org.telegram.tgnet.TLRPC$ReplyMarkup`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `ReplyMarkup`

## `org.telegram.tgnet.TLRPC$RequestPeerType`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `RequestPeerType`

## `org.telegram.tgnet.TLRPC$TL_appWebViewResultUrl`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_appWebViewResultUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_attachMenuBot_layer162`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_botInlineMessageMediaAuto_layer74`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_botInlineMessageMediaContact_layer81`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_botInlineMessageMediaVenue_layer77`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_broadcastRevenueBalances`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_broadcastRevenueBalances_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelAdminRights_layer92`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_channelAdminRights_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelBannedRights_layer92`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_channelBannedRights_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer101`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer103`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer110`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer139`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer144`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer176`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer48`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer52`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer70`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer71`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer72`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer89`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer98`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_layer99`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelFull_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipant`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantAdmin`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantAdmin_layer103`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantAdmin_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantAdmin_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantBanned`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantBanned_layer125`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantBanned_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantBanned_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantBanned_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantCreator`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantCreator_layer103`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantCreator_layer118`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantCreator_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantEditor_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantKicked_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantLeft`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantLeft_layer125`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantModerator_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantSelf`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantSelf_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantSelf_layer133`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantSelf_layer185`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipantSelf_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipant_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipant_layer185`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channelParticipant_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer104`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer166`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer167`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer185`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer199`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer203`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer216`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer48`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer72`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer77`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_channel_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatAdminRights`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_chatAdminRights`
- `static clone(TL_chatAdminRights rights)` -> `TL_chatAdminRights`
- `equals(@Nullable Object obj)` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatBannedRights`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_chatBannedRights`
- `static clone(TL_chatBannedRights rights)` -> `TL_chatBannedRights`
- `equals(@Nullable Object obj)` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatForbidden_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatFull_layer144`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatFull_layer87`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatFull_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatInviteEmpty_layer122`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatInviteExported_layer122`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatInvite_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipant`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantAdmin`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantAdmin_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantAdmin_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantCreator`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantCreator_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantCreator_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipant_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipant_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipantsForbidden_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatParticipants_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `readParams(InputSerializedData stream, boolean exception, boolean allowStripedThumbs)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhotoEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhoto_layer115`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhoto_layer126`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhoto_layer127`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chatPhoto_layer97`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chat_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chat_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chat_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_chat_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_contactLinkContact`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_contactLinkNone`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_contactLinkUnknown`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_contacts_link_layer101`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_contacts_link_layer101`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionAbortKey`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionAcceptKey`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionCommitKey`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionDeleteMessages`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionFlushHistory`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionNoop`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionNotifyLayer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionReadMessages`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionRequestKey`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionResend`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionScreenshotMessages`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionSetMessageTTL`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageActionTyping`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageLayer`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_decryptedMessageLayer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaContact`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaDocument_layer101`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaDocument_layer8`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaExternalDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaGeoPoint`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaPhoto_layer8`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaVenue`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaVideo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaVideo_layer17`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaVideo_layer8`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageMediaWebPage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageService`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessageService_layer8`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessage_layer17`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessage_layer45`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_decryptedMessage_layer8`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialogFilterChatlist_layer175`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialogFilterChatlist_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialogFilter_layer175`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialogFilter_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialog_layer149`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_dialog_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeAnimated`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeCustomEmoji`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeFilename`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeImageSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo_layer159`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo_layer184`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo_layer187`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo_layer238`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentAttributeVideo_layer65`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentEmpty`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentEncrypted`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_documentEncrypted_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_layer113`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_layer142`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_layer53`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_layer92`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_document_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_draftMessage_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_emojiStatus`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_emojiStatusCollectible`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_emojiStatusEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_emojiStatusUntil_layer197`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_emojiStatus_layer197`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChat`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatDiscarded`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatDiscarded_layer122`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatEmpty`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatRequested`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatRequested_layer115`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatRequested_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatRequested_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatWaiting`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChatWaiting_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChat_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_encryptedChat_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_error`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_error`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_exportedNoPaidMessagesToken_layer232`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_exportedNoPaidMessagesToken_legacy`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_fileEncryptedLocation`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_fileLocationToBeDeprecated`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_fileLocationUnavailable`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_fileLocation_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_fileLocation_layer97`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_forumTopic`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_forumTopic`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_forumTopicDeleted`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_forumTopic_layer147`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_forumTopic_layer215`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_forumTopic_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_geoPoint_layer81`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_help_premiumPromo`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_help_premiumPromo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_help_premiumPromo_layer140`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_help_premiumPromo_layer144`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_help_promoData_layer202`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputEmojiStatusCollectible`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaContact`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaDice`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaDocumentExternal`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaGame`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaGeoLive`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaGeoPoint`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPaidMedia`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPaidMedia_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPhotoExternal`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPhoto_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPoll`
- `static deserializeLegacyCorrectAnswers(InputSerializedData stream, boolean exception)` -> `ArrayList<Integer>`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `static serializeLegacyCorrectAnswers(OutputSerializedData stream, ArrayList<Integer> answers)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaPoll_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaStakeDice`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaStory`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaTodo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaUploadedDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaUploadedPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaVenue`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaWebPage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaWidget`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMediaWidgetId`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMessageEntityMentionName`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputMessagesFilterPhotoVideoDocuments`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputPollAnswer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_inputReplyToStory_layer173`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionAttachMenuBotAllowed`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionBotAllowed_layer153`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionChatAddUser_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionCreatedBroadcastList`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionLoginUnknownLocation`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionPhoneNumberRequest`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionRequestedPeer_layer168`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionSetSameChatWallPaper`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionTTLChange`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionUserJoined`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageActionUserUpdatedPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEmpty`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEmpty_layer122`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEncryptedAction`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityBankCard`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityBlockquote`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityBlockquote_layer180`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityBold`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityBotCommand`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityCashtag`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityCode`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityCustomEmoji`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityDiffDelete`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityDiffInsert`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityDiffReplace`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityEmail`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityFormattedDate`
- `applyFlags()` -> `void`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityHashtag`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityItalic`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityMention`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityMentionName`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityMentionName_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityPhone`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityPre`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntitySpoiler`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityStrike`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityTextUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityTonAddress`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityUnderline`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityUnknown`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageEntityUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageForwarded_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageForwarded_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageFwdHeader_layer112`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageFwdHeader_layer118`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageFwdHeader_layer68`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageFwdHeader_layer72`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageFwdHeader_layer96`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaContact`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaContact_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaContact_layer81`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDice`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDice_layer111`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDice_layer220`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer159`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer187`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer197`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer197_2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer68`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_layer74`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaDocument_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGame`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGeo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGeoLive`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGeoLive_layer119`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGiveaway`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGiveawayResults`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGiveawayResults_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGiveaway_layer167`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaGiveaway_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPaidMedia`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPhoto_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPhoto_layer68`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPhoto_layer74`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPhoto_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPoll`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaPoll_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaStory`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaStory_layer162`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaToDo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaUnsupported`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaUnsupported_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaVenue`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaVenue_layer71`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaVideoStream`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaVideo_layer45`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaVideo_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaWebPage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaWebPage_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaWidget`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaWidget_layer233`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageMediaWidget_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messagePeerReaction_layer137`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messagePeerReaction_layer144`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messagePeerReaction_layer154`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReactionsOld`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReactions_layer137`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReactor_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer165_2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer166`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer207`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyHeader_layer231`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyStoryHeader`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageReplyStoryHeader_layer174`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_layer118`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_layer123`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_layer204`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_layer48`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messageService_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_layer104`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_layer117`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_layer47`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_layer68`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_layer72`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old3`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old4`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old5`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old6`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_old7`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_secret`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_secret_layer72`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_message_secret_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_botResults_layer71`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_getStatsURL`
- `deserializeResponseT(InputSerializedData stream, int constructor, boolean exception)` -> `TLGen_StatsURL`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_messageEmpty`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_messages_messageEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_messagesSlice_layer210`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_messagesSlice_layer215`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_messages_layer215`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_sendEncryptedMultiMedia`
- `deserializeResponseT(InputSerializedData stream, int constructor, boolean exception)` -> `TLGen_messages_SentEncryptedMessage`
- `freeResources()` -> `void`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_sendMedia`
- `deserializeResponseT(InputSerializedData stream, int constructor, boolean exception)` -> `TLGen_Updates`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_sendMessage`
- `deserializeResponseT(InputSerializedData stream, int constructor, boolean exception)` -> `TLGen_Updates`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_messages_webViewResult`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_messages_webViewResult`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_payments_giveawayInfoResults_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoCachedSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoCachedSize_layer127`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoEmpty`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoPathSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoSizeEmpty`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoSizeProgressive`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoSizeProgressive_layer127`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoSize_layer127`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photoStrippedSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_layer115`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_layer55`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_layer97`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_photo_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollAnswer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollAnswerVoters_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollAnswer_layer178`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollAnswer_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollResults_layer111`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollResults_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_pollResults_layer158`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_poll_layer111`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_poll_layer178`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_poll_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_poll_toDelete`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionCount`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionCount_layer144`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionCustomEmoji`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionEmoji`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_reactionPaid`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyInlineMarkup`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyInlineMarkup_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyInlineMarkup_layer228_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyKeyboardForceReply`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyKeyboardForceReply_layer129`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyKeyboardHide`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup_layer129`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_requestPeerTypeBroadcast`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_requestPeerTypeChat`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_requestPeerTypeCreateBot`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_requestPeerTypeUser`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_sendMessageUploadDocumentAction_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_sendMessageUploadPhotoAction_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_sendMessageUploadRoundAction_layer66`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_sendMessageUploadVideoAction_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_simpleWebViewResultUrl`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_simpleWebViewResultUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_textWithEntities`
- `static TLJsonDeserialize(TLJsonParser parser)` -> `TL_textWithEntities`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_textWithEntities`
- `equals(@Nullable Object obj)` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_todoCompletion_layer216`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userContact_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userContact_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userDeleted_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userDeleted_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userForeign_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userForeign_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer101`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer123`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer134`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer162`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userFull_layer98`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userRequest_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userRequest_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userSelf_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userSelf_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userSelf_old3`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_userStatusHidden`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer104`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer165`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer166`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer184`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer185`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer199`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer216`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_layer65`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_user_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoEmpty_layer45`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoEncrypted`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoSize`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoSizeEmojiMarkup`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoSize_layer115`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_videoSize_layer127`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_video_layer45`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_video_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_video_old2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_video_old3`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_wallPaperNoFile_layer128`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_wallPaper_layer94`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webDocument_layer81`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPageAttributeAiComposeTone`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPageAttributeStory`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPageAttributeStory_layer162`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPageUrlPending`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPage_layer107`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPage_layer58`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_webPage_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$Video`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Video`

## `org.telegram.tgnet.TLRPC$VideoSize`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `VideoSize`
- `static TLdeserialize(long photo_id, long document_id, InputSerializedData stream, int constructor, boolean exception)` -> `VideoSize`

## `org.telegram.tgnet.TLRPC$WebPageAttribute`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `WebPageAttribute`

## `org.telegram.tgnet.Vector`
- `static TLDeserialize(InputSerializedData stream, int constructor, boolean exception, TLDeserializer<T> deserializer)` -> `Vector<T>`
- `static TLDeserializeInt(InputSerializedData stream, int constructor, boolean exception)` -> `Vector<Int>`
- `static TLDeserializeLong(InputSerializedData stream, int constructor, boolean exception)` -> `Vector<Long>`
- `static TLDeserializeString(InputSerializedData stream, int constructor, boolean exception)` -> `Strings`
- `static deserialize(InputSerializedData stream, TLDeserializer<T> deserializer, boolean exception)` -> `ArrayList<T>`
- `static deserializeByteArray(InputSerializedData stream, boolean exception)` -> `ArrayList<byte[]>`
- `static deserializeEnum(InputSerializedData stream, TLDeserializer<T> deserializer, boolean exception)` -> `ArrayList<T>`
- `static deserializeInt(InputSerializedData stream, boolean exception)` -> `ArrayList<java.lang.Integer>`
- `static deserializeLong(InputSerializedData stream, boolean exception)` -> `ArrayList<java.lang.Long>`
- `static deserializeString(InputSerializedData stream, boolean exception)` -> `ArrayList<java.lang.String>`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `static serialize(OutputSerializedData stream, final ArrayList<T> objects)` -> `void`
- `static serialize(OutputSerializedData stream, Utilities.Callback<T> write, final ArrayList<T> objects)` -> `void`
- `static serializeByteArray(OutputSerializedData stream, final ArrayList<byte[]> objects)` -> `void`
- `static serializeEnum(OutputSerializedData stream, final ArrayList<T> objects)` -> `void`
- `static serializeInt(OutputSerializedData stream, final ArrayList<java.lang.Integer> objects)` -> `void`
- `static serializeLong(OutputSerializedData stream, final ArrayList<java.lang.Long> objects)` -> `void`
- `static serializeString(OutputSerializedData stream, final ArrayList<String> objects)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `toIntArray()` -> `ArrayList<Integer>`

## `org.telegram.tgnet.Vector$Int`
- `static TLDeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Int`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.Vector$Long`
- `static TLDeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Long`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.Vector$Strings`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.VectorLegacy`
- `static deserialize_IntAsLong(InputSerializedData stream, boolean exception)` -> `ArrayList<Long>`
- `static deserialize_IntUserIdAsPeer(InputSerializedData stream, boolean exception)` -> `ArrayList<TLGen_Peer>`
- `static deserialize_LongUserIdAsPeer(InputSerializedData stream, boolean exception)` -> `ArrayList<TLGen_Peer>`
- `static serialize_PeerAsIntUserId(OutputSerializedData stream, ArrayList<TLGen_Peer> objects)` -> `void`
- `static serialize_PeerAsLongUserId(OutputSerializedData stream, ArrayList<TLGen_Peer> objects)` -> `void`

## `org.telegram.tgnet.json.TLJsonBuilder`
- `static serialize(@Nullable Serializable serializable)` -> `JSONObject`
- `writeBoolean(String key, boolean value)` -> `void`
- `writeInt32(String key, int value)` -> `void`
- `writeInt64(String key, long value)` -> `void`
- `writeObject(String key, Serializable obj)` -> `void`
- `writeString(String key, String value)` -> `void`
- `writeVector(String key, List<T> objects)` -> `void`

## `org.telegram.tgnet.json.TLJsonParser`
- `readBoolean(String key, boolean defaultValue)` -> `boolean`
- `readInt32(String key, int defaultValue)` -> `int`
- `readInt64(String key, int defaultValue)` -> `long`
- `readObject(String key, Utilities.CallbackReturn<TLJsonParser, T> reader)` -> `T`
- `readString(String key)` -> `String`
- `readString(String key, String defaultValue)` -> `String`
- `readVector(String key, Utilities.CallbackReturn<TLJsonParser, T> reader)` -> `ArrayList<T>`

## `org.telegram.tgnet.tl.TL_account$TL_businessBotRights`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_businessBotRights`
- `static all()` -> `TL_businessBotRights`
- `static clone(TL_businessBotRights a)` -> `TL_businessBotRights`
- `equals(@Nullable Object obj)` -> `boolean`
- `static makeDefault()` -> `TL_businessBotRights`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_account$TL_inputBusinessAwayMessage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$TL_botInfoEmpty_layer48`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$TL_botInfo_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$TL_botInfo_layer139`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$TL_botInfo_layer140`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$TL_botInfo_layer48`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_bots$botVerification_layer229`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_chatlists$TL_chatlists_chatlistInvite_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_chatlists$TL_exportedChatlistInvite`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_exportedChatlistInvite`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_ephemeral$TL_editMessage`
- `getName()` -> `String`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_ephemeral$TL_ephemeralMessage_layer229_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$PageBlock`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PageBlock`

## `org.telegram.tgnet.tl.TL_iv$RichText`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `RichText`

## `org.telegram.tgnet.tl.TL_iv$TL_pageFull_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_pageFull_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_pageListOrderedItemBlocks_layer226`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_pageListOrderedItemText_layer226`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_pagePart_layer67`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_pagePart_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$TL_page_layer88`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$inputPageBlockMap`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockAnchor`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockAuthorDate`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockAuthorDate_layer60`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockBlockquote`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockBlockquoteBlocks`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockBlockquoteBlocks_layer233`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockBlockquote_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockButtonRow`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockChannel`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockCollage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockCollage_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockCover`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockDetails`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockDivider`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockDocument`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockEmbed`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockEmbedPost`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockEmbedPost_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockEmbed_layer60`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockEmbed_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockFooter`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockGroup`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `static unwrap(ArrayList<PageBlock> blocks)` -> `ArrayList<PageBlock>`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeader`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading1`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading3`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading4`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading5`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockHeading6`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockKicker`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockList`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockList_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockMap`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockMath`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockOrderedList`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockOrderedList_layer226`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockParagraph`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockPhoto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockPhoto_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockPreformatted`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockPullquote`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockRelatedArticles`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockSlideshow`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockSlideshow_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockSubheader`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockSubtitle`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockTable`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockThinking`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockTitle`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockUnsupported`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockVideo`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$pageBlockVideo_layer82`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textAnchor`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textAutoEmail`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textAutoPhone`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textAutoUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textBankCard`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textBold`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textBotCommand`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textButton`
- `getText()` -> `String`
- `getType()` -> `TL_keyboard.ButtonTypeProto`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textCashtag`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textConcat`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textCustomEmoji`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textDate`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textDiff`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textEmail`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textEmpty`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textFixed`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textHashtag`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textImage`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textItalic`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textMarked`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textMath`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textMention`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textMentionName`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textPhone`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textPlain`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textSpoiler`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textStrike`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textSubscript`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textSuperscript`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textTonAddress`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textUnderline`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_iv$textUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$KeyboardButton`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `KeyboardButton`
- `static fromConstructor(int constructor)` -> `KeyboardButton`

## `org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto`
- `getData()` -> `default byte[]`
- `getUrl()` -> `default String`

## `org.telegram.tgnet.tl.TL_keyboard$KeyboardInlineButton`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `KeyboardInlineButton`
- `static fromConstructor(int constructor)` -> `KeyboardInlineButton`

## `org.telegram.tgnet.tl.TL_keyboard$KeyboardInlineButtonRow`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `KeyboardInlineButtonRow`
- `static fromConstructor(int constructor)` -> `KeyboardInlineButtonRow`

## `org.telegram.tgnet.tl.TL_keyboard$PageButton`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PageButton`
- `getText()` -> `String`
- `getType()` -> `InlineButtonType`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeDefault`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeRequestGeoLocation`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeRequestPeer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeRequestPhone`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeRequestPoll`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_buttonTypeSimpleWebView`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeBuy`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeCopy`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeDisabled`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeGame`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeSwitchInline`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeUrlAuth`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeWebView`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputButtonTypeRequestPeer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputInlineButtonTypeUrlAuth`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputKeyboardButtonRequestPeer_layer221`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputKeyboardButtonRequestPeer_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputKeyboardButtonUrlAuth_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inputKeyboardButtonUrlAuth_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButton`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonBuy_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonBuy_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonCopy_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonCopy_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonGame_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonGame_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestGeoLocation_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestGeoLocation_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPeer_layer168`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPeer_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPeer_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPhone_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPhone_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPoll_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonRequestPoll_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonSimpleWebView_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonSimpleWebView_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonSwitchInline_layer157`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonSwitchInline_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonSwitchInline_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonUrlAuth_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonUrlAuth_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonUrl_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonUrl_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonWebView_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonWebView_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButton_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButton_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardInlineButton`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardInlineButtonRow`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardInlineButtonRow_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardInlineButton_legacy`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$PaidReactionPrivacy`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PaidReactionPrivacy`
- `getDialogId()` -> `long`

## `org.telegram.tgnet.tl.TL_stars$StarsAmount`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `StarsAmount`
- `equals(TL_stars.StarsAmount amount)` -> `boolean`
- `negative()` -> `boolean`
- `static ofStars(long stars)` -> `StarsAmount`
- `positive()` -> `boolean`
- `toDouble()` -> `double`

## `org.telegram.tgnet.tl.TL_stars$StarsTransaction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `StarsTransaction`

## `org.telegram.tgnet.tl.TL_stars$TL_payments_starsStatus_layer194`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsAmount`
- `getCurrency()` -> `AmountUtils.Currency`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsSubscription_old`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTonAmount`
- `getCurrency()` -> `AmountUtils.Currency`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer181`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer182`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer185`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer188`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer191`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer194`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer199`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer199_2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$TL_starsTransaction_layer205`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$paidReactionPrivacyAnonymous`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$paidReactionPrivacyDefault`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stars$paidReactionPrivacyPeer`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$BroadcastRevenueTransaction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `BroadcastRevenueTransaction`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueStats`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_broadcastRevenueStats`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueTransactionProceeds`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueTransactionRefund`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueTransactionWithdrawal`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueTransactions`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_broadcastRevenueTransactions`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stats$TL_broadcastRevenueWithdrawalUrl`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_broadcastRevenueWithdrawalUrl`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$Boost`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `Boost`

## `org.telegram.tgnet.tl.TL_stories$StoryItem`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `StoryItem`

## `org.telegram.tgnet.tl.TL_stories$StoryReaction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `StoryReaction`

## `org.telegram.tgnet.tl.TL_stories$TL_boost`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_boost_layer186`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_geoPointAddress`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_geoPointAddress`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `toString()` -> `String`

## `org.telegram.tgnet.tl.TL_stories$TL_mediaAreaWeather2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_mediaAreaWeatherOld`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_peerStories_layer162`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItemDeleted`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItemSkipped`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer160`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer166`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer174`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer210`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyReaction`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyReactionPublicForward`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyReactionPublicRepost`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_stories$TL_storyViewsList_layer167`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$WalletTransactionPeer`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `WalletTransactionPeer`
- `equals(@Nullable Object obj)` -> `boolean`

## `org.telegram.tgnet.tl.TL_wallet$card`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `card`
- `hasMonthlyProfit()` -> `boolean`
- `hasStakedBalance()` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `setMonthlyProfit(boolean has, long value)` -> `void`
- `setStakedBalance(boolean has, long value)` -> `void`
- `totalBalance()` -> `long`

## `org.telegram.tgnet.tl.TL_wallet$card_layer239`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$mnemonic_decryptedKeyPart`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `mnemonic_decryptedKeyPart`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$nftItem`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `nftItem`
- `isGift()` -> `boolean`
- `isPhoneNumber()` -> `boolean`
- `isUsername()` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletStakingInfo`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `walletStakingInfo`
- `hasDailyProfit()` -> `boolean`
- `hasEarnedTotal()` -> `boolean`
- `hasMonthlyProfit()` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletStakingInfo_layer237`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransaction`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `walletTransaction`
- `equals(@Nullable Object obj)` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `set(walletTransaction t)` -> `boolean`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerAddress`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerChannel`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerOnramp`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerStaking`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerUnsupported`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_wallet$walletTransactionPeerUser`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer118`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer123`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer131`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer135`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer169`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer173`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer175`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer176`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer179`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer180`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer195`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer199`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer205`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer216`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer220`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer222`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer224`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.legacy.TL_legacy_message$TL_message_layer226`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

# function / call (574 методов)

## `org.telegram.PhoneFormat.CallingCodeInfo`
- `format(String orig)` -> `String`
- `isValidPhoneNumber(String orig)` -> `boolean`
- `matchingAccessCode(String str)` -> `String`
- `matchingTrunkCode(String str)` -> `String`

## `org.telegram.messenger.CallReceiver`
- `static checkLastReceivedCall()` -> `void`
- `static clearLastCall()` -> `void`
- `static getLastReceivedCall()` -> `String`
- `onReceive(final Context context, Intent intent)` -> `void`

## `org.telegram.messenger.ChatObject$Call`
- `addInvitedUser(long uid)` -> `void`
- `addKickedUser(long uid)` -> `void`
- `addSelfDummyParticipant(boolean notify)` -> `void`
- `canRecordVideo()` -> `boolean`
- `clearVideFramesInfo()` -> `void`
- `createNoVideoParticipant()` -> `void`
- `createRtmpStreamParticipant(List<TLGen_GroupCallStreamChannel> channels)` -> `void`
- `getInputGroupCall()` -> `TLGen_InputGroupCall`
- `getInputGroupCall(boolean bySlug)` -> `TLGen_InputGroupCall`
- `isScheduled()` -> `boolean`
- `loadMembers(boolean fromBegin)` -> `void`
- `migrateToChat(TLGen_Chat chat)` -> `void`
- `processGroupCallUpdate(TLGen_Update_updateGroupCall update)` -> `void`
- `processGroupCallUpdate(TLGen_GroupCall update)` -> `void`
- `processParticipantsUpdate(TLGen_Update_updateGroupCallParticipants update, boolean fromQueue)` -> `void`
- `processTypingsUpdate(AccountInstance accountInstance, ArrayList<Long> uids, int date)` -> `void`
- `processUnknownVideoParticipants(int[] ssrc, OnParticipantsLoad onLoad)` -> `void`
- `processVoiceLevelsUpdate(int[] ssrc, float[] levels, boolean[] voice)` -> `void`
- `reloadGroupCall()` -> `void`
- `removeInvitedUser(long uid)` -> `void`
- `saveActiveDates()` -> `void`
- `setCall(AccountInstance account, long chatId, TLGen_GroupCall call)` -> `void`
- `setCall(AccountInstance account, long chatId, TLGen_phone_GroupCall groupCall)` -> `void`
- `setSelfPeer(TLGen_InputPeer peer)` -> `void`
- `setTitle(String title)` -> `void`
- `shouldShowPanel()` -> `boolean`
- `sortParticipants()` -> `void`
- `toggleRecord(String title, @RecordType int type)` -> `void`
- `updateVisibleParticipants()` -> `void`
- `static videoIsActive(TLGen_GroupCallParticipant participant, boolean presentation, ChatObject.Call call)` -> `boolean`

## `org.telegram.messenger.NotificationCallbackReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.TelegramMediaSession$SessionCallback`
- `onCustomAction(String action, Bundle extras)` -> `void`
- `onPause()` -> `void`
- `onPlay()` -> `void`
- `onPlayFromMediaId(String mediaId, Bundle extras)` -> `void`
- `onPlayFromSearch(String query, Bundle extras)` -> `void`
- `onPrepare()` -> `void`
- `onPrepareFromMediaId(String mediaId, Bundle extras)` -> `void`
- `onPrepareFromSearch(String query, Bundle extras)` -> `void`
- `onSeekTo(long pos)` -> `void`
- `onSetRepeatMode(int repeatMode)` -> `void`
- `onSetShuffleMode(int shuffleMode)` -> `void`
- `onSkipToNext()` -> `void`
- `onSkipToPrevious()` -> `void`
- `onSkipToQueueItem(long queueId)` -> `void`
- `onStop()` -> `void`

## `org.telegram.messenger.browser.Browser$NavigationCallback`
- `onNavigationEvent(int navigationEvent, Bundle extras)` -> `void`

## `org.telegram.messenger.car.HomeScreen$TelegramConversationCallback`
- `onMarkAsRead()` -> `void`
- `onTextReply(@NonNull String text)` -> `void`

## `org.telegram.messenger.support.customtabs.CustomTabsCallback`
- `extraCallback(String callbackName, Bundle args)` -> `void`
- `onMessageChannelReady(Bundle extras)` -> `void`
- `onNavigationEvent(int navigationEvent, Bundle extras)` -> `void`
- `onPostMessage(String message, Bundle extras)` -> `void`

## `org.telegram.messenger.support.customtabs.CustomTabsSessionToken$DummyCallback`
- `asBinder()` -> `IBinder`
- `extraCallback(String callbackName, Bundle args)` -> `void`
- `onMessageChannelReady(Bundle extras)` -> `void`
- `onNavigationEvent(int navigationEvent, Bundle extras)` -> `void`
- `onPostMessage(String message, Bundle extras)` -> `void`

## `org.telegram.messenger.support.customtabs.ICustomTabsCallback$Stub`
- `asBinder()` -> `IBinder`
- `static asInterface(IBinder obj)` -> `ICustomTabsCallback`
- `onTransact(int code, Parcel data, Parcel reply, int flags)` -> `boolean`

## `org.telegram.messenger.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `asBinder()` -> `IBinder`
- `extraCallback(String callbackName, Bundle args)` -> `void`
- `getInterfaceDescriptor()` -> `String`
- `onMessageChannelReady(Bundle extras)` -> `void`
- `onNavigationEvent(int navigationEvent, Bundle extras)` -> `void`
- `onPostMessage(String message, Bundle extras)` -> `void`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompat$AuthenticationCallback`
- `onAuthenticationError(int errMsgId, CharSequence errString)` -> `void`
- `onAuthenticationFailed()` -> `void`
- `onAuthenticationHelp(int helpMsgId, CharSequence helpString)` -> `void`
- `onAuthenticationSucceeded(AuthenticationResult result)` -> `void`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompatApi23$AuthenticationCallback`
- `onAuthenticationError(int errMsgId, CharSequence errString)` -> `void`
- `onAuthenticationFailed()` -> `void`
- `onAuthenticationHelp(int helpMsgId, CharSequence helpString)` -> `void`
- `onAuthenticationSucceeded(AuthenticationResultInternal result)` -> `void`

## `org.telegram.messenger.voip.CallNotificationSoundProvider`
- `delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs)` -> `int`
- `getType(@NonNull Uri uri)` -> `String`
- `insert(@NonNull Uri uri, @Nullable ContentValues values)` -> `Uri`
- `onCreate()` -> `boolean`
- `openFile(@NonNull Uri uri, @NonNull String mode)` -> `ParcelFileDescriptor`
- `query(@NonNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder)` -> `Cursor`
- `update(@NonNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs)` -> `int`

## `org.telegram.messenger.voip.ConferenceCall`
- `applyUpdate(Integer requested_offset, TLGen_Update_updateGroupCallChainBlocks update, boolean allowForcePoll, Long requestTime)` -> `boolean`
- `destroy()` -> `void`
- `forcePoll()` -> `void`
- `generateAddSelfBlock()` -> `byte[]`
- `getBlockchainParticipants()` -> `HashSet<Long>`
- `getCallId()` -> `long`
- `getEmojis()` -> `String[]`
- `getLastBlock()` -> `byte[]`
- `getMyPublicKey()` -> `byte[]`
- `getShadyJoiningParticipants(final ArrayList<TLGen_GroupCallParticipant> participants)` -> `HashSet<Long>`
- `getShadyLeftParticipants(final ArrayList<TLGen_GroupCallParticipant> participants)` -> `HashSet<Long>`
- `getVerificationState()` -> `CallVerificationState`
- `getVerificationWords()` -> `CallVerificationWords`
- `gotCallId(long call_id)` -> `void`
- `joined()` -> `void`
- `kick(long userId)` -> `void`
- `requestLastBlock(Runnable done)` -> `void`
- `reset()` -> `void`
- `updateParticipants(ArrayList<TLGen_GroupCallParticipant> participants, boolean forcePoll)` -> `void`

## `org.telegram.messenger.voip.ConferenceCall$CallParticipant`
- `toString()` -> `String`

## `org.telegram.messenger.voip.ConferenceCall$CallState`
- `find(long user_id)` -> `CallParticipant`
- `toString()` -> `String`

## `org.telegram.messenger.voip.ConferenceCall$CallVerificationState`
- `toString()` -> `String`

## `org.telegram.messenger.voip.ConferenceCall$CallVerificationWords`
- `toString()` -> `String`

## `org.telegram.messenger.voip.EncryptionKeyEmojifier`
- `static emojify(byte[] sha256)` -> `String[]`
- `static emojifyForCall(byte[] sha256)` -> `String[]`

## `org.telegram.messenger.voip.GroupCallEngine`
- `static getDebugOverride()` -> `String`
- `static getName(int account)` -> `String`
- `static isReference(int account)` -> `boolean`
- `static setDebugOverride(String value)` -> `void`

## `org.telegram.messenger.voip.GroupCallMessage`
- `isOut()` -> `boolean`
- `isSendConfirmed()` -> `boolean`
- `isSendDelayed()` -> `boolean`
- `isSendError()` -> `boolean`
- `notifyStateUpdate()` -> `void`
- `setIsOut(boolean isOut)` -> `void`
- `setIsSendConfirmed(boolean isConfirmed)` -> `void`
- `setIsSendDelayed(boolean isDelayed)` -> `void`
- `setIsSendError(boolean isError)` -> `void`
- `subscribeToStateUpdates(Runnable listener)` -> `void`
- `unsubscribeFromStateUpdates(Runnable listener)` -> `void`

## `org.telegram.messenger.voip.GroupCallMessagesController`
- `getCallMessages(long callId)` -> `List<GroupCallMessage>`
- `static getInstance(int num)` -> `GroupCallMessagesController`
- `processUpdate(TLGen_Update_updateGroupCallMessage update)` -> `void`
- `processUpdate(TLGen_Update_updateGroupCallEncryptedMessage update)` -> `void`
- `sendCallMessage(long sendAsPeerId, TLRPC.TL_textWithEntities message, long callId, TLGen_InputGroupCall inputGroupCall)` -> `boolean`
- `subscribeToCallMessages(long callId, CallMessageListener listener)` -> `void`
- `unsubscribeFromCallMessages(long callId, CallMessageListener listener)` -> `void`

## `org.telegram.messenger.voip.GroupCallMessagesController$MessagesList`
- `isEmpty()` -> `boolean`
- `pop()` -> `void`
- `push(GroupCallMessage message)` -> `boolean`

## `org.telegram.messenger.voip.Instance`
- `static destroyInstance()` -> `void`
- `static getConnectionMaxLayer()` -> `int`
- `static getGlobalServerConfig()` -> `ServerConfig`
- `static makeInstance(String version, Config config, String persistentStateFilePath, Endpoint[] endpoints, Proxy proxy, int networkType, EncryptionKey encryptionKey, VideoSink remoteSink, long videoCapturer, NativeInstance.AudioLevelsCallback audioLevelsCallback, int audioDeviceMode, String opusDnnWeightsPath)` -> `NativeInstance`
- `static setBufferSize(int size)` -> `void`
- `static setGlobalServerConfig(String serverConfigJson)` -> `void`

## `org.telegram.messenger.voip.Instance$Candidate`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$Config`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$EncryptionKey`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$Endpoint`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$FinalState`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$Fingerprint`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$Proxy`
- `toString()` -> `String`

## `org.telegram.messenger.voip.Instance$ServerConfig`
- `getString(String key)` -> `String`
- `getString(String key, String fallback)` -> `String`

## `org.telegram.messenger.voip.Instance$TrafficStats`
- `toString()` -> `String`

## `org.telegram.messenger.voip.NativeInstance`
- `addIncomingVideoOutput(int quality, String endpointId, SsrcGroup[] ssrcGroups, VideoSink remoteSink, long userId)` -> `long`
- `getIncomingVideoSink(String endpointId)` -> `VideoSink`
- `static getOwnAudioLevel()` -> `float`
- `getPeerCapabilities()` -> `int`
- `isGroup()` -> `boolean`
- `static make(String version, Instance.Config config, String path, Instance.Endpoint[] endpoints, Instance.Proxy proxy, int networkType, Instance.EncryptionKey encryptionKey, VideoSink remoteSink, long videoCapturer, AudioLevelsCallback audioLevelsCallback, int audioDeviceMode, String opusDnnWeightsPath)` -> `NativeInstance`
- `static makeGroup(String logPath, long videoCapturer, boolean screencast, boolean noiseSupression, PayloadCallback payloadCallback, AudioLevelsCallback audioLevelsCallback, VideoSourcesCallback unknownParticipantsCallback, boolean isConference, int audioDeviceMode, boolean referenceEngine, OpusDred.GroupSettings dred)` -> `NativeInstance`
- `removeIncomingVideoOutput(long nativeRemoteSink)` -> `void`
- `setBroadcastStateCallback(BroadcastStateCallback callback)` -> `void`
- `static setIncomingAudioCapture(boolean enabled)` -> `void`
- `setOnRemoteMediaStateUpdatedListener(Instance.OnRemoteMediaStateUpdatedListener listener)` -> `void`
- `setOnSignalBarsUpdatedListener(Instance.OnSignalBarsUpdatedListener listener)` -> `void`
- `setOnSignalDataListener(Instance.OnSignalingDataListener listener)` -> `void`
- `setOnStateUpdatedListener(Instance.OnStateUpdatedListener listener)` -> `void`
- `static setOwnAudioLevelMeter(boolean enabled)` -> `void`
- `stop()` -> `Instance.FinalState`
- `stopGroup()` -> `void`

## `org.telegram.messenger.voip.OpusDred`
- `static forGroupCall(int account)` -> `GroupSettings`
- `static prefetch(int account)` -> `void`
- `static weightsForPrivateCall(int account)` -> `String`
- `static whenReadyForGroupCall(int account, Runnable start)` -> `void`

## `org.telegram.messenger.voip.OrientationHelper`
- `getOrientation()` -> `int`
- `onOrientationUpdate(int orientation)` -> `void`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.voip.ScreenCapturer`
- `startCapture(int width, int height, int ignoredFramerate)` -> `void`

## `org.telegram.messenger.voip.TelegramConnectionService`
- `onCreate()` -> `void`
- `onCreateIncomingConnection(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request)` -> `Connection`
- `onCreateIncomingConnectionFailed(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request)` -> `void`
- `onCreateOutgoingConnection(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request)` -> `Connection`
- `onCreateOutgoingConnectionFailed(PhoneAccountHandle connectionManagerPhoneAccount, ConnectionRequest request)` -> `void`
- `onDestroy()` -> `void`

## `org.telegram.messenger.voip.VideoCapturerDevice`
- `static checkScreenCapturerSize()` -> `void`
- `static getEglBase()` -> `EglBase`
- `static getMediaProjection()` -> `MediaProjection`

## `org.telegram.messenger.voip.VoIPActionsReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.voip.VoIPDebugToSend`
- `done(long callId, boolean need_debug)` -> `void`
- `push(long callId, long access_hash, Instance.FinalState state, String logPath)` -> `void`

## `org.telegram.messenger.voip.VoIPGroupNotification`
- `static answer(Context context, int account, int msg_id)` -> `void`
- `static decline(Context context, int account, int msg_id)` -> `void`
- `static hide(Context context)` -> `void`
- `static hide(Context context, int currentAccount, int msg_id)` -> `void`
- `static hideByCallId(Context context, int currentAccount, long call_id)` -> `void`
- `static open(Context context, int account, int msg_id)` -> `void`
- `static request(Context context, int account, long dialogId, String names, long call_id, int msg_id, boolean video)` -> `void`

## `org.telegram.messenger.voip.VoIPGroupNotification$State`
- `acceptIncomingCall()` -> `void`
- `declineIncomingCall()` -> `void`
- `destroy()` -> `void`
- `getCallState()` -> `int`
- `getGroupCall()` -> `TLGen_GroupCall`
- `getGroupParticipants()` -> `ArrayList<TLGen_GroupCallParticipant>`
- `getPrivateCall()` -> `TLGen_PhoneCall`
- `getUser()` -> `TLGen_User`
- `isCallingVideo()` -> `boolean`
- `isConference()` -> `boolean`
- `isOutgoing()` -> `boolean`
- `stopRinging()` -> `void`

## `org.telegram.messenger.voip.VoIPMediaButtonReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.voip.VoIPPendingCall`
- `release()` -> `void`
- `static startOrSchedule(Activity activity, long userId, boolean video, AccountInstance accountInstance)` -> `VoIPPendingCall`

## `org.telegram.messenger.voip.VoIPPreNotificationService`
- `static answer(Context context)` -> `void`
- `static decline(Context context, int reason)` -> `void`
- `static dismiss(Context context, boolean answered)` -> `void`
- `static getState()` -> `State`
- `static isVideo()` -> `boolean`
- `static open(Context context)` -> `boolean`
- `static show(Context context, Intent intent, TLGen_PhoneCall call)` -> `void`
- `static startRinging(Context context, int account, long user_id)` -> `void`
- `static stopRinging()` -> `void`

## `org.telegram.messenger.voip.VoIPPreNotificationService$State`
- `acceptIncomingCall()` -> `void`
- `declineIncomingCall()` -> `void`
- `destroy()` -> `void`
- `getCallState()` -> `int`
- `getGroupCall()` -> `TLGen_GroupCall`
- `getGroupParticipants()` -> `ArrayList<TLGen_GroupCallParticipant>`
- `getPrivateCall()` -> `TLGen_PhoneCall`
- `getUser()` -> `TLGen_User`
- `isCallingVideo()` -> `boolean`
- `isConference()` -> `boolean`
- `isOutgoing()` -> `boolean`
- `stopRinging()` -> `void`

## `org.telegram.messenger.voip.VoIPService`
- `acceptIncomingCall()` -> `void`
- `addExtraLocalSink(VideoSink sink)` -> `void`
- `addExtraRemoteSink(TLGen_GroupCallParticipant participant, boolean presentation, VideoSink sink)` -> `boolean`
- `addRemoteSink(TLGen_GroupCallParticipant participant, boolean screencast, VideoSink remote, VideoSink background)` -> `ProxyVideoSink`
- `callFailedFromConnectionService()` -> `void`
- `checkVideoFrame(TLGen_GroupCallParticipant participant, boolean screencast)` -> `void`
- `clearCamera()` -> `void`
- `clearRemoteSinks()` -> `void`
- `static compareLibraryVersions(String a, String b)` -> `int`
- `static convertStreamToString(InputStream is)` -> `String`
- `convertToConferenceCall(boolean video, HashSet<Long> inviteUserIds)` -> `void`
- `createCaptureDevice(boolean screencast)` -> `void`
- `declineIncomingCall(int reason, final Runnable onDone)` -> `void`
- `declineIncomingCall()` -> `void`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `editCallMember(TLObject object, Boolean mute, Boolean muteVideo, Integer volume, Boolean raiseHand, Runnable onComplete)` -> `void`
- `forceRating()` -> `void`
- `getAccount()` -> `int`
- `getCallDuration()` -> `long`
- `getCallID()` -> `long`
- `getCallState()` -> `int`
- `getCallerId()` -> `long`
- `getChat()` -> `TLGen_Chat`
- `getConnectionAndStartCall()` -> `CallConnection`
- `getCurrentAudioRoute()` -> `int`
- `getDebugString()` -> `String`
- `getEncryptionKey()` -> `byte[]`
- `getGA()` -> `byte[]`
- `getGroupCall()` -> `TLGen_GroupCall`
- `getGroupCallBottomSheetLatch()` -> `CountDownLatch`
- `getGroupCallID()` -> `long`
- `getGroupCallPeer()` -> `TLGen_InputPeer`
- `getGroupParticipants()` -> `ArrayList<TLGen_GroupCallParticipant>`
- `getLastError()` -> `String`
- `getPrivateCall()` -> `TLGen_PhoneCall`
- `getRemoteAudioState()` -> `int`
- `getRemoteVideoState()` -> `int`
- `static getRoundAvatarBitmap(Context context, int currentAccount, TLObject userOrChat)` -> `Bitmap`
- `getSelfId()` -> `long`
- `static getSharedInstance()` -> `VoIPService`
- `static getSharedState()` -> `VoIPServiceState`
- `static getStringFromFile(String filePath)` -> `String`
- `getTitle()` -> `String`
- `getUser()` -> `TLGen_User`
- `getVideoState(boolean screencast)` -> `int`
- `handleNotificationAction(Intent intent)` -> `void`
- `hangUp(int discard, Runnable onDone)` -> `void`
- `hangUp()` -> `void`
- `hangUp(int discard)` -> `void`
- `hangUp(Runnable onDone)` -> `void`
- `hasEarpiece()` -> `boolean`
- `hasRate()` -> `boolean`
- `static hasRtmpStream()` -> `boolean`
- `hasVideoCapturer()` -> `boolean`
- `static isAnyKindOfCallActive()` -> `boolean`
- `isBluetoothHeadsetConnected()` -> `boolean`
- `isBluetoothOn()` -> `boolean`
- `isBluetoothWillOn()` -> `boolean`
- `isCallingVideo()` -> `boolean`
- `isConference()` -> `boolean`
- `isConverting()` -> `boolean`
- `isFrontFaceCamera()` -> `boolean`
- `isFullscreen(TLGen_GroupCallParticipant participant, boolean screencast)` -> `boolean`
- `isHangingUp()` -> `boolean`
- `isHeadsetPlugged()` -> `boolean`
- `isJoined()` -> `boolean`
- `isMicMute()` -> `boolean`
- `isOutgoing()` -> `boolean`
- `isScreencast()` -> `boolean`
- `isSpeakerphoneOn()` -> `boolean`
- `isSwitchingCamera()` -> `boolean`
- `isSwitchingStream()` -> `boolean`
- `isVideoAvailable()` -> `boolean`
- `migrateToChat(TLGen_Chat newChat)` -> `void`
- `mutedByAdmin()` -> `boolean`
- `onAccuracyChanged(Sensor sensor, int accuracy)` -> `void`
- `onAudioFocusChange(int focusChange)` -> `void`
- `onBind(Intent intent)` -> `IBinder`
- `onCallUpdated(TLGen_PhoneCall phoneCall)` -> `void`
- `onCameraFirstFrameAvailable()` -> `void`
- `onConnectionStateChanged(int newState, boolean inTransition)` -> `void`
- `onCreate()` -> `void`
- `onDestroy()` -> `void`
- `onGroupCallParticipantsUpdate(TLGen_Update_updateGroupCallParticipants update)` -> `void`
- `onGroupCallUpdated(TLGen_GroupCall call)` -> `void`
- `onMediaButtonEvent(KeyEvent ev)` -> `void`
- `onSensorChanged(SensorEvent event)` -> `void`
- `onSignalBarCountChanged(int newCount)` -> `void`
- `onSignalingData(TLGen_Update_updatePhoneCallSignalingData data)` -> `void`
- `onSignalingData(byte[] data)` -> `void`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `playAllowTalkSound()` -> `void`
- `playConnectedSound()` -> `void`
- `playStartRecordSound()` -> `void`
- `processMessageUpdate(MessageObject messageObject)` -> `void`
- `registerStateListener(StateListener l)` -> `void`
- `removeExtraLocalSink(VideoSink sink)` -> `void`
- `removeExtraRemoteSink(TLGen_GroupCallParticipant participant, boolean presentation, VideoSink sink)` -> `void`
- `removeRemoteSink(TLGen_GroupCallParticipant participant, boolean presentation)` -> `void`
- `requestFullScreen(TLGen_GroupCallParticipant participant, boolean full, boolean screencast)` -> `void`
- `requestVideoCall(boolean screencast)` -> `void`
- `sendCallRating(int rating)` -> `void`
- `setAudioOutput(int which)` -> `void`
- `setAudioRoute(int route)` -> `void`
- `setBackgroundSinks(VideoSink local, VideoSink remote)` -> `void`
- `setGroupCallHash(String hash)` -> `void`
- `setGroupCallPeer(TLGen_InputPeer peer)` -> `void`
- `setLocalSink(VideoSink local, boolean screencast)` -> `void`
- `setMicMute(boolean mute, boolean hold, boolean send)` -> `void`
- `setNoiseSupressionEnabled(boolean enabled)` -> `void`
- `setParticipantVolume(TLGen_GroupCallParticipant participant, int volume)` -> `void`
- `setParticipantsVolume()` -> `void`
- `setRemoteSink(VideoSink remote, boolean screencast)` -> `void`
- `setRtmpStreamVideoOutput(RtmpStreamPlayer.VideoOutput output, Runnable onDetached)` -> `void`
- `setSinks(VideoSink local, VideoSink remote)` -> `void`
- `setSinks(VideoSink local, boolean screencast, VideoSink remote)` -> `void`
- `setSwitchingCamera(boolean switching, boolean isFrontFace)` -> `void`
- `setVideoState(boolean screencast, int state)` -> `void`
- `setupCaptureDevice(boolean screencast, boolean micEnabled)` -> `void`
- `startRingtoneAndVibration()` -> `void`
- `stopRinging()` -> `void`
- `stopScreenCapture()` -> `void`
- `swapSinks()` -> `void`
- `switchCamera()` -> `void`
- `switchToSpeaker()` -> `void`
- `toggleSpeakerphoneOrShowRouteSheet(Context context, boolean fromOverlayWindow)` -> `void`
- `toggleSpeakerphoneOrShowRouteSheet(Context context, boolean fromOverlayWindow, Integer selectedPos)` -> `void`
- `unregisterStateListener(StateListener l)` -> `void`
- `updateCurrentForegroundType()` -> `void`
- `updateOutputGainControlState()` -> `void`

## `org.telegram.messenger.voip.VoIPService$CallConnection`
- `onAnswer()` -> `void`
- `onCallAudioStateChanged(CallAudioState state)` -> `void`
- `onCallEvent(String event, Bundle extras)` -> `void`
- `onDisconnect()` -> `void`
- `onReject()` -> `void`
- `onShowIncomingCallUi()` -> `void`
- `onSilence()` -> `void`
- `onStateChanged(int state)` -> `void`

## `org.telegram.messenger.voip.VoIPService$ProxyVideoSink`
- `addExtra(VideoSink sink)` -> `void`
- `hasExtras()` -> `boolean`
- `isUnused()` -> `boolean`
- `onFrame(VideoFrame frame)` -> `void`
- `removeBackground(VideoSink background)` -> `void`
- `removeExtra(VideoSink sink)` -> `void`
- `removeTarget(VideoSink target)` -> `void`
- `setBackground(VideoSink newBackground)` -> `void`
- `setTarget(VideoSink newTarget)` -> `void`
- `swap()` -> `void`

## `org.telegram.messenger.voip.VoIPService$StateListener`
- `onAudioSettingsChanged()` -> `default void`
- `onCameraFirstFrameAvailable()` -> `default void`
- `onCameraSwitch(boolean isFrontFace)` -> `default void`
- `onMediaStateUpdated(int audioState, int videoState)` -> `default void`
- `onScreenOnChange(boolean screenOn)` -> `default void`
- `onSignalBarsCountChanged(int count)` -> `default void`
- `onStateChanged(int state)` -> `default void`
- `onVideoAvailableChange(boolean isAvailable)` -> `default void`

## `org.telegram.messenger.voip.VoIPServiceState`
- `getCallDuration()` -> `default long`

## `org.telegram.messenger.voip.broadcast.BroadcastHardwareVideo`
- `deliver(long timestampMs, BroadcastController.VideoPart part)` -> `boolean`
- `play(long timestampMs, long hostTimeMs, int offsetMs)` -> `void`
- `release()` -> `void`
- `setRequests(List<BroadcastController.VideoChannelRequest> requests)` -> `void`

## `org.telegram.messenger.voip.broadcast.BroadcastHardwareVideo$ByteDataSource`
- `close()` -> `void`
- `getSize()` -> `long`
- `readAt(long position, byte[] buffer, int offset, int size)` -> `int`

## `org.telegram.messenger.voip.broadcast.BroadcastHardwareVideo$Tile`
- `deliver(long timestampMs, byte[] slice, int rotation)` -> `void`
- `release()` -> `void`

## `org.telegram.messenger.voip.broadcast.BroadcastListenerSession`
- `deliver(BroadcastController.Segment segment)` -> `void`
- `loadPart(BroadcastController.PartRequest request, BroadcastController.PartCallback callback)` -> `BroadcastController.Cancellable`
- `log(String message)` -> `void`
- `nowMs()` -> `long`
- `play(long timestampMs, long hostTimeMs, int offsetMs)` -> `void`
- `rejoined()` -> `void`
- `requestLiveEdge(BroadcastController.LiveEdgeCallback callback)` -> `void`
- `requestRejoin()` -> `void`
- `schedule(long delayMs, Runnable action)` -> `BroadcastController.Cancellable`
- `setNetworkClass(boolean wifi)` -> `void`
- `setRequestedVideoChannels(java.util.List<BroadcastController.VideoChannelRequest> requests)` -> `void`
- `setUnifiedPosition(long positionMs)` -> `void`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.voip.broadcast.RtmpStreamVideoSinks`
- `addSink(VideoSink sink)` -> `void`
- `getSurface()` -> `Surface`
- `isWatched()` -> `boolean`
- `onVideoSizeChanged(int width, int height, int unappliedRotationDegrees)` -> `void`
- `release()` -> `void`
- `removeSink(VideoSink sink)` -> `void`

## `org.telegram.messenger.voip.render.TextureViewRenderer`
- `addFrameListener(VoIPEglRenderer.FrameListener listener, float scale, VoIPGlDrawer drawerParam)` -> `void`
- `addFrameListener(VoIPEglRenderer.FrameListener listener, float scale)` -> `void`
- `onSurfaceTextureUpdated(SurfaceTexture surfaceTexture)` -> `void`
- `removeFrameListener(VoIPEglRenderer.FrameListener listener)` -> `void`

## `org.telegram.messenger.voip.render.TextureViewRenderer$TextureEglRenderer`
- `disableFpsReduction()` -> `void`
- `init(final EglBase.Context sharedContext, RendererCommon.RendererEvents rendererEvents, final int[] configAttributes, VoIPGlDrawer drawer)` -> `void`
- `init(final EglBase.Context sharedContext, final int[] configAttributes, VoIPGlDrawer drawer)` -> `void`
- `onFirstFrameRendered()` -> `void`
- `onFrame(VideoFrame frame)` -> `void`
- `onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height)` -> `void`
- `onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture)` -> `boolean`
- `onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int width, int height)` -> `void`
- `onSurfaceTextureUpdated(SurfaceTexture surfaceTexture)` -> `void`
- `pauseVideo()` -> `void`
- `setFpsReduction(float fps)` -> `void`

## `org.telegram.messenger.voip.render.VoIPEglBase`
- `static create(@Nullable EglBase.Context sharedContext, int[] configAttributes)` -> `VoIPEglBase`
- `createBackgroundSurface(SurfaceTexture surface)` -> `void`
- `createDummyPbufferSurface()` -> `void`
- `createPbufferSurface(int width, int height)` -> `void`
- `createSurface(Surface surface)` -> `void`
- `createSurface(SurfaceTexture surfaceTexture)` -> `void`
- `detachCurrent()` -> `void`
- `getEglBaseContext()` -> `Context`
- `hasBackgroundSurface()` -> `boolean`
- `hasSurface()` -> `boolean`
- `makeBackgroundCurrent()` -> `void`
- `makeCurrent()` -> `void`
- `release()` -> `void`
- `releaseSurface()` -> `void`
- `releaseSurface(boolean background)` -> `void`
- `surfaceHeight()` -> `int`
- `surfaceWidth()` -> `int`
- `swapBuffers()` -> `void`
- `swapBuffers(long timeStampNs)` -> `void`
- `swapBuffers(boolean background)` -> `void`
- `swapBuffers(long timeStampNs, boolean background)` -> `void`

## `org.telegram.messenger.voip.render.VoIPEglBase$Context`
- `getNativeEglContext()` -> `long`
- `getRawContext()` -> `EGLContext`

## `org.telegram.messenger.voip.render.VoIPEglRenderer`
- `addFrameListener(final FrameListener listener, final float scale)` -> `void`
- `addFrameListener(final FrameListener listener, final float scale, final VoIPGlDrawer drawerParam)` -> `void`
- `addFrameListener(final FrameListener listener, final float scale, @Nullable final VoIPGlDrawer drawerParam, final boolean applyFpsReduction)` -> `void`
- `clearImage()` -> `void`
- `clearImage(final float r, final float g, final float b, final float a)` -> `void`
- `createBackgroundSurface(SurfaceTexture surface)` -> `void`
- `createEglSurface(Surface surface)` -> `void`
- `createEglSurface(SurfaceTexture surfaceTexture)` -> `void`
- `disableFpsReduction()` -> `void`
- `getTexture(VoIPGlGenericDrawer.TextureCallback callback)` -> `void`
- `init(@Nullable final EglBase.Context sharedContext, final int[] configAttributes, VoIPGlDrawer drawer, boolean usePresentationTimeStamp)` -> `void`
- `init(@Nullable final EglBase.Context sharedContext, final int[] configAttributes, VoIPGlDrawer drawer)` -> `void`
- `onFirstFrameRendered()` -> `void`
- `onFrame(VideoFrame frame)` -> `void`
- `pauseVideo()` -> `void`
- `printStackTrace()` -> `void`
- `release()` -> `void`
- `releaseEglSurface(final Runnable completionCallback, boolean background)` -> `void`
- `removeFrameListener(final FrameListener listener)` -> `void`
- `setErrorCallback(ErrorCallback errorCallback)` -> `void`
- `setFpsReduction(float fps)` -> `void`
- `setLayoutAspectRatio(float layoutAspectRatio)` -> `void`
- `setMirror(final boolean mirror)` -> `void`
- `setMirrorVertically(final boolean mirrorVertically)` -> `void`
- `setRotation(int value)` -> `void`

## `org.telegram.messenger.voip.render.VoIPEglRenderer$EglSurfaceCreation`
- `run()` -> `void`
- `setSurface(Object surface)` -> `void`

## `org.telegram.messenger.voip.render.VoIPEglRenderer$HandlerWithExceptionCallback`
- `dispatchMessage(Message msg)` -> `void`

## `org.telegram.messenger.voip.render.VoIPGlGenericDrawer`
- `static createFragmentShaderString(String genericFragmentSource, int shaderType, boolean blur)` -> `String`
- `createShader(int shaderType, boolean blur)` -> `GlShader`
- `getRenderBufferBitmap(int baseRotation, TextureCallback callback)` -> `void`
- `release()` -> `void`

## `org.telegram.messenger.voip.render.VoIPGlRectDrawer$ShaderCallbacks`
- `onNewShader(GlShader shader)` -> `void`
- `onPrepareShader(GlShader shader, float[] texMatrix, int frameWidth, int frameHeight, int viewportWidth, int viewportHeight)` -> `void`

## `org.telegram.messenger.voip.render.VoIPVideoFrameDrawer`
- `getRenderBufferBitmap(VoIPGlDrawer drawer, int rotation, VoIPGlGenericDrawer.TextureCallback callback)` -> `void`
- `prepareBufferForViewportSize(VideoFrame.Buffer buffer, int width, int height)` -> `VideoFrame.Buffer`
- `release()` -> `void`

## `org.telegram.messenger.voip.render.VoIPVideoFrameDrawer$YuvUploader`
- `getYuvTextures()` -> `int[]`
- `release()` -> `void`
- `uploadFromBuffer(VideoFrame.I420Buffer buffer)` -> `int[]`
- `uploadYuvData(int width, int height, int[] strides, ByteBuffer[] planes)` -> `int[]`

## `org.telegram.messenger.voip.render.VoIPVideoLayoutMeasure`
- `setScalingType(RendererCommon.ScalingType scalingType)` -> `void`
- `setScalingType(RendererCommon.ScalingType scalingTypeMatchOrientation, RendererCommon.ScalingType scalingTypeMismatchOrientation)` -> `void`
- `setVisibleFraction(float visibleFractionMatchOrientation, float visibleFractionMismatchOrientation)` -> `void`

## `org.telegram.tgnet.ResultCallback`
- `onError(TLRPC.TL_error error)` -> `default void`
- `onError(Throwable throwable)` -> `default void`

## `org.telegram.tgnet.TLRPC$TL_groupCallMessage_layer216`
- `static TLJsonDeserialize(TLJsonParser parser)` -> `TL_groupCallMessage_layer216`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_groupCall_layer201`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.TLRPC$TL_groupCall_layer201_2`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_inlineButtonTypeCallback`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonCallback_layer117`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonCallback_layer223`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_keyboard$TL_keyboardButtonCallback_layer228`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.tgnet.tl.TL_phone$TL_phoneCallProtocol_layer110`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.tgnet.tl.TL_phone$groupCallDonor`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `groupCallDonor`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.ui.CallLogActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canParentTabsSlide(MotionEvent ev, boolean forward)` -> `boolean`

## `org.telegram.ui.CallLogActivity$EmptyTextProgressView`
- `hasOverlappingRendering()` -> `boolean`

## `org.telegram.ui.Cells.ChatMessagePhoneCall`
- `static getCallMessageText(MessageObject messageObject, boolean isMissed, boolean isBusy, boolean video)` -> `String`

## `org.telegram.ui.Cells.GroupCallInvitedCell`
- `hasAvatarSet()` -> `boolean`

## `org.telegram.ui.Cells.GroupCallUserCell`
- `hasAvatarSet()` -> `boolean`

## `org.telegram.ui.ChangeUsernameActivity$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.ChatEditTypeActivity$UsernamesListView$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.Components.FilterTabsView$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.Components.GroupCallFullscreenAdapter$GroupCallUserCell`
- `hasImage()` -> `boolean`

## `org.telegram.ui.Components.GroupCallRecordAlert$Adapter`
- `isViewFromObject(View view, Object object)` -> `boolean`
- `saveState()` -> `Parcelable`

## `org.telegram.ui.Components.GroupVoipInviteAlert`
- `loadChatParticipants(int offset, int count, boolean reset)` -> `void`

## `org.telegram.ui.Components.JoinCallAlert`
- `canDismissWithSwipe()` -> `boolean`
- `static checkFewUsers(Context context, long did, AccountInstance accountInstance, MessagesStorage.BooleanCallback callback)` -> `void`
- `static processDeletedChat(int account, long did)` -> `void`

## `org.telegram.ui.Components.SearchDownloadsContainer$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.Components.UniversalRecyclerView$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.Components.conference.GroupCallActivityButtonsLayout`
- `addButton(VoIPToggleButton view)` -> `void`
- `removeButton(VoIPToggleButton view)` -> `void`

## `org.telegram.ui.Components.conference.GroupCallActivityButtonsLayout$ButtonHolder`
- `cancel()` -> `void`

## `org.telegram.ui.Components.voip.GroupCallMiniTextureView`
- `hasImage()` -> `boolean`
- `saveThumb()` -> `void`

## `org.telegram.ui.Components.voip.GroupCallRenderersContainer`
- `canHideUI()` -> `boolean`
- `requestFullscreen(ChatObject.VideoParticipant videoParticipant)` -> `void`

## `org.telegram.ui.Components.voip.GroupCallStatusIcon`
- `isMutedByAdmin()` -> `boolean`
- `isMutedByMe()` -> `boolean`
- `isSpeaking()` -> `boolean`

## `org.telegram.ui.Components.voip.PrivateVideoPreviewDialog$Adapter`
- `isViewFromObject(View view, Object object)` -> `boolean`
- `saveState()` -> `Parcelable`

## `org.telegram.ui.Components.voip.VoIPFloatingLayout`
- `saveRelativePosition()` -> `void`

## `org.telegram.ui.Components.voip.VoIPHelper`
- `static canRateCall(TLGen_MessageAction_messageActionPhoneCall call)` -> `boolean`
- `static sendCallRating(final long callID, final long accessHash, final int account, int rating)` -> `void`

## `org.telegram.ui.Components.voip.VoIPNotificationsLayout`
- `addNotification(int iconRes, String text, String tag, boolean animated)` -> `void`
- `removeNotification(String tag)` -> `void`

## `org.telegram.ui.Components.voip.VoIPTextureView`
- `cancelAnimation()` -> `void`
- `requestLayout()` -> `void`
- `saveCameraLastBitmap()` -> `void`

## `org.telegram.ui.Components.voip.VoIPWindowView`
- `requestFullscreen(boolean request)` -> `void`

## `org.telegram.ui.EditWidgetActivity$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.FiltersSetupActivity$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.GroupCallActivity`
- `canDismissWithSwipe()` -> `boolean`
- `canDismissWithTouchOutside()` -> `boolean`
- `canManageCall()` -> `boolean`

## `org.telegram.ui.GroupCallActivity$ListAdapter`
- `addSelfToCounter()` -> `boolean`

## `org.telegram.ui.PollCreateActivity$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.StatisticActivity$DiffUtilsCallback`
- `saveOldState()` -> `void`

## `org.telegram.ui.TopicsFragment$TouchHelperCallback`
- `isLongPressDragEnabled()` -> `boolean`

## `org.telegram.ui.VoIPFragment`
- `getCallingUserVideoView()` -> `View`
- `onMediaStateUpdated(int audioState, int videoState)` -> `void`

# function / other (6783 методов)

## `org.telegram.DispatchQueuePriority`
- `cancelRunnable(Runnable runnable)` -> `void`
- `pause()` -> `void`
- `postRunnable(Runnable runnable)` -> `void`
- `postRunnable(Runnable runnable, int priority)` -> `Runnable`
- `resume()` -> `void`
- `static wrap(Runnable runnable, int priority)` -> `Runnable`

## `org.telegram.DispatchQueuePriority$PriorityRunnable`
- `run()` -> `void`

## `org.telegram.PhoneFormat.PhoneFormat`
- `callingCodeForCountryCode(String countryCode)` -> `String`
- `callingCodeInfo(String callingCode)` -> `CallingCodeInfo`
- `countriesForCallingCode(String callingCode)` -> `ArrayList`
- `defaultCallingCode()` -> `String`
- `findCallingCodeInfo(String str)` -> `CallingCodeInfo`
- `format(String orig)` -> `String`
- `static getInstance()` -> `PhoneFormat`
- `init(String countryCode)` -> `void`
- `isPhoneNumberValid(String phoneNumber)` -> `boolean`
- `parseDataHeader()` -> `void`
- `static strip(String str)` -> `String`
- `static stripExceptNumbers(String str, boolean includePlus)` -> `String`
- `static stripExceptNumbers(String str)` -> `String`
- `value16(int offset)` -> `short`
- `value32(int offset)` -> `int`
- `valueString(int offset)` -> `String`

## `org.telegram.PhoneFormat.PhoneRule`
- `format(String str, String intlPrefix, String trunkPrefix)` -> `String`
- `hasIntlPrefix()` -> `boolean`
- `hasTrunkPrefix()` -> `boolean`

## `org.telegram.PhoneFormat.RuleSet`
- `format(String str, String intlPrefix, String trunkPrefix, boolean prefixRequired)` -> `String`
- `isValid(String str, String intlPrefix, String trunkPrefix, boolean prefixRequired)` -> `boolean`

## `org.telegram.SQLite.SQLiteCursor`
- `byteArrayValue(int columnIndex)` -> `byte[]`
- `byteBufferValue(int columnIndex)` -> `NativeByteBuffer`
- `checkRow()` -> `void`
- `dispose()` -> `void`
- `doubleValue(int columnIndex)` -> `double`
- `getColumnCount()` -> `int`
- `getPreparedStatement()` -> `SQLitePreparedStatement`
- `getStatementHandle()` -> `long`
- `getTypeOf(int columnIndex)` -> `int`
- `intValue(int columnIndex)` -> `int`
- `isNull(int columnIndex)` -> `boolean`
- `longValue(int columnIndex)` -> `long`
- `next()` -> `boolean`
- `stringValue(int columnIndex)` -> `String`
- `tlObjectValue(int columnIndex, Vector.TLDeserializer<T> deserializer, boolean exception)` -> `T`

## `org.telegram.SQLite.SQLiteDatabase`
- `beginTransaction()` -> `void`
- `checkOpened()` -> `void`
- `close()` -> `void`
- `commitTransaction()` -> `void`
- `executeFast(String sql)` -> `SQLitePreparedStatement`
- `executeInt(String sql, Object... args)` -> `Integer`
- `explainQuery(String sql, Object... args)` -> `void`
- `finalize()` -> `void`
- `getSQLiteHandle()` -> `long`
- `interrupt()` -> `void`
- `queryFinalized(String sql, Object... args)` -> `SQLiteCursor`
- `setInterruptOnBusy(SQLiteDatabase other)` -> `void`
- `tableExists(String tableName)` -> `boolean`
- `tryTransactionState()` -> `int`

## `org.telegram.SQLite.SQLitePreparedStatement`
- `checkFinalized()` -> `void`
- `dispose()` -> `void`
- `finalizeQuery()` -> `void`
- `getStatementHandle()` -> `long`
- `query(Object[] args)` -> `SQLiteCursor`
- `requery()` -> `void`
- `step()` -> `int`
- `stepThis()` -> `SQLitePreparedStatement`

## `org.telegram.messenger.ANRDetector`
- `destroy()` -> `void`
- `onBecameBackground()` -> `void`
- `onBecameForeground()` -> `void`

## `org.telegram.messenger.AccountInstance`
- `getColorPalette()` -> `PersistColorPalette`
- `getConnectionsManager()` -> `ConnectionsManager`
- `getContactsController()` -> `ContactsController`
- `getCurrentAccount()` -> `int`
- `getDownloadController()` -> `DownloadController`
- `getFileLoader()` -> `FileLoader`
- `getFileRefController()` -> `FileRefController`
- `getGiftAuctionsController()` -> `GiftAuctionController`
- `static getInstance(int num)` -> `AccountInstance`
- `getLocationController()` -> `LocationController`
- `getMediaDataController()` -> `MediaDataController`
- `getMemberRequestsController()` -> `MemberRequestsController`
- `getMessagesController()` -> `MessagesController`
- `getMessagesStorage()` -> `MessagesStorage`
- `getNotificationCenter()` -> `NotificationCenter`
- `getNotificationsController()` -> `NotificationsController`
- `getNotificationsSettings()` -> `SharedPreferences`
- `getSecretChatHelper()` -> `SecretChatHelper`
- `getSendMessagesHelper()` -> `SendMessagesHelper`
- `getStatsController()` -> `StatsController`
- `getUserConfig()` -> `UserConfig`

## `org.telegram.messenger.AgentController`
- `addRecentModel(String provider, TLGen_agent_Model model)` -> `void`
- `applySettings(TLGen_agent_Settings settings)` -> `void`
- `connect(String provider, String key, Utilities.Callback<TLRPC.TL_error> done)` -> `void`
- `disconnect(String provider)` -> `void`
- `getEffort()` -> `String`
- `static getInstance(int currentAccount)` -> `AgentController`
- `getProvider(String id)` -> `TLGen_agent_Provider`
- `getRecentModels(String provider)` -> `ArrayList<TLGen_agent_Model>`
- `isAgentBot(long userId)` -> `boolean`
- `isConnected(String provider)` -> `boolean`
- `load()` -> `void`
- `loadModels(String provider, String query, String offset, int limit, Utilities.Callback2<TLGen_agent_Models, TLRPC.TL_error> done)` -> `int`
- `loadProviders()` -> `void`
- `loadSettings()` -> `void`
- `notifyUpdate()` -> `void`
- `setActiveProvider(String provider)` -> `void`
- `setEffort(String effort, Utilities.Callback<TLRPC.TL_error> done)` -> `void`
- `setModel(TLGen_agent_Model model, Utilities.Callback<TLRPC.TL_error> done)` -> `void`

## `org.telegram.messenger.AiTonesController`
- `add(TLGen_AiComposeTone tone)` -> `void`
- `cancel()` -> `void`
- `edit(TLGen_AiComposeTone_aiComposeTone tone)` -> `void`
- `getSavedTonesCount()` -> `int`
- `isLoading()` -> `boolean`
- `load()` -> `void`
- `notifyUpdate()` -> `void`
- `remove(TLGen_AiComposeTone tone)` -> `void`
- `request()` -> `void`
- `unsave(TLGen_AiComposeTone tone)` -> `void`

## `org.telegram.messenger.AndroidUtilities`
- `static HSBtoRGB(float hue, float saturation, float brightness)` -> `int`
- `static RGBtoHSB(int r, int g, int b)` -> `float[]`
- `static addLinks(Spannable text, int mask)` -> `boolean`
- `static addLinks(Spannable text, int mask, boolean internalOnly)` -> `boolean`
- `static addLinks(Spannable text, int mask, boolean internalOnly, boolean removeOldReplacements)` -> `boolean`
- `static addLinksSafe(Spannable text, int mask, boolean internalOnly, boolean removeOldReplacements)` -> `boolean`
- `static addMediaToGallery(String fromPath)` -> `void`
- `static addMediaToGallery(File file)` -> `void`
- `static addToClipboard(CharSequence plain, String html)` -> `boolean`
- `static addToClipboard(CharSequence str)` -> `boolean`
- `static adjustBrightnessColorMatrix(ColorMatrix colorMatrix, float brightness)` -> `void`
- `static adjustHueColorMatrix(ColorMatrix cm, float value)` -> `void`
- `static adjustSaturationColorMatrix(ColorMatrix colorMatrix, float saturation)` -> `void`
- `static allGlobalViews()` -> `List<View>`
- `static allowScreenCapture()` -> `boolean`
- `static appCenterLog(Throwable e)` -> `void`
- `static applyColorMatrix(int argb, ColorMatrix matrix)` -> `int`
- `static applyEdgeToEdgeLayoutParams(WindowManager.LayoutParams windowLayoutParams)` -> `void`
- `static applyPendingOrientationUnlock(Activity activity)` -> `void`
- `static applySpring(Animator anim, double stiffness, double damping)` -> `void`
- `static applySpring(Animator anim, double stiffness, double damping, double mass)` -> `void`
- `static applySpring(Animator anim, double stiffness, double damping, double mass, double initialVelocity)` -> `void`
- `static applySpring(Animator anim, float stiffness, float damping, float mass, long overrideDuration)` -> `void`
- `static bold()` -> `Typeface`
- `static calcAuthKeyHash(byte[] auth_key)` -> `byte[]`
- `static calcBitmapColor(Bitmap bitmap)` -> `int`
- `static calcDrawableColor(Drawable drawable)` -> `int[]`
- `static cancelRunOnUIThread(Runnable runnable)` -> `void`
- `static cascade(float fullAnimationT, float position, float count, float waveLength)` -> `float`
- `static charSequenceContains(CharSequence cs, CharSequence needle)` -> `boolean`
- `static charSequenceIndexOf(CharSequence cs, CharSequence needle, int fromIndex)` -> `int`
- `static charSequenceIndexOf(CharSequence cs, CharSequence needle)` -> `int`
- `static checkAndroidTheme(Context context, boolean open)` -> `void`
- `static checkDisplaySize(Context context, Configuration newConfiguration)` -> `void`
- `static checkHostForPunycode(String url)` -> `boolean`
- `static checkInlinePermissions(Context context)` -> `boolean`
- `static checkPhonePattern(String pattern, String phone)` -> `boolean`
- `static cleanValue(float p_val, float p_limit)` -> `float`
- `static clearDrawableAnimation(View view)` -> `void`
- `static clearPendingOrientationUnlock()` -> `void`
- `static cloneByteBuffer(ByteBuffer original)` -> `ByteBuffer`
- `static compare(int lhs, int rhs)` -> `int`
- `static compare(long lhs, long rhs)` -> `int`
- `static computeDampingRatio(float tension , float friction , float mass)` -> `float`
- `static computePerceivedBrightness(int color)` -> `float`
- `static concat(CharSequence... text)` -> `CharSequence`
- `static copyFile(InputStream sourceFile, File destFile)` -> `boolean`
- `static copyFile(InputStream sourceFile, OutputStream out)` -> `boolean`
- `static copyFile(File sourceFile, File destFile)` -> `boolean`
- `static copyFileSafe(File sourceFile, File destFile)` -> `boolean`
- `static createCalendarEvent(Activity activity, long timestampMillis, String title, String description, boolean allDay)` -> `void`
- `static createEmptyFile(File f)` -> `void`
- `static decodeQuotedPrintable(final byte[] bytes)` -> `byte[]`
- `static distance(float x1, float y1, float x2, float y2)` -> `float`
- `static distanceInfluenceForSnapDuration(float f)` -> `float`
- `static doOnLayout(View view, Runnable runnable)` -> `void`
- `static doOnPreDraw(@NonNull View view, @NonNull Runnable action)` -> `void`
- `static doSafe(Utilities.Callback0Return<Boolean> runnable)` -> `boolean`
- `static doSafe(Utilities.Callback0Return<Boolean> runnable, int timeout)` -> `boolean`
- `static dp(float value)` -> `int`
- `static dp2(float value)` -> `int`
- `static dpf2(float value)` -> `float`
- `static dpr(float value)` -> `int`
- `static dumpStackTrace()` -> `StackTraceElement[]`
- `static ellipsizeCenterEnd(CharSequence str, String query, int availableWidth, TextPaint textPaint, int maxSymbols)` -> `CharSequence`
- `static emptyMotionEvent()` -> `MotionEvent`
- `static enableEdgeToEdge(Activity activity)` -> `void`
- `static enableEdgeToEdge(@NonNull Window window)` -> `void`
- `static endIncomingCall()` -> `void`
- `static escape(String str)` -> `String`
- `static executeOnUIThread(Runnable runnable)` -> `void`
- `static fillStatusBarHeight(Context context, boolean force)` -> `void`
- `static find(List<A> array, Class<B> clazz)` -> `B`
- `static findActivity(Context context)` -> `Activity`
- `static findChildViewUnder(ViewGroup parent, float x, float y)` -> `View`
- `static findClickableView(ViewGroup container, float x, float y)` -> `boolean`
- `static findClickableView(ViewGroup container, float x, float y, View onlyThisView)` -> `boolean`
- `static findDocument(List<TLRPC.Document> array, long id)` -> `TLRPC.Document`
- `static findLast(List<A> array, Class<B> clazz)` -> `B`
- `static findPhoto(List<TLRPC.Photo> array, long id)` -> `TLRPC.Photo`
- `static fixGoogleMapsBug()` -> `void`
- `static fixLocationCoord(double value)` -> `double`
- `static fixedDispatchApplyWindowInsets(@NonNull WindowInsets insets, ViewGroup view)` -> `WindowInsets`
- `static forEachViews(View view, Utilities.Callback<View> consumer)` -> `void`
- `static forEachViews(RecyclerView recyclerView, Utilities.Callback<View> consumer)` -> `void`
- `static formapMapUrl(int account, double lat, double lon, int width, int height, boolean marker, int zoom, int provider)` -> `String`
- `static formatCount(int count)` -> `String`
- `static formatDuration(int duration, boolean isLong)` -> `String`
- `static formatDuration(int duration, boolean isLong, boolean noSecondsIfHours)` -> `String`
- `static formatDuration(int progress, int duration, boolean isLong)` -> `String`
- `static formatDurationNoHours(int duration, boolean isLong)` -> `String`
- `static formatFileSize(long size)` -> `String`
- `static formatFileSize(long size, boolean removeZero, boolean makeShort)` -> `String`
- `static formatFullDuration(int duration)` -> `String`
- `static formatLongDuration(int duration)` -> `String`
- `static formatLongDuration(int progress, int duration)` -> `String`
- `static formatShortDuration(int duration)` -> `String`
- `static formatShortDuration(int progress, int duration)` -> `String`
- `static formatSpannable(CharSequence format, CharSequence... cs)` -> `SpannableStringBuilder`
- `static formatSpannable(CharSequence format, GenericProvider<Integer, String> keysProvider, CharSequence... cs)` -> `SpannableStringBuilder`
- `static formatSpannableSimple(CharSequence format, CharSequence... cs)` -> `SpannableStringBuilder`
- `static formatTimerDurationFast(long seconds, int ms)` -> `String`
- `static formatTimestamp(int duration)` -> `String`
- `static formatVideoDuration(int progress, int duration)` -> `String`
- `static formatVideoDurationFast(int minutes, int seconds)` -> `String`
- `static formatWholeNumber(int v, int dif)` -> `String`
- `static generateFileName(int type, String ext)` -> `String`
- `static generatePicturePath()` -> `File`
- `static generatePicturePath(boolean secretChat, String ext)` -> `File`
- `static generateSearchName(String name, String name2, String q)` -> `CharSequence`
- `static generateVideoPath()` -> `File`
- `static generateVideoPath(boolean secretChat)` -> `File`
- `static getAccountInProduction()` -> `int`
- `static getActivity()` -> `Activity`
- `static getActivity(Context context)` -> `Activity`
- `static getAnimatorDurationScale()` -> `float`
- `static getAverageColor(int color1, int color2)` -> `int`
- `static getBitmapFromRaw(@RawRes int rawRes)` -> `Bitmap`
- `static getBitmapFromSurface(SurfaceView surfaceView, Bitmap surfaceBitmap)` -> `void`
- `static getBitmapFromSurface(SurfaceView surfaceView, Bitmap surfaceBitmap, Runnable done)` -> `void`
- `static getBitmapFromSurface(Surface surface, Bitmap surfaceBitmap)` -> `void`
- `static getBitmapFromWindow(Window window)` -> `Bitmap`
- `static getBitmapShareUri(Bitmap bitmap, String fileName, Bitmap.CompressFormat format)` -> `Uri`
- `static getBuildVersionInfo()` -> `String`
- `static getCacheDir()` -> `File`
- `static getCertificateSHA1Fingerprint()` -> `String`
- `static getCertificateSHA256Fingerprint()` -> `String`
- `static getColorDistance(int color1, int color2)` -> `int`
- `static getCoordinateInParent(ViewGroup parentView, View view)` -> `float[]`
- `static getCurrentKeyboardLanguage()` -> `String[]`
- `static getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs)` -> `String`
- `static getDataDirs()` -> `ArrayList<File>`
- `static getDefaultWindowInsets(WindowInsetsCompat insets, boolean withIme)` -> `Insets`
- `static getDominantColor(Bitmap bitmap)` -> `int`
- `static getHelloWorld()` -> `String`
- `static getHostAuthority(String uri)` -> `String`
- `static getHostAuthority(String uri, boolean removeWWW)` -> `String`
- `static getHostAuthority(Uri uri)` -> `String`
- `static getHostAuthority(Uri uri, boolean removeWWW)` -> `String`
- `static getImageOrientation(InputStream is)` -> `Pair<Integer, Integer>`
- `static getImageOrientation(File file)` -> `Pair<Integer, Integer>`
- `static getImageOrientation(String path)` -> `Pair<Integer, Integer>`
- `static getImageOrientation(ExifInterface exif)` -> `Pair<Integer, Integer>`
- `static getLightNavigationBar(Window window)` -> `boolean`
- `static getLogsDir()` -> `File`
- `static getMinTabletSide()` -> `int`
- `static getMyLayerVersion(int layer)` -> `int`
- `static getOffsetColor(int color1, int color2, float offset, float alpha)` -> `int`
- `static getPath(final Uri uri)` -> `String`
- `static getPatternColor(int color)` -> `int`
- `static getPatternColor(int color, boolean alwaysDark)` -> `int`
- `static getPatternSideColor(int color)` -> `int`
- `static getPeerLayerVersion(int layer)` -> `int`
- `static getPhotoSize()` -> `int`
- `static getPhotoSize(boolean highQuality)` -> `int`
- `static getPixelsInCM(float cm, boolean isX)` -> `float`
- `static getPrefIntOrLong(SharedPreferences preferences, String key, long defaultValue)` -> `long`
- `static getRealScreenSize()` -> `Point`
- `static getRootDirs()` -> `ArrayList<File>`
- `static getRootView(View v)` -> `View`
- `static getScaledBitmap(float w, float h, String path, String streamPath, int streamOffset)` -> `Bitmap`
- `static getShadowHeight()` -> `int`
- `static getSharingDirectory()` -> `File`
- `static getStatusBarHeight(Context context)` -> `int`
- `static getStringBytes(String src)` -> `byte[]`
- `static getSysInfoLong(String path)` -> `Long`
- `static getSysInfoString(String path)` -> `String`
- `static getSystemProperty(String key)` -> `String`
- `static getTabletLeftFragmentSize(final int fullWidth, final int insetLeft, final int insetRight)` -> `int`
- `static getThumbForNameOrMime(String name, String mime, boolean media)` -> `int`
- `static getTrimmedString(CharSequence src)` -> `CharSequence`
- `static getTypeface(String assetPath)` -> `Typeface`
- `static getURIParsePattern()` -> `Pattern`
- `static getVibrator()` -> `Vibrator`
- `static getViewInset(View view)` -> `int`
- `static getViewPositionInParent(View view, ViewGroup parent, float[] pointPosition)` -> `void`
- `static getWallPaperUrl(Object object)` -> `String`
- `static getWallpaperRotation(int angle, boolean iOS)` -> `int`
- `static getWasTablet()` -> `Boolean`
- `static googleVoiceClientService_performAction(Intent intent, boolean isVerified, Bundle options)` -> `void`
- `static gzip(File input, File output)` -> `boolean`
- `static handleProxyIntent(Activity activity, Intent intent, boolean invoked)` -> `boolean`
- `static hasDialogOnTop(BaseFragment fragment)` -> `boolean`
- `static hideKeyboard(View view)` -> `void`
- `static highlightText(CharSequence str, ArrayList<String> query, Theme.ResourcesProvider resourcesProvider)` -> `CharSequence`
- `static highlightText(CharSequence str, String query, Theme.ResourcesProvider resourcesProvider)` -> `CharSequence`
- `static hsvToColor(double h, double s, double v)` -> `int`
- `static hsvToRgb(double h, double s, double v)` -> `int[]`
- `static ilerp(int x, int a, int b)` -> `float`
- `static ilerp(float x, float a, float b)` -> `float`
- `static indexOfIgnoreCase(final String origin, final String searchStr)` -> `int`
- `static intersect1d(int x1, int x2, int y1, int y2)` -> `boolean`
- `static intersect1d(float x1, float x2, float y1, float y2)` -> `boolean`
- `static intersect1dInclusive(int x1, int x2, int y1, int y2)` -> `boolean`
- `static isAccessibilityScreenReaderEnabled()` -> `boolean`
- `static isAccessibilityTouchExplorationEnabled()` -> `boolean`
- `static isActivityRunning(Activity activity)` -> `boolean`
- `static isAirplaneModeOn()` -> `boolean`
- `static isBannedForever(TLRPC.TL_chatBannedRights rights)` -> `boolean`
- `static isContextSafe(Context context)` -> `boolean`
- `static isDarkColor(int color)` -> `boolean`
- `static isDownloadsDocument(Uri uri)` -> `boolean`
- `static isENOSPC(Exception e)` -> `boolean`
- `static isEROFS(Exception e)` -> `boolean`
- `static isExternalStorageDocument(Uri uri)` -> `boolean`
- `static isFilNotFoundException(Throwable e)` -> `boolean`
- `static isFold()` -> `boolean`
- `static isHonor()` -> `boolean`
- `static isInAirplaneMode(Context context)` -> `boolean`
- `static isInPictureInPictureMode(Activity activity)` -> `boolean`
- `static isInternalUri(Uri uri)` -> `boolean`
- `static isInternalUri(int fd)` -> `boolean`
- `static isKeyguardSecure()` -> `boolean`
- `static isMapsInstalled(BaseFragment fragment)` -> `boolean`
- `static isMediaDocument(Uri uri)` -> `boolean`
- `static isNumeric(String str)` -> `boolean`
- `static isProxyLink(Uri data)` -> `boolean`
- `static isPunctuationCharacter(char ch)` -> `boolean`
- `static isRTL(CharSequence text)` -> `boolean`
- `static isSafeToShow(Context context)` -> `boolean`
- `static isSimAvailable()` -> `boolean`
- `static isSmallScreen()` -> `boolean`
- `static isSmallTablet()` -> `boolean`
- `static isTablet()` -> `boolean`
- `static isTabletForce()` -> `boolean`
- `static isTabletInternal()` -> `boolean`
- `static isValidWallChar(char ch)` -> `boolean`
- `static isWaitingForCall()` -> `boolean`
- `static isWaitingForSms()` -> `boolean`
- `static isWhitespace(char c)` -> `boolean`
- `static isWifiEnabled(Context context)` -> `boolean`
- `static lerp(int a, int b, float f)` -> `int`
- `static lerp(float a, float b, float f)` -> `float`
- `static lerp(float a, float b, float c, float f)` -> `float`
- `static lerp(float a, float b, float c, float middle, float f)` -> `float`
- `static lerp(boolean a, boolean b, float f)` -> `float`
- `static lerp(double a, double b, float f)` -> `double`
- `static lerp(float[] ab, float f)` -> `float`
- `static lerp(Rect a, RectF b, float f, RectF to)` -> `void`
- `static lerp(RectF a, Rect b, float f, RectF to)` -> `void`
- `static lerp(RectF a, RectF b, float f, RectF to)` -> `void`
- `static lerp(Rect a, Rect b, float f, Rect to)` -> `void`
- `static lerp(int[] a, int[] b, float f, int[] to)` -> `void`
- `static lerp(float[] a, float[] b, float f, float[] to)` -> `void`
- `static lerp(Matrix a, Matrix b, float t, Matrix to)` -> `void`
- `static lerp3(float atMinusOne, float atZero, float atPlusOne, float t)` -> `float`
- `static lerpAngle(float a, float b, float f)` -> `float`
- `static lerpCentered(RectF a, RectF b, float f, RectF to)` -> `void`
- `static lerpCentered(Rect a, Rect b, float f, Rect to)` -> `void`
- `static lerpColor(int a, int b, float t)` -> `int`
- `static lerpColor3(int atMinusOne, int atZero, int atPlusOne, float t)` -> `int`
- `static loadVCardFromStream(Uri uri, int currentAccount, boolean asset, ArrayList<VcardItem> items, String name)` -> `ArrayList<TLGen_User>`
- `static lockOrientation(Activity activity)` -> `void`
- `static lockOrientation(Activity activity, int orientation)` -> `void`
- `static logFlagSecure()` -> `void`
- `static makeAccessibilityAnnouncement(CharSequence what)` -> `void`
- `static makeClickable(CharSequence str, int type, Runnable runnable, Theme.ResourcesProvider resourcesProvider)` -> `SpannableStringBuilder`
- `static makeClickable(CharSequence str, Runnable runnable)` -> `SpannableStringBuilder`
- `static makeGlobalBlurBitmap(Utilities.Callback<Bitmap> onBitmapDone, float amount)` -> `void`
- `static makeGlobalBlurBitmap(Utilities.Callback<Bitmap> onBitmapDone, float downscale, int amount, View forView, List<View> exclude)` -> `void`
- `static multiplyAlphaComponent(int color, float k)` -> `int`
- `static multiplyBrightnessColorMatrix(ColorMatrix colorMatrix, float v)` -> `void`
- `static needShowPasscode()` -> `boolean`
- `static needShowPasscode(boolean reset)` -> `boolean`
- `static normalizeTimePart(StringBuilder stringBuilder, int time)` -> `void`
- `static normalizeTimePart(StringBuilder stringBuilder, long time)` -> `void`
- `static notifyDataSetChanged(RecyclerView listView)` -> `void`
- `static obtainLoginPhoneCall(String pattern)` -> `String`
- `static openDocument(MessageObject message, Activity activity, BaseFragment parentFragment)` -> `void`
- `static openForView(File f, String fileName, String mimeType, final Activity activity, Theme.ResourcesProvider resourcesProvider, boolean restrict)` -> `boolean`
- `static openForView(MessageObject message, Activity activity, Theme.ResourcesProvider resourcesProvider, boolean restrict)` -> `boolean`
- `static openForView(TLRPC.Document document, boolean forceCache, Activity activity)` -> `boolean`
- `static openForView(TLObject media, Activity activity)` -> `boolean`
- `static openSharing(BaseFragment fragment, String url)` -> `void`
- `static pack(int a, int b)` -> `long`
- `static premiumText(String str, Runnable runnable)` -> `SpannableStringBuilder`
- `static printLayoutRequestedChain(View view)` -> `void`
- `static printStackTrace(String tag)` -> `void`
- `static printStackTrace(StackTraceElement[] elements, String tag)` -> `void`
- `static quietSleep(long millis)` -> `void`
- `static randomOf(ArrayList<T> array)` -> `T`
- `static readRes(int rawRes)` -> `String`
- `static readRes(File path)` -> `String`
- `static readRes(File path, int rawRes)` -> `String`
- `static recycleBitmap(Bitmap image)` -> `void`
- `static recycleBitmaps(List<Bitmap> bitmapToRecycle)` -> `void`
- `static removeAdjustResize(Activity activity, int classGuid)` -> `void`
- `static removeAltFocusable(Activity activity, int classGuid)` -> `void`
- `static removeDiacritics(String str)` -> `String`
- `static removeFromParent(View child)` -> `void`
- `static removeRTL(String str)` -> `String`
- `static removeSpans(CharSequence text, Class spanClass)` -> `CharSequence`
- `static replaceArrows(CharSequence text, boolean link)` -> `CharSequence`
- `static replaceArrows(CharSequence text, boolean link, float translateX, float translateY)` -> `CharSequence`
- `static replaceArrows(CharSequence text, boolean link, float translateX, float translateY, float scale)` -> `CharSequence`
- `static replaceArrows(CharSequence text, boolean link, float translateX, float translateY, float scale, @DrawableRes int icon)` -> `CharSequence`
- `static replaceCharSequence(String what, CharSequence from, CharSequence obj)` -> `SpannableStringBuilder`
- `static replaceLinks(String str, Theme.ResourcesProvider resourcesProvider)` -> `SpannableStringBuilder`
- `static replaceLinks(String str, Theme.ResourcesProvider resourcesProvider, Runnable onLinkClick)` -> `SpannableStringBuilder`
- `static replaceMultipleCharSequence(String what, CharSequence from, CharSequence obj)` -> `CharSequence`
- `static replaceMultipleTags(String str, Runnable ...runnables)` -> `SpannableStringBuilder`
- `static replaceNewLines(CharSequence original)` -> `CharSequence`
- `static replaceSingleLink(String str, int color)` -> `SpannableStringBuilder`
- `static replaceSingleLink(String str, int color, Runnable onClick)` -> `SpannableStringBuilder`
- `static replaceSingleLinkBold(String str, int color)` -> `SpannableStringBuilder`
- `static replaceSingleLinkBold(String str, int color, Runnable onClick)` -> `SpannableStringBuilder`
- `static replaceSingleLinkBoldKey(String str, int colorKey, Theme.ResourcesProvider resourcesProvider, Runnable onClick)` -> `SpannableStringBuilder`
- `static replaceSingleLinkKey(String str, int colorKey, Theme.ResourcesProvider resourcesProvider, Runnable onClick)` -> `SpannableStringBuilder`
- `static replaceSingleTag(String str, Runnable runnable)` -> `SpannableStringBuilder`
- `static replaceSingleTag(String str, int colorKey, int type, Runnable runnable)` -> `SpannableStringBuilder`
- `static replaceSingleTag(String str, int colorKey, int type, Runnable runnable, Theme.ResourcesProvider resourcesProvider)` -> `SpannableStringBuilder`
- `static replaceTags(String str)` -> `SpannableStringBuilder`
- `static replaceTags(String str, int flag, Object... args)` -> `SpannableStringBuilder`
- `static replaceTags(CharSequence cs)` -> `CharSequence`
- `static replaceTags(SpannableStringBuilder stringBuilder)` -> `SpannableStringBuilder`
- `static replaceTwoNewLinesToOne(CharSequence original)` -> `CharSequence`
- `static requestAdjustNothing(Activity activity, int classGuid)` -> `void`
- `static requestAdjustResize(Activity activity, int classGuid)` -> `void`
- `static requestAdjustResize(Window window, int classGuid)` -> `void`
- `static requestAltFocusable(Activity activity, int classGuid)` -> `void`
- `static resetPictureInPictureParams(Activity activity)` -> `void`
- `static resetTabletFlag()` -> `void`
- `static resetWasTabletFlag()` -> `void`
- `static rgbToHsv(int color)` -> `double[]`
- `static rgbToHsv(int r, int g, int b)` -> `double[]`
- `static roundPercents(float[] percents, int[] output)` -> `int[]`
- `static roundPlayingMessageSize(boolean withSidemenu, boolean compact)` -> `int`
- `static runOnUIThread(Runnable runnable)` -> `void`
- `static runOnUIThread(Runnable runnable, long delay)` -> `void`
- `static scaleRect(RectF rect, float scale)` -> `void`
- `static scaleRect(RectF rect, float scale, float px, float py)` -> `void`
- `static scrollToFragmentRow(INavigationLayout parentLayout, String rowName)` -> `void`
- `static setAdjustResizeToNothing(Activity activity, int classGuid)` -> `void`
- `static setEnabled(View view, boolean enabled)` -> `void`
- `static setLightNavigationBar(Dialog dialog, boolean enable)` -> `void`
- `static setLightNavigationBar(Activity activity, boolean enable)` -> `void`
- `static setLightNavigationBar(View view, boolean enable)` -> `void`
- `static setLightStatusBar(Activity activity, boolean enable)` -> `void`
- `static setLightStatusBar(Dialog dialog, boolean enable)` -> `void`
- `static setLightStatusBar(Window window, boolean enable)` -> `void`
- `static setLightStatusBar(View view, boolean enable)` -> `void`
- `static setMyLayerVersion(int layer, int version)` -> `int`
- `static setPeerLayerVersion(int layer, int version)` -> `int`
- `static setPictureInPictureParams(Activity activity, PictureInPictureParams params)` -> `void`
- `static setPreferredMaxRefreshRate(Window window)` -> `void`
- `static setPreferredMaxRefreshRate(Window window, float rate)` -> `void`
- `static setPreferredMaxRefreshRate(WindowManager wm, View windowView, WindowManager.LayoutParams params)` -> `void`
- `static setRectD(RectF rect, float cx, float cy, float d)` -> `void`
- `static setRectR(RectF rect, float cx, float cy, float r)` -> `void`
- `static setRectToRect(Matrix matrix, RectF src, RectF dst, int rotation, int invert, boolean translate)` -> `void`
- `static setViewLayoutMargins(View v, int l, int t, int r, int b)` -> `void`
- `static setWaitingForCall(boolean value)` -> `void`
- `static setWaitingForSms(boolean value)` -> `void`
- `static shakeView(final View view)` -> `void`
- `static shakeViewSpring(View view)` -> `void`
- `static shakeViewSpring(View view, float shiftDp)` -> `void`
- `static shakeViewSpring(View view, Runnable endCallback)` -> `void`
- `static shakeViewSpring(View view, float shiftDp, Runnable endCallback)` -> `void`
- `static shouldEnableAnimation()` -> `boolean`
- `static shouldShowClipboardToast()` -> `boolean`
- `static shouldShowUrlInAlert(String url)` -> `boolean`
- `static showKeyboard(View view)` -> `boolean`
- `static showProxyAlert(Activity activity, final ProxySettings settings)` -> `void`
- `static superTrim(CharSequence text)` -> `CharSequence`
- `static toIntArray(List<Integer> integers)` -> `int[]`
- `static translitSafe(String str)` -> `String`
- `static trim(CharSequence text, int[] newStart)` -> `CharSequence`
- `static unlockOrientation(Activity activity)` -> `void`
- `static unpackA(long packed)` -> `int`
- `static unpackB(long packed)` -> `int`
- `static updateVisibleRow(RecyclerListView listView, int position)` -> `void`
- `static updateVisibleRows(RecyclerListView listView)` -> `void`
- `static vibrate(View view)` -> `void`
- `static vibrateCursor(View view)` -> `void`

## `org.telegram.messenger.AndroidUtilities$LinkMovementMethodMy`
- `onTouchEvent(TextView widget, Spannable buffer, MotionEvent event)` -> `boolean`

## `org.telegram.messenger.AndroidUtilities$VcardItem`
- `getRawType(boolean first)` -> `String`
- `getRawValue()` -> `String[]`
- `getType()` -> `String`
- `getValue(boolean format)` -> `String`

## `org.telegram.messenger.AppGlobalConfig`
- `apply(SharedPreferences.Editor editor, TLGen_JSONValue_jsonObject object)` -> `boolean`
- `dispatchChanges()` -> `void`
- `static getInstance(int num)` -> `AppGlobalConfig`
- `load(SharedPreferences preferences)` -> `void`
- `static resaleFilterMode(ConfigString key)` -> `String`

## `org.telegram.messenger.AppStartReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.ApplicationLoader`
- `addItemOptions(ItemOptions itemOptions)` -> `void`
- `static appCenterLog(Throwable e)` -> `void`
- `appCenterLogInternal(Throwable e)` -> `void`
- `attachBaseContext(Context base)` -> `void`
- `cancelDownloadingUpdate()` -> `void`
- `checkApkInstallPermissions(final Context context)` -> `boolean`
- `static checkForUpdates()` -> `void`
- `checkForUpdatesInternal()` -> `void`
- `checkRequestPermissionResult(int requestCode, String[] permissions, int[] grantResults)` -> `boolean`
- `checkUpdate(boolean force, Runnable whenDone)` -> `void`
- `consumePush(int account, JSONObject json)` -> `boolean`
- `downloadUpdate()` -> `void`
- `static getApplicationId()` -> `String`
- `static getAutodownloadNetworkType()` -> `int`
- `static getCurrentNetworkType()` -> `int`
- `getDownloadedUpdateFile()` -> `File`
- `getDownloadingUpdateProgress()` -> `float`
- `static getFilesDirFixed()` -> `File`
- `static getFilesDirFixed(String child)` -> `File`
- `static getLocationServiceProvider()` -> `ILocationServiceProvider`
- `static getMapsProvider()` -> `IMapsProvider`
- `static getPushProvider()` -> `PushListenerController.IPushListenerServiceProvider`
- `getResources()` -> `android.content.res.Resources`
- `getUpdate()` -> `BetaUpdate`
- `isAndroidTestEnv()` -> `boolean`
- `static isAndroidTestEnvironment()` -> `boolean`
- `isBeta()` -> `boolean`
- `static isBetaBuild()` -> `boolean`
- `static isConnectedOrConnectingToWiFi()` -> `boolean`
- `static isConnectedToWiFi()` -> `boolean`
- `static isConnectionSlow()` -> `boolean`
- `isCustomUpdate()` -> `boolean`
- `isDownloadingUpdate()` -> `boolean`
- `isHuaweiBuild()` -> `boolean`
- `static isHuaweiStoreBuild()` -> `boolean`
- `static isNetworkOnline()` -> `boolean`
- `static isNetworkOnlineFast()` -> `boolean`
- `static isNetworkOnlineRealtime()` -> `boolean`
- `static isRoaming()` -> `boolean`
- `isStandalone()` -> `boolean`
- `static isStandaloneBuild()` -> `boolean`
- `static logDualCamera(boolean success, boolean vendor)` -> `void`
- `logDualCameraInternal(boolean success, boolean vendor)` -> `void`
- `onConfigurationChanged(Configuration newConfig)` -> `void`
- `onCreate()` -> `void`
- `onCreateLocationServiceProvider()` -> `ILocationServiceProvider`
- `onCreateMapsProvider()` -> `IMapsProvider`
- `onCreatePushProvider()` -> `PushListenerController.IPushListenerServiceProvider`
- `onGetApplicationId()` -> `String`
- `onPause()` -> `boolean`
- `onResume()` -> `void`
- `onSuggestionClick(String suggestion)` -> `boolean`
- `onSuggestionFill(String suggestion, CharSequence[] output, boolean[] closeable)` -> `boolean`
- `openApkInstall(Activity activity, TLRPC.Document document)` -> `boolean`
- `openSettings(int n)` -> `BaseFragment`
- `static postInitApplication()` -> `void`
- `processUpdate(int currentAccount, TLGen_Update update)` -> `void`
- `showCustomUpdateAppPopup(Context context, BetaUpdate update, int account)` -> `boolean`
- `showUpdateAppPopup(Context context, TLGen_help_AppUpdate_appUpdate update, int account)` -> `boolean`
- `static startAppCenter(Activity context)` -> `void`
- `startAppCenterInternal(Activity context)` -> `void`
- `static startPushService()` -> `void`
- `takeUpdateLayout(Activity activity, ViewGroup sideMenuContainer)` -> `IUpdateLayout`

## `org.telegram.messenger.AutoDeleteMediaTask`
- `static lockFile(File file)` -> `void`
- `static lockFile(String file)` -> `void`
- `static run()` -> `void`
- `static unlockFile(File file)` -> `void`
- `static unlockFile(String file)` -> `void`

## `org.telegram.messenger.AutoMessageHeardReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.BackupAgent`
- `onCreate()` -> `void`
- `static requestBackup()` -> `void`

## `org.telegram.messenger.BaseController`
- `getAccountInstance()` -> `AccountInstance`
- `getAppGlobalConfig()` -> `AppGlobalConfig`
- `getColorPalette()` -> `PersistColorPalette`
- `getConnectionsManager()` -> `ConnectionsManager`
- `getContactsController()` -> `ContactsController`
- `getDownloadController()` -> `DownloadController`
- `getFileLoader()` -> `FileLoader`
- `getFileRefController()` -> `FileRefController`
- `getLocationController()` -> `LocationController`
- `getMediaDataController()` -> `MediaDataController`
- `getMemberRequestsController()` -> `MemberRequestsController`
- `getMessagesController()` -> `MessagesController`
- `getMessagesStorage()` -> `MessagesStorage`
- `getNotificationCenter()` -> `NotificationCenter`
- `getNotificationsController()` -> `NotificationsController`
- `getSecretChatHelper()` -> `SecretChatHelper`
- `getSendMessagesHelper()` -> `SendMessagesHelper`
- `getStatsController()` -> `StatsController`
- `getUserConfig()` -> `UserConfig`

## `org.telegram.messenger.BetaUpdate`
- `higherThan(BetaUpdate update)` -> `boolean`

## `org.telegram.messenger.BillingController`
- `addResultListener(String productId, Consumer<BillingResult> listener)` -> `void`
- `consumeGiftPurchase(Purchase purchase, TLGen_InputStorePaymentPurpose purpose, Runnable onDone)` -> `void`
- `formatCurrency(long amount, String currency)` -> `String`
- `formatCurrency(long amount, String currency, int exp)` -> `String`
- `formatCurrency(long amount, String currency, int exp, boolean rounded)` -> `String`
- `getCurrencyExp(String currency)` -> `int`
- `static getInstance()` -> `BillingController`
- `getLastPremiumToken()` -> `String`
- `getLastPremiumTransaction()` -> `String`
- `static getResponseCodeString(int code)` -> `String`
- `isReady()` -> `boolean`
- `launchBillingFlow(Activity activity, AccountInstance accountInstance, TLGen_InputStorePaymentPurpose paymentPurpose, List<BillingFlowParams.ProductDetailsParams> productDetails)` -> `void`
- `launchBillingFlow(Activity activity, AccountInstance accountInstance, TLGen_InputStorePaymentPurpose paymentPurpose, List<BillingFlowParams.ProductDetailsParams> productDetails, BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams, boolean checkedConsume)` -> `void`
- `onBillingServiceDisconnected()` -> `void`
- `onBillingSetupFinished(@NonNull BillingResult setupBillingResult)` -> `void`
- `onPurchasesUpdated(@NonNull BillingResult billing, @Nullable List<Purchase> list)` -> `void`
- `onPurchasesUpdatedInternal(@NonNull BillingResult billing, @Nullable List<Purchase> list, @Nullable Runnable onDone)` -> `void`
- `queryProductDetails(List<QueryProductDetailsParams.Product> products, ProductDetailsResponseListenerLegacy responseListener)` -> `void`
- `queryPurchases(String productType, PurchasesResponseListener responseListener)` -> `void`
- `setOnCanceled(Runnable onCanceled)` -> `void`
- `startConnection()` -> `void`
- `startManageSubscription(Context ctx, String productId)` -> `boolean`
- `whenSetuped(Runnable listener)` -> `void`

## `org.telegram.messenger.BirthdayController`
- `check()` -> `void`
- `contains()` -> `boolean`
- `contains(long dialogId)` -> `boolean`
- `static getInstance(int num)` -> `BirthdayController`
- `getState()` -> `BirthdayState`
- `hide()` -> `void`
- `isToday(long userId)` -> `boolean`
- `static isToday(TLGen_UserFull userFull)` -> `boolean`
- `static isToday(TLGen_Birthday birthday)` -> `boolean`

## `org.telegram.messenger.BirthdayController$BirthdayState`
- `contains(long did)` -> `boolean`
- `static from(TLGen_contacts_ContactBirthdays tl)` -> `BirthdayState`
- `isTodayEmpty()` -> `boolean`

## `org.telegram.messenger.BirthdayController$TL_birthdays`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_birthdays`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.messenger.Bitmaps`
- `static createBitmap(int width, int height, Bitmap.Config config)` -> `Bitmap`

## `org.telegram.messenger.BotForumHelper`
- `static applyTypingAnimationSpan(CharSequence text)` -> `CharSequence`
- `beforeSendingFinalRequest(TLMethod<?> req, MessageObject msg, Runnable send)` -> `boolean`
- `beforeSendingFinalRequest(TLMethod<?> req, List<MessageObject> messages, Runnable send)` -> `boolean`
- `static getInstance(final int num)` -> `BotForumHelper`
- `getStreamingSendButtonState(long userId, int topicId)` -> `SteamingSendButtonState`
- `hasBotForumDrafts(long userId, int topicId)` -> `boolean`
- `static isBotForum(int currentAccount, long dialogId)` -> `boolean`
- `isStreamingTopic(long dialogId, long topicId)` -> `boolean`
- `onBotForumDraftCheckNewMessages(long userId, int topicId, int messageId, String message)` -> `MessageObject`
- `onBotForumDraftUpdate(long userId, int topicId, TLGen_SendMessageAction_sendMessageTextDraftAction action)` -> `void`
- `onBotForumDraftUpdate(long userId, int topicId, TLGen_SendMessageAction_sendMessageRichMessageDraftAction action)` -> `void`
- `removeAllMarkedAsRemovedMessages(long userId, int topicId)` -> `void`
- `saveIsStreamingTopic(long dialogId, long topicId, boolean isStreaming)` -> `void`
- `stopStreaming(long userId, long topicId)` -> `void`

## `org.telegram.messenger.BotForumHelper$BotDraftAnimationsPool`
- `getAnimator(long dialogId, int messageId, boolean allowCreate)` -> `MultiLayoutTypingAnimator`
- `removeAnimator(long dialogId, int messageId)` -> `void`

## `org.telegram.messenger.BotForumHelper$DialogTopicIdKeyMap`
- `get(long dialogId, long topicId)` -> `LongSparseArray<T>`
- `get(long dialogId, long topicId, long messageId)` -> `T`
- `put(long dialogId, long topicId, long messageId, T value)` -> `T`
- `remove(long dialogId, long topicId, long messageId)` -> `T`
- `removeAll(long dialogId, long topicId)` -> `LongSparseArray<T>`

## `org.telegram.messenger.BotGuardHelper`
- `closeGuardBotWebApp(long dialogId, long queryId, TLGen_JoinChatBotResult result)` -> `void`
- `static getInstance(final int num)` -> `BotGuardHelper`
- `openGuardBotWebApp(long dialogId, long guardBotId, long queryId)` -> `void`

## `org.telegram.messenger.BotInlineKeyboard$Builder`
- `addBotKeyboard(TLRPC.TL_replyInlineMarkup replyInlineMarkup)` -> `void`
- `addContinueThreadKeyboard()` -> `void`
- `addGiftOfferKeyboard()` -> `void`
- `addKeyboardSource(Source source)` -> `void`
- `addSeparator()` -> `void`
- `addSharingOfferKeyboard()` -> `void`
- `addSuggestionKeyboard()` -> `void`
- `build()` -> `Source`
- `isEmpty()` -> `boolean`
- `isNotEmpty()` -> `boolean`

## `org.telegram.messenger.BotInlineKeyboard$Button`
- `getIconEmoji()` -> `long`
- `getIconRes()` -> `int`

## `org.telegram.messenger.BotInlineKeyboard$KeyboardSourceArray`
- `getButton(int row, int column)` -> `Button`
- `getColumnsCount(int row)` -> `int`
- `getRowsCount()` -> `int`
- `hasSeparator(int row)` -> `boolean`

## `org.telegram.messenger.BotInlineKeyboard$Source`
- `isEmpty()` -> `default boolean`

## `org.telegram.messenger.BotWebViewVibrationEffect`
- `getVibrationEffectForOreo()` -> `VibrationEffect`
- `vibrate()` -> `void`

## `org.telegram.messenger.BringAppForegroundService`
- `onHandleIntent(Intent intent)` -> `void`

## `org.telegram.messenger.BuildVars`
- `static getSmsHash()` -> `String`
- `static isBetaApp()` -> `boolean`
- `static isHuaweiStoreApp()` -> `boolean`
- `static useInvoiceBilling()` -> `boolean`

## `org.telegram.messenger.CacheByChatsController`
- `static getDaysInSeconds(int keepMedia)` -> `long`
- `static getDefault(int type)` -> `int`
- `getKeepMedia(int type)` -> `int`
- `getKeepMediaExceptions(int type)` -> `ArrayList<KeepMediaException>`
- `getKeepMediaExceptionsByDialogs()` -> `LongSparseArray<KeepMediaException>`
- `static getKeepMediaString(int keepMedia)` -> `String`
- `lookupFiles(ArrayList<? extends KeepMediaFile> keepMediaFiles)` -> `void`
- `saveKeepMediaExceptions(int type, ArrayList<KeepMediaException> exceptions)` -> `void`
- `setKeepMedia(int type, int keepMedia)` -> `void`

## `org.telegram.messenger.CacheFetcher`
- `emitLocal(Args arguments)` -> `boolean`
- `fetch(int currentAccount, Args arguments, Utilities.Callback<R> onResult)` -> `void`
- `forceRequest(int currentAccount, Args args)` -> `void`
- `getLocal(int currentAccount, Args arguments, Utilities.Callback2<Long, R> onResult)` -> `void`
- `getRemote(int currentAccount, Args arguments, long hash, Utilities.Callback4<Boolean, R, Long, Boolean> onResult)` -> `void`
- `getSavedLastTimeRequested(int hashCode)` -> `long`
- `saveLastTimeRequested()` -> `boolean`
- `setLocal(int currentAccount, Args arguments, R data, long hash)` -> `void`
- `setSavedLastTimeRequested(int hashCode, long time)` -> `void`
- `useCache(Args arguments)` -> `boolean`

## `org.telegram.messenger.CaptchaController`
- `static request(int currentAccount, int requestToken, int generation, String action, String key_id)` -> `void`

## `org.telegram.messenger.ChannelBoostsController`
- `applyBoost(long dialogId, int slot, Utilities.Callback<TLGen_premium_MyBoosts> onDone, Utilities.Callback<TLRPC.TL_error> onError)` -> `void`
- `getBoostsStats(long dialogId, Utilities.Callback<TLGen_premium_BoostsStatus> consumer)` -> `void`
- `userCanBoostChannel(long dialogId, TLGen_premium_BoostsStatus boostsStatus, Utilities.Callback<CanApplyBoost> consumer)` -> `void`

## `org.telegram.messenger.ChannelBoostsController$CanApplyBoost`
- `copy()` -> `CanApplyBoost`
- `setMyBoosts(TLGen_premium_MyBoosts myBoosts)` -> `void`

## `org.telegram.messenger.CharacterCompat`
- `static highSurrogate(int codePoint)` -> `char`
- `static lowSurrogate(int codePoint)` -> `char`

## `org.telegram.messenger.ChatMessageSharedResources`
- `getAvatarLiveLocation()` -> `Drawable`
- `getRedLocationIcon()` -> `Drawable`

## `org.telegram.messenger.ChatMessagesMetadataController`
- `checkMessages(ChatActivity.ChatActivityAdapter chatAdapter, int maxAdapterPosition, int minAdapterPosition, long currentTime)` -> `void`
- `loadExtendedMediaForMessages(long dialogId, ArrayList<MessageObject> visibleObjects)` -> `void`
- `loadReactionsForMessages(long dialogId, ArrayList<MessageObject> visibleObjects)` -> `void`
- `onFragmentDestroy()` -> `void`

## `org.telegram.messenger.ChatObject`
- `static areTabsEnabled(TLGen_Chat chat)` -> `boolean`
- `static canAddAdmins(TLGen_Chat chat)` -> `boolean`
- `static canAddBotsToChat(TLGen_Chat chat)` -> `boolean`
- `static canAddChatToCommunity(TLGen_Chat community)` -> `boolean`
- `static canAddUsers(TLGen_Chat chat)` -> `boolean`
- `static canBlockUsers(TLGen_Chat chat)` -> `boolean`
- `static canChangeChatInfo(TLGen_Chat chat)` -> `boolean`
- `static canCreateTopic(TLGen_Chat chat)` -> `boolean`
- `static canDeleteTopic(int currentAccount, TLGen_Chat chat, long topicId)` -> `boolean`
- `static canDeleteTopic(int currentAccount, TLGen_Chat chat, TLRPC.TL_forumTopic topic)` -> `boolean`
- `static canManageCalls(TLGen_Chat chat)` -> `boolean`
- `static canManageMonoForum(int currentAccount, long dialogId)` -> `boolean`
- `static canManageMonoForum(int currentAccount, TLGen_Chat chat)` -> `boolean`
- `static canManageMyTag(TLGen_Chat chat)` -> `boolean`
- `static canManageTags(TLGen_Chat chat)` -> `boolean`
- `static canManageTopic(int currentAccount, TLGen_Chat chat, TLRPC.TL_forumTopic topic)` -> `boolean`
- `static canManageTopic(int currentAccount, TLGen_Chat chat, long topicId)` -> `boolean`
- `static canManageTopics(TLGen_Chat chat)` -> `boolean`
- `static canPinMessages(TLGen_Chat chat)` -> `boolean`
- `static canPost(TLGen_Chat chat)` -> `boolean`
- `static canRemoveBotFromCommunity(TLGen_User user, TLGen_Chat community)` -> `boolean`
- `static canRemoveChatFromCommunity(TLGen_Chat chat, TLGen_Chat community)` -> `boolean`
- `static canSendAnyMedia(TLGen_Chat currentChat)` -> `boolean`
- `static canSendAsPeers(TLGen_Chat chat)` -> `boolean`
- `static canSendDocument(TLGen_Chat chat)` -> `boolean`
- `static canSendEmbed(TLGen_Chat chat)` -> `boolean`
- `static canSendMessages(TLGen_Chat chat)` -> `boolean`
- `static canSendMusic(TLGen_Chat chat)` -> `boolean`
- `static canSendPhoto(TLGen_Chat chat)` -> `boolean`
- `static canSendPlain(TLGen_Chat chat)` -> `boolean`
- `static canSendPolls(TLGen_Chat chat)` -> `boolean`
- `static canSendRoundVideo(TLGen_Chat chat)` -> `boolean`
- `static canSendStickers(TLGen_Chat chat)` -> `boolean`
- `static canSendVideo(TLGen_Chat chat)` -> `boolean`
- `static canSendVoice(TLGen_Chat chat)` -> `boolean`
- `static canUserDoAction(TLGen_Chat chat, TLRPC.ChannelParticipant participant, int action)` -> `boolean`
- `static canUserDoAction(TLGen_Chat chat, int action)` -> `boolean`
- `static canUserDoAdminAction(TLRPC.TL_chatAdminRights admin_rights, int action)` -> `boolean`
- `static canUserDoAdminAction(TLGen_Chat chat, int action)` -> `boolean`
- `static canUserDoChannelDirectAdminAction(int currentAccount, long dialogId, int action)` -> `boolean`
- `static canUserDoChannelDirectAdminAction(int currentAccount, TLGen_Chat chat, int action)` -> `boolean`
- `static canWriteToChat(TLGen_Chat chat)` -> `boolean`
- `static getAllowedSendString(TLGen_Chat chat)` -> `String`
- `static getBannedRightsString(TLRPC.TL_chatBannedRights bannedRights)` -> `String`
- `static getColorId(TLGen_Chat chat)` -> `int`
- `static getEmojiId(TLGen_Chat chat)` -> `long`
- `static getOnlyProfileEmojiId(TLGen_Chat chat)` -> `long`
- `static getParticipantVolume(TLGen_GroupCallParticipant participant)` -> `int`
- `static getPeerColorForAvatar(int currentAccount, TLGen_Chat chat)` -> `MessagesController.PeerColor`
- `static getPhoto(TLGen_Chat chat)` -> `TLRPC.ChatPhoto`
- `static getProfileCollectibleId(TLGen_Chat chat)` -> `long`
- `static getProfileColorId(TLGen_Chat chat)` -> `int`
- `static getProfileEmojiId(TLGen_Chat chat)` -> `long`
- `static getPublicUsername(TLGen_Chat chat)` -> `String`
- `static getPublicUsername(TLGen_Chat chat, boolean editable)` -> `String`
- `static getRequirementToContact(TLGen_Chat chat)` -> `TLGen_RequirementToContact`
- `static getRestrictedErrorText(TLGen_Chat chat, int action)` -> `String`
- `static getSendAsPeerId(TLGen_Chat chat, TLGen_ChatFull chatFull)` -> `long`
- `static getSendAsPeerId(TLGen_Chat chat, TLGen_ChatFull chatFull, boolean invertChannel)` -> `long`
- `static hasAdminRights(TLGen_Chat chat)` -> `boolean`
- `static hasPhoto(TLGen_Chat chat)` -> `boolean`
- `static hasPublicLink(TLGen_Chat chat, String username)` -> `boolean`
- `static hasStories(TLGen_Chat chat)` -> `boolean`
- `static isActionBanned(TLGen_Chat chat, int action)` -> `boolean`
- `static isActionBannedByDefault(TLGen_Chat chat, int action)` -> `boolean`
- `static isBoostSupported(TLGen_Chat chat)` -> `boolean`
- `static isBoosted(TLGen_ChatFull chatFull)` -> `boolean`
- `static isCanWriteToChannel(long chatId, int currentAccount)` -> `boolean`
- `static isChannel(TLGen_Chat chat)` -> `boolean`
- `static isChannel(long chatId, int currentAccount)` -> `boolean`
- `static isChannelAndNotMegaGroup(TLGen_Chat chat)` -> `boolean`
- `static isChannelAndNotMegaGroup(long chatId, int currentAccount)` -> `boolean`
- `static isChannelOrGiga(TLGen_Chat chat)` -> `boolean`
- `static isChatCollapsedInCommunity(LongSparseArray<TLGen_Chat> chats, TLGen_Chat chat)` -> `boolean`
- `static isChatCollapsedInCommunity(int currentAccount, TLGen_Chat chat)` -> `boolean`
- `static isCollapsedInCommunity(int currentAccount, long dialogId)` -> `boolean`
- `static isCommunity(TLGen_Chat chat)` -> `boolean`
- `static isCommunity(int currentAccount, long dialogId)` -> `boolean`
- `static isCommunity(long chatId, int currentAccount)` -> `boolean`
- `static isCommunityPeerHidden(TLGen_CommunityPeer communityPeer)` -> `boolean`
- `static isCreator(TLGen_Chat chat)` -> `boolean`
- `static isDiscussionGroup(int currentAccount, long chatId)` -> `boolean`
- `static isDiscussionGroup(TLGen_Chat chat, TLGen_ChatFull chatFull)` -> `boolean`
- `static isForum(int currentAccount, long dialogId)` -> `boolean`
- `static isForum(TLGen_Chat chat)` -> `boolean`
- `static isHiddenInCommunity(int currentAccount, long dialogId)` -> `boolean`
- `static isHiddenInCommunity(int currentAccount, TLGen_User user)` -> `boolean`
- `static isHiddenInCommunity(int currentAccount, TLGen_Chat chat)` -> `boolean`
- `static isIgnoredChatRestrictionsForBoosters(TLGen_ChatFull chatFull)` -> `boolean`
- `static isIgnoredChatRestrictionsForBoosters(TLGen_Chat chat)` -> `boolean`
- `static isInChat(TLGen_Chat chat)` -> `boolean`
- `static isKickedFromChat(TLGen_Chat chat)` -> `boolean`
- `static isLeftFromChat(TLGen_Chat chat)` -> `boolean`
- `static isMegagroup(TLGen_Chat chat)` -> `boolean`
- `static isMegagroup(int currentAccount, long chatId)` -> `boolean`
- `static isMonoForum(int currentAccount, long dialogId)` -> `boolean`
- `static isMonoForum(TLGen_Chat chat)` -> `boolean`
- `static isMyTopic(int currentAccount, TLRPC.TL_forumTopic topic)` -> `boolean`
- `static isMyTopic(int currentAccount, TLGen_Chat chat, long topicId)` -> `boolean`
- `static isMyTopic(int currentAccount, long chatId, long topicId)` -> `boolean`
- `static isNotInChat(TLGen_Chat chat)` -> `boolean`
- `static isPossibleRemoveChatRestrictionsByBoosts(TLGen_Chat chat)` -> `boolean`
- `static isPossibleRemoveChatRestrictionsByBoosts(TLGen_ChatFull chatFull)` -> `boolean`
- `static isPublic(TLGen_Chat chat)` -> `boolean`
- `static isSidebarEnabled(TLGen_Chat chat)` -> `boolean`
- `static isUserCollapsedInCommunity(LongSparseArray<TLGen_Chat> chats, TLGen_User user)` -> `boolean`
- `static isUserCollapsedInCommunity(int currentAccount, TLGen_User user)` -> `boolean`
- `static reactionIsAvailable(TLGen_ChatFull chatInfo, String reaction)` -> `boolean`
- `static shouldSendAnonymously(TLGen_Chat chat)` -> `boolean`

## `org.telegram.messenger.ChatObject$Call$InvitedUser`
- `isCalling()` -> `boolean`
- `static make(int msg_id)` -> `InvitedUser`

## `org.telegram.messenger.ChatObject$VideoParticipant`
- `equals(Object o)` -> `boolean`
- `setAspectRatio(int width, int height, Call call)` -> `void`

## `org.telegram.messenger.ChatsRemoteViewsFactory`
- `getCount()` -> `int`
- `getItemId(int position)` -> `long`
- `getLoadingView()` -> `RemoteViews`
- `getViewAt(int position)` -> `RemoteViews`
- `getViewTypeCount()` -> `int`
- `hasStableIds()` -> `boolean`
- `onCreate()` -> `void`
- `onDataSetChanged()` -> `void`
- `onDestroy()` -> `void`

## `org.telegram.messenger.ChatsWidgetProvider`
- `onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int appWidgetId, Bundle newOptions)` -> `void`
- `onDeleted(Context context, int[] appWidgetIds)` -> `void`
- `onReceive(Context context, Intent intent)` -> `void`
- `onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds)` -> `void`
- `static updateWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId)` -> `void`

## `org.telegram.messenger.ContactsController`
- `addContact(TLGen_User user, boolean exception)` -> `void`
- `addContact(TLGen_User user, TLRPC.TL_textWithEntities note, boolean exception)` -> `void`
- `addContactToPhoneBook(TLGen_User user, boolean check)` -> `long`
- `checkAppAccount()` -> `void`
- `checkContacts()` -> `void`
- `checkInviteText()` -> `void`
- `cleanup()` -> `void`
- `createOrUpdateConnectionServiceContact(long id, String firstName, String lastName)` -> `void`
- `deleteAllContacts(final Runnable runnable)` -> `void`
- `deleteConnectionServiceContact()` -> `void`
- `deleteContact(final ArrayList<TLGen_User> users, boolean showBulletin)` -> `void`
- `deleteContactsUndoable(Context context, BaseFragment fragment, final ArrayList<TLGen_User> users)` -> `void`
- `deleteUnknownAppAccounts()` -> `void`
- `static findRule(ArrayList<TLGen_PrivacyRule> rules, Class<T> clazz)` -> `T`
- `forceImportContacts()` -> `void`
- `static formatName(TLObject object)` -> `String`
- `static formatName(TLGen_User user)` -> `String`
- `static formatName(String firstName, String lastName)` -> `String`
- `static formatName(String firstName, String lastName, int maxLength)` -> `String`
- `getContactsCopy(HashMap<String, Contact> original)` -> `HashMap<String, Contact>`
- `getDeleteAccountTTL()` -> `int`
- `getGlobalPrivacySettings()` -> `TLGen_GlobalPrivacySettings`
- `static getInstance(int num)` -> `ContactsController`
- `getInviteText(int contacts)` -> `String`
- `getLoadingDeleteInfo()` -> `boolean`
- `getLoadingGlobalSettings()` -> `boolean`
- `getLoadingPrivacyInfo(int type)` -> `boolean`
- `static getLocaleCollator()` -> `Collator`
- `getPrivacyRules(int type)` -> `ArrayList<TLGen_PrivacyRule>`
- `static hasContactsPermission()` -> `boolean`
- `static hasContactsWritePermission()` -> `boolean`
- `isContact(long userId)` -> `boolean`
- `isLoadingContacts()` -> `boolean`
- `loadContacts(boolean fromCache, final long hash)` -> `void`
- `loadGlobalPrivacySetting()` -> `void`
- `loadPrivacySettings()` -> `void`
- `loadPrivacySettings(boolean force)` -> `void`
- `markAsContacted(final String contactId)` -> `void`
- `migratePhoneBookToV7(final SparseArray<Contact> contactHashMap)` -> `void`
- `performSyncPhoneBook(final HashMap<String, Contact> contactHashMap, final boolean request, final boolean first, final boolean schedule, final boolean force, final boolean checkCount, final boolean canceled)` -> `void`
- `processContactsUpdates(ArrayList<Long> ids, ConcurrentHashMap<Long, TLGen_User> userDict)` -> `void`
- `processLoadedContacts(final ArrayList<TLGen_Contact> contactsArr, final ArrayList<TLGen_User> usersArr, final int from)` -> `void`
- `readContacts()` -> `void`
- `readContactsFromPhoneBook()` -> `HashMap<String, Contact>`
- `reloadContactsStatusesMaybe(boolean force)` -> `void`
- `resetImportedContacts()` -> `void`
- `setDeleteAccountTTL(int ttl)` -> `void`
- `setPrivacyRules(ArrayList<TLGen_PrivacyRule> rules, int type)` -> `void`
- `syncPhoneBookByAlert(final HashMap<String, Contact> contacts, final boolean first, final boolean schedule, final boolean cancel)` -> `void`

## `org.telegram.messenger.ContactsController$Contact`
- `getLetter()` -> `String`
- `static getLetter(String first_name, String last_name)` -> `String`

## `org.telegram.messenger.ContactsController$MyContentObserver`
- `deliverSelfNotifications()` -> `boolean`
- `onChange(boolean selfChange)` -> `void`

## `org.telegram.messenger.ContactsLoadingObserver`
- `static observe(Callback callback, long expirationTime)` -> `void`
- `release()` -> `void`
- `start(long expirationTime)` -> `void`

## `org.telegram.messenger.ContactsRemoteViewsFactory`
- `getCount()` -> `int`
- `getItemId(int position)` -> `long`
- `getLoadingView()` -> `RemoteViews`
- `getViewAt(int position)` -> `RemoteViews`
- `getViewTypeCount()` -> `int`
- `hasStableIds()` -> `boolean`
- `onCreate()` -> `void`
- `onDataSetChanged()` -> `void`
- `onDestroy()` -> `void`

## `org.telegram.messenger.ContactsSyncAdapterService`
- `onBind(Intent intent)` -> `IBinder`

## `org.telegram.messenger.ContactsSyncAdapterService$SyncAdapterImpl`
- `onPerformSync(Account account, Bundle extras, String authority, ContentProviderClient provider, SyncResult syncResult)` -> `void`

## `org.telegram.messenger.ContactsWidgetProvider`
- `onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int appWidgetId, Bundle newOptions)` -> `void`
- `onDeleted(Context context, int[] appWidgetIds)` -> `void`
- `onReceive(Context context, Intent intent)` -> `void`
- `onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds)` -> `void`
- `static updateWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId)` -> `void`

## `org.telegram.messenger.CopyCodeReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.CustomTabsCopyReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.DatabaseMigrationHelper`
- `static migrate(MessagesStorage messagesStorage, int version)` -> `int`
- `static migrate(MessagesStorage messagesStorage, SQLiteDatabase database, int version)` -> `int`
- `static recoverDatabase(File oldDatabaseFile, File oldDatabaseWall, File oldDatabaseShm, int currentAccount)` -> `boolean`

## `org.telegram.messenger.DialogObject`
- `static editDistance(String s1, String s2)` -> `int`
- `static emojiStatusesEqual(TLRPC.EmojiStatus a, TLRPC.EmojiStatus b)` -> `boolean`
- `static filterEmojiStatus(TLRPC.EmojiStatus emojiStatus)` -> `TLRPC.EmojiStatus`
- `static findUsername(String username, TLGen_User user)` -> `TLGen_Username`
- `static findUsername(String username, TLGen_Chat chat)` -> `TLGen_Username`
- `static findUsername(String username, ArrayList<TLGen_Username> usernames)` -> `TLGen_Username`
- `static getBotVerification(TLObject object)` -> `TLGen_BotVerification`
- `static getBotVerificationIcon(TLObject object)` -> `long`
- `static getDialogId(TLObject obj)` -> `long`
- `static getDialogTitle(TLObject dialog)` -> `String`
- `static getEmojiStatusCollectibleId(TLRPC.EmojiStatus emojiStatus)` -> `long`
- `static getEmojiStatusDocumentId(long dialogId)` -> `long`
- `static getEmojiStatusDocumentId(TLRPC.EmojiStatus emojiStatus)` -> `long`
- `static getEmojiStatusUntil(TLRPC.EmojiStatus emojiStatus)` -> `int`
- `static getEncryptedChatId(long dialogId)` -> `int`
- `static getFolderId(long dialogId)` -> `int`
- `static getLastMessageOrDraftDate(TLGen_Dialog dialog, TLGen_DraftMessage draftMessage)` -> `long`
- `static getMessagesStarsPrice(TLGen_RequirementToContact value)` -> `long`
- `static getName(long dialogId)` -> `String`
- `static getName(int currentAccount, long dialogId)` -> `String`
- `static getName(TLObject obj)` -> `String`
- `static getPeerDialogId(TLGen_Peer peer)` -> `long`
- `static getPeerDialogId(TLGen_InputPeer peer)` -> `long`
- `static getPublicUsername(TLObject dialog)` -> `String`
- `static getPublicUsername(TLObject dialog, String query)` -> `String`
- `static getPublicUsername(String username, ArrayList<TLGen_Username> usernames, boolean editable)` -> `String`
- `static getShortName(int currentAccount, long dialogId)` -> `String`
- `static getShortName(long dialogId)` -> `String`
- `static getShortName(TLObject obj)` -> `String`
- `static getShortTitle(TLObject dialog)` -> `String`
- `static getSimilarPublicUsername(String obj_username, ArrayList<TLGen_Username> obj_usernames, String query)` -> `String`
- `static getStatus(long dialogId)` -> `String`
- `static getStatus(int currentAccount, long dialogId)` -> `String`
- `static getStatus(int currentAccount, TLObject obj)` -> `String`
- `static hasPhoto(TLObject obj)` -> `boolean`
- `static initDialog(TLGen_Dialog dialog)` -> `void`
- `static isChannel(TLGen_Dialog dialog)` -> `boolean`
- `static isChatDialog(long dialogId)` -> `boolean`
- `static isEmojiStatusCollectible(long dialogId)` -> `boolean`
- `static isEmojiStatusCollectible(TLRPC.EmojiStatus emojiStatus)` -> `boolean`
- `static isEmpty(TLGen_RequirementToContact value)` -> `boolean`
- `static isEncryptedDialog(long dialogId)` -> `boolean`
- `static isFolderDialogId(long dialogId)` -> `boolean`
- `static isPremiumBlocked(TLGen_RequirementToContact value)` -> `boolean`
- `static isUserDialog(long dialogId)` -> `boolean`
- `static makeEncryptedDialogId(long chatId)` -> `long`
- `static makeFolderDialogId(int folderId)` -> `long`
- `static setDialogPhotoTitle(ImageReceiver imageReceiver, AvatarDrawable avatarDrawable, TLObject dialog)` -> `String`
- `static setDialogPhotoTitle(BackupImageView imageView, TLObject dialog)` -> `String`
- `static similarity(String s1, String s2)` -> `double`

## `org.telegram.messenger.DispatchQueue`
- `cancelRunnable(Runnable runnable)` -> `void`
- `cancelRunnables(Runnable[] runnables)` -> `void`
- `cleanupQueue()` -> `void`
- `getHandler()` -> `Handler`
- `getLastTaskTime()` -> `long`
- `handleMessage(Message inputMessage)` -> `void`
- `isReady()` -> `boolean`
- `postRunnable(Runnable runnable)` -> `boolean`
- `postRunnable(Runnable runnable, long delay)` -> `boolean`
- `postToFrontRunnable(Runnable runnable)` -> `boolean`
- `recycle()` -> `void`
- `run()` -> `void`
- `sendMessage(Message msg, int delay)` -> `void`

## `org.telegram.messenger.DispatchQueue2`
- `cancelRunnable(Runnable runnable)` -> `void`
- `cancelRunnables(Runnable[] runnables)` -> `void`
- `cleanupQueue()` -> `void`
- `getHandlerSync()` -> `Handler`
- `getLastTaskTime()` -> `long`
- `handleMessage(Message inputMessage)` -> `void`
- `isReady()` -> `boolean`
- `postRunnable(Runnable runnable)` -> `boolean`
- `postRunnable(Runnable runnable, long delay)` -> `boolean`
- `postToFrontRunnable(Runnable runnable)` -> `boolean`
- `recycle()` -> `void`
- `run()` -> `void`
- `sendMessage(Message msg, int delay)` -> `void`

## `org.telegram.messenger.DispatchQueuePoolBackground`
- `static execute(Runnable runnable)` -> `void`
- `static execute(Runnable runnable, boolean now)` -> `void`

## `org.telegram.messenger.DocumentObject`
- `static containsPhotoSizeType(ArrayList<TLRPC.PhotoSize> sizes, String type)` -> `boolean`
- `static getCircleThumb(float radius, int colorKey, float alpha)` -> `SvgHelper.SvgDrawable`
- `static getCircleThumb(float radius, int colorKey, Theme.ResourcesProvider resourcesProvider, float alpha)` -> `SvgHelper.SvgDrawable`
- `static getSvgRectThumb(int colorKey, float alpha)` -> `SvgHelper.SvgDrawable`
- `static getSvgThumb(ArrayList<TLRPC.PhotoSize> sizes, int colorKey, float alpha)` -> `SvgHelper.SvgDrawable`
- `static getSvgThumb(ArrayList<TLRPC.PhotoSize> sizes, int colorKey, float alpha, boolean usePhotoSize)` -> `SvgHelper.SvgDrawable`
- `static getSvgThumb(TLRPC.Document document, int colorKey, float alpha)` -> `SvgHelper.SvgDrawable`
- `static getSvgThumb(TLRPC.Document document, int colorKey, float alpha, float zoom, Theme.ResourcesProvider resourcesProvider)` -> `SvgHelper.SvgDrawable`
- `static getSvgThumb(int resourceId, int colorKey, float alpha)` -> `SvgHelper.SvgDrawable`

## `org.telegram.messenger.DownloadController`
- `addLoadingFileObserver(String fileName, FileDownloadProgressListener observer)` -> `void`
- `addLoadingFileObserver(String fileName, MessageObject messageObject, FileDownloadProgressListener observer)` -> `void`
- `canDownloadMedia(MessageObject messageObject)` -> `boolean`
- `canDownloadMedia(int type, long size)` -> `boolean`
- `canDownloadMedia(TLRPC.Message message)` -> `int`
- `canDownloadMedia(TLRPC.Message message, TLRPC.MessageMedia media)` -> `int`
- `canDownloadMediaType(MessageObject messageObject)` -> `int`
- `canDownloadMediaType(MessageObject messageObject, long overrideSize)` -> `int`
- `canDownloadNextTrack()` -> `boolean`
- `canPreloadStories()` -> `boolean`
- `cancelDownloading(ArrayList<Pair<Long, Integer>> arrayList)` -> `void`
- `checkAutodownloadSettings()` -> `void`
- `checkUnviewedDownloads(int messageId, long dialogId)` -> `void`
- `cleanup()` -> `void`
- `clearRecentDownloadedFiles()` -> `void`
- `clearUnviewedDownloads()` -> `void`
- `deleteRecentFiles(ArrayList<MessageObject> messageObjects)` -> `void`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `generateObserverTag()` -> `int`
- `getAutodownloadMask()` -> `int`
- `getAutodownloadMaskAll()` -> `int`
- `getCurrentDownloadMask()` -> `int`
- `getCurrentMobilePreset()` -> `Preset`
- `getCurrentRoamingPreset()` -> `Preset`
- `getCurrentWiFiPreset()` -> `Preset`
- `static getInstance(int num)` -> `DownloadController`
- `getMaxVideoBitrate()` -> `int`
- `static getProgress(long[] progressSizes)` -> `float`
- `hasUnviewedDownloads()` -> `boolean`
- `isDownloading(int messageId)` -> `boolean`
- `loadAutoDownloadConfig(boolean force)` -> `void`
- `loadDownloadingFiles()` -> `void`
- `newDownloadObjectsAvailable(int downloadMask)` -> `void`
- `onDownloadComplete(MessageObject parentObject)` -> `void`
- `onDownloadFail(MessageObject parentObject, int reason)` -> `void`
- `processDownloadObjects(int type, ArrayList<DownloadObject> objects)` -> `void`
- `removeLoadingFileObserver(FileDownloadProgressListener observer)` -> `void`
- `savePresetToServer(int type)` -> `void`
- `startDownloadFile(TLRPC.Document document, MessageObject parentObject)` -> `void`
- `swapLoadingPriority(MessageObject o1, MessageObject o2)` -> `void`
- `static typeToIndex(int type)` -> `int`
- `updateFilesLoadingPriority()` -> `void`

## `org.telegram.messenger.DownloadController$Preset`
- `equals(Preset obj)` -> `boolean`
- `isEnabled()` -> `boolean`
- `set(Preset preset)` -> `void`
- `set(TLGen_AutoDownloadSettings settings)` -> `void`
- `toString()` -> `String`

## `org.telegram.messenger.DownloadRequestPacer`
- `onRequestSent(long now)` -> `void`
- `remainingDelay(long now)` -> `long`

## `org.telegram.messenger.DownloadSpeedEstimator`
- `static getBitrate()` -> `long`
- `static isFast()` -> `boolean`
- `static onSample(long bits, long durationMs)` -> `void`

## `org.telegram.messenger.EmuDetector`
- `addPackageName(String pPackageName)` -> `EmuDetector`
- `addPackageName(List<String> pListPackageName)` -> `EmuDetector`
- `detect()` -> `boolean`
- `isCheckPackage()` -> `boolean`
- `isCheckTelephony()` -> `boolean`
- `setCheckPackage(boolean chkPackage)` -> `EmuDetector`
- `setCheckTelephony(boolean telephony)` -> `EmuDetector`
- `static with(Context pContext)` -> `EmuDetector`

## `org.telegram.messenger.EmuInputDevicesDetector`
- `static detect()` -> `boolean`

## `org.telegram.messenger.FactCheckController`
- `applyFactCheck(MessageObject messageObject, TLRPC.TL_textWithEntities text, boolean created)` -> `void`
- `getFactCheck(MessageObject messageObject)` -> `TLGen_FactCheck`
- `static getInstance(int num)` -> `FactCheckController`
- `openFactCheckEditor(Context context, Theme.ResourcesProvider resourcesProvider, MessageObject messageObject, boolean forceNotAdaptive)` -> `void`

## `org.telegram.messenger.FactCheckController$Key`
- `hashCode()` -> `int`
- `static of(MessageObject msg)` -> `Key`

## `org.telegram.messenger.FeedRemoteViewsFactory`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `getCount()` -> `int`
- `getItemId(int position)` -> `long`
- `getLoadingView()` -> `RemoteViews`
- `getViewAt(int position)` -> `RemoteViews`
- `getViewTypeCount()` -> `int`
- `grantUriAccessToWidget(Context context, Uri uri)` -> `void`
- `hasStableIds()` -> `boolean`
- `onCreate()` -> `void`
- `onDataSetChanged()` -> `void`
- `onDestroy()` -> `void`

## `org.telegram.messenger.FeedReports`
- `static closeChat(int account, Object screen)` -> `void`
- `static connectionChanged(int account, int state)` -> `void`
- `static event(int account, FeedTelemetry.Event event)` -> `void`
- `static event(int account, FeedTelemetry.Event event, Runnable answered)` -> `void`
- `static hasDialog(BaseFragment screen)` -> `boolean`
- `static hold(int account, FeedTelemetry.Event event, String url)` -> `void`
- `static instantViewAnswered(String url, boolean shown)` -> `void`
- `static isCovered(BaseFragment screen)` -> `boolean`
- `static isHalfOnScreen(View view)` -> `boolean`
- `static isOnView(BaseFragment screen)` -> `boolean`
- `static isVisible(BaseFragment screen)` -> `boolean`
- `static isVisitOn(int account, Object screen, FeedTelemetry.Visit visit)` -> `boolean`
- `static listViews(int account)` -> `FeedTelemetry.ListViews`
- `static loggedOut(int account)` -> `void`
- `static mediaKind(MessageObject item)` -> `String`
- `static newVisit(FeedTelemetry.Attribution rec, int[] ids, long groupId)` -> `FeedTelemetry.Visit`
- `static now(int account)` -> `int`
- `static openChat(int account, Object screen)` -> `void`
- `static resume(int account)` -> `void`
- `static timed(int account)` -> `FeedTelemetry.Timed`
- `static top(BaseFragment screen)` -> `Object`

## `org.telegram.messenger.FeedReports$Reads`
- `finish()` -> `void`

## `org.telegram.messenger.FeedTelemetry`
- `static albumBounds(float top, float bottom, float photoTop, float photoBottom, float[] rows, int first, int last)` -> `float[]`
- `static calls(List<T> items)` -> `List<List<T>>`
- `static forwardHeader(String surface, long dialogId, int msgId, long fwdChannel, int fwdPost, int now, long randomId)` -> `Event`
- `static inView(long dialogId, int msgId, long groupId, float top, float bottom, float viewTop, float viewBottom, Attribution attr)` -> `Entry`
- `static keepLowest(HashMap<String, Integer> ids, String key, int id)` -> `void`
- `static linkKind(String url, boolean telegram)` -> `String`
- `static place(long dialogId, boolean broadcast, boolean comments, boolean bot, boolean saved)` -> `String`
- `static source(boolean channel, long dialogId, int msgId, long fwdChannel, int fwdPost)` -> `long[]`

## `org.telegram.messenger.FeedTelemetry$Attribution`
- `with(String role)` -> `Attribution`

## `org.telegram.messenger.FeedTelemetry$Entry`
- `key()` -> `String`

## `org.telegram.messenger.FeedTelemetry$Event`
- `static decode(String line)` -> `Event`
- `encode()` -> `String`
- `isCall()` -> `boolean`

## `org.telegram.messenger.FeedTelemetry$InFlight`
- `add(int account, int token, int cancelAt)` -> `void`
- `answered(int account, int token)` -> `void`
- `dropped(int account)` -> `List<int[]>`
- `due(int now)` -> `List<int[]>`
- `take(int account, int token)` -> `List<int[]>`

## `org.telegram.messenger.FeedTelemetry$ListViews`
- `moved()` -> `void`
- `still(List<long[]> rows)` -> `void`

## `org.telegram.messenger.FeedTelemetry$Outbox`
- `static classify(String error, int code, boolean accepted)` -> `int`
- `enqueue(Event event)` -> `void`
- `hold(Event event)` -> `void`
- `resume()` -> `void`
- `size()` -> `int`

## `org.telegram.messenger.FeedTelemetry$PendingLink`
- `hold(Object key, Runnable action)` -> `void`
- `left()` -> `void`
- `opened(Object key)` -> `void`

## `org.telegram.messenger.FeedTelemetry$Reads`
- `endAll()` -> `void`
- `idle()` -> `boolean`
- `setActive(boolean value)` -> `void`
- `tick()` -> `void`
- `static union(List<float[]> parts, float height)` -> `float`
- `update(List<Entry> entries)` -> `void`
- `userActivity()` -> `void`

## `org.telegram.messenger.FeedTelemetry$Reads$Phase`
- `accrue(long now)` -> `void`
- `metric()` -> `Metric`
- `see(Entry e, long now)` -> `void`

## `org.telegram.messenger.FeedTelemetry$SameLink`
- `repeat(String url, long now)` -> `boolean`

## `org.telegram.messenger.FeedTelemetry$Screens`
- `close(int account, Object screen)` -> `void`
- `isLatest(int account, Object screen)` -> `boolean`
- `open(int account, Object screen)` -> `void`

## `org.telegram.messenger.FeedTelemetry$Timed`
- `begin(Event event, boolean media, boolean viewer)` -> `void`
- `close()` -> `void`
- `end()` -> `void`
- `tick(boolean visible, boolean active, boolean viewer, Object top)` -> `void`
- `touch(long downTime)` -> `void`

## `org.telegram.messenger.FeedTelemetry$Visit`
- `of(int msgId, long groupId)` -> `Attribution`

## `org.telegram.messenger.FeedWidgetProvider`
- `onDeleted(Context context, int[] appWidgetIds)` -> `void`
- `onReceive(Context context, Intent intent)` -> `void`
- `onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds)` -> `void`
- `static updateWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId)` -> `void`

## `org.telegram.messenger.FileLoadOperation`
- `cancel()` -> `void`
- `checkPrefixPreloadFinished()` -> `boolean`
- `static floorDiv(long x, long y)` -> `long`
- `getCacheFileFinal()` -> `File`
- `getCurrentFile()` -> `File`
- `getCurrentFileFast()` -> `File`
- `getCurrentType()` -> `int`
- `getDatacenterId()` -> `int`
- `getDocumentId()` -> `long`
- `getDownloadedLengthFromOffset(final float progress)` -> `float`
- `getDownloadedLengthFromOffset(final long offset, final long length)` -> `long[]`
- `getFileName()` -> `String`
- `getPositionInQueue()` -> `int`
- `getPriority()` -> `int`
- `getQueue()` -> `FileLoaderPriorityQueue`
- `hasStoryStartData()` -> `boolean`
- `isFinished()` -> `boolean`
- `isForceRequest()` -> `boolean`
- `isPaused()` -> `boolean`
- `isPreloadFinished()` -> `boolean`
- `isPreloadVideoOperation()` -> `boolean`
- `onFail(boolean thread, final int reason)` -> `void`
- `pause()` -> `void`
- `processRequestResult(RequestInfo requestInfo, TLRPC.TL_error error)` -> `boolean`
- `removeStreamListener(final FileLoadOperationStream operation)` -> `void`
- `setDelegate(FileLoadOperationDelegate delegate)` -> `void`
- `setEncryptFile(boolean value)` -> `void`
- `setForceRequest(boolean forceRequest)` -> `void`
- `setIsPreloadVideoOperation(boolean value)` -> `void`
- `setPaths(int instance, String name, FileLoaderPriorityQueue priorityQueue, File store, File temp, String finalName)` -> `void`
- `setPriority(int value)` -> `void`
- `setStream(FileLoadOperationStream stream, boolean streamPriority, long streamOffset)` -> `void`
- `start()` -> `boolean`
- `start(final FileLoadOperationStream stream, final long streamOffset, final boolean streamPriority)` -> `boolean`
- `startDownloadRequest(int useConnectionType)` -> `void`
- `updateProgress()` -> `void`
- `wasStarted()` -> `boolean`

## `org.telegram.messenger.FileLoadOperation$Range`
- `toString()` -> `String`

## `org.telegram.messenger.FileLoader`
- `static bytesToLong(byte[] bytes)` -> `long`
- `static canSaveAsFile(Object parentObject)` -> `boolean`
- `cancel(FileLoadOperation operation)` -> `void`
- `cancelFileUpload(final String location, final boolean enc)` -> `void`
- `cancelLoadAllFiles()` -> `void`
- `cancelLoadFile(TLRPC.Document document)` -> `void`
- `cancelLoadFile(TLRPC.Document document, boolean deleteFile)` -> `void`
- `cancelLoadFile(SecureDocument document)` -> `void`
- `cancelLoadFile(WebFile document)` -> `void`
- `cancelLoadFile(TLRPC.PhotoSize photo)` -> `void`
- `cancelLoadFile(TLRPC.PhotoSize photo, boolean deleteFile)` -> `void`
- `cancelLoadFile(TLRPC.FileLocation location, String ext)` -> `void`
- `cancelLoadFile(TLRPC.FileLocation location, String ext, boolean deleteFile)` -> `void`
- `cancelLoadFile(String fileName)` -> `void`
- `cancelLoadFiles(ArrayList<String> fileNames)` -> `void`
- `changePriority(int priority, final TLRPC.Document document, final SecureDocument secureDocument, final WebFile webDocument, final TLRPC.FileLocation location, final String locationExt, String name)` -> `void`
- `checkCurrentDownloadsFiles()` -> `void`
- `static checkDirectory(int type)` -> `File`
- `checkLoadCaughtPremiumFloodWait(final String filename)` -> `int`
- `checkMediaExistance(ArrayList<MessageObject> messageObjects)` -> `void`
- `checkUploadCaughtPremiumFloodWait(final String filename)` -> `int`
- `static checkUploadFileSize(int currentAccount, long length)` -> `boolean`
- `checkUploadNewDataAvailable(final String location, final boolean encrypted, final long newAvailableSize, final long finalSize)` -> `void`
- `checkUploadNewDataAvailable(final String location, final boolean encrypted, final long newAvailableSize, final long finalSize, final Float progress)` -> `void`
- `clearFilePaths()` -> `void`
- `clearRecentDownloadedFiles()` -> `void`
- `static copyFile(InputStream sourceFile, File destFile)` -> `boolean`
- `static copyFile(InputStream sourceFile, File destFile, int maxSize)` -> `boolean`
- `deleteFiles(final ArrayList<File> files, final int type)` -> `void`
- `dumpFilesQueue()` -> `void`
- `findLoadOperationByRequestToken(final int requestToken)` -> `FileLoadOperation`
- `findUploadOperationByRequestToken(final int requestToken)` -> `FileUploadOperation`
- `static fixFileName(String fileName)` -> `String`
- `static getAttachFileName(TLObject attach)` -> `String`
- `static getAttachFileName(TLObject attach, String ext)` -> `String`
- `static getAttachFileName(TLObject attach, String size, String ext)` -> `String`
- `getBufferedProgressFromPosition(final float position, final String fileName)` -> `float`
- `static getClosestPhotoSizeWithSize(ArrayList<TLRPC.PhotoSize> sizes, int side)` -> `TLRPC.PhotoSize`
- `static getClosestPhotoSizeWithSize(ArrayList<TLRPC.PhotoSize> sizes, int side, boolean byMinSide)` -> `TLRPC.PhotoSize`
- `static getClosestPhotoSizeWithSize(ArrayList<TLRPC.PhotoSize> sizes, int side, boolean byMinSide, TLRPC.PhotoSize toIgnore, boolean ignoreStripped)` -> `TLRPC.PhotoSize`
- `static getClosestVideoSizeWithSize(ArrayList<TLRPC.VideoSize> sizes, int side)` -> `TLRPC.VideoSize`
- `static getClosestVideoSizeWithSize(ArrayList<TLRPC.VideoSize> sizes, int side, boolean byMinSide)` -> `TLRPC.VideoSize`
- `static getClosestVideoSizeWithSize(ArrayList<TLRPC.VideoSize> sizes, int side, boolean byMinSide, boolean ignoreStripped)` -> `TLRPC.VideoSize`
- `getCurrentLoadingFiles(ArrayList<MessageObject> currentLoadingFiles)` -> `void`
- `static getDirectory(int type)` -> `File`
- `static getDocumentExtension(TLRPC.Document document)` -> `String`
- `static getDocumentFileName(TLRPC.Document document)` -> `String`
- `static getEmojiMarkup(ArrayList<TLRPC.VideoSize> video_sizes)` -> `TLRPC.VideoSize`
- `static getExtensionByMimeType(String mime)` -> `String`
- `getFileDatabase()` -> `FilePathDatabase`
- `static getFileExtension(File file)` -> `String`
- `getFileLoaderQueue()` -> `DispatchQueue2`
- `static getFileMetadataFromParent(int currentAccount, Object parentObject)` -> `FilePathDatabase.FileMeta`
- `getFileReference(Object parentObject)` -> `int`
- `static getInstance(int num)` -> `FileLoader`
- `static getInternalCacheDir()` -> `File`
- `getLocalFile(ImageLocation imageLocation)` -> `File`
- `static getMessageFileName(TLRPC.Message message)` -> `String`
- `static getMimeTypePart(String mime)` -> `String`
- `getParentObject(int reference)` -> `Object`
- `static getPathPhotoSize(ArrayList<TLRPC.PhotoSize> sizes)` -> `TLRPC.TL_photoPathSize`
- `getPathToAttach(TLObject attach)` -> `File`
- `getPathToAttach(TLObject attach, boolean forceCache)` -> `File`
- `getPathToAttach(TLObject attach, String ext, boolean forceCache)` -> `File`
- `getPathToAttach(TLObject attach, String ext, boolean forceCache, boolean useFileDatabaseQueue)` -> `File`
- `getPathToAttach(TLObject attach, String size, String ext, boolean forceCache, boolean useFileDatabaseQueue)` -> `File`
- `getPathToMessage(TLRPC.Message message)` -> `File`
- `getPathToMessage(TLRPC.Message message, boolean useFileDatabaseQueue)` -> `File`
- `getPathToMessage(TLRPC.Message message, boolean forceCache, boolean useFileDatabaseQueue)` -> `File`
- `static getPhotoId(TLObject object)` -> `long`
- `getRecentLoadingFiles(ArrayList<MessageObject> recentLoadingFiles)` -> `void`
- `static getStrippedPhotoSize(ArrayList<TLRPC.PhotoSize> sizes)` -> `TLRPC.TL_photoStrippedSize`
- `static getVectorMarkupVideoSize(TLRPC.Photo photo)` -> `TLRPC.VideoSize`
- `isLoadingFile(final String fileName)` -> `boolean`
- `isLoadingVideo(TLRPC.Document document, boolean player)` -> `boolean`
- `isLoadingVideoAny(TLRPC.Document document)` -> `boolean`
- `static isSamePhoto(TLObject photo1, TLObject photo2)` -> `boolean`
- `static isSamePhoto(TLRPC.FileLocation location, TLRPC.Photo photo)` -> `boolean`
- `static isVideoMimeType(String mime)` -> `boolean`
- `loadFile(ImageLocation imageLocation, Object parentObject, String ext, int priority, int cacheType)` -> `void`
- `loadFile(SecureDocument secureDocument, int priority)` -> `void`
- `loadFile(TLRPC.Document document, Object parentObject, int priority, int cacheType)` -> `void`
- `loadFile(WebFile document, int priority, int cacheType)` -> `void`
- `loadStreamFile(final FileLoadOperationStream stream, final TLRPC.Document document, final ImageLocation location, final Object parentObject, final long offset, final boolean priority, int loadingPriority)` -> `FileLoadOperation`
- `loadStreamFile(final FileLoadOperationStream stream, final TLRPC.Document document, final ImageLocation location, final Object parentObject, final long offset, final boolean priority, int loadingPriority, int cacheType)` -> `FileLoadOperation`
- `static longToBytes(long x)` -> `byte[]`
- `onNetworkChanged(final boolean slow)` -> `void`
- `removeLoadingVideo(TLRPC.Document document, boolean player, boolean schedule)` -> `void`
- `setDelegate(FileLoaderDelegate fileLoaderDelegate)` -> `void`
- `setForceStreamLoadingFile(TLRPC.FileLocation location, String ext)` -> `void`
- `setLoadingVideo(TLRPC.Document document, boolean player, boolean schedule)` -> `void`
- `setLoadingVideoForPlayer(TLRPC.Document document, boolean player)` -> `void`
- `setLoadingVideoInternal(TLRPC.Document document, boolean player)` -> `void`
- `setLocalPathTo(TLObject attach, String attachPath)` -> `void`
- `static setMediaDirs(SparseArray<File> dirs)` -> `void`
- `startVideoStream(TLRPC.Document document, Object parentObject)` -> `void`
- `uploadFile(final String location, final boolean encrypted, final boolean small, final int type)` -> `void`
- `uploadFile(final String location, final boolean encrypted, final boolean small, final long estimatedSize, final int type, boolean forceSmallFile)` -> `void`
- `uploadFile(final String path, Utilities.Callback<TLGen_InputFile> done)` -> `void`

## `org.telegram.messenger.FileLoaderPriorityQueue`
- `add(FileLoadOperation operation)` -> `void`
- `cancel(FileLoadOperation operation)` -> `void`
- `checkLoadingOperations()` -> `void`
- `checkLoadingOperations(boolean immediate)` -> `void`
- `getCount()` -> `int`
- `getPosition(FileLoadOperation fileLoadOperation)` -> `int`
- `remove(FileLoadOperation operation)` -> `boolean`

## `org.telegram.messenger.FileLog`
- `static cleanupLogs()` -> `void`
- `static d(final String message)` -> `void`
- `static disableGson(boolean disable)` -> `void`
- `static dumpANR()` -> `void`
- `dumpMemory(boolean force)` -> `void`
- `static dumpResponseAndRequest(int account, TLMethod<?> request, TLObject response, TLRPC.TL_error error, long requestMsgId, long startRequestTimeInMillis, int requestToken)` -> `void`
- `static dumpUnparsedMessage(TLObject message, long messageId, int account)` -> `void`
- `static e(final String message, final Throwable exception)` -> `void`
- `static e(final String message)` -> `void`
- `static e(final Throwable e)` -> `void`
- `static e(final Throwable e, boolean logToAppCenter)` -> `void`
- `static ensureInitied()` -> `void`
- `static fatal(final Throwable e)` -> `void`
- `static fatal(final Throwable e, boolean logToAppCenter)` -> `void`
- `static getInstance()` -> `FileLog`
- `static getNetworkLogPath()` -> `String`
- `static getTonlibLogPath()` -> `String`
- `static w(final String message)` -> `void`

## `org.telegram.messenger.FileLog$ByteArrayHexAdapter`
- `read(JsonReader in)` -> `byte[]`
- `write(JsonWriter out, byte[] value)` -> `void`

## `org.telegram.messenger.FileLog$TLObjectDeserializer`
- `serialize(TLObject src, Type typeOfSrc, JsonSerializationContext context)` -> `JsonElement`

## `org.telegram.messenger.FilePathDatabase`
- `checkMediaExistance(ArrayList<MessageObject> messageObjects)` -> `void`
- `clear()` -> `void`
- `createDatabase(int tryCount, boolean fromBackup)` -> `void`
- `ensureDatabaseCreated()` -> `void`
- `static fileExists(File file)` -> `boolean`
- `getFileDialogId(File file, FileMeta metaTmp)` -> `FileMeta`
- `getPath(long documentId, int dc, int type, boolean useQueue)` -> `String`
- `getQueue()` -> `DispatchQueue2`
- `hasAnotherRefOnFile(String path)` -> `boolean`
- `isLocallyCreated(String path)` -> `boolean`
- `lookupFiles(ArrayList<? extends CacheByChatsController.KeepMediaFile> keepMediaFiles)` -> `LongSparseArray<ArrayList<CacheByChatsController.KeepMediaFile>>`
- `putPath(long id, int dc, int type, int flags, String path)` -> `void`
- `removeFiles(List<CacheModel.FileInfo> filesToRemove)` -> `void`
- `saveFileDialogId(File file, FileMeta fileMeta)` -> `void`

## `org.telegram.messenger.FileRefController`
- `applyCachedFileReference(Object parentObject, Object... args)` -> `boolean`
- `static getFileRefErrorIndex(String error)` -> `int`
- `static getInstance(int num)` -> `FileRefController`
- `static getKeyForParentObject(Object parentObject)` -> `String`
- `getLocationAndKey(Object parentObject, Object... args)` -> `Pair<TLGen_InputFileLocation, String>`
- `static isFileRefError(String error)` -> `boolean`
- `static isFileRefErrorCover(String error)` -> `boolean`
- `requestReference(Object parentObject, Object... args)` -> `void`

## `org.telegram.messenger.FileStreamLoadOperation`
- `addTransferListener(TransferListener transferListener)` -> `void`
- `bytesTransferred(int bytesTransferred)` -> `void`
- `close()` -> `void`
- `static getStreamPrioriy(TLRPC.Document document)` -> `int`
- `getUri()` -> `Uri`
- `newDataAvailable()` -> `void`
- `open(DataSpec dataSpec)` -> `long`
- `static prepareUri(int currentAccount, TLRPC.Document document, Object parent)` -> `Uri`
- `read(byte[] buffer, int offset, int readLength)` -> `int`
- `static setPriorityForDocument(TLRPC.Document document, int priority)` -> `void`
- `transferEnded()` -> `void`
- `transferInitializing(DataSpec dataSpec)` -> `void`
- `transferStarted(DataSpec dataSpec)` -> `void`

## `org.telegram.messenger.FileUploadOperation`
- `cancel()` -> `void`
- `checkNewDataAvailable(final long newAvailableSize, final long finalSize, final Float progress)` -> `void`
- `getKnownSize()` -> `long`
- `getTotalFileSize()` -> `long`
- `onNetworkChanged(final boolean slow)` -> `void`
- `setDelegate(FileUploadOperationDelegate fileUploadOperationDelegate)` -> `void`
- `setForceSmallFile()` -> `void`
- `start()` -> `void`

## `org.telegram.messenger.FilesMigrationService`
- `static checkBottomSheet(BaseFragment fragment)` -> `void`
- `migrateOldFolder()` -> `void`
- `onBind(Intent intent)` -> `IBinder`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `onTimeout(int startId, int fgsType)` -> `void`
- `static start()` -> `void`

## `org.telegram.messenger.FilesMigrationService$FilesMigrationBottomSheet`
- `canDismissWithSwipe()` -> `boolean`
- `canDismissWithTouchOutside()` -> `boolean`

## `org.telegram.messenger.FingerprintController`
- `static checkDeviceFingerprintsChanged()` -> `boolean`
- `static checkKeyReady()` -> `void`
- `static checkKeyReady(boolean notifyCheckFingerprint)` -> `void`
- `static deleteInvalidKey()` -> `void`
- `static isKeyReady()` -> `boolean`

## `org.telegram.messenger.FirebasePhoneNumberVerificationHelper`
- `static getSimInfo(Context context, VerificationSupportResult result)` -> `SimInfo`
- `static getVerificationSupportInfo(Utilities.Callback<List<VerificationSupportResult>> callback)` -> `void`
- `static loginViaFirebasePhoneNumberVerification(Context context, int currentAccount, CancellationToken cancellationToken, @Nullable Runnable onVerifying)` -> `Task<TLGen_auth_Authorization>`

## `org.telegram.messenger.FlagSecureReason`
- `attach()` -> `void`
- `detach()` -> `void`
- `static isSecuredNow(Window window)` -> `boolean`

## `org.telegram.messenger.FourierTransform`
- `calcAvg(float lowFreq, float hiFreq)` -> `float`
- `fillSpectrum()` -> `void`
- `forward(float[] buffer, int startAt)` -> `void`
- `freqToIndex(float freq)` -> `int`
- `getBand(int i)` -> `float`
- `getBandWidth()` -> `float`
- `getSpectrumImaginary()` -> `float[]`
- `getSpectrumReal()` -> `float[]`
- `indexToFreq(int i)` -> `float`
- `inverse(float[] freqReal, float[] freqImag, float[] buffer)` -> `void`
- `linAverages(int numAvg)` -> `void`
- `logAverages(int minBandwidth, int bandsPerOctave)` -> `void`
- `noAverages()` -> `void`
- `setComplex(float[] r, float[] i)` -> `void`
- `specSize()` -> `int`
- `timeSize()` -> `int`

## `org.telegram.messenger.FourierTransform$FFT`
- `allocateArrays()` -> `void`
- `forward(float[] buffer)` -> `void`
- `forward(float[] buffer, int startAt)` -> `void`
- `forward(float[] buffReal, float[] buffImag)` -> `void`
- `inverse(float[] buffer)` -> `void`
- `scaleBand(int i, float s)` -> `void`
- `setBand(int i, float a)` -> `void`

## `org.telegram.messenger.GcmPushListenerService`
- `onMessageReceived(RemoteMessage message)` -> `void`
- `onNewToken(@NonNull String token)` -> `void`

## `org.telegram.messenger.GoogleLocationProvider`
- `checkLocationSettings(ILocationRequest request, Consumer<Integer> callback)` -> `void`
- `checkServices()` -> `boolean`
- `getLastLocation(Consumer<Location> callback)` -> `void`
- `init(Context context)` -> `void`
- `onCreateLocationRequest()` -> `ILocationRequest`
- `onCreateLocationServicesAPI(Context context, IAPIConnectionCallbacks connectionCallbacks, IAPIOnConnectionFailedListener failedListener)` -> `IMapApiClient`
- `removeLocationUpdates(ILocationListener locationListener)` -> `void`
- `requestLocationUpdates(ILocationRequest request, ILocationListener locationListener)` -> `void`

## `org.telegram.messenger.GoogleLocationProvider$GoogleApiClientImpl`
- `connect()` -> `void`
- `disconnect()` -> `void`

## `org.telegram.messenger.GoogleLocationProvider$GoogleLocationRequest`
- `setFastestInterval(long interval)` -> `void`
- `setInterval(long interval)` -> `void`
- `setPriority(int priority)` -> `void`

## `org.telegram.messenger.GoogleMapsProvider`
- `getInstallMapsString()` -> `int`
- `getMapsAppPackageName()` -> `String`
- `initializeMaps(Context context)` -> `void`
- `loadRawResourceStyle(Context context, int resId)` -> `IMapStyleOptions`
- `newCameraUpdateLatLng(LatLng latLng)` -> `ICameraUpdate`
- `newCameraUpdateLatLngBounds(ILatLngBounds bounds, int padding)` -> `ICameraUpdate`
- `newCameraUpdateLatLngZoom(LatLng latLng, float zoom)` -> `ICameraUpdate`
- `onCreateCircleOptions()` -> `ICircleOptions`
- `onCreateLatLngBoundsBuilder()` -> `ILatLngBoundsBuilder`
- `onCreateMapView(Context context)` -> `IMapView`
- `onCreateMarkerOptions()` -> `IMarkerOptions`

## `org.telegram.messenger.GoogleMapsProvider$GoogleCircleOptions`
- `center(LatLng latLng)` -> `ICircleOptions`
- `fillColor(int color)` -> `ICircleOptions`
- `radius(double radius)` -> `ICircleOptions`
- `strokeColor(int color)` -> `ICircleOptions`
- `strokePattern(List<PatternItem> patternItems)` -> `ICircleOptions`
- `strokeWidth(int width)` -> `ICircleOptions`

## `org.telegram.messenger.GoogleMapsProvider$GoogleLatLngBounds`
- `getCenter()` -> `LatLng`

## `org.telegram.messenger.GoogleMapsProvider$GoogleLatLngBoundsBuilder`
- `build()` -> `ILatLngBounds`
- `include(LatLng latLng)` -> `ILatLngBoundsBuilder`

## `org.telegram.messenger.GoogleMapsProvider$GoogleMapImpl`
- `addCircle(ICircleOptions circleOptions)` -> `ICircle`
- `addMarker(IMarkerOptions markerOptions)` -> `IMarker`
- `getCameraPosition()` -> `CameraPosition`
- `getMaxZoomLevel()` -> `float`
- `getMinZoomLevel()` -> `float`
- `getProjection()` -> `IProjection`
- `getUiSettings()` -> `IUISettings`
- `moveCamera(ICameraUpdate update)` -> `void`
- `setMapStyle(IMapStyleOptions style)` -> `void`
- `setMapType(int mapType)` -> `void`
- `setMyLocationEnabled(boolean enabled)` -> `void`
- `setOnCameraIdleListener(Runnable callback)` -> `void`
- `setOnCameraMoveListener(Runnable callback)` -> `void`
- `setOnCameraMoveStartedListener(OnCameraMoveStartedListener onCameraMoveStartedListener)` -> `void`
- `setOnMapLoadedCallback(Runnable callback)` -> `void`
- `setOnMarkerClickListener(OnMarkerClickListener markerClickListener)` -> `void`
- `setOnMyLocationChangeListener(Consumer<Location> callback)` -> `void`
- `setPadding(int left, int top, int right, int bottom)` -> `void`

## `org.telegram.messenger.GoogleMapsProvider$GoogleMapImpl$GoogleCircle`
- `getRadius()` -> `double`
- `remove()` -> `void`
- `setCenter(LatLng latLng)` -> `void`
- `setRadius(double radius)` -> `void`

## `org.telegram.messenger.GoogleMapsProvider$GoogleMapImpl$GoogleMarker`
- `getPosition()` -> `LatLng`
- `getTag()` -> `Object`
- `remove()` -> `void`
- `setIcon(Bitmap bitmap)` -> `void`
- `setIcon(int resId)` -> `void`
- `setPosition(LatLng latLng)` -> `void`
- `setRotation(float rotation)` -> `void`
- `setTag(Object tag)` -> `void`

## `org.telegram.messenger.GoogleMapsProvider$GoogleMapView`
- `getGlSurfaceView()` -> `GLSurfaceView`
- `getMapAsync(Consumer<IMap> callback)` -> `void`
- `getView()` -> `View`
- `onCreate(Bundle savedInstance)` -> `void`
- `onDestroy()` -> `void`
- `onLowMemory()` -> `void`
- `onPause()` -> `void`
- `onResume()` -> `void`
- `setOnDispatchTouchEventInterceptor(ITouchInterceptor touchInterceptor)` -> `void`
- `setOnInterceptTouchEventInterceptor(ITouchInterceptor touchInterceptor)` -> `void`
- `setOnLayoutListener(Runnable callback)` -> `void`

## `org.telegram.messenger.GoogleMapsProvider$GoogleMarkerOptions`
- `anchor(float lat, float lng)` -> `IMarkerOptions`
- `flat(boolean flat)` -> `IMarkerOptions`
- `icon(Bitmap bitmap)` -> `IMarkerOptions`
- `icon(int resId)` -> `IMarkerOptions`
- `position(LatLng latLng)` -> `IMarkerOptions`
- `snippet(String snippet)` -> `IMarkerOptions`
- `title(String title)` -> `IMarkerOptions`

## `org.telegram.messenger.GoogleMapsProvider$GoogleProjection`
- `toScreenLocation(LatLng latLng)` -> `Point`

## `org.telegram.messenger.HashtagSearchController`
- `clearHistory()` -> `void`
- `clearSearchResults()` -> `void`
- `clearSearchResults(int searchType)` -> `void`
- `getCount(int searchType)` -> `int`
- `static getInstance(int num)` -> `HashtagSearchController`
- `getMessages(int searchType)` -> `ArrayList<MessageObject>`
- `getSearchResult(int searchType)` -> `SearchResult`
- `isEndReached(int searchType)` -> `boolean`
- `jumpToMessage(int guid, int index, int searchType)` -> `void`
- `putToHistory(String hashtag)` -> `void`
- `removeHashtagFromHistory(String hashtag)` -> `void`
- `searchHashtag(String _query, int guid, int searchType, int loadIndex)` -> `void`

## `org.telegram.messenger.HashtagSearchController$MessageCompositeID`
- `equals(Object o)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.messenger.HashtagSearchController$SearchResult`
- `clear()` -> `void`
- `getMask()` -> `int`

## `org.telegram.messenger.HeifMotionPhoto`
- `isMotionPhoto()` -> `boolean`
- `static parse(File file)` -> `HeifMotionPhoto`

## `org.telegram.messenger.IMapsProvider$IMapView`
- `getGlSurfaceView()` -> `default GLSurfaceView`

## `org.telegram.messenger.ImageLoader`
- `addTestWebFile(String url, WebFile webFile)` -> `void`
- `cancelForceLoadingForImageReceiver(final ImageReceiver imageReceiver)` -> `void`
- `cancelLoadHttpFile(String url)` -> `void`
- `cancelLoadingForImageReceiver(final ImageReceiver imageReceiver, final boolean cancelAll)` -> `void`
- `changeFileLoadingPriorityForImageReceiver(ImageReceiver imageReceiver)` -> `void`
- `checkMediaPaths()` -> `void`
- `checkMediaPaths(Runnable after)` -> `void`
- `clearMemory()` -> `void`
- `createMediaPaths()` -> `SparseArray<File>`
- `static createStripedBitmap(ArrayList<TLRPC.PhotoSize> thumbs)` -> `Drawable`
- `static decompressGzip(File file)` -> `String`
- `decrementUseCount(String key)` -> `boolean`
- `static fileToSize(String path, boolean forceCacheDir)` -> `TLRPC.PhotoSize`
- `static fillPhotoSizeWithBytes(TLRPC.PhotoSize photoSize)` -> `void`
- `static generateMessageThumb(TLRPC.Message message)` -> `MessageThumb`
- `getCacheOutQueue()` -> `DispatchQueuePriority`
- `getFileProgress(String location)` -> `Float`
- `getFileProgressSizes(String location)` -> `long[]`
- `getFromMemCache(String key)` -> `BitmapDrawable`
- `static getHttpFileName(String url)` -> `String`
- `static getHttpFilePath(String url, String defaultExt)` -> `File`
- `static getHttpUrlExtension(String url, String defaultExt)` -> `String`
- `getImageFromMemory(TLObject fileLocation, String httpUrl, String filter)` -> `BitmapDrawable`
- `static getInstance()` -> `ImageLoader`
- `getLottieMemCahce()` -> `LruCache<BitmapDrawable>`
- `getReplacedKey(String oldKey)` -> `String`
- `static getStrippedPhotoBitmap(byte[] photoBytes, String filter)` -> `Bitmap`
- `static hasAutoplayFilter(String s)` -> `boolean`
- `hasLottieMemCache(String key)` -> `boolean`
- `incrementUseCount(String key)` -> `void`
- `static isHttpUrl(String url)` -> `boolean`
- `isInMemCache(String key, boolean animated)` -> `boolean`
- `isLoadingHttpFile(String url)` -> `boolean`
- `static isSafeHttpUrl(URL url)` -> `boolean`
- `static isSdCardPath(File videoFile)` -> `boolean`
- `static loadBitmap(String path, Uri uri, float maxWidth, float maxHeight, boolean useMaxScale)` -> `Bitmap`
- `loadHttpFile(String url, String defaultExt, int currentAccount)` -> `void`
- `loadImageForImageReceiver(ImageReceiver imageReceiver)` -> `void`
- `loadImageForImageReceiver(ImageReceiver imageReceiver, List<ImageReceiver> preloadReceiver)` -> `void`
- `moveToFront(String key)` -> `void`
- `onFragmentStackChanged()` -> `void`
- `preloadArtwork(String athumbUrl)` -> `void`
- `putImageToCache(BitmapDrawable bitmap, String key, boolean smallImage)` -> `void`
- `putThumbsToCache(ArrayList<MessageThumb> updateMessageThumbs)` -> `void`
- `removeImage(String key)` -> `void`
- `removeTestWebFile(String url)` -> `void`
- `replaceImageInCache(final String oldKey, final String newKey, final ImageLocation newLocation, boolean post)` -> `void`
- `static saveMessageThumbs(TLRPC.Message message)` -> `void`
- `static saveMessageThumbs(TLRPC.Message message, TLRPC.MessageMedia media)` -> `void`
- `static saveMessagesThumbs(ArrayList<TLRPC.Message> messages)` -> `void`
- `static scaleAndSaveImage(Bitmap bitmap, float maxWidth, float maxHeight, int quality, boolean cache)` -> `TLRPC.PhotoSize`
- `static scaleAndSaveImage(TLRPC.PhotoSize photoSize, Bitmap bitmap, float maxWidth, float maxHeight, int quality, boolean cache, boolean forceCacheDir)` -> `TLRPC.PhotoSize`
- `static scaleAndSaveImage(Bitmap bitmap, float maxWidth, float maxHeight, int quality, boolean cache, int minWidth, int minHeight)` -> `TLRPC.PhotoSize`
- `static scaleAndSaveImage(Bitmap bitmap, float maxWidth, float maxHeight, boolean progressive, int quality, boolean cache, int minWidth, int minHeight)` -> `TLRPC.PhotoSize`
- `static scaleAndSaveImage(Bitmap bitmap, Bitmap.CompressFormat compressFormat, float maxWidth, float maxHeight, int quality, boolean cache, int minWidth, int minHeight)` -> `TLRPC.PhotoSize`
- `static scaleAndSaveImage(TLRPC.PhotoSize photoSize, Bitmap bitmap, Bitmap.CompressFormat compressFormat, boolean progressive, float maxWidth, float maxHeight, int quality, boolean cache, int minWidth, int minHeight, boolean forceCacheDir)` -> `TLRPC.PhotoSize`
- `static shouldSendImageAsDocument(String path, Uri uri)` -> `boolean`

## `org.telegram.messenger.ImageLoader$ArtworkLoadTask`
- `doInBackground(Void... voids)` -> `String`
- `onCancelled()` -> `void`
- `onPostExecute(final String result)` -> `void`

## `org.telegram.messenger.ImageLoader$CacheImage`
- `addImageReceiver(ImageReceiver imageReceiver, String key, String filter, int type, int guid)` -> `void`
- `changePriority(int newFileLoaderPriority)` -> `void`
- `removeImageReceiver(ImageReceiver imageReceiver)` -> `void`
- `replaceImageReceiver(ImageReceiver imageReceiver, String key, String filter, int type, int guid)` -> `void`
- `setImageAndClear(final Drawable image, String decrementKey)` -> `void`
- `setImageReceiverGuid(ImageReceiver imageReceiver, int guid)` -> `void`

## `org.telegram.messenger.ImageLoader$CacheOutTask`
- `cancel()` -> `void`
- `run()` -> `void`

## `org.telegram.messenger.ImageLoader$HttpFileTask`
- `doInBackground(Void... voids)` -> `Boolean`
- `onCancelled()` -> `void`
- `onPostExecute(Boolean result)` -> `void`

## `org.telegram.messenger.ImageLoader$HttpImageTask`
- `doInBackground(Void... voids)` -> `Boolean`
- `onCancelled()` -> `void`
- `onPostExecute(final Boolean result)` -> `void`

## `org.telegram.messenger.ImageLoader$ThumbGenerateTask`
- `run()` -> `void`

## `org.telegram.messenger.ImageLocation`
- `static getForChat(TLGen_Chat chat, int type)` -> `ImageLocation`
- `static getForChat(int currentAccount, TLGen_Chat chat, int type)` -> `ImageLocation`
- `static getForDocument(TLRPC.Document document)` -> `ImageLocation`
- `static getForDocument(TLRPC.VideoSize videoSize, TLRPC.Document document)` -> `ImageLocation`
- `static getForDocument(TLRPC.PhotoSize photoSize, TLRPC.Document document)` -> `ImageLocation`
- `static getForInstantFile(WebInstantView.WebPhoto instantFile)` -> `ImageLocation`
- `static getForLocal(TLRPC.FileLocation location)` -> `ImageLocation`
- `static getForMessage(TLRPC.PhotoSize photoSize, TLRPC.Message message)` -> `ImageLocation`
- `static getForObject(TLRPC.PhotoSize photoSize, TLObject object)` -> `ImageLocation`
- `static getForPath(String path)` -> `ImageLocation`
- `static getForPhoto(TLRPC.PhotoSize photoSize, TLRPC.Photo photo)` -> `ImageLocation`
- `static getForPhoto(TLRPC.VideoSize videoSize, TLRPC.Photo photo)` -> `ImageLocation`
- `static getForSecureDocument(SecureDocument secureDocument)` -> `ImageLocation`
- `static getForSticker(TLRPC.PhotoSize photoSize, TLRPC.Document sticker, int thumbVersion)` -> `ImageLocation`
- `static getForStickerSet(TLRPC.StickerSet set)` -> `ImageLocation`
- `static getForUser(TLGen_User user, int type)` -> `ImageLocation`
- `static getForUser(int currentAccount, TLGen_User user, int type)` -> `ImageLocation`
- `static getForUserOrChat(TLObject object, int type)` -> `ImageLocation`
- `static getForUserOrChat(int currentAccount, TLObject object, int type)` -> `ImageLocation`
- `static getForVideoPath(String path)` -> `ImageLocation`
- `static getForWebFile(WebFile webFile)` -> `ImageLocation`
- `getKey(Object parentObject, Object fullObject, boolean url)` -> `String`
- `getSize()` -> `long`
- `static getStrippedKey(Object parentObject, Object fullObject, Object strippedObject)` -> `String`
- `isEncrypted()` -> `boolean`

## `org.telegram.messenger.ImageReceiver`
- `addDecorator(Decorator decorator)` -> `void`
- `addLoadingImageRunnable(Runnable loadOperationRunnable)` -> `void`
- `bumpPriority()` -> `void`
- `canInvertBitmap()` -> `boolean`
- `cancelLoadImage()` -> `void`
- `clearDecorators()` -> `void`
- `clearImage()` -> `void`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `getAllowStartAnimation()` -> `boolean`
- `getAlpha()` -> `float`
- `getAnimatedEmojiDrawable()` -> `AnimatedEmojiDrawable`
- `getAnimatedOrientation()` -> `int`
- `getAnimation()` -> `AnimatedFileDrawable`
- `getAutoRepeat()` -> `int`
- `static getAvatarLocalFile(int currentAccount, TLObject obj)` -> `File`
- `getBitmap()` -> `Bitmap`
- `getBitmapHeight()` -> `int`
- `getBitmapSafe()` -> `BitmapHolder`
- `getBitmapWidth()` -> `int`
- `getCacheType()` -> `int`
- `getCenterX()` -> `float`
- `getCenterY()` -> `float`
- `getCurrentAccount()` -> `int`
- `getCurrentAlpha()` -> `float`
- `getDrawRegion()` -> `RectF`
- `getDrawable()` -> `Drawable`
- `getDrawableSafe()` -> `BitmapHolder`
- `getExt()` -> `String`
- `getFileLoadingPriority()` -> `int`
- `getImageAspectRatio()` -> `float`
- `getImageDrawable()` -> `Drawable`
- `getImageFilter()` -> `String`
- `getImageHeight()` -> `float`
- `getImageKey()` -> `String`
- `getImageLocation()` -> `ImageLocation`
- `getImageWidth()` -> `float`
- `getImageX()` -> `float`
- `getImageX2()` -> `float`
- `getImageY()` -> `float`
- `getImageY2()` -> `float`
- `getInvert()` -> `int`
- `getLoadingOperations()` -> `ArrayList<Runnable>`
- `getLottieAnimation()` -> `RLottieDrawable`
- `getMark()` -> `Object`
- `getMediaDrawable()` -> `Drawable`
- `getMediaFilter()` -> `String`
- `getMediaKey()` -> `String`
- `getMediaLocation()` -> `ImageLocation`
- `getNewGuid()` -> `int`
- `getOrientation()` -> `int`
- `getParam()` -> `int`
- `getParentObject()` -> `Object`
- `getParentPosition(int[] position)` -> `void`
- `getParentView()` -> `View`
- `getPressed()` -> `boolean`
- `getQualityThumbDocument()` -> `TLRPC.Document`
- `getRoundRadius()` -> `int[]`
- `getRoundRadius(boolean includingEmpty)` -> `int[]`
- `getSize()` -> `long`
- `getStaticThumb()` -> `Drawable`
- `getStrippedLocation()` -> `ImageLocation`
- `getTag(int type)` -> `int`
- `getThumb()` -> `Drawable`
- `getThumbBitmap()` -> `Bitmap`
- `getThumbBitmapSafe()` -> `BitmapHolder`
- `getThumbFilter()` -> `String`
- `getThumbKey()` -> `String`
- `getThumbLocation()` -> `ImageLocation`
- `getUniqKeyPrefix()` -> `String`
- `getVisible()` -> `boolean`
- `hasBitmapImage()` -> `boolean`
- `hasImageLoaded()` -> `boolean`
- `hasImageSet()` -> `boolean`
- `hasMediaSet()` -> `boolean`
- `hasNotThumb()` -> `boolean`
- `hasNotThumbOrOnlyStaticThumb()` -> `boolean`
- `hasStaticThumb()` -> `boolean`
- `isAllowStartAnimation()` -> `boolean`
- `isAnimationRunning()` -> `boolean`
- `isAspectFit()` -> `boolean`
- `isAttachedToWindow()` -> `boolean`
- `isCrossfadingWithOldImage()` -> `boolean`
- `isCurrentKeyQuality()` -> `boolean`
- `isForceLoding()` -> `boolean`
- `isForcePreview()` -> `boolean`
- `isInsideImage(float x, float y)` -> `boolean`
- `isLottieRunning()` -> `boolean`
- `isNeedsQualityThumb()` -> `boolean`
- `isShouldGenerateQualityThumb()` -> `boolean`
- `moveImageToFront()` -> `void`
- `moveLottieToFront()` -> `void`
- `onAttachedToWindow()` -> `boolean`
- `onDetachedFromWindow()` -> `void`
- `recycleBitmap(String newKey, int type)` -> `void`
- `releaseOldImageIfReplaced()` -> `void`
- `setAllowDecodeSingleFrame(boolean value)` -> `void`
- `setAllowDrawWhileCacheGenerating(boolean allow)` -> `void`
- `setAllowLoadingOnAttachedOnly(boolean b)` -> `void`
- `setAllowLottieVibration(boolean allow)` -> `void`
- `setAllowStartAnimation(boolean value)` -> `void`
- `setAllowStartLottieAnimation(boolean value)` -> `void`
- `setAspectFit(boolean value)` -> `void`
- `setAutoRepeat(int value)` -> `void`
- `setAutoRepeatCount(int count)` -> `void`
- `setAutoRepeatTimeout(long timeout)` -> `void`
- `setBackupImage()` -> `boolean`
- `setBlendMode(Object mode)` -> `void`
- `setCrossfadeByScale(float value)` -> `void`
- `setCrossfadeDuration(int duration)` -> `void`
- `setCrossfadeWithOldImage(boolean value)` -> `void`
- `setCurrentAccount(int value)` -> `void`
- `setCurrentTime(long time)` -> `void`
- `setDelegate(ImageReceiverDelegate delegate)` -> `void`
- `setEmojiPaused(boolean paused)` -> `void`
- `setFileLoadingPriority(int fileLoadingPriority)` -> `void`
- `setForUserOrChat(TLObject object, Drawable avatarDrawable)` -> `void`
- `setForUserOrChat(TLObject object, Drawable avatarDrawable, Object parentObject)` -> `void`
- `setForUserOrChat(TLObject object, Drawable avatarDrawable, Object parentObject, boolean animationEnabled, int vectorType, boolean big)` -> `void`
- `setForceCrossfade(boolean value)` -> `void`
- `setForceLoading(boolean value)` -> `void`
- `setForceNotMedia(boolean value)` -> `void`
- `setForcePreview(boolean value)` -> `void`
- `setGradientBitmap(Bitmap bitmap)` -> `void`
- `setIgnoreImageSet(boolean value)` -> `void`
- `setImage(ImageLocation imageLocation, String imageFilter, Drawable thumb, String ext, Object parentObject, int cacheType)` -> `void`
- `setImage(ImageLocation imageLocation, String imageFilter, Drawable thumb, long size, String ext, Object parentObject, int cacheType)` -> `void`
- `setImage(String imagePath, String imageFilter, Drawable thumb, String ext, long size)` -> `void`
- `setImage(ImageLocation imageLocation, String imageFilter, ImageLocation thumbLocation, String thumbFilter, String ext, Object parentObject, int cacheType)` -> `void`
- `setImage(ImageLocation imageLocation, String imageFilter, ImageLocation thumbLocation, String thumbFilter, long size, String ext, Object parentObject, int cacheType)` -> `void`
- `setImage(ImageLocation fileLocation, String fileFilter, ImageLocation thumbLocation, String thumbFilter, Drawable thumb, Object parentObject, int cacheType)` -> `void`
- `setImage(ImageLocation fileLocation, String fileFilter, ImageLocation thumbLocation, String thumbFilter, Drawable thumb, long size, String ext, Object parentObject, int cacheType)` -> `void`
- `setImage(ImageLocation mediaLocation, String mediaFilter, ImageLocation imageLocation, String imageFilter, ImageLocation thumbLocation, String thumbFilter, Drawable thumb, long size, String ext, Object parentObject, int cacheType)` -> `void`
- `setImageBitmap(Bitmap bitmap)` -> `void`
- `setImageBitmap(Drawable bitmap)` -> `void`
- `setImageBitmapByKey(Drawable drawable, String key, int type, boolean memCache, int guid)` -> `boolean`
- `setImageCoords(float x, float y, float width, float height)` -> `void`
- `setImageCoords(Rect bounds)` -> `void`
- `setImageCoords(RectF bounds)` -> `void`
- `setImageWidth(int width)` -> `void`
- `setImageX(float x)` -> `void`
- `setImageY(float y)` -> `void`
- `setInvalidateAll(boolean value)` -> `void`
- `setLayerNum(int value)` -> `void`
- `setManualAlphaAnimator(boolean value)` -> `void`
- `setMark(Object mark)` -> `void`
- `setMediaStartEndTime(long startTime, long endTime)` -> `void`
- `setNeedsQualityThumb(boolean value)` -> `void`
- `setOrientation(int angle, boolean center)` -> `void`
- `setOrientation(int angle, int invert, boolean center)` -> `void`
- `setParam(int value)` -> `void`
- `setParentView(View view)` -> `void`
- `setPreloadingReceivers(List<ImageReceiver> preloadReceivers)` -> `void`
- `setPressed(int value)` -> `void`
- `setQualityThumbDocument(TLRPC.Document document)` -> `void`
- `setRoundRadius(int value)` -> `void`
- `setRoundRadius(int tl, int tr, int br, int bl)` -> `void`
- `setRoundRadius(int[] value)` -> `void`
- `setRoundRadiusEnabled(boolean enabled)` -> `void`
- `setShouldGenerateQualityThumb(boolean value)` -> `void`
- `setSideClip(float value)` -> `void`
- `setSkipUpdateFrame(boolean skipUpdateFrame)` -> `void`
- `setStrippedLocation(ImageLocation location)` -> `void`
- `setTag(int value, int type)` -> `void`
- `setUniqKeyPrefix(String prefix)` -> `void`
- `setUseSharedAnimationQueue(boolean value)` -> `void`
- `setVideoThumbIsSame(boolean b)` -> `void`
- `setVisible(boolean value, boolean invalidate)` -> `void`
- `setVisibleInvalidate(Runnable invalidate)` -> `void`
- `startAnimation()` -> `void`
- `startAnimation(boolean force)` -> `void`
- `startCrossfadeFromStaticThumb(Bitmap thumb)` -> `void`
- `startCrossfadeFromStaticThumb(Drawable thumb)` -> `void`
- `stopAnimation()` -> `void`
- `updateStaticDrawableThump(Bitmap bitmap)` -> `void`
- `updateThumbShaderMatrix()` -> `boolean`

## `org.telegram.messenger.ImageReceiver$BitmapHolder`
- `getHeight()` -> `int`
- `getKey()` -> `String`
- `getWidth()` -> `int`
- `isRecycled()` -> `boolean`
- `release()` -> `void`

## `org.telegram.messenger.ImageReceiver$Decorator`
- `onAttachedToWindow(ImageReceiver imageReceiver)` -> `void`
- `onDetachedFromWidnow()` -> `void`

## `org.telegram.messenger.ImageReceiver$ImageReceiverDelegate`
- `didSetImageBitmap(int type, String key, Drawable drawable)` -> `default void`
- `onAnimationReady(ImageReceiver imageReceiver)` -> `default void`

## `org.telegram.messenger.ImportingService`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `onBind(Intent arg2)` -> `IBinder`
- `onDestroy()` -> `void`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `onTimeout(int startId, int fgsType)` -> `void`

## `org.telegram.messenger.KeepAliveJob`
- `static finishJob()` -> `void`
- `onHandleWork(Intent intent)` -> `void`
- `static startJob()` -> `void`

## `org.telegram.messenger.LanguageDetector`
- `static detectLanguage(String text, StringCallback onSuccess, ExceptionCallback onFail)` -> `void`
- `static detectLanguage(String text, StringCallback onSuccess, ExceptionCallback onFail, boolean initializeFirst)` -> `void`
- `static hasSupport()` -> `boolean`

## `org.telegram.messenger.LiteMode`
- `static addOnPowerSaverAppliedListener(Utilities.Callback<Boolean> listener)` -> `void`
- `static getBatteryLevel()` -> `int`
- `static getPowerSaverLevel()` -> `int`
- `static getValue()` -> `int`
- `static getValue(boolean ignorePowerSaving)` -> `int`
- `static isBlurSupported()` -> `boolean`
- `static isEnabled(int flag)` -> `boolean`
- `static isEnabledSetting(int flag)` -> `boolean`
- `static isPowerSaverApplied()` -> `boolean`
- `static loadPreference()` -> `void`
- `static registerBatteryReceiver()` -> `void`
- `static removeOnPowerSaverAppliedListener(Utilities.Callback<Boolean> listener)` -> `void`
- `static savePreference()` -> `void`
- `static setAllFlags(int flags)` -> `void`
- `static setPowerSaverLevel(int value)` -> `void`
- `static toggleFlag(int flag)` -> `void`
- `static toggleFlag(int flag, boolean enabled)` -> `void`
- `static updatePresets(TLGen_JSONValue_jsonObject json)` -> `void`

## `org.telegram.messenger.LiteMode$BatteryReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.LocaleController`
- `static addNbsp(String src)` -> `String`
- `applyLanguage(LocaleInfo localeInfo, boolean override, boolean init, final int currentAccount)` -> `int`
- `applyLanguage(final LocaleInfo localeInfo, boolean override, boolean init, boolean fromFile, boolean force, final int currentAccount, Runnable onDone)` -> `int`
- `applyLanguageFile(File file, int currentAccount)` -> `boolean`
- `static bold(CharSequence text)` -> `CharSequence`
- `calculateTranslatedCount(HashMap<String, String> map)` -> `int`
- `cancelRemoteLanguageRequest(int requestId)` -> `void`
- `checkForcePatchLangpack(int currentAccount, Runnable ifDone)` -> `void`
- `checkPatchLangpack(int currentAccount)` -> `void`
- `checkUpdateForCurrentRemoteLocale(int currentAccount, int version, int baseVersion)` -> `void`
- `deleteLanguage(LocaleInfo localeInfo, int currentAccount)` -> `boolean`
- `static ensureImperialSystemInit()` -> `void`
- `static fixNumbers(CharSequence numbers)` -> `String`
- `static formatCallDuration(int duration)` -> `String`
- `formatCurrencyDecimalString(long amount, String type, boolean inludeType)` -> `String`
- `formatCurrencyString(long amount, String type)` -> `String`
- `formatCurrencyString(long amount, boolean fixAnything, boolean withExp, boolean editText, String type)` -> `String`
- `static formatDate(long date)` -> `String`
- `static formatDate(long date, boolean withToday)` -> `String`
- `static formatDateAudio(long date, boolean shortFormat)` -> `String`
- `static formatDateCallLog(long date)` -> `String`
- `static formatDateChat(long date)` -> `String`
- `static formatDateChat(long date, boolean checkYear)` -> `String`
- `static formatDateForBan(long date)` -> `String`
- `static formatDateOnline(long date, boolean[] madeShorter)` -> `String`
- `static formatDateTime(long date, boolean useToday)` -> `String`
- `static formatDistance(float distance, int type)` -> `String`
- `static formatDistance(float distance, int type, Boolean useImperial)` -> `String`
- `static formatDuration(int duration)` -> `String`
- `static formatEntityFormattedDate(TLRPC.TL_messageEntityFormattedDate e)` -> `String`
- `static formatEntityFormattedDate(TLRPC.TL_messageEntityFormattedDate e, boolean forceFull)` -> `String`
- `static formatImportedDate(long date)` -> `String`
- `static formatJoined(long date)` -> `String`
- `static formatLocationLeftTime(int time)` -> `String`
- `static formatLocationUpdateDate(long date)` -> `String`
- `static formatNumber(long count, char symbol)` -> `String`
- `static formatNumberWithMillion(long count, char symbol)` -> `String`
- `static formatPluralSpannable(String key, int plural, CharSequence... args)` -> `CharSequence`
- `static formatPluralString(String key, int plural, Object... args)` -> `String`
- `static formatPluralStringComma(String key, int plural)` -> `String`
- `static formatPluralStringComma(String key, int plural, Object... args)` -> `String`
- `static formatPluralStringComma(String key, int plural, char symbol)` -> `String`
- `static formatPluralStringComma(String key, int plural, char symbol, Object... args)` -> `String`
- `static formatPluralStringSpaced(String key, int plural)` -> `String`
- `static formatPluralStringSpaced(String key, int plural, Object... args)` -> `String`
- `static formatPmEditedDate(long date)` -> `String`
- `static formatPmFwdDate(long date)` -> `String`
- `static formatPmSeenDate(long date)` -> `String`
- `static formatPmSentDate(long date)` -> `String`
- `static formatPollEndTime(int seconds, boolean resultsHidden)` -> `String`
- `static formatRelativeDate(long dateDiffSeconds)` -> `String`
- `static formatSectionDate(long date)` -> `String`
- `static formatSeenDate(long date)` -> `String`
- `static formatShortDate(long date)` -> `String`
- `static formatShortDateTime(long date)` -> `String`
- `static formatShortDuration(int duration)` -> `String`
- `static formatShortDuration2(int time)` -> `String`
- `static formatShortNumber(int number, int[] rounded)` -> `String`
- `static formatSmallDateChat(long date)` -> `String`
- `static formatSmallDateChat(long date, boolean full)` -> `String`
- `static formatSpannable(@StringRes int res, Object... args)` -> `CharSequence`
- `static formatSpannable(String key, int res, Object... args)` -> `CharSequence`
- `static formatStartsTime(long date, int type)` -> `String`
- `static formatStartsTime(long date, int type, boolean needToday)` -> `String`
- `static formatStatusExpireDateTime(long date)` -> `String`
- `static formatStoryDate(long date)` -> `String`
- `static formatString(@StringRes int res, Object... args)` -> `String`
- `static formatString(String key, int res, Object... args)` -> `String`
- `static formatStringSimple(String string, Object... args)` -> `String`
- `static formatTTLString(int ttl)` -> `String`
- `static formatTodoCompletedDate(long date)` -> `String`
- `static formatUserStatus(int currentAccount, TLGen_User user)` -> `String`
- `static formatUserStatus(int currentAccount, TLGen_User user, boolean[] isOnline)` -> `String`
- `static formatUserStatus(int currentAccount, TLGen_User user, boolean[] isOnline, boolean[] madeShorter)` -> `String`
- `static formatYearMont(long date, boolean alwaysShowYear)` -> `String`
- `static formatYearMonthDay(long date, boolean alwaysShowYear)` -> `String`
- `getBuiltinLanguageByPlural(String plural)` -> `LocaleInfo`
- `getChatDate()` -> `FastDateFormat`
- `getChatDateShort()` -> `FastDateFormat`
- `getChatFullDate()` -> `FastDateFormat`
- `static getCountryName(String code)` -> `String`
- `static getCountryName(String code, int fragmentResId)` -> `String`
- `static getCountryWithFlag(String code, int textSizeDp)` -> `CharSequence`
- `static getCountryWithFlag(String code, int textSizeDp, int fragmentResId)` -> `CharSequence`
- `static getCurrencyExpDivider(String type)` -> `int`
- `static getCurrentLanguageName()` -> `String`
- `getCurrentLocale()` -> `Locale`
- `getCurrentLocaleInfo()` -> `LocaleInfo`
- `getFormatterBannedUntil()` -> `FastDateFormat`
- `getFormatterBannedUntilThisYear()` -> `FastDateFormat`
- `getFormatterBoostExpired()` -> `FastDateFormat`
- `getFormatterConstDay()` -> `FastDateFormat`
- `getFormatterDay()` -> `FastDateFormat`
- `getFormatterDayMonth()` -> `FastDateFormat`
- `getFormatterDayWithSeconds()` -> `FastDateFormat`
- `getFormatterGiveawayCard()` -> `FastDateFormat`
- `getFormatterGiveawayMonthDay()` -> `FastDateFormat`
- `getFormatterGiveawayMonthDayYear()` -> `FastDateFormat`
- `getFormatterMonthOnly()` -> `FastDateFormat`
- `getFormatterMonthYear()` -> `FastDateFormat`
- `getFormatterScheduleDay()` -> `FastDateFormat`
- `getFormatterScheduleSend(int n)` -> `FastDateFormat`
- `getFormatterScheduleYear()` -> `FastDateFormat`
- `getFormatterStats()` -> `FastDateFormat`
- `getFormatterWeek()` -> `FastDateFormat`
- `getFormatterWeekLong()` -> `FastDateFormat`
- `getFormatterYear()` -> `FastDateFormat`
- `getFormatterYearMax()` -> `FastDateFormat`
- `static getInstance()` -> `LocaleController`
- `static getLanguageFlag(String countryCode)` -> `String`
- `getLanguageFromDict(String key)` -> `LocaleInfo`
- `static getLocaleAlias(String code)` -> `String`
- `static getLocaleStringIso639()` -> `String`
- `static getPluralString(String key, int plural)` -> `String`
- `static getServerString(String key)` -> `String`
- `static getString(@StringRes int res)` -> `String`
- `static getString(String key, @StringRes int res)` -> `String`
- `static getString(String key)` -> `String`
- `static getStringParamForNumber(int number)` -> `String`
- `getSystemDefaultLocale()` -> `Locale`
- `static getSystemLocaleStringIso639()` -> `String`
- `static getTimeZoneName(String timeZoneId, boolean full)` -> `String`
- `getTranslitString(String src)` -> `String`
- `getTranslitString(String src, boolean onlyEnglish)` -> `String`
- `getTranslitString(String src, boolean ru, boolean onlyEnglish)` -> `String`
- `static getUseImperialSystemType()` -> `boolean`
- `isCurrentLocalLocale()` -> `boolean`
- `static isRTLCharacter(char ch)` -> `boolean`
- `loadRemoteLanguages(final int currentAccount)` -> `void`
- `loadRemoteLanguages(final int currentAccount, boolean applyCurrent)` -> `void`
- `static nullable(String val)` -> `String`
- `onDeviceConfigurationChange(Configuration newConfig)` -> `void`
- `recreateFormatters()` -> `void`
- `reloadCurrentRemoteLocale(int currentAccount, String langCode, boolean force, Runnable onDone)` -> `void`
- `static resetImperialSystemType()` -> `void`
- `saveRemoteLocaleStrings(LocaleInfo localeInfo, final TLGen_LangPackDifference difference, int currentAccount, Runnable onDone)` -> `void`
- `saveRemoteLocaleStringsForCurrentLocale(final TLGen_LangPackDifference difference, int currentAccount)` -> `void`
- `static stringForMessageListDate(long date)` -> `String`

## `org.telegram.messenger.LocaleController$LangpackRequest`
- `runWaiters()` -> `void`

## `org.telegram.messenger.LocaleController$LocaleInfo`
- `static createWithString(String string)` -> `LocaleInfo`
- `getBaseLangCode()` -> `String`
- `getKey()` -> `String`
- `getLangCode()` -> `String`
- `getPathToBaseFile()` -> `File`
- `getPathToFile()` -> `File`
- `getSaveString()` -> `String`
- `hasBaseLang()` -> `boolean`
- `isBuiltIn()` -> `boolean`
- `isLocal()` -> `boolean`
- `isRemote()` -> `boolean`
- `isUnofficial()` -> `boolean`

## `org.telegram.messenger.LocaleController$PluralRules_Arabic`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Balkan`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Breton`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Czech`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_French`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Langi`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Latvian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Lithuanian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Macedonian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Maltese`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_None`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_One`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Polish`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Romanian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Serbian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Slovenian`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Tachelhit`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Two`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Welsh`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$PluralRules_Zero`
- `quantityForNumber(int count)` -> `int`

## `org.telegram.messenger.LocaleController$RelativeIcu`
- `static format(long diffMillis, Locale locale)` -> `String`

## `org.telegram.messenger.LocaleController$TimeZoneChangedReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.LocationController`
- `addSharingLocation(TLRPC.Message message)` -> `void`
- `cleanup()` -> `void`
- `static countryCodeToEmoji(String code)` -> `String`
- `static detectOcean(double x, double y)` -> `String`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `static fetchLocationAddress(Location location, LocationFetchCallback callback)` -> `void`
- `static fetchLocationAddress(Location location, int type, LocationFetchCallback callback)` -> `void`
- `static getHeading(Location location)` -> `int`
- `static getInstance(int num)` -> `LocationController`
- `getLastKnownLocation()` -> `Location`
- `static getLocationsCount()` -> `int`
- `getSharingLocationInfo(long did)` -> `SharingLocationInfo`
- `isSharingLocation(long did)` -> `boolean`
- `loadLiveLocations(long did)` -> `void`
- `markLiveLoactionsAsRead(long dialogId)` -> `void`
- `static onAppResumed()` -> `void`
- `onConnected(Bundle bundle)` -> `void`
- `onConnectionFailed()` -> `void`
- `onConnectionSuspended(int i)` -> `void`
- `removeAllLocationSharings()` -> `void`
- `removeSharingLocation(final long did)` -> `void`
- `setMapLocation(Location location, boolean first)` -> `void`
- `setNewLocationEndWatchTime()` -> `void`
- `setProximityLocation(long did, int meters, boolean broadcast)` -> `boolean`
- `startFusedLocationRequest(boolean permissionsGranted)` -> `void`
- `update()` -> `void`

## `org.telegram.messenger.LocationController$FusedLocationListener`
- `onLocationChanged(Location location)` -> `void`

## `org.telegram.messenger.LocationController$GpsLocationListener`
- `onLocationChanged(Location location)` -> `void`
- `onProviderDisabled(String provider)` -> `void`
- `onProviderEnabled(String provider)` -> `void`
- `onStatusChanged(String provider, int status, Bundle extras)` -> `void`

## `org.telegram.messenger.LocationSharingService`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `static hidePausedNotification()` -> `void`
- `onBind(Intent arg2)` -> `IBinder`
- `onCreate()` -> `void`
- `onDestroy()` -> `void`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `static showPausedNotification()` -> `void`

## `org.telegram.messenger.LruCache`
- `contains(String key)` -> `boolean`
- `entryRemoved(boolean evicted, String key, T oldValue, T newValue)` -> `void`
- `entrySet()` -> `Set<Map.Entry<String, T>>`
- `evictAll()` -> `void`
- `get(String key)` -> `T`
- `getFilterKeys(String key)` -> `ArrayList<String>`
- `maxSize()` -> `int`
- `moveToFront(String key)` -> `void`
- `put(String key, T value)` -> `T`
- `remove(String key)` -> `T`
- `size()` -> `int`
- `sizeOf(String key, T value)` -> `int`

## `org.telegram.messenger.MediaDataController`
- `static addAnimatedEmojiSpans(ArrayList<TLRPC.MessageEntity> entities, CharSequence messageText, Paint.FontMetricsInt fontMetricsInt)` -> `void`
- `addNewStickerSet(TLRPC.TL_messages_stickerSet set)` -> `void`
- `addRecentGif(TLRPC.Document document, int date, boolean showReplaceBulletin)` -> `void`
- `addRecentSticker(int type, Object parentObject, TLRPC.Document document, int date, boolean remove)` -> `void`
- `addStyle(int flags, int spanStart, int spanEnd, ArrayList<TLRPC.MessageEntity> entities)` -> `void`
- `static addStyleToText(TextStyleSpan span, int start, int end, Spannable editable, boolean allowIntersection)` -> `void`
- `static addTextStyleRuns(MessageObject msg, Spannable text)` -> `void`
- `static addTextStyleRuns(TLGen_DraftMessage msg, Spannable text, int allowedFlags)` -> `void`
- `static addTextStyleRuns(MessageObject msg, Spannable text, int allowedFlags)` -> `void`
- `static addTextStyleRuns(ArrayList<TLRPC.MessageEntity> entities, CharSequence messageText, Spannable text)` -> `void`
- `static addTextStyleRuns(ArrayList<TLRPC.MessageEntity> entities, CharSequence messageText, Spannable text, int allowedFlags)` -> `void`
- `applyAttachMenuBot(TLGen_AttachMenuBotsBot attachMenuBot)` -> `void`
- `areAllTrendingStickerSetsUnread(boolean emoji)` -> `boolean`
- `areStickersLoaded(int type)` -> `boolean`
- `beginTransaction()` -> `void`
- `botInAttachMenu(long id)` -> `boolean`
- `buildShortcuts()` -> `void`
- `static calcDocumentsHash(ArrayList<TLRPC.Document> arrayList)` -> `long`
- `static calcDocumentsHash(ArrayList<TLRPC.Document> arrayList, int maxCount)` -> `long`
- `static calcHash(long hash, long id)` -> `long`
- `calcNewHash(int type)` -> `void`
- `static canAddMessageToMedia(TLRPC.Message message)` -> `boolean`
- `canAddStickerToFavorites()` -> `boolean`
- `canCreateAttachedMenuBotShortcut(long botId)` -> `boolean`
- `static canShowAttachMenuBot(TLGen_AttachMenuBot bot, TLObject peer)` -> `boolean`
- `static canShowAttachMenuBotForTarget(TLGen_AttachMenuBot bot, String target)` -> `boolean`
- `cancelRemovingStickerSet(long id)` -> `boolean`
- `cancelSearchStickers(SearchStickersKey key)` -> `void`
- `checkAllMedia(boolean force)` -> `void`
- `checkDefaultTopicIcons()` -> `void`
- `checkFeaturedEmoji()` -> `void`
- `checkFeaturedStickers()` -> `void`
- `checkGenericAnimations()` -> `void`
- `checkMenuBots(boolean atStart)` -> `void`
- `checkPremiumGiftStickers()` -> `void`
- `checkPremiumPromo()` -> `void`
- `checkReactions()` -> `void`
- `checkRingtones(boolean force)` -> `void`
- `checkStickers(int type)` -> `void`
- `checkTonGiftStickers()` -> `void`
- `cleanDraft(long dialogId, long threadId, boolean replyOnly)` -> `void`
- `cleanup()` -> `void`
- `clearAllDrafts(boolean notify)` -> `void`
- `clearBotKeyboard(MessagesStorage.TopicKey topicKey, ArrayList<Integer> messages)` -> `void`
- `clearBotKeyboard(long dialogId)` -> `void`
- `clearDraftsFolderIds()` -> `void`
- `clearFoundMessageObjects()` -> `void`
- `clearRecentEmojiStatuses()` -> `ArrayList<TLRPC.EmojiStatus>`
- `clearRecentReactions()` -> `void`
- `clearRecentStickers()` -> `void`
- `clearTopPeers()` -> `void`
- `containsTopPeer(long uid)` -> `boolean`
- `endTransaction()` -> `void`
- `static entitiesEqual(TLRPC.MessageEntity entity1, TLRPC.MessageEntity entity2)` -> `boolean`
- `static entitiesEqual(ArrayList<TLRPC.MessageEntity> entities1, ArrayList<TLRPC.MessageEntity> entities2)` -> `boolean`
- `fetchEmojiStatuses(int type, boolean cache)` -> `void`
- `fetchNewEmojiKeywords(String[] langCodes)` -> `void`
- `fetchNewEmojiKeywords(String[] langCodes, boolean doNotFetchTwice)` -> `void`
- `fillWithAnimatedEmoji(ArrayList<KeywordResult> result, Integer maxAnimatedPerEmojiInput, boolean allowTopicIcons, boolean forcePremium, boolean includeOnlyTextColor, Runnable onDone)` -> `void`
- `findBotInAttachMenu(long id)` -> `TLGen_AttachMenuBot`
- `findStickerSetByNameInCache(String name, Utilities.Callback<TLRPC.TL_messages_stickerSet> whenFound)` -> `void`
- `generateEmojiPreviewThemes(final ArrayList<TLRPC.TL_theme> emojiPreviewThemes, int currentAccount)` -> `void`
- `getAiChatStyle(long dialogId)` -> `TLGen_InputAiComposeStyle`
- `getAllStickers()` -> `HashMap<String, ArrayList<TLRPC.Document>>`
- `getAllStickersFeatured()` -> `HashMap<String, ArrayList<TLRPC.Document>>`
- `static getAnimatedAttachMenuBotIcon(@NonNull TLGen_AttachMenuBot bot, boolean selected)` -> `TLGen_AttachMenuBotIcon`
- `getAnimatedEmojiByKeywords(String query, Utilities.Callback<ArrayList<Long>> onResult)` -> `void`
- `getArchivedStickersCount(int type)` -> `int`
- `getAttachMenuBots()` -> `TLGen_AttachMenuBots_attachMenuBots`
- `getBotInfoCached(long uid, long dialogId)` -> `TLGen_BotInfo`
- `getDefaultChannelEmojiStatuses()` -> `ArrayList<TLRPC.EmojiStatus>`
- `getDefaultEmojiStatuses()` -> `ArrayList<TLRPC.EmojiStatus>`
- `getDoubleTapReaction()` -> `String`
- `getDraft(long dialogId, long threadId)` -> `TLGen_DraftMessage`
- `getDraftFolderId(long dialogId)` -> `int`
- `getDraftMessage(long dialogId, long threadId)` -> `TLRPC.Message`
- `getDraftVoice(long dialog_id, long topic_id)` -> `DraftVoice`
- `getDrafts()` -> `LongSparseArray<LongSparseArray<TLGen_DraftMessage>>`
- `getEmojiAnimatedSticker(CharSequence message)` -> `TLRPC.Document`
- `getEmojiForSticker(long id)` -> `String`
- `getEmojiNames(String[] langCodes, String emoji, Utilities.Callback<ArrayList<String>> whenDone)` -> `void`
- `getEmojiSuggestions(String[] langCodes, String keyword, boolean fullMatch, KeywordResultCallback callback, boolean allowAnimated)` -> `void`
- `getEmojiSuggestions(String[] langCodes, String keyword, boolean fullMatch, KeywordResultCallback callback, final CountDownLatch sync, boolean allowAnimated)` -> `void`
- `getEmojiSuggestions(String[] langCodes, String keyword, boolean fullMatch, KeywordResultCallback callback, final CountDownLatch sync, boolean allowAnimated, boolean allowTopicIcons, boolean includeSingleEmoji, Integer maxAnimatedPerEmoji)` -> `void`
- `getEmojiSuggestions(String[] langCodes, String keyword, boolean fullMatch, KeywordResultCallback callback, final CountDownLatch sync, boolean allowAnimated, boolean allowTopicIcons, boolean includeSingleEmoji, boolean forcePremium, Integer maxAnimatedPerEmoji, boolean includeOnlyTextColor)` -> `void`
- `getEnabledReactionsList()` -> `List<TLGen_AvailableReaction>`
- `getEntities(CharSequence[] message, boolean allowStrike)` -> `ArrayList<TLRPC.MessageEntity>`
- `getEntities(CharSequence[] message, boolean allowStrike, boolean parseMarkdown)` -> `ArrayList<TLRPC.MessageEntity>`
- `getFeaturedEmojiSets()` -> `ArrayList<TLGen_StickerSetCovered>`
- `getFeaturedStickerSets()` -> `ArrayList<TLGen_StickerSetCovered>`
- `getFeaturedStickersHashWithoutUnread(boolean emoji)` -> `long`
- `getFoundMessageObjects()` -> `ArrayList<MessageObject>`
- `getGreetingsSticker()` -> `TLRPC.Document`
- `getGroupStickerSetById(TLRPC.StickerSet stickerSet)` -> `TLRPC.TL_messages_stickerSet`
- `static getInputStickerSet(TLRPC.StickerSet set)` -> `TLGen_InputStickerSet`
- `static getInputStickerSet(TLRPC.Document document)` -> `TLGen_InputStickerSet`
- `static getInputStickerSetItem(TLRPC.Document document, String emoji)` -> `TLRPC.TL_inputStickerSetItem`
- `static getInstance(int num)` -> `MediaDataController`
- `getLastSearchQuery()` -> `String`
- `getMask()` -> `int`
- `getMediaCount(long dialogId, long topicId, int type, int classGuid, boolean fromCache)` -> `void`
- `getMediaCounts(long dialogId, long topicId, int classGuid)` -> `void`
- `static getMediaType(TLRPC.Message message)` -> `int`
- `getOneThreadDraft(long dialogId)` -> `Pair<Long, TLGen_DraftMessage>`
- `static getPlaceholderStaticAttachMenuBotIcon(@NonNull TLGen_AttachMenuBot bot)` -> `TLGen_AttachMenuBotIcon`
- `getPremiumHintAnnualDiscount(boolean checkTransaction)` -> `Integer`
- `getPremiumPromo()` -> `TLRPC.TL_help_premiumPromo`
- `getReactionsList()` -> `List<TLGen_AvailableReaction>`
- `getReactionsMap()` -> `HashMap<String, TLGen_AvailableReaction>`
- `getRecentEmojiStatuses()` -> `ArrayList<TLRPC.EmojiStatus>`
- `getRecentGifs()` -> `ArrayList<TLRPC.Document>`
- `getRecentReactions()` -> `ArrayList<TLRPC.Reaction>`
- `getRecentStickers(int type)` -> `ArrayList<TLRPC.Document>`
- `getRecentStickers(int type, boolean firstEmpty)` -> `ArrayList<TLRPC.Document>`
- `getRecentStickersNoCopy(int type)` -> `ArrayList<TLRPC.Document>`
- `getSavedReactions()` -> `ArrayList<TLRPC.Reaction>`
- `getSearchCount()` -> `int`
- `getSearchPosition()` -> `int`
- `static getSideAttachMenuBotIcon(@NonNull TLGen_AttachMenuBot bot)` -> `TLGen_AttachMenuBotIcon`
- `static getSideMenuBotIcon(@NonNull TLGen_AttachMenuBot bot)` -> `TLGen_AttachMenuBotIcon`
- `static getStaticAttachMenuBotIcon(@NonNull TLGen_AttachMenuBot bot)` -> `TLGen_AttachMenuBotIcon`
- `getStickerByIds(int type)` -> `LongSparseArray<TLRPC.Document>`
- `getStickerSet(TLRPC.StickerSet set, boolean cacheOnly)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSet(TLGen_InputStickerSet inputStickerSet, boolean cacheOnly)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSet(TLGen_InputStickerSet inputStickerSet, Integer hash, boolean cacheOnly)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSet(TLGen_InputStickerSet inputStickerSet, Integer hash, boolean cacheOnly, Utilities.Callback<TLRPC.TL_messages_stickerSet> onResponse)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSet(TLGen_InputStickerSet inputStickerSet, Integer hash, boolean cacheOnly, boolean runWhenRemote, Utilities.Callback<TLRPC.TL_messages_stickerSet> onResponse)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSetByEmojiOrName(String emoji)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSetById(long id)` -> `TLRPC.TL_messages_stickerSet`
- `getStickerSetByName(String name)` -> `TLRPC.TL_messages_stickerSet`
- `static getStickerSetId(TLRPC.Document document)` -> `long`
- `getStickerSetName(long setId)` -> `String`
- `getStickerSets(int type)` -> `ArrayList<TLRPC.TL_messages_stickerSet>`
- `static getTextStyleRuns(ArrayList<TLRPC.MessageEntity> entities, CharSequence text, int allowedFlags)` -> `ArrayList<TextStyleSpan.TextStyleRun>`
- `getTopReactions()` -> `ArrayList<TLRPC.Reaction>`
- `getUnreadEmojiSets()` -> `ArrayList<Long>`
- `getUnreadStickerSets()` -> `ArrayList<Long>`
- `hasRecentGif(TLRPC.Document document)` -> `boolean`
- `increaseGuestRating(long uid)` -> `void`
- `increaseInlineRating(long uid)` -> `void`
- `increasePeerRaiting(long dialogId)` -> `void`
- `increaseWebappRating(long uid)` -> `void`
- `static inputSetKey(TLGen_InputStickerSet i)` -> `String`
- `installShortcut(long dialogId, int type)` -> `void`
- `installShortcut(long dialogId, int type, Utilities.Callback<Boolean> callback)` -> `void`
- `isLoadingStickers(int type)` -> `boolean`
- `isMenuBotsUpdatedLocal()` -> `boolean`
- `isMessageFound(int messageId, boolean mergeDialog)` -> `boolean`
- `isSearchLoading()` -> `boolean`
- `isShortcutAdded(long dialogId, int type)` -> `boolean`
- `isStickerInFavorites(TLRPC.Document document)` -> `boolean`
- `isStickerPackInstalled(long id)` -> `boolean`
- `isStickerPackInstalled(long id, boolean countForced)` -> `boolean`
- `isStickerPackInstalled(String name)` -> `boolean`
- `isStickerPackUnread(boolean emoji, long id)` -> `boolean`
- `jumpToSearchedMessage(int guid, int index)` -> `void`
- `loadArchivedStickersCount(int type, boolean cache)` -> `void`
- `loadAttachMenuBots(boolean cache, boolean force)` -> `void`
- `loadAttachMenuBots(boolean cache, boolean force, Runnable onDone)` -> `void`
- `loadBotInfo(long uid, long dialogId, boolean cache, int classGuid)` -> `void`
- `loadBotInfo(long uid, long dialogId, boolean cache, int classGuid, Utilities.Callback<TLGen_BotInfo> whenReceived)` -> `void`
- `loadBotKeyboard(MessagesStorage.TopicKey topicKey)` -> `void`
- `loadBotKeyboard(MessagesStorage.TopicKey topicKey, boolean postNotificationIfNotFound)` -> `void`
- `loadDraftsIfNeed()` -> `void`
- `loadEmojiThemes()` -> `void`
- `loadFeaturedStickers(boolean emoji, boolean cache)` -> `void`
- `loadHints(boolean cache)` -> `void`
- `loadMedia(long dialogId, int count, int max_id, int min_id, int type, long topicId, int fromCache, int classGuid, int requestIndex, ReactionsLayoutInBubble.VisibleReaction tag, String query)` -> `void`
- `loadMoreSearchMessages(boolean fromList)` -> `void`
- `loadMusic(long dialogId, long topicId, long maxId, long minId)` -> `void`
- `loadPinnedMessages(long dialogId, int maxId, int fallback)` -> `void`
- `loadPinnedMessages(long dialogId, long channelId, ArrayList<Integer> mids, boolean useQueue)` -> `ArrayList<MessageObject>`
- `loadPremiumPromo(boolean cache)` -> `void`
- `loadReactions(boolean cache, Integer lastHash)` -> `void`
- `static loadReactionsFromPref(SharedPreferences preferences)` -> `ArrayList<TLRPC.Reaction>`
- `loadRecentAndTopReactions(boolean force)` -> `void`
- `loadRecents(int type, boolean gif, boolean cache, boolean force)` -> `void`
- `loadReplyIcons()` -> `void`
- `loadReplyMessagesForMessages(ArrayList<MessageObject> messages, long dialogId, int mode, long threadMessageId, Runnable callback, int classGuid, Timer logLogger)` -> `void`
- `loadRestrictedStatusEmojis()` -> `void`
- `loadSavedReactions(boolean force)` -> `void`
- `loadStickers(int type, boolean cache, boolean useHash)` -> `void`
- `loadStickers(int type, boolean cache, boolean force, boolean scheduleIfLoading)` -> `void`
- `loadStickers(int type, boolean cache, boolean force, boolean scheduleIfLoading, Utilities.Callback<ArrayList<TLRPC.TL_messages_stickerSet>> onFinish)` -> `void`
- `loadStickersByEmojiOrName(String name, boolean isEmoji, boolean cache)` -> `void`
- `markFeaturedStickersAsRead(boolean emoji, boolean query)` -> `void`
- `markFeaturedStickersByIdAsRead(boolean emoji, long id)` -> `void`
- `markSetInstalling(long id, boolean installing)` -> `void`
- `markSetUninstalling(long id, boolean uninstalling)` -> `void`
- `moveStickerSetToTop(long setId, boolean emojis, boolean masks)` -> `void`
- `static offsetEntities(ArrayList<TLRPC.MessageEntity> entities, int offset)` -> `void`
- `onRingtoneUploaded(String filePath, TLRPC.Document document, boolean error)` -> `void`
- `portSavedSearchResults(int guid, ReactionsLayoutInBubble.VisibleReaction reaction, String query, ArrayList<MessageObject> local, ArrayList<MessageObject> loaded, int num, int count, boolean reached)` -> `void`
- `preloadDefaultReactions()` -> `void`
- `preloadImage(ImageLocation location, int priority)` -> `void`
- `preloadImage(ImageReceiver imageReceiver, ImageLocation location, String filter)` -> `void`
- `preloadPremiumPreviewStickers()` -> `void`
- `preloadStickerSetThumb(TLRPC.TL_messages_stickerSet stickerSet)` -> `void`
- `preloadStickerSetThumb(TLGen_StickerSetCovered stickerSet)` -> `void`
- `processDeletedMessage(int id, long[] topic_id)` -> `boolean`
- `processLoadedMenuBots(TLGen_AttachMenuBots_attachMenuBots bots, long hash, int date, boolean cache)` -> `void`
- `processLoadedPremiumPromo(TLRPC.TL_help_premiumPromo premiumPromo, int date, boolean cache)` -> `void`
- `processLoadedReactions(List<TLGen_AvailableReaction> reactions, int hash, int date, boolean cache)` -> `void`
- `processLoadedRecentDocuments(int type, ArrayList<TLRPC.Document> documents, boolean gif, int date, boolean replace)` -> `void`
- `processServerAiChatStyle(long dialogId, long threadId, TLGen_DraftMessage draft)` -> `void`
- `processStickerSetInstallResultArchive(BaseFragment baseFragment, boolean showSettings, int type, TLGen_messages_StickerSetInstallResult_stickerSetInstallResultArchive response)` -> `void`
- `pushDraftVoiceMessage(long dialog_id, long topic_id, DraftVoice draft)` -> `void`
- `pushRecentEmojiStatus(TLRPC.EmojiStatus status)` -> `void`
- `putBotInfo(long dialogId, TLGen_BotInfo botInfo)` -> `void`
- `putBotKeyboard(MessagesStorage.TopicKey topicKey, TLRPC.Message message)` -> `void`
- `putGroupStickerSet(TLRPC.TL_messages_stickerSet stickerSet)` -> `void`
- `putStickerSet(TLRPC.TL_messages_stickerSet set)` -> `void`
- `putStickerSet(TLRPC.TL_messages_stickerSet set, boolean notify)` -> `void`
- `removeInline(long dialogId)` -> `void`
- `removeMessageFromResults(int id)` -> `void`
- `removeMultipleStickerSets(Context context, BaseFragment fragment, ArrayList<TLRPC.TL_messages_stickerSet> sets)` -> `void`
- `removePeer(long uid)` -> `void`
- `removeRecentGif(TLRPC.Document document)` -> `void`
- `removeWebapp(long dialogId)` -> `void`
- `reorderStickers(int type, ArrayList<Long> order, boolean forceUpdateUi)` -> `void`
- `replaceStickerSet(TLRPC.TL_messages_stickerSet set)` -> `void`
- `saveDraft(long dialogId, int threadId, CharSequence message, ArrayList<TLRPC.MessageEntity> entities, TLRPC.Message replyToMessage, boolean noWebpage, long effectId)` -> `void`
- `saveDraft(long dialogId, long threadId, CharSequence message, ArrayList<TLRPC.MessageEntity> entities, TLRPC.Message replyToMessage, ChatActivity.ReplyQuote quote, TLGen_SuggestedPost suggestedPost, long effectId, boolean noWebpage, boolean clean)` -> `void`
- `saveDraft(long dialogId, long threadId, CharSequence message, ArrayList<TLRPC.MessageEntity> entities, TLRPC.Message replyToMessage, ChatActivity.ReplyQuote quote, TLGen_SuggestedPost suggestedPost, long effectId, boolean noWebpage, boolean clean, TLGen_RichMessage richMessage)` -> `void`
- `saveDraft(long dialogId, long threadId, TLGen_DraftMessage draft, TLRPC.Message replyToMessage, boolean fromServer)` -> `void`
- `static saveReactionsToPref(SharedPreferences preferences, long hash, ArrayList<? extends TLObject> object)` -> `void`
- `saveToRingtones(TLRPC.Document document)` -> `boolean`
- `searchEndReached()` -> `boolean`
- `searchMessagesInChat(String query, long dialogId, long mergeDialogId, int guid, int direction, long replyMessageId, TLGen_User user, TLGen_Chat chat, ReactionsLayoutInBubble.VisibleReaction reaction)` -> `void`
- `searchMessagesInChat(String query, long dialogId, long mergeDialogId, int guid, int direction, long replyMessageId, boolean internal, TLGen_User user, TLGen_Chat chat, boolean jumpToMessage, ReactionsLayoutInBubble.VisibleReaction reaction)` -> `void`
- `searchStickerSets(boolean emojis, String query, Utilities.Callback<ArrayList<TLGen_StickerSetCovered>> callback)` -> `void`
- `searchStickers(boolean emojis, String lang_code, String q, Utilities.Callback<ArrayList<TLRPC.Document>> whenDone)` -> `SearchStickersKey`
- `searchStickers(boolean emojis, String lang_code, String q, Utilities.Callback<ArrayList<TLRPC.Document>> whenDone, boolean next)` -> `SearchStickersKey`
- `setAiChatStyle(long dialogId, TLGen_InputAiComposeStyle style)` -> `void`
- `setDoubleTapReaction(String reaction)` -> `void`
- `setDraftFolderId(long dialogId, int folderId)` -> `void`
- `setDraftVoiceRegion(long dialog_id, long topic_id, float left, float right)` -> `void`
- `setPlaceholderImage(BackupImageView imageView, String setName, String emoji, String filter)` -> `void`
- `setSearchedPosition(int index)` -> `void`
- `static sortEntities(ArrayList<TLRPC.MessageEntity> entities)` -> `void`
- `storeTempStickerSet(TLRPC.TL_messages_stickerSet set)` -> `void`
- `static stringsEqual(CharSequence a, CharSequence b)` -> `boolean`
- `substring(CharSequence source, int start, int end)` -> `CharSequence`
- `toggleDraftVoiceOnce(long dialog_id, long topic_id, boolean once)` -> `void`
- `toggleStickerSet(Context context, TLObject stickerSetObject, int toggle, BaseFragment baseFragment, boolean showSettings, boolean showTooltip)` -> `void`
- `toggleStickerSet(Context context, TLObject stickerSetObject, int toggle, BaseFragment baseFragment, boolean showSettings, boolean showTooltip, Runnable onUndo, boolean forget)` -> `void`
- `toggleStickerSet(Context context, TLObject stickerSetObject, int toggle, BaseFragment baseFragment, FrameLayout bulletinContainer, boolean showSettings, boolean showTooltip, Runnable onUndo, boolean forget)` -> `void`
- `toggleStickerSet(Context context, TLObject stickerSetObject, TLRPC.Document sticker, int toggle, BaseFragment baseFragment, FrameLayout bulletinContainer, boolean showSettings, boolean showTooltip, Runnable onUndo, boolean forget)` -> `void`
- `toggleStickerSets(ArrayList<TLRPC.StickerSet> stickerSetList, int type, int toggle, BaseFragment baseFragment, boolean showSettings)` -> `void`
- `uninstallShortcut(long dialogId, int type)` -> `void`
- `updateAttachMenuBotsInCache()` -> `void`
- `updateBotInfo(long dialogId, TLGen_Update_updateBotCommands update)` -> `void`
- `uploadRingtone(String filePath)` -> `void`
- `verifyAnimatedStickerMessage(TLRPC.Message message)` -> `void`
- `verifyAnimatedStickerMessage(TLRPC.Message message, boolean safe)` -> `void`

## `org.telegram.messenger.MemberRequestsController`
- `getCachedImporters(long chatId)` -> `TLGen_messages_ChatInviteImporters`
- `getImporters(final long chatId, final String query, TLGen_ChatInviteImporter lastImporter, LongSparseArray<TLGen_User> users, RequestDelegate onComplete)` -> `int`
- `static getInstance(int accountNum)` -> `MemberRequestsController`
- `onPendingRequestsUpdated(TLGen_Update_updatePendingJoinRequests update)` -> `void`

## `org.telegram.messenger.MessageCustomParamsHelper`
- `static copyParams(TLRPC.Message fromMessage, TLRPC.Message toMessage)` -> `void`
- `static isEmpty(TLRPC.Message message)` -> `boolean`
- `static readLocalParams(TLRPC.Message message, NativeByteBuffer byteBuffer)` -> `void`
- `static writeLocalParams(TLRPC.Message message)` -> `NativeByteBuffer`

## `org.telegram.messenger.MessageCustomParamsHelper$Params_v1`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.messenger.MessageKeyData`
- `static generateMessageKeyData(byte[] authKey, byte[] messageKey, boolean incoming, int version)` -> `MessageKeyData`

## `org.telegram.messenger.MessagePreviewParams`
- `static areUrlsEqual(String url1, String url2)` -> `boolean`
- `attach(MessagePreviewView previewView)` -> `void`
- `checkCurrentLink(MessageObject msg)` -> `void`
- `checkEdits(ArrayList<MessageObject> replaceMessageObjects)` -> `void`
- `getForwardedMessagesCount()` -> `int`
- `hasLink(CharSequence text, String url)` -> `boolean`
- `isEmpty()` -> `boolean`
- `updateForward(ArrayList<MessageObject> forwardMessages, long dialogId)` -> `void`
- `updateLink(int currentAccount, TLGen_WebPage foundWebpage, CharSequence messageText, MessageObject replyMessageObject, ChatActivity.ReplyQuote replyQuote, MessageObject inherit)` -> `void`
- `updateLinkInvertMedia(boolean invertMedia)` -> `void`
- `updateReply(MessageObject replyMessageObject, MessageObject.GroupedMessages group, long dialogId, ChatActivity.ReplyQuote replyQuote)` -> `void`

## `org.telegram.messenger.MessagePreviewParams$Messages`
- `checkEdits(ArrayList<MessageObject> replaceMessageObjects)` -> `Messages`
- `getSelectedMessages(ArrayList<MessageObject> messagesToForward)` -> `void`

## `org.telegram.messenger.MessageSuggestionParams`
- `static empty()` -> `MessageSuggestionParams`
- `isEmpty()` -> `boolean`
- `static of(TLGen_SuggestedPost suggestedPost)` -> `MessageSuggestionParams`
- `static of(TLGen_MessageAction_messageActionSuggestedPostApproval approval)` -> `MessageSuggestionParams`
- `static of(AmountUtils.Amount amount, long time)` -> `MessageSuggestionParams`

## `org.telegram.messenger.MrzRecognizer`
- `static recognize(Bitmap bitmap, boolean tryDriverLicenseFirst)` -> `Result`
- `static recognize(byte[] yuvData, int width, int height, int rotation)` -> `Result`

## `org.telegram.messenger.MusicBrowserService`
- `onCreate()` -> `void`
- `onDestroy()` -> `void`
- `onGetRoot(String clientPackageName, int clientUid, Bundle rootHints)` -> `BrowserRoot`
- `onLoadChildren(@NonNull String parentMediaId, @NonNull Result<List<MediaBrowser.MediaItem>> result)` -> `void`

## `org.telegram.messenger.MusicPlayerReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.MusicPlayerService`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `onBind(Intent intent)` -> `IBinder`
- `onCreate()` -> `void`
- `onDestroy()` -> `void`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `setListeners(RemoteViews view)` -> `void`

## `org.telegram.messenger.NativeLoader`
- `static getAbiFolder()` -> `String`
- `static initNativeLibs(Context context)` -> `void`
- `static loaded()` -> `boolean`

## `org.telegram.messenger.NotchInfoUtils`
- `static getInfo(Context ctx)` -> `NotchInfo`

## `org.telegram.messenger.OneUIUtilities`
- `static getOneUIEncodedVersion()` -> `int`
- `static getOneUIMajorVersion()` -> `int`
- `static getOneUIMinorVersion()` -> `float`
- `static hasBuiltInClipboardToasts()` -> `boolean`
- `static isOneUI()` -> `boolean`

## `org.telegram.messenger.OpenAttachedMenuBotReceiver`
- `onCreate(Bundle savedInstanceState)` -> `void`

## `org.telegram.messenger.OpenChatReceiver`
- `onCreate(Bundle savedInstanceState)` -> `void`

## `org.telegram.messenger.PackageValidator`
- `static isKnownCaller(Context context, String callerPackageName, int callerUid)` -> `boolean`

## `org.telegram.messenger.PasskeysController`
- `static bytesToHex(byte[] bytes)` -> `String`
- `static create(Context context, int currentAccount, Utilities.Callback2<TLGen_Passkey, String> done)` -> `void`
- `static ktxCallback(Utilities.Callback2<T, Throwable> done)` -> `Continuation<T>`
- `static ktxCallback(CoroutineContext ctx, Utilities.Callback2<T, Throwable> done)` -> `Continuation<T>`
- `static login(Context context, int currentAccount, boolean clickedButton, Utilities.Callback3<Long, TLGen_auth_Authorization, String> done)` -> `Runnable`

## `org.telegram.messenger.PopupReplyReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.ProxyRotationController`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `static init()` -> `void`

## `org.telegram.messenger.PushListenerController`
- `static processRemoteMessage(@PushType int pushType, String data, long time)` -> `void`
- `static sendRegistrationToServer(@PushType int pushType, String token)` -> `void`

## `org.telegram.messenger.PushListenerController$GooglePushListenerServiceProvider`
- `getLogTitle()` -> `String`
- `getPushType()` -> `int`
- `hasServices()` -> `boolean`
- `onRequestPushToken()` -> `void`

## `org.telegram.messenger.RefererReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.ResLottieMeta`
- `static find(@RawRes int resId)` -> `long`
- `static fpsOf(long packed)` -> `int`
- `static frameCountOf(long packed)` -> `int`
- `static isMonoColorOf(long packed)` -> `boolean`
- `static resIdOf(long packed)` -> `int`

## `org.telegram.messenger.RichMessageLayout`
- `attach(View view)` -> `void`
- `checkQuoteLine(TLGen_User currentUser, TLGen_Chat currentChat)` -> `void`
- `collectMediaBlocks(List<TL_iv.PageBlock> out)` -> `void`
- `static computeGrouped(float[] ratios)` -> `MessageObject.GroupedMessagePosition[]`
- `static createEditorButtonSpan(int currentAccount, int maxWidth, Theme.ResourcesProvider resourcesProvider, TL_iv.textButton textButton)` -> `RichButtonSpan`
- `static createEditorPageButton(int currentAccount, int maxWidth, Theme.ResourcesProvider resourcesProvider, TL_keyboard.PageButton pageButton, Runnable invalidateRunnable)` -> `RichButton`
- `detach(View view)` -> `void`
- `findLink(CharacterStyle link)` -> `FoundLink`
- `findMediaImageReceiver(TL_iv.PageBlock target, int[] outOffset)` -> `ImageReceiver`
- `forceNewLineForTime()` -> `boolean`
- `formatText(TL_iv.RichText text)` -> `CharSequence`
- `formatText(TL_iv.RichText text, int flags)` -> `CharSequence`
- `formatText(TL_iv.RichText text, SpannableStringBuilder out, int flags)` -> `CharSequence`
- `formatTextRecording(TL_iv.RichText text, int flags, IdentityHashMap<TL_iv.RichText, int[]> recorder)` -> `CharSequence`
- `getAnimatorBlocks()` -> `List<MultiLayoutTypingAnimator.Block>`
- `getCell()` -> `ChatMessageCell`
- `getDelegate()` -> `ChatMessageCell.ChatMessageCellDelegate`
- `getDocument(long documentId)` -> `TLRPC.Document`
- `getGap()` -> `int`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMaxWidth()` -> `int`
- `getMediaSpoilerEffect()` -> `SpoilerEffect2`
- `getMinWidth()` -> `int`
- `getPhoto(long photoId)` -> `TLRPC.Photo`
- `getSelectionHtml(int selStart, int selEnd)` -> `String`
- `static getString(TL_iv.RichText text)` -> `String`
- `static getString(TL_iv.RichText text, StringBuilder out)` -> `void`
- `getUnsupportedHoles()` -> `ArrayList<RichUnsupportedBlock>`
- `getUnsupportedHolesRoot()` -> `ArrayList<RichUnsupportedBlock>`
- `hasNameOffset()` -> `boolean`
- `hasOverlay()` -> `boolean`
- `hasRootUnsupportedBlocks()` -> `boolean`
- `hasUnsupportedBlocks()` -> `boolean`
- `isAttached()` -> `boolean`
- `isCompactIn()` -> `boolean`
- `isHorizontallyDragging()` -> `boolean`
- `isOut()` -> `boolean`
- `isOverlayActive()` -> `boolean`
- `isPinnedTop()` -> `boolean`
- `isPressingLink()` -> `boolean`
- `isRtl()` -> `boolean`
- `isSameWidget(RichMessageLayout other)` -> `boolean`
- `isTranslating()` -> `boolean`
- `needsUpdate(TLGen_RichMessage newRichMessage, int maxWidth)` -> `boolean`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `openDetails(List<RichDetailsBlock> details)` -> `void`
- `reposition()` -> `void`
- `static setBlockFlags(int textFlags, int blockFlags)` -> `int`
- `setChatMessageCellDelegate(ChatMessageCell cell, ChatMessageCell.ChatMessageCellDelegate delegate)` -> `void`
- `setResourcesProvider(Theme.ResourcesProvider resourcesProvider)` -> `void`
- `setSlideshowPage(TL_iv.PageBlock target)` -> `boolean`
- `setTypingAnimator(MultiLayoutTypingAnimator animator)` -> `void`
- `snapshotForBlockquoteAnimation()` -> `void`
- `snapshotForDetailsAnimation()` -> `void`
- `startsWithMedia()` -> `boolean`
- `updateAnimatedEmojis(int cacheType)` -> `void`

## `org.telegram.messenger.RichMessageLayout$AnchorSpan`
- `updateDrawState(TextPaint tp)` -> `void`

## `org.telegram.messenger.RichMessageLayout$MediaCell`
- `attach(View view)` -> `void`
- `detach()` -> `void`
- `ensureProgress(View view)` -> `void`
- `fileExists()` -> `boolean`
- `static forPageBlock(RichMessageLayout root, TL_iv.PageBlock pageBlock)` -> `MediaCell`
- `getAccessibilityText()` -> `CharSequence`
- `getFileName()` -> `String`
- `isInside(float lx, float ly)` -> `boolean`
- `onAccessibilityClick(View view)` -> `boolean`
- `onTouchEvent(MotionEvent event, View view)` -> `boolean`
- `setRect(int x, int y, int w, int h)` -> `void`
- `updateButtonState(View view, boolean animated)` -> `void`

## `org.telegram.messenger.RichMessageLayout$PreviewView$PaddedTextLayoutBlock`
- `getLayout()` -> `Layout`
- `getPrefix()` -> `CharSequence`
- `getRow()` -> `int`
- `getText()` -> `CharSequence`
- `getX()` -> `int`
- `getY()` -> `int`

## `org.telegram.messenger.RichMessageLayout$RichBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `static appendText(SpannableStringBuilder sb, Text single, Text[] arr)` -> `void`
- `attach(View view)` -> `void`
- `detach(View view)` -> `void`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `getAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getAccessibilityElementCount()` -> `int`
- `getAccessibilityElementStateDescription(int element)` -> `CharSequence`
- `getAccessibilityElementText(int element)` -> `CharSequence`
- `getAccessibilityLabel()` -> `CharSequence`
- `getAccessibilityListMarker()` -> `CharSequence`
- `getBlockAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getBlockAccessibilityElementCount()` -> `int`
- `getBlockAccessibilityElementStateDescription(int element)` -> `CharSequence`
- `getBlockAccessibilityElementText(int element)` -> `CharSequence`
- `getCellBounds()` -> `RectF`
- `getContentPaddingTop()` -> `int`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `isAccessibilityElementCheckbox(int element)` -> `boolean`
- `isAccessibilityElementChecked(int element)` -> `boolean`
- `isAccessibilityElementClickable(int element)` -> `boolean`
- `isAccessibilityElementText(int element)` -> `boolean`
- `isAttachedToWindow()` -> `boolean`
- `isBlockAccessibilityElementText(int element)` -> `boolean`
- `isHorizontallyDragging()` -> `boolean`
- `isInQuote()` -> `boolean`
- `isPressingLink()` -> `boolean`
- `isVisible()` -> `boolean`
- `onAccessibilityElementClick(int element, View host)` -> `boolean`
- `onAttachedToWindow()` -> `void`
- `onBlockAccessibilityElementClick(int element, View host)` -> `boolean`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`
- `requestDisallowParentIntercept(boolean disallow)` -> `void`
- `setCheckbox(boolean checked)` -> `void`
- `setCheckbox(boolean checked, TLObject sourceItem)` -> `void`
- `setListMarkerWidth(int width)` -> `void`
- `setNum(String num)` -> `void`
- `snapshot()` -> `void`
- `touchEvent(MotionEvent event)` -> `boolean`
- `updateListMarkerY()` -> `void`
- `static withReplacements(CharSequence cs)` -> `CharSequence`

## `org.telegram.messenger.RichMessageLayout$RichButton`
- `attach(View view)` -> `void`
- `contains(float x)` -> `boolean`
- `detach(View view)` -> `void`
- `getHeight()` -> `int`
- `getIconReserve()` -> `int`
- `getPaddingLeft()` -> `int`
- `getPaddingRight()` -> `int`
- `getPressScale()` -> `float`
- `getTextWidth()` -> `int`
- `getTextX()` -> `float`
- `isLoading()` -> `boolean`
- `setLoading(boolean loading)` -> `void`
- `setPressed(boolean pressed)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichButtonRowBlock`
- `getHeight()` -> `int`
- `getMinWidth()` -> `int`
- `isHorizontallyDragging()` -> `boolean`
- `onAttachedToWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichButtonSpan`
- `attach(View view)` -> `void`
- `contains(float x, float y)` -> `boolean`
- `contains(float x, float y, float padding)` -> `boolean`
- `detach(View view)` -> `void`
- `didPress(ChatMessageCell cell, ChatMessageCell.ChatMessageCellDelegate delegate, boolean longPress)` -> `void`
- `getSize(@NonNull Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm)` -> `int`
- `isDisabled()` -> `boolean`
- `setPressed(boolean pressed)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichCaptionBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMinWidth()` -> `int`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichCollageBlock`
- `getBlockAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getBlockAccessibilityElementCount()` -> `int`
- `getBlockAccessibilityElementText(int element)` -> `CharSequence`
- `onBlockAccessibilityElementClick(int element, View host)` -> `boolean`
- `onTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichDetailsBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `getBlockAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getBlockAccessibilityElementCount()` -> `int`
- `getBlockAccessibilityElementStateDescription(int element)` -> `CharSequence`
- `getBlockAccessibilityElementText(int element)` -> `CharSequence`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMinWidth()` -> `int`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `isBlockAccessibilityElementText(int element)` -> `boolean`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichDetailsEndBlock`
- `getHeight()` -> `int`
- `getMinWidth()` -> `int`

## `org.telegram.messenger.RichMessageLayout$RichDividerBlock`
- `getHeight()` -> `int`
- `getMinWidth()` -> `int`

## `org.telegram.messenger.RichMessageLayout$RichDocumentBlock`
- `updateButtonState(boolean animated)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichMapBlock`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMinWidth()` -> `int`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichMathBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMinWidth()` -> `int`
- `isHorizontallyDragging()` -> `boolean`
- `onTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichMediaBlock`
- `allowAutoplay()` -> `boolean`
- `computeAutoDownload()` -> `boolean`
- `finishLayout()` -> `void`
- `getBlockAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getBlockAccessibilityElementCount()` -> `int`
- `getBlockAccessibilityElementText(int element)` -> `CharSequence`
- `getHeight()` -> `int`
- `getImageLeft()` -> `int`
- `getLastLineWidth()` -> `int`
- `getMinWidth()` -> `int`
- `isAnimatedContent()` -> `boolean`
- `isRealVideo()` -> `boolean`
- `isSpoiler()` -> `boolean`
- `onAttachedToWindow()` -> `void`
- `onBlockAccessibilityElementClick(int element, View host)` -> `boolean`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `updateButtonState(boolean animated)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichPhotoBlock`
- `applyImage(boolean allowMedia)` -> `void`
- `fileExists()` -> `boolean`
- `getBlock()` -> `TL_iv.PageBlock`
- `getFileName()` -> `String`
- `isSpoiler()` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichPreformattedBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `getAccessibilityLabel()` -> `CharSequence`
- `static getCodeSizeDecrement(int length)` -> `int`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getLayout()` -> `Layout`
- `getMinWidth()` -> `int`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `isHorizontallyDragging()` -> `boolean`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onDrawFaded(Canvas canvas, int lineIndex, float xPosition)` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichSlideshowBlock`
- `getBlockAccessibilityElementBounds(int element, Rect out)` -> `void`
- `getBlockAccessibilityElementCount()` -> `int`
- `getBlockAccessibilityElementText(int element)` -> `CharSequence`
- `getCurrentPage()` -> `int`
- `isHorizontallyDragging()` -> `boolean`
- `onBlockAccessibilityElementClick(int element, View host)` -> `boolean`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `setCurrentPage(int page)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichTableBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `createTextLayout(TLGen_PageTableCell cell, int maxWidth)` -> `Text`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `isHorizontallyDragging()` -> `boolean`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichTextBlock`
- `appendAccessibilityText(SpannableStringBuilder sb)` -> `void`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `forcesTimeToNewLine()` -> `boolean`
- `getContentPaddingTop()` -> `int`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getLayout()` -> `Layout`
- `getMinWidth()` -> `int`
- `getText()` -> `TextSelectionHelper.TextLayoutBlock[]`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onDrawFaded(Canvas canvas, int lineIndex, float xPosition)` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `placeTexts(int blockX, int blockY, int row)` -> `void`
- `setContentPadding(int top, int bottom)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichTextBlockQuote`
- `getBackgroundScale()` -> `float`
- `getCollapsedHeight()` -> `int`
- `getHeight()` -> `int`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `snapshot()` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichThinkingBlock`
- `findLink(CharacterStyle link, int blockY, FoundLink out)` -> `boolean`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getLayout()` -> `Layout`
- `getMinWidth()` -> `int`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onDrawFaded(Canvas canvas, int lineIndex, float xPosition)` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$RichUnsupportedBlock`
- `getHeight(ChatMessageTransitionParams tp)` -> `float`
- `getY(ChatMessageTransitionParams tp)` -> `float`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `scheduleDrawable(@NonNull Drawable who, @NonNull Runnable what, long when)` -> `void`
- `unscheduleDrawable(@NonNull Drawable who, @NonNull Runnable what)` -> `void`

## `org.telegram.messenger.RichMessageLayout$RichVideoBlock`
- `allowAutoplay()` -> `boolean`
- `applyImage(boolean allowMedia)` -> `void`
- `computeAutoDownload()` -> `boolean`
- `fileExists()` -> `boolean`
- `getBlock()` -> `TL_iv.PageBlock`
- `getFileName()` -> `String`
- `isAnimatedContent()` -> `boolean`
- `isRealVideo()` -> `boolean`
- `isSpoiler()` -> `boolean`

## `org.telegram.messenger.RichMessageLayout$SpoilerReveal`
- `clipOut(Canvas canvas)` -> `void`
- `fullyRevealed()` -> `boolean`
- `isRevealing()` -> `boolean`
- `start(View view, float cx, float cy, float w, float h)` -> `void`

## `org.telegram.messenger.RichMessageLayout$StyleSpan`
- `applyStyle(TextPaint p)` -> `void`
- `getTextColor()` -> `int`
- `getTextSize()` -> `int`
- `getTypeface()` -> `Typeface`
- `updateDrawState(TextPaint paint)` -> `void`

## `org.telegram.messenger.RichMessageLayout$Text`
- `attach(View view)` -> `void`
- `detach(View view)` -> `void`
- `fillFoundLink(CharacterStyle link, FoundLink out)` -> `boolean`
- `getHeight()` -> `int`
- `getLastLineWidth()` -> `int`
- `getLayout()` -> `Layout`
- `getMinWidth()` -> `int`
- `getRow()` -> `int`
- `getX()` -> `int`
- `getY()` -> `int`
- `isAttached()` -> `boolean`
- `isPressingLink()` -> `boolean`
- `offset(int x, int y)` -> `Text`
- `onAttachedToWindow()` -> `void`
- `onDetachedFromWindow()` -> `void`
- `onTouchEvent(MotionEvent event)` -> `boolean`
- `refreshAnimatedEmoji(int cacheType)` -> `void`
- `setBlockX(int x)` -> `void`
- `setBlockY(int y)` -> `void`
- `setDrawAtOrigin(boolean value)` -> `void`
- `setRow(int row)` -> `void`
- `setX(int x)` -> `void`
- `setY(int y)` -> `void`

## `org.telegram.messenger.RichQuote`
- `static canQuote(MessageObject messageObject)` -> `boolean`
- `static collectNodes(TLGen_RichMessage message)` -> `ArrayList<TL_iv.RichText>`
- `static containsQuote(TLGen_RichMessage message, String quote)` -> `boolean`
- `static copyList(ArrayList<TL_iv.RichText> list)` -> `ArrayList<TL_iv.RichText>`
- `static equals(ArrayList<TL_iv.RichText> a, ArrayList<TL_iv.RichText> b)` -> `boolean`
- `static fillFlat(TLRPC.MessageReplyHeader header)` -> `void`
- `static findCollapsedDetails(MessageObject messageObject, String quote, int quoteOffset)` -> `ArrayList<RichMessageLayout.RichDetailsBlock>`
- `static findQuote(MessageObject messageObject, String quote, int quoteOffset)` -> `int[]`
- `static flatLength(TL_iv.RichText text)` -> `int`
- `static flatText(TL_iv.RichText text)` -> `String`
- `static flatText(ArrayList<TL_iv.RichText> fragments, ArrayList<TLRPC.MessageEntity> entities)` -> `String`
- `static fromSelection(MessageObject messageObject, int start, int end)` -> `RichQuote`

## `org.telegram.messenger.RichQuote$Range`
- `formattedOffset(int i, int flatOffset)` -> `int`
- `fragment(int i)` -> `TL_iv.RichText`
- `setEnd(int index, int offset)` -> `void`
- `slicer(int i)` -> `Sliced`
- `startOffset(int i)` -> `int`

## `org.telegram.messenger.RichQuote$Sliced`
- `static of(RichMessageLayout layout, Position position)` -> `Sliced`
- `static ofNode(RichMessageLayout layout, TL_iv.RichText node)` -> `Sliced`
- `slice(int from, int to)` -> `TL_iv.RichText`

## `org.telegram.messenger.RuntimeClassNameTypeAdapterFactory`
- `create(Gson gson, TypeToken<R> type)` -> `TypeAdapter<R>`
- `static of(Class<T> baseType, String typeFieldName, ExclusionStrategy exclusionStrategy)` -> `RuntimeClassNameTypeAdapterFactory<T>`
- `static of(Class<T> baseType)` -> `RuntimeClassNameTypeAdapterFactory<T>`
- `registerSubtype(Class<? extends T> type, String label)` -> `RuntimeClassNameTypeAdapterFactory<T>`
- `registerSubtype(Class<? extends T> type)` -> `RuntimeClassNameTypeAdapterFactory<T>`

## `org.telegram.messenger.SRPHelper`
- `static getBigIntegerBytes(BigInteger value)` -> `byte[]`
- `static getV(byte[] passwordBytes, TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow algo)` -> `BigInteger`
- `static getVBytes(byte[] passwordBytes, TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow algo)` -> `byte[]`
- `static getX(byte[] passwordBytes, TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow algo)` -> `byte[]`
- `static startCheck(byte[] x_bytes, long srp_id, byte[] srp_B, TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow algo)` -> `TLGen_InputCheckPasswordSRP_inputCheckPasswordSRP`

## `org.telegram.messenger.ScreenReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.SecretChatHelper`
- `acceptSecretChat(TLRPC.EncryptedChat encryptedChat)` -> `void`
- `checkSecretHoles(TLRPC.EncryptedChat chat, ArrayList<TLRPC.Message> messages)` -> `void`
- `cleanup()` -> `void`
- `declineSecretChat(int chat_id, boolean revoke)` -> `void`
- `declineSecretChat(int chat_id, boolean revoke, long taskId)` -> `void`
- `decryptMessage(TLGen_EncryptedMessage message)` -> `ArrayList<TLRPC.Message>`
- `static getInstance(int num)` -> `SecretChatHelper`
- `static isSecretInvisibleMessage(TLRPC.Message message)` -> `boolean`
- `static isSecretVisibleMessage(TLRPC.Message message)` -> `boolean`
- `performSendEncryptedRequest(TLRPC.TL_messages_sendEncryptedMultiMedia req, SendMessagesHelper.DelayedMessage message)` -> `void`
- `performSendEncryptedRequest(TLRPC.DecryptedMessage req, TLRPC.Message newMsgObj, TLRPC.EncryptedChat chat, TLGen_InputEncryptedFile encryptedFile, String originalPath, MessageObject newMsg)` -> `void`
- `processAcceptedSecretChat(TLRPC.EncryptedChat encryptedChat)` -> `void`
- `processDecryptedObject(TLRPC.EncryptedChat chat, TLGen_EncryptedFile file, int date, TLObject object, boolean new_key_used)` -> `TLRPC.Message`
- `processPendingEncMessages()` -> `void`
- `processUpdateEncryption(TLGen_Update_updateEncryption update, ConcurrentHashMap<Long, TLGen_User> usersDict)` -> `void`
- `requestNewSecretChatKey(TLRPC.EncryptedChat encryptedChat)` -> `void`
- `sendAbortKeyMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage, long excange_id)` -> `void`
- `sendAcceptKeyMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendClearHistoryMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendCommitKeyMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendMessagesDeleteMessage(TLRPC.EncryptedChat encryptedChat, ArrayList<Long> random_ids, TLRPC.Message resendMessage)` -> `void`
- `sendMessagesReadMessage(TLRPC.EncryptedChat encryptedChat, ArrayList<Long> random_ids, TLRPC.Message resendMessage)` -> `void`
- `sendNoopMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendNotifyLayerMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendRequestKeyMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `sendResendMessage(TLRPC.EncryptedChat encryptedChat, int start, int end, TLRPC.Message resendMessage)` -> `void`
- `sendScreenshotMessage(TLRPC.EncryptedChat encryptedChat, ArrayList<Long> random_ids, TLRPC.Message resendMessage)` -> `void`
- `sendTTLMessage(TLRPC.EncryptedChat encryptedChat, TLRPC.Message resendMessage)` -> `void`
- `startSecretChat(Context context, TLGen_User user)` -> `void`

## `org.telegram.messenger.SecretChatHelper$TL_decryptedMessageHolder`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.messenger.SegmentTree`
- `rMaxQ(int from, int to)` -> `long`
- `rMinQ(int from, int to)` -> `long`

## `org.telegram.messenger.SegmentTree$Node`
- `size()` -> `int`

## `org.telegram.messenger.SendMessageChatArguments$Builder`
- `build()` -> `SendMessageChatArguments`
- `setQuickReplyShortcut(String quickReplyShortcut, int quickReplyShortcutId)` -> `void`
- `setWelcomeMessageChatId(long welcomeMessageChatId)` -> `void`

## `org.telegram.messenger.SendMessagesHelper`
- `addPollOption(MessageObject messageObject, CharSequence caption, PollAttachedMedia attachedMedia)` -> `void`
- `static canSendMessageToChat(TLGen_Chat chat, MessageObject msgObj)` -> `int`
- `cancelSendingMessage(MessageObject object)` -> `void`
- `cancelSendingMessage(ArrayList<MessageObject> objects)` -> `void`
- `checkUnsentMessages()` -> `void`
- `static checkUpdateStickersOrder(CharSequence text)` -> `boolean`
- `cleanup()` -> `void`
- `completeSendingGramTransfer(MessageObject object, TLGen_Updates updates, boolean success)` -> `void`
- `createReplyInput(TL_stories.StoryItem storyItem)` -> `TLGen_InputReplyTo`
- `createReplyInput(int replyToMsgId)` -> `TLGen_InputReplyTo`
- `createReplyInput(TLGen_InputPeer sendToPeer, int replyToMsgId, int topMessageId, ChatActivity.ReplyQuote replyQuote)` -> `TLGen_InputReplyTo`
- `createReplyInput(TLRPC.TL_messageReplyHeader replyHeader)` -> `TLGen_InputReplyTo`
- `createSendingGramTransfer(TLGen_User user, String address, long amount, String comment, boolean commentEncrypted, boolean commentEncryptedPreparing, long randomId)` -> `MessageObject`
- `static createVideoThumbnail(String filePath, int kind)` -> `Bitmap`
- `static createVideoThumbnailAtTime(String filePath, long time)` -> `Bitmap`
- `static createVideoThumbnailAtTime(String filePath, long time, int[] orientation, boolean precise)` -> `Bitmap`
- `deletePollOption(MessageObject messageObject, byte[] option)` -> `void`
- `didReceivedNotification(int id, int account, final Object... args)` -> `void`
- `editMessage(MessageObject messageObject, TLRPC.TL_photo photo, VideoEditedInfo videoEditedInfo, TLRPC.TL_document document, String path, TLRPC.PhotoSize cover, HashMap<String, String> params, boolean retry, boolean hasMediaSpoilers, Object parentObject)` -> `void`
- `editMessage(MessageObject messageObject, TLRPC.TL_inputPollAnswer pollToAddOptionMessageObject, TLRPC.TL_photo photo, VideoEditedInfo videoEditedInfo, TLRPC.TL_document document, String path, TLRPC.PhotoSize cover, HashMap<String, String> params, boolean retry, boolean hasMediaSpoilers, Object parentObject)` -> `void`
- `editMessage(MessageObject messageObject, String message, boolean searchLinks, final BaseFragment fragment, ArrayList<TLRPC.MessageEntity> entities, int scheduleDate, int scheduleRepeatPeriod)` -> `int`
- `editRichMessage(MessageObject messageObject, TLGen_RichMessage rich, ArrayList<TLGen_InputUser> users, final BaseFragment fragment, boolean onlyCheckbox)` -> `int`
- `static ensureMediaThumbExists(AccountInstance accountInstance, boolean isEncrypted, TLObject object, String path, Uri uri, long startTime)` -> `void`
- `static ensureMediaThumbExists(AccountInstance accountInstance, boolean isEncrypted, TLObject object, String path, Uri uri, long startTime, boolean highQuality)` -> `void`
- `static fillVideoAttribute(String videoPath, TLRPC.TL_documentAttributeVideo attributeVideo, VideoEditedInfo videoEditedInfo)` -> `void`
- `generatePhotoSizes(String path, Uri imageUri)` -> `TLRPC.TL_photo`
- `generatePhotoSizes(TLRPC.TL_photo photo, String path, Uri imageUri, boolean highQuality)` -> `TLRPC.TL_photo`
- `getDelayedMessages(String location)` -> `ArrayList<DelayedMessage>`
- `getImportingHistory(long dialogId)` -> `ImportingHistory`
- `getImportingStickers(String shortName)` -> `ImportingStickers`
- `static getInstance(int num)` -> `SendMessagesHelper`
- `static getKeyForPhotoSize(AccountInstance accountInstance, TLRPC.PhotoSize photoSize, Bitmap[] bitmap, boolean blur, boolean forceCache)` -> `String`
- `getNextRandomId()` -> `long`
- `getSendingMessageId(long did)` -> `int`
- `getSendingTodoValue(final MessageObject messageObject, final TLGen_TodoItem task)` -> `Boolean`
- `static getTrimmedString(String src)` -> `String`
- `static getTrimmedString(CharSequence src)` -> `CharSequence`
- `getVoteSendTime(long pollId)` -> `long`
- `isImportingHistory()` -> `boolean`
- `isImportingStickers()` -> `boolean`
- `isSendingCallback(MessageObject messageObject, TL_keyboard.KeyboardButtonProto button)` -> `boolean`
- `isSendingCurrentLocation(MessageObject messageObject, TL_keyboard.KeyboardButtonProto button)` -> `boolean`
- `isSendingMessage(int mid)` -> `boolean`
- `isSendingMessageIdDialog(long did)` -> `boolean`
- `isSendingPaidMessage(int mid, int index)` -> `boolean`
- `isSendingVote(MessageObject messageObject)` -> `byte[]`
- `isUploadingMessageIdDialog(long did)` -> `boolean`
- `onMessageEdited(TLRPC.Message message)` -> `void`
- `performSendMessageRequest(final TLMethod<?> req, final MessageObject msgObj, final String originalPath, DelayedMessage parentMessage, boolean check, DelayedMessage delayedMessage, Object parentObject, HashMap<String, String> params, boolean scheduled)` -> `void`
- `performSendMessageRequestMulti(final TLMethod<?> request, final ArrayList<MessageObject> msgObjs, final ArrayList<String> originalPaths, final ArrayList<Object> parentObjects, DelayedMessage delayedMessage, boolean scheduled)` -> `void`
- `static prepareEditingArticle(AccountInstance accountInstance, MessageObject editingMessageObject, ArrayList<TL_iv.PageBlock> blocks, ArrayList<TLRPC.Photo> photos, ArrayList<TLRPC.Document> documents, ArrayList<TLGen_InputUser> users, boolean rtl, BaseFragment fragment)` -> `void`
- `prepareImportHistory(long dialogId, Uri uri, ArrayList<Uri> mediaUris, MessagesStorage.LongCallback onStartImport)` -> `void`
- `prepareImportStickers(String title, String shortName, String sofrware, ArrayList<ImportingSticker> paths, MessagesStorage.StringCallback onStartImport)` -> `void`
- `static prepareSendingArticle(AccountInstance accountInstance, ArrayList<TL_iv.PageBlock> blocks, boolean rtl, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, boolean notify, int scheduleDate, int scheduleRepeatPeriod, SendMessageChatArguments sendMessageChatArguments, long effectId, long monoForumPeerId, long payStars)` -> `void`
- `static prepareSendingArticle(AccountInstance accountInstance, ArrayList<TL_iv.PageBlock> blocks, ArrayList<TLRPC.Photo> photos, ArrayList<TLRPC.Document> documents, ArrayList<TLGen_InputUser> users, boolean rtl, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, ChatActivity.ReplyQuote quote, boolean notify, int scheduleDate, int scheduleRepeatPeriod, SendMessageChatArguments sendMessageChatArguments, long effectId, long monoForumPeerId, long payStars)` -> `void`
- `static prepareSendingAudioDocuments(AccountInstance accountInstance, ArrayList<MessageObject> messageObjects, CharSequence caption, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, boolean notify, int scheduleDate, int scheduledRepeatPeriod, MessageObject editingMessageObject, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars)` -> `void`
- `static prepareSendingAudioDocuments(AccountInstance accountInstance, ArrayList<MessageObject> messageObjects, CharSequence caption, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, boolean notify, int scheduleDate, int scheduledRepeatPeriod, MessageObject editingMessageObject, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, PollSendParams pollSendParams, ArrayList<Integer> pollSendIndexes, boolean forcedPollDoNotSendFinal, Runnable afterCommandsDone)` -> `void`
- `static prepareSendingBotContextResult(BaseFragment fragment, AccountInstance accountInstance, TLGen_BotInlineResult result, HashMap<String, String> params, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean notify, int scheduleDate, int scheduleRepeatPeriod, SendMessageChatArguments sendMessageChatArguments, long stars)` -> `void`
- `static prepareSendingBotContextResult(BaseFragment fragment, AccountInstance accountInstance, TLGen_BotInlineResult result, HashMap<String, String> params, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean notify, int scheduleDate, int scheduleRepeatPeriod, SendMessageChatArguments sendMessageChatArguments, long stars, long monoForumPeerId)` -> `void`
- `static prepareSendingDocument(AccountInstance accountInstance, String path, String originalPath, Uri uri, String caption, String mine, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject editingMessageObject, boolean notify, int scheduleDate, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, boolean invertMedia)` -> `void`
- `static prepareSendingDocuments(AccountInstance accountInstance, ArrayList<String> paths, ArrayList<String> originalPaths, ArrayList<Uri> uris, String caption, String mime, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject editingMessageObject, boolean notify, int scheduleDate, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars)` -> `void`
- `static prepareSendingDocuments(AccountInstance accountInstance, ArrayList<String> paths, ArrayList<String> originalPaths, ArrayList<Uri> uris, CharSequence caption, String mime, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject editingMessageObject, boolean notify, int scheduleDate, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars)` -> `void`
- `static prepareSendingDocuments(AccountInstance accountInstance, ArrayList<String> paths, ArrayList<String> originalPaths, ArrayList<Uri> uris, String caption, ArrayList<TLRPC.MessageEntity> captionEntities, String mime, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingDocuments(AccountInstance accountInstance, ArrayList<String> paths, ArrayList<String> originalPaths, ArrayList<Uri> uris, String caption, ArrayList<TLRPC.MessageEntity> captionEntities, String mime, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams, PollSendParams pollSendParams, ArrayList<Integer> pollSendIndexes, ArrayList<Integer> pollSendUriIndexes, boolean forcedPollDoNotSendFinal)` -> `void`
- `static prepareSendingMedia(AccountInstance accountInstance, ArrayList<SendingMediaInfo> media, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean forceDocument, boolean groupMedia, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int mode, boolean updateStikcersOrder, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingMedia(AccountInstance accountInstance, ArrayList<SendingMediaInfo> media, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean forceDocument, boolean groupMedia, MessageObject editingMessageObject, TLRPC.TL_inputPollAnswer pollToAddOptionMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int mode, boolean updateStikcersOrder, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingMedia(AccountInstance accountInstance, ArrayList<SendingMediaInfo> media, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean forceDocument, boolean groupMedia, MessageObject editingMessageObject, TLRPC.TL_inputPollAnswer pollToAddOptionMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int mode, boolean updateStikcersOrder, InputContentInfoCompat inputContent, SendMessageChatArguments sendMessageChatArguments, long effectId, boolean invertMedia, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams, PollSendParams pollSendParams, boolean forcedPollDoNotSendFinal)` -> `void`
- `static prepareSendingPhoto(AccountInstance accountInstance, String imageFilePath, Uri imageUri, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, ChatActivity.ReplyQuote quote, CharSequence caption, ArrayList<TLRPC.MessageEntity> entities, ArrayList<TLGen_InputDocument> stickers, InputContentInfoCompat inputContent, int ttl, MessageObject editingMessageObject, boolean notify, int scheduleDate, int mode, SendMessageChatArguments sendMessageChatArguments)` -> `void`
- `static prepareSendingPhoto(AccountInstance accountInstance, String imageFilePath, String thumbFilePath, Uri imageUri, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, ArrayList<TLRPC.MessageEntity> entities, ArrayList<TLGen_InputDocument> stickers, InputContentInfoCompat inputContent, int ttl, MessageObject editingMessageObject, VideoEditedInfo videoEditedInfo, boolean notify, int scheduleDate, int mode, boolean forceDocument, CharSequence caption, SendMessageChatArguments sendMessageChatArguments, long effectId, long payStars)` -> `void`
- `static prepareSendingPhoto(AccountInstance accountInstance, String imageFilePath, String thumbFilePath, Uri imageUri, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, ArrayList<TLRPC.MessageEntity> entities, ArrayList<TLGen_InputDocument> stickers, InputContentInfoCompat inputContent, int ttl, MessageObject editingMessageObject, VideoEditedInfo videoEditedInfo, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int mode, boolean forceDocument, CharSequence caption, SendMessageChatArguments sendMessageChatArguments, long effectId, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingPoll(AccountInstance accountInstance, @NonNull PollSendParams pollSendParams, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, boolean notify, int scheduleDate, SendMessageChatArguments sendMessageChatArguments, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingText(AccountInstance accountInstance, CharSequence text, long dialogId, boolean notify, int scheduleDate, int scheduleRepeatPeriod, long effectId)` -> `void`
- `static prepareSendingText(AccountInstance accountInstance, CharSequence text, long dialogId, long topicId, boolean notify, int scheduleDate, int scheduleRepeatPeriod, long effectId)` -> `void`
- `static prepareSendingVideo(AccountInstance accountInstance, String videoPath, VideoEditedInfo info, String coverPath, TLRPC.Photo coverPhoto, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, ArrayList<TLRPC.MessageEntity> entities, int ttl, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean forceDocument, boolean hasMediaSpoilers, CharSequence caption, SendMessageChatArguments sendMessageChatArguments, long effectId, long stars)` -> `void`
- `static prepareSendingVideo(AccountInstance accountInstance, String videoPath, VideoEditedInfo info, String coverPath, TLRPC.Photo coverPhoto, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, ArrayList<TLRPC.MessageEntity> entities, int ttl, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean forceDocument, boolean hasMediaSpoilers, CharSequence caption, SendMessageChatArguments sendMessageChatArguments, long effectId, long stars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `static prepareSendingVideo(AccountInstance accountInstance, String videoPath, VideoEditedInfo info, String coverPath, TLRPC.Photo coverPhoto, long dialogId, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, ArrayList<TLRPC.MessageEntity> entities, int ttl, MessageObject editingMessageObject, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean forceDocument, boolean hasMediaSpoilers, CharSequence caption, SendMessageChatArguments sendMessageChatArguments, long effectId, long stars, long monoForumPeerId, MessageSuggestionParams suggestionParams, boolean invertMedia)` -> `void`
- `processForwardFromMyName(MessageObject messageObject, long did, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `processSentMessage(int id)` -> `void`
- `processUnsentMessages(final ArrayList<TLRPC.Message> messages, final ArrayList<TLRPC.Message> scheduledMessages, final ArrayList<TLGen_User> users, final ArrayList<TLGen_Chat> chats, final ArrayList<TLRPC.EncryptedChat> encryptedChats)` -> `void`
- `putToSendingMessages(TLRPC.Message message, boolean scheduled)` -> `void`
- `putToSendingMessages(TLRPC.Message message, boolean scheduled, boolean notify)` -> `void`
- `putToUploadingMessages(MessageObject obj)` -> `void`
- `removeFromSendingMessages(int mid, boolean scheduled)` -> `TLRPC.Message`
- `removeFromUploadingMessages(int mid, boolean scheduled)` -> `void`
- `requestUrlAuth(String url, ChatActivity parentFragment, boolean ask)` -> `void`
- `retrySendMessage(MessageObject messageObject, boolean unsent, long payStars)` -> `boolean`
- `sendCallback(final boolean cache, final MessageObject messageObject, final TL_keyboard.KeyboardButtonProto button, final ChatActivity parentFragment)` -> `void`
- `sendCallback(final boolean cache, final MessageObject messageObject, final TL_keyboard.KeyboardButtonProto button, TLGen_InputCheckPasswordSRP srp, TwoStepVerificationActivity passwordFragment, final ChatActivity parentFragment)` -> `void`
- `sendCurrentLocation(final MessageObject messageObject, final TL_keyboard.KeyboardButtonProto button)` -> `void`
- `sendGame(TLGen_InputPeer peer, TLRPC.TL_inputMediaGame game, long random_id, final long taskId)` -> `void`
- `sendMessage(ArrayList<MessageObject> messages, final long peer, boolean forwardFromMyName, boolean hideCaption, boolean notify, int scheduleDate, long payStars)` -> `int`
- `sendMessage(ArrayList<MessageObject> messages, final long peer, boolean forwardFromMyName, boolean hideCaption, boolean notify, int scheduleDate, MessageObject replyToTopMsg, int video_timestamp, long payStars)` -> `int`
- `sendMessage(ArrayList<MessageObject> messages, final long peer, boolean forwardFromMyName, boolean hideCaption, boolean notify, int scheduleDate, int scheduleRepeatPeriod, MessageObject replyToTopMsg, int video_timestamp, long payStars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `int`
- `sendMessage(SendMessageParams sendMessageParams)` -> `void`
- `sendNotificationCallback(long dialogId, int msgId, byte[] data)` -> `void`
- `sendReaction(MessageObject messageObject, ArrayList<ReactionsLayoutInBubble.VisibleReaction> visibleReactions, ReactionsLayoutInBubble.VisibleReaction addedReaction, boolean big, boolean addToRecent, BaseFragment parentFragment, Runnable callback)` -> `void`
- `sendScreenshotMessage(TLGen_User user, int messageId, TLRPC.Message resendMessage)` -> `void`
- `sendSticker(TLRPC.Document document, String query, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject.SendAnimationData sendAnimationData, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean updateStickersOrder, Object parentObject, SendMessageChatArguments sendMessageChatArguments, long stars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `sendSticker(TLRPC.Document document, String query, long peer, CharSequence caption, VideoEditedInfo videoEditedInfo, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject.SendAnimationData sendAnimationData, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean updateStickersOrder, Object parentObject, SendMessageChatArguments sendMessageChatArguments, long stars, long monoForumPeerId, MessageSuggestionParams suggestionParams)` -> `void`
- `sendSticker(TLRPC.Document document, String query, long peer, CharSequence caption, VideoEditedInfo videoEditedInfo, MessageObject replyToMsg, MessageObject replyToTopMsg, TL_stories.StoryItem storyItem, ChatActivity.ReplyQuote quote, MessageObject.SendAnimationData sendAnimationData, boolean notify, int scheduleDate, int scheduleRepeatPeriod, boolean updateStickersOrder, Object parentObject, SendMessageChatArguments sendMessageChatArguments, long stars, long monoForumPeerId, MessageSuggestionParams suggestionParams, boolean invertMedia)` -> `void`
- `sendVote(final MessageObject messageObject, final ArrayList<TLRPC.PollAnswer> answers, final Runnable finishRunnable)` -> `int`
- `static shouldSendWebPAsSticker(String path, Uri uri)` -> `boolean`
- `static toInputPageBlock(TL_iv.PageBlock block)` -> `TL_iv.PageBlock`
- `toggleTodo(final long send_as, final MessageObject messageObject, final TLGen_TodoItem task, final boolean enabled, final Runnable finishRunnable)` -> `int`
- `updateSendingGramTransferComment(MessageObject object, String comment, boolean encrypted)` -> `void`

## `org.telegram.messenger.SendMessagesHelper$DelayedMessage`
- `addDelayedRequest(final TLMethod<?> req, final MessageObject msgObj, final String originalPath, Object parentObject, DelayedMessage delayedMessage, boolean scheduled)` -> `void`
- `addDelayedRequest(final TLMethod<?> req, final ArrayList<MessageObject> msgObjs, final ArrayList<String> originalPaths, ArrayList<Object> parentObjects, DelayedMessage delayedMessage, boolean scheduled)` -> `void`
- `getRetriedToSend(int index)` -> `boolean`
- `initForGroup(long id)` -> `void`
- `markAsError()` -> `void`
- `sendDelayedRequests()` -> `void`
- `setRetriedToSend(int index, boolean value)` -> `void`

## `org.telegram.messenger.SendMessagesHelper$LocationProvider`
- `setDelegate(LocationProviderDelegate locationProviderDelegate)` -> `void`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.SendMessagesHelper$LocationProvider$GpsLocationListener`
- `onLocationChanged(Location location)` -> `void`
- `onProviderDisabled(String provider)` -> `void`
- `onProviderEnabled(String provider)` -> `void`
- `onStatusChanged(String provider, int status, Bundle extras)` -> `void`

## `org.telegram.messenger.SendMessagesHelper$SendMessageParams`
- `static of(String string, long dialogId)` -> `SendMessageParams`
- `static of(MessageObject retryMessageObject)` -> `SendMessageParams`
- `static of(TLGen_User user, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`
- `static of(TLRPC.TL_messageMediaInvoice invoice, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`
- `static of(TLRPC.TL_document document, VideoEditedInfo videoEditedInfo, String path, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, String caption, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int ttl, Object parentObject, MessageObject.SendAnimationData sendAnimationData, boolean updateStickersOrder)` -> `SendMessageParams`
- `static of(TLRPC.TL_document document, VideoEditedInfo videoEditedInfo, String path, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, String caption, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int ttl, Object parentObject, MessageObject.SendAnimationData sendAnimationData, boolean updateStickersOrder, boolean hasMediaSpoilers)` -> `SendMessageParams`
- `static of(String message, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLGen_WebPage webPage, boolean searchLinks, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod, MessageObject.SendAnimationData sendAnimationData, boolean updateStickersOrder)` -> `SendMessageParams`
- `static of(TLRPC.MessageMedia location, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`
- `static of(TLRPC.TL_messageMediaPoll poll, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`
- `static of(TLGen_Game game, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`
- `static of(TLRPC.TL_photo photo, String path, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, String caption, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int ttl, Object parentObject, boolean updateStickersOrder, boolean hasMediaSpoilers)` -> `SendMessageParams`
- `static of(TLRPC.TL_photo photo, String path, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, String caption, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int ttl, Object parentObject, boolean updateStickersOrder)` -> `SendMessageParams`
- `static of(String message, String caption, TLRPC.MessageMedia location, TLRPC.TL_photo photo, VideoEditedInfo videoEditedInfo, TLGen_User user, TLRPC.TL_document document, TLGen_Game game, TLRPC.TL_messageMediaPoll poll, TLRPC.TL_messageMediaInvoice invoice, long peer, String path, MessageObject replyToMsg, MessageObject replyToTopMsg, TLGen_WebPage webPage, boolean searchLinks, MessageObject retryMessageObject, ArrayList<TLRPC.MessageEntity> entities, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> messageParams, boolean notify, int scheduleDate, int scheduleRepeatPeriod, int ttl, Object parentObject, MessageObject.SendAnimationData sendAnimationData, boolean updateStickersOrder, boolean hasMediaSpoilers)` -> `SendMessageParams`
- `static ofRichMessage(TLGen_RichMessage richMessage, long peer, MessageObject replyToMsg, MessageObject replyToTopMsg, TLRPC.ReplyMarkup replyMarkup, HashMap<String, String> params, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `SendMessageParams`

## `org.telegram.messenger.ShareBroadcastReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.SharedPrefsHelper`
- `static cleanupAccount(int account)` -> `void`
- `static getWebViewBotsPrefs()` -> `SharedPreferences`
- `static init(Context ctx)` -> `void`
- `static isWebViewConfirmShown(int currentAccount, long botId)` -> `boolean`
- `static setWebViewConfirmShown(int currentAccount, long botId, boolean shown)` -> `void`

## `org.telegram.messenger.ShortcutResultReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.SmsReceiver`
- `onReceive(Context context, Intent intent)` -> `void`
- `static onRetrieverError(Throwable e)` -> `void`
- `static onRetrieverStart()` -> `void`

## `org.telegram.messenger.StatsController`
- `getCallsTotalTime(int networkType)` -> `int`
- `static getInstance(int num)` -> `StatsController`
- `getReceivedBytesCount(int networkType, int dataType)` -> `long`
- `getRecivedItemsCount(int networkType, int dataType)` -> `int`
- `getResetStatsDate(int networkType)` -> `long`
- `getSentBytesCount(int networkType, int dataType)` -> `long`
- `getSentItemsCount(int networkType, int dataType)` -> `int`
- `incrementReceivedBytesCount(int networkType, int dataType, long value)` -> `void`
- `incrementReceivedItemsCount(int networkType, int dataType, int value)` -> `void`
- `incrementSentBytesCount(int networkType, int dataType, long value)` -> `void`
- `incrementSentItemsCount(int networkType, int dataType, int value)` -> `void`
- `incrementTotalCallsTime(int networkType, int value)` -> `void`
- `resetStats(int networkType)` -> `void`

## `org.telegram.messenger.StopLiveLocationReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.SvgHelper`
- `static decompress(byte[] encoded)` -> `String`
- `static doPath(String s)` -> `Path`
- `static getBitmap(int res, int width, int height, int color)` -> `Bitmap`
- `static getBitmap(int res, int width, int height, int color, float scale)` -> `Bitmap`
- `static getBitmap(int res, int width, int height, int color, float scale, ScaleMode scaleMode)` -> `Bitmap`
- `static getBitmap(InputStream stream, int width, int height, boolean white)` -> `Bitmap`
- `static getBitmap(File file, int width, int height, boolean white)` -> `Bitmap`
- `static getBitmap(File file, int width, int height, boolean white, ScaleMode scaleMode)` -> `Bitmap`
- `static getBitmap(String xml, int width, int height, boolean white)` -> `Bitmap`
- `static getDrawable(String xml)` -> `SvgDrawable`
- `static getDrawable(int resId, Integer color)` -> `SvgDrawable`
- `static getDrawableByPath(String pathString, int w, int h)` -> `SvgDrawable`
- `static getDrawableByPath(Path path, int w, int h)` -> `SvgDrawable`
- `static getMask(InputStream stream, int width, int height, ScaleMode scaleMode)` -> `SvgResult`
- `static getSvgBitmap(File file, int width, int height, boolean white)` -> `SvgResult`
- `static parseTransform(String s)` -> `Matrix`

## `org.telegram.messenger.SvgHelper$NumberParse`
- `getNextCmd()` -> `int`
- `getNumber(int index)` -> `float`

## `org.telegram.messenger.SvgHelper$ParserHelper`
- `advance()` -> `void`
- `buildFloat(int mant, int exp)` -> `float`
- `nextFloat()` -> `float`
- `parseFloat()` -> `float`
- `skipNumberSeparator()` -> `void`
- `skipWhitespace()` -> `void`

## `org.telegram.messenger.SvgHelper$Properties`
- `getAttr(String name)` -> `String`
- `getFloat(String name, float defaultValue)` -> `Float`
- `getFloat(String name)` -> `Float`
- `getHex(String name)` -> `Integer`
- `getString(String name)` -> `String`

## `org.telegram.messenger.SvgHelper$SVGHandler`
- `characters(char[] ch, int start, int length)` -> `void`
- `endDocument()` -> `void`
- `endElement(String namespaceURI, String localName, String qName)` -> `void`
- `getBitmap()` -> `Bitmap`
- `getDrawable()` -> `SvgDrawable`
- `getGiftPatternPositions()` -> `List<WallpaperGiftPatternPosition>`
- `startDocument()` -> `void`
- `startElement(String namespaceURI, String localName, String qName, Attributes atts)` -> `void`

## `org.telegram.messenger.SvgHelper$StyleSet`
- `getStyle(String name)` -> `String`

## `org.telegram.messenger.TelegramMediaSession`
- `buildRootHints()` -> `Bundle`
- `ensureLoaded(Runnable onLoaded)` -> `void`
- `getAvailableActions()` -> `long`
- `getCurrentAccount()` -> `int`
- `getFrameworkSessionToken()` -> `android.media.session.MediaSession.Token`
- `static getInstance(Context context)` -> `TelegramMediaSession`
- `getMusicChat(long chatId)` -> `TLGen_Chat`
- `getMusicDialogs()` -> `ArrayList<Long>`
- `getMusicDialogsSortedByVisibleOrder()` -> `ArrayList<Long>`
- `getMusicMessages(long dialogId)` -> `ArrayList<MessageObject>`
- `getMusicUser(long userId)` -> `TLGen_User`
- `getRoundedAvatar(File path)` -> `Bitmap`
- `getSession()` -> `MediaSessionCompat`
- `getSessionToken()` -> `MediaSessionCompat.Token`
- `isChatsLoaded()` -> `boolean`
- `isPasscodeLocked()` -> `boolean`
- `loadBrowseChildren(String parentMediaId, BrowseChildrenCallback callback)` -> `void`
- `static peekInstance()` -> `TelegramMediaSession`
- `publishMetadata(MessageObject messageObject, @Nullable AudioInfo audioInfo, @Nullable Bitmap albumArt)` -> `void`
- `publishPlaybackState(PlaybackStateCompat state)` -> `void`
- `release()` -> `void`
- `updateRepeatMode()` -> `void`
- `updateShuffleMode()` -> `void`

## `org.telegram.messenger.TelegramQRCodeWriter`
- `encode(String contents, int width, int height, Map<EncodeHintType, ?> hints, Bitmap bitmap)` -> `Bitmap`
- `encode(String contents, int width, int height, Map<EncodeHintType, ?> hints, Bitmap bitmap, float radiusFactor, int backgroundColor, int color)` -> `Bitmap`
- `getImageSize()` -> `int`
- `getSideSize()` -> `int`

## `org.telegram.messenger.Timer`
- `static create(String name)` -> `Timer`
- `static done(Task task)` -> `void`
- `static finish(Timer logger)` -> `void`
- `static log(Timer logger, String log)` -> `void`
- `static start(Timer logger, String task)` -> `Task`

## `org.telegram.messenger.Timer$Log`
- `toString()` -> `String`

## `org.telegram.messenger.Timer$Task`
- `toString()` -> `String`

## `org.telegram.messenger.TopicsController`
- `applyPinnedOrder(long chatId, ArrayList<Integer> order)` -> `void`
- `applyPinnedOrder(long chatId, ArrayList<Integer> order, boolean notify)` -> `void`
- `static calculateHashSavedDialogs(ArrayList<TLRPC.TL_forumTopic> topics, int start, int limit)` -> `long`
- `clearLoadingOffset(long chatId)` -> `void`
- `databaseCleared()` -> `void`
- `deleteTopics(long chatId, ArrayList<Integer> topicIds)` -> `void`
- `endIsReached(long chatId)` -> `boolean`
- `findTopic(long chatId, long topicId)` -> `TLRPC.TL_forumTopic`
- `getCurrentPinnedOrder(long chatId)` -> `ArrayList<Integer>`
- `getForumUnreadCount(long chatId)` -> `int[]`
- `getLoadOffset(long chatId)` -> `TopicsLoadOffset`
- `getTopIcons(long chatId)` -> `ArrayList<Long>`
- `getTopicIconName(TLGen_Chat chat, MessageObject message, TextPaint paint, Drawable[] drawableToSet)` -> `CharSequence`
- `getTopicName(TLGen_Chat chat, MessageObject message)` -> `String`
- `getTopicRepliesCount(long dialogId, long topicId)` -> `void`
- `getTopics(long chatId)` -> `ArrayList<TLRPC.TL_forumTopic>`
- `getTopicsCount(long chatId)` -> `int`
- `isLoading(long chatId)` -> `boolean`
- `loadTopIcons(long chatId)` -> `void`
- `loadTopic(long chatId, long topicId, Runnable runnable)` -> `void`
- `loadTopics(long chatId)` -> `void`
- `loadTopics(long chatId, boolean fromCache, int loadType)` -> `void`
- `markAllPollVotesAsRead(long chatId, long topicId)` -> `void`
- `markAllPollVotesAsRead(long chatId)` -> `void`
- `markAllReactionsAsRead(long chatId, long topicId)` -> `void`
- `markAllReactionsAsRead(long chatId)` -> `void`
- `onDialogDeleted(long chatId)` -> `void`
- `onTopicCreated(long dialogId, TLRPC.TL_forumTopic forumTopic, boolean saveInDatabase)` -> `void`
- `onTopicEdited(long dialogId, TLRPC.TL_forumTopic forumTopic)` -> `void`
- `onTopicEditedServerSide(long dialogId, TLGen_Update_updateEditForumTopic update)` -> `void`
- `onTopicFragmentPause(long chatId)` -> `void`
- `onTopicFragmentResume(long chatId)` -> `void`
- `onTopicsDeletedServerSide(long chatId, long topicId)` -> `void`
- `onTopicsDeletedServerSide(ArrayList<MessagesStorage.TopicKey> topicsToDelete)` -> `void`
- `pinTopic(long chatId, int topicId, boolean pin, BaseFragment fragment)` -> `void`
- `preloadTopics(long chatId)` -> `void`
- `processEditedMessage(TLRPC.Message newMsg)` -> `void`
- `processEditedMessages(LongSparseArray<ArrayList<MessageObject>> editingMessagesFinal)` -> `void`
- `processTopics(long chatId, ArrayList<TLRPC.TL_forumTopic> newTopics, LongSparseArray<TLRPC.Message> messagesMap, boolean fromCache, int loadType, int totalCount)` -> `void`
- `processUpdate(List<TopicUpdate> topicUpdates)` -> `void`
- `reloadTopics(long chatId, ArrayList<TLRPC.TL_forumTopic> topicsToReload, Runnable callback)` -> `void`
- `reloadTopics(long chatId)` -> `void`
- `reloadTopics(long chatId, boolean fromCache)` -> `void`
- `reorderPinnedTopics(long chatId, ArrayList<Integer> topics)` -> `void`
- `saveLoadOffset(long chatId, int lastMessageId, int lastMessageDate, long lastTopicId)` -> `void`
- `saveTopics(long chatId)` -> `void`
- `searchTopics(long chatId, String query, long iconEmojiId, Boolean closed, TopicsSearchOffset offset, int limit, Utilities.Callback3<ArrayList<TLRPC.TL_forumTopic>, TopicsSearchOffset, Integer> onResult)` -> `int`
- `sortTopics(long chatId, boolean notify)` -> `void`
- `toggleCloseTopic(long chatId, int topicId, boolean close)` -> `void`
- `toggleShowTopic(long chatId, int topicId, boolean show)` -> `void`
- `toggleViewForumAsMessages(long channelId, boolean enabled)` -> `void`
- `updateMaxReadId(long chatId, long topicId, int readMaxId, int unreadCount, int mentionsUnread)` -> `void`
- `updateMentionsUnread(long dialogId, long topicId, int topicMentionsCount)` -> `void`
- `updatePollVotesUnread(long dialogId, long topicId, int count, boolean increment)` -> `int`
- `updateReactionsUnread(long dialogId, long topicId, int count, boolean increment)` -> `int`
- `updateReadOutbox(HashMap<MessagesStorage.TopicKey, Integer> topicsReadOutbox)` -> `void`
- `updateTopicsWithDeletedMessages(long dialogId, ArrayList<Integer> messages)` -> `void`

## `org.telegram.messenger.TranslateController`
- `static analyzeSuggestedLanguageCodes()` -> `void`
- `applyNewsTranslation(TLRPC.Message m)` -> `boolean`
- `canTranslatePhoto(MessageObject messageObject, String detectedLanguage)` -> `boolean`
- `canTranslateStory(TL_stories.StoryItem storyItem)` -> `boolean`
- `cancelAllTranslations()` -> `void`
- `cancelTranslations(long dialogId)` -> `void`
- `checkDialogMessage(long dialogId)` -> `void`
- `checkDialogMessageSure(long dialogId)` -> `void`
- `checkRestrictedLanguagesUpdate()` -> `void`
- `checkTranslation(MessageObject messageObject, boolean onScreen)` -> `void`
- `cleanup()` -> `void`
- `static currentLanguage()` -> `String`
- `detectPhotoLanguage(MessageObject messageObject, Utilities.Callback<String> done)` -> `void`
- `detectStoryLanguage(TL_stories.StoryItem storyItem)` -> `void`
- `findReplyMessageObject(long dialogId, int messageId)` -> `MessageObject`
- `getDialogDetectedLanguage(long dialogId)` -> `String`
- `getDialogTranslateTo(long dialogId)` -> `String`
- `static getLanguages()` -> `ArrayList<Language>`
- `static getLocales()` -> `ArrayList<LocaleController.LocaleInfo>`
- `static getSuggestedLanguages(String except)` -> `ArrayList<Language>`
- `hasDialogAccess(long dialogId)` -> `boolean`
- `isChatTranslateEnabled()` -> `boolean`
- `isContextTranslateEnabled()` -> `boolean`
- `isDialogTranslatable(long dialogId)` -> `boolean`
- `isFeatureAvailable()` -> `boolean`
- `isFeatureAvailable(long dialogId)` -> `boolean`
- `static isSummarizable(MessageObject messageObject)` -> `boolean`
- `static isTranslatable(MessageObject messageObject)` -> `boolean`
- `isTranslateDialogHidden(long dialogId)` -> `boolean`
- `isTranslating(MessageObject messageObject)` -> `boolean`
- `isTranslating(MessageObject messageObject, MessageObject.GroupedMessages group)` -> `boolean`
- `isTranslatingDialog(long dialogId)` -> `boolean`
- `isTranslatingStory(TL_stories.StoryItem storyItem)` -> `boolean`
- `newsTranslationText(TLRPC.Message m)` -> `TLRPC.TL_textWithEntities`
- `static normalizeLanguage(String lng)` -> `String`
- `openedNewsTranslation(MessageObject post, String from, String to)` -> `void`
- `reset()` -> `void`
- `setChatTranslateEnabled(boolean enable)` -> `void`
- `setContextTranslateEnabled(boolean enable)` -> `void`
- `setDialogTranslateTo(long dialogId, String language)` -> `void`
- `setHideTranslateDialog(long dialogId, boolean hide)` -> `void`
- `setHideTranslateDialog(long dialogId, boolean hide, boolean doNotNotify)` -> `void`
- `toggleTranslatingDialog(long dialogId)` -> `void`
- `toggleTranslatingDialog(long dialogId, boolean value)` -> `boolean`
- `translatePhoto(MessageObject messageObject, Runnable done)` -> `void`
- `translateStory(TL_stories.StoryItem storyItem, Runnable done)` -> `void`
- `updateDialogFull(long dialogId)` -> `void`

## `org.telegram.messenger.TranslateController$PollText`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `PollText`
- `static fromMessage(MessageObject messageObject)` -> `PollText`
- `static fromPoll(TLRPC.TL_messageMediaPoll mediaPoll)` -> `PollText`
- `static isFullyTranslated(MessageObject messageObject, PollText b)` -> `boolean`
- `length()` -> `int`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.messenger.UserConfig`
- `checkSavedPassword()` -> `void`
- `clearConfig()` -> `void`
- `clearFilters()` -> `void`
- `clearPinnedDialogsLoaded()` -> `void`
- `static getActivatedAccountsCount()` -> `int`
- `getClientPhone()` -> `String`
- `getClientUserId()` -> `long`
- `getCurrentUser()` -> `TLGen_User`
- `getDialogLoadOffsets(int folderId)` -> `long[]`
- `getEmojiStatus()` -> `Long`
- `getGlobalTTl()` -> `int`
- `static getInstance(int num)` -> `UserConfig`
- `static getLoggedInAccountIds()` -> `ArrayList<Long>`
- `static getMaxAccountCount()` -> `int`
- `getNewMessageId()` -> `int`
- `getPreferences()` -> `SharedPreferences`
- `static getProductionAccount()` -> `int`
- `getSaveGalleryExceptions(int type)` -> `LongSparseArray<SaveToGallerySettingsHelper.DialogException>`
- `getTotalDialogsCount(int folderId)` -> `int`
- `static hasPremiumOnAccounts()` -> `boolean`
- `isClientActivated()` -> `boolean`
- `isConfigLoaded()` -> `boolean`
- `isPinnedDialogsLoaded(int folderId)` -> `boolean`
- `isPremium()` -> `boolean`
- `static isValidAccount(int num)` -> `boolean`
- `loadGlobalTTl()` -> `void`
- `resetSavedPassword()` -> `void`
- `saveConfig(boolean withFile)` -> `void`
- `savePassword(byte[] hash, byte[] salted)` -> `void`
- `setCurrentUser(TLGen_User user)` -> `void`
- `setDialogsLoadOffset(int folderId, int dialogsLoadOffsetId, int dialogsLoadOffsetDate, long dialogsLoadOffsetUserId, long dialogsLoadOffsetChatId, long dialogsLoadOffsetChannelId, long dialogsLoadOffsetAccess)` -> `void`
- `setGlobalTtl(int ttl)` -> `void`
- `setPinnedDialogsLoaded(int folderId, boolean loaded)` -> `void`
- `setShowCallsTab(boolean show)` -> `void`
- `setTotalDialogsCount(int folderId, int totalDialogsLoadCount)` -> `void`
- `updateSaveGalleryExceptions(int type, LongSparseArray<SaveToGallerySettingsHelper.DialogException> exceptions)` -> `void`

## `org.telegram.messenger.UserNameResolver`
- `resolve(String username, Utilities.Callback<Long> resolveConsumer)` -> `Runnable`
- `resolve(String username, String referrer, Utilities.Callback<Long> resolveConsumer)` -> `Runnable`
- `resolve(String username, String referrer, boolean force, Utilities.Callback<Long> resolveConsumer)` -> `Runnable`
- `update(TLGen_User oldUser, TLGen_User user)` -> `void`
- `update(TLGen_Chat oldChat, TLGen_Chat chat)` -> `void`

## `org.telegram.messenger.UserObject`
- `static applyRequirementToContact(TLGen_User user, TLGen_RequirementToContact value)` -> `boolean`
- `static applyRequirementToContact(TLGen_UserFull userFull, TLGen_RequirementToContact value)` -> `boolean`
- `static areGiftsDisabled(long userId)` -> `boolean`
- `static areGiftsDisabled(TLGen_UserFull userFull)` -> `boolean`
- `static eq(TLGen_RequirementToContact a, TLGen_RequirementToContact b)` -> `boolean`
- `static getBotStatus(TLGen_User user)` -> `String`
- `static getColorId(TLGen_User user)` -> `int`
- `static getEmojiId(TLGen_User user)` -> `long`
- `static getEmojiStatusDocumentId(TLGen_User user)` -> `Long`
- `static getEmojiStatusDocumentId(TLRPC.EmojiStatus emojiStatus)` -> `Long`
- `static getFirstName(TLGen_User user)` -> `String`
- `static getFirstName(TLGen_User user, boolean allowShort)` -> `String`
- `static getForcedFirstName(TLGen_User user)` -> `String`
- `static getOnlyProfileEmojiId(TLGen_User user)` -> `long`
- `static getPeerColorForAvatar(int currentAccount, TLGen_User user)` -> `MessagesController.PeerColor`
- `static getPhoto(TLGen_User user)` -> `TLRPC.UserProfilePhoto`
- `static getProfileCollectibleId(TLGen_User user)` -> `long`
- `static getProfileColorId(TLGen_User user)` -> `int`
- `static getProfileEmojiId(TLGen_User user)` -> `long`
- `static getPublicUsername(TLGen_User user, boolean editable)` -> `String`
- `static getPublicUsername(TLGen_User user)` -> `String`
- `static getRequirementToContact(TLGen_User user)` -> `TLGen_RequirementToContact`
- `static getRequirementToContact(TLGen_UserFull user)` -> `TLGen_RequirementToContact`
- `static getUserName(TLGen_User user)` -> `String`
- `static hasFallbackPhoto(TLGen_UserFull userInfo)` -> `boolean`
- `static hasPhoto(TLGen_User user)` -> `boolean`
- `static hasPublicUsername(TLGen_User user, String username)` -> `boolean`
- `static isAnonymous(TLGen_User user)` -> `boolean`
- `static isBot(TLGen_User user)` -> `boolean`
- `static isBotForum(int currentAccount, long userId)` -> `boolean`
- `static isBotForum(TLGen_User user)` -> `boolean`
- `static isBotForumSidebar(TLGen_User user)` -> `boolean`
- `static isBotForumWithEditableTopics(int currentAccount, long userId)` -> `boolean`
- `static isBotForumWithEditableTopics(TLGen_User user)` -> `boolean`
- `static isContact(TLGen_User user)` -> `boolean`
- `static isDeleted(TLGen_User user)` -> `boolean`
- `static isReplyUser(TLGen_User user)` -> `boolean`
- `static isReplyUser(long did)` -> `boolean`
- `static isService(long user_id)` -> `boolean`
- `static isUserSelf(TLGen_User user)` -> `boolean`

## `org.telegram.messenger.Utilities`
- `static MD5(String md5)` -> `String`
- `static SHA256(String x)` -> `String`
- `static aesCbcEncryptionByteArraySafe(byte[] buffer, byte[] key, byte[] iv, int offset, int length, int n, int encrypt)` -> `void`
- `static aesIgeEncryption(ByteBuffer buffer, byte[] key, byte[] iv, boolean encrypt, boolean changeIv, int offset, int length)` -> `void`
- `static aesIgeEncryptionByteArray(byte[] buffer, byte[] key, byte[] iv, boolean encrypt, boolean changeIv, int offset, int length)` -> `void`
- `static arraysEquals(byte[] arr1, int offset1, byte[] arr2, int offset2)` -> `boolean`
- `static blurWallpaper(Bitmap src)` -> `Bitmap`
- `static bytesToHex(byte[] bytes)` -> `String`
- `static bytesToInt(byte[] bytes)` -> `int`
- `static bytesToLong(byte[] bytes)` -> `long`
- `static clamp(int value, int maxValue, int minValue)` -> `int`
- `static clamp(long value, long maxValue, long minValue)` -> `long`
- `static clamp(float value, float maxValue, float minValue)` -> `float`
- `static clamp(double value, double maxValue, double minValue)` -> `double`
- `static clamp01(float value)` -> `float`
- `static computePBKDF2(byte[] password, byte[] salt)` -> `byte[]`
- `static computeSHA1(byte[] convertme, int offset, int len)` -> `byte[]`
- `static computeSHA1(ByteBuffer convertme, int offset, int len)` -> `byte[]`
- `static computeSHA1(ByteBuffer convertme)` -> `byte[]`
- `static computeSHA1(byte[] convertme)` -> `byte[]`
- `static computeSHA256(byte[] convertme)` -> `byte[]`
- `static computeSHA256(byte[] convertme, int offset, long len)` -> `byte[]`
- `static computeSHA256(byte[]... args)` -> `byte[]`
- `static computeSHA256(byte[] b1, int o1, int l1, ByteBuffer b2, int o2, int l2)` -> `byte[]`
- `static computeSHA512(byte[] convertme)` -> `byte[]`
- `static computeSHA512(byte[] convertme, byte[] convertme2)` -> `byte[]`
- `static computeSHA512(byte[] convertme, byte[] convertme2, byte[] convertme3)` -> `byte[]`
- `static dist(float x1, float y1, float x2, float y2)` -> `float`
- `static divCeil(int a, int b)` -> `int`
- `static doCallbacks(Utilities.Callback<Runnable> ...actions)` -> `void`
- `static generateRandomString()` -> `String`
- `static generateRandomString(int chars)` -> `String`
- `static getExtension(String fileName)` -> `String`
- `static getOrCreatePlayerQueue()` -> `DispatchQueue`
- `static getOrDefault(HashMap<Key, Value> map, Key key, Value defaultValue)` -> `Value`
- `static hexToBytes(String hex)` -> `byte[]`
- `static intToBytes(int value)` -> `byte[]`
- `static isGoodGaAndGb(BigInteger g_a, BigInteger p)` -> `boolean`
- `static isGoodPrime(byte[] prime, int g)` -> `boolean`
- `static isNullOrEmpty(final Collection<?> list)` -> `boolean`
- `static libyuvARGBSaleBitmap(Bitmap src, Bitmap dst, libyuv_ScaleFilter mode)` -> `boolean`
- `static parseInt(CharSequence value)` -> `Integer`
- `static parseIntToString(String value)` -> `String`
- `static parseLong(String value)` -> `Long`
- `static raceCallbacks(Runnable onFinish, Utilities.Callback<Runnable> ...actions)` -> `void`
- `static swapItems(List<T> list, int index1, int index2)` -> `void`
- `static tryParseLong(String str, long defaultValue)` -> `long`
- `static uriParseSafe(String link)` -> `Uri`

## `org.telegram.messenger.VideoEditedInfo`
- `canAutoPlaySourceVideo()` -> `boolean`
- `getString()` -> `String`
- `needConvert()` -> `boolean`
- `parseString(String string)` -> `boolean`

## `org.telegram.messenger.VideoEditedInfo$MediaEntity`
- `copy()` -> `MediaEntity`
- `serializeTo(AbstractSerializedData data, boolean full)` -> `void`

## `org.telegram.messenger.VideoEditedInfo$Part`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`
- `static toParts(StoryEntry collageEntry)` -> `ArrayList<Part>`
- `static toStoryEntries(ArrayList<Part> parts)` -> `ArrayList<StoryEntry>`

## `org.telegram.messenger.VideoEncodingService`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `static isRunning()` -> `boolean`
- `onBind(Intent arg2)` -> `IBinder`
- `static onConversionFinished(MediaController.VideoConvertMessage message)` -> `void`
- `onDestroy()` -> `void`
- `onStartCommand(Intent intent, int flags, int startId)` -> `int`
- `onTimeout(int startId, int fgsType)` -> `void`
- `static start(boolean cancelled)` -> `void`
- `static stop()` -> `void`

## `org.telegram.messenger.WearReplyReceiver`
- `onReceive(Context context, Intent intent)` -> `void`

## `org.telegram.messenger.WebFile`
- `static createWithGeoPoint(TLGen_GeoPoint point, int w, int h, int zoom, int scale)` -> `WebFile`
- `static createWithGeoPoint(double lat, double _long, long access_hash, int w, int h, int zoom, int scale)` -> `WebFile`
- `static createWithWebDocument(TLGen_WebDocument webDocument)` -> `WebFile`

## `org.telegram.messenger.XiaomiUtilities`
- `static getMIUIMajorVersion()` -> `int`
- `static getPermissionManagerIntent()` -> `Intent`
- `static isCustomPermissionGranted(int permission)` -> `boolean`
- `static isMIUI()` -> `boolean`

## `org.telegram.messenger.broadcast.BroadcastController`
- `chooseQuality()` -> `int`
- `chooseVideoQualities()` -> `int[]`
- `getStallCount()` -> `int`
- `latencyMs()` -> `long`
- `levelBitrate(int quality)` -> `long`
- `liveSyncPosition(long edgeMs)` -> `long`
- `playbackRate()` -> `float`
- `rejoined()` -> `void`
- `setNetworkClass(int networkClass)` -> `void`
- `setRequestedVideoChannels(java.util.List<VideoChannelRequest> requests)` -> `void`
- `setVideoWatched(boolean watched)` -> `void`
- `start()` -> `void`
- `stop()` -> `void`
- `ttfbEstimateMs()` -> `double`
- `updatePlayback(long positionMs, boolean isPlaying)` -> `void`

## `org.telegram.messenger.broadcast.BroadcastController$Host`
- `play(long timestampMs, long hostTimeMs, int offsetMs)` -> `default void`
- `setPlaybackRate(float rate)` -> `default void`

## `org.telegram.messenger.broadcast.BroadcastController$Load`
- `isComplete()` -> `boolean`
- `isInFlight()` -> `boolean`
- `isLoaded()` -> `boolean`

## `org.telegram.messenger.broadcast.BroadcastController$PartAnswer`
- `static data(byte[] data, int length, long responseTimestampMs)` -> `PartAnswer`
- `static notReady(long responseTimestampMs)` -> `PartAnswer`
- `static rejoin()` -> `PartAnswer`
- `static resync(long responseTimestampMs)` -> `PartAnswer`
- `withAudioInfo(int durationMs, Map<String, Integer> videoChannels)` -> `PartAnswer`
- `withDuration(int durationMs)` -> `PartAnswer`

## `org.telegram.messenger.broadcast.BroadcastController$PartRequest`
- `toString()` -> `String`

## `org.telegram.messenger.broadcast.BroadcastController$Play`
- `audioEndMs()` -> `long`
- `latestEndMs()` -> `long`

## `org.telegram.messenger.broadcast.BroadcastController$VideoLoad`
- `isInFlight()` -> `boolean`

## `org.telegram.messenger.broadcast.BroadcastNetwork`
- `loadPart(BroadcastController.PartRequest request, BroadcastController.PartCallback callback)` -> `BroadcastController.Cancellable`
- `static mapAnswer(Object response, TLRPC.TL_error error, long responseTime)` -> `BroadcastController.PartAnswer`
- `requestLiveEdge(BroadcastController.LiveEdgeCallback callback)` -> `void`

## `org.telegram.messenger.broadcast.BroadcastPartHeader`
- `static parse(byte[] data, int length)` -> `BroadcastPartHeader`

## `org.telegram.messenger.broadcast.BroadcastPartHeader$Reader`
- `readInt32()` -> `int`
- `readTLString()` -> `String`

## `org.telegram.messenger.broadcast.EwmaBandwidthEstimator`
- `canEstimate()` -> `boolean`
- `getEstimate()` -> `double`
- `getEstimateTTFB()` -> `double`
- `sample(double durationMs, long numBytes)` -> `void`
- `sampleTTFB(double ttfbMs)` -> `void`

## `org.telegram.messenger.broadcast.EwmaBandwidthEstimator$Ewma`
- `getEstimate()` -> `double`
- `getTotalWeight()` -> `double`
- `sample(double weight, double value)` -> `void`

## `org.telegram.messenger.broadcast.RtmpStreamPlayer`
- `deliver(BroadcastController.Segment segment)` -> `void`
- `loadPart(BroadcastController.PartRequest request, BroadcastController.PartCallback callback)` -> `BroadcastController.Cancellable`
- `log(String message)` -> `void`
- `nowMs()` -> `long`
- `rejoined()` -> `void`
- `release(Runnable onReleased)` -> `void`
- `requestLiveEdge(BroadcastController.LiveEdgeCallback callback)` -> `void`
- `requestRejoin()` -> `void`
- `schedule(long delayMs, Runnable action)` -> `BroadcastController.Cancellable`
- `setNetworkClass(boolean wifi)` -> `void`
- `setPlaybackRate(float rate)` -> `void`
- `setUnifiedPosition(long positionMs)` -> `void`
- `setVideoOutput(VideoOutput output, Runnable onDetached)` -> `void`
- `setVolume(float volume)` -> `void`
- `start()` -> `void`

## `org.telegram.messenger.broadcast.RtmpStreamPlayer$PartExtractor`
- `init(ExtractorOutput output)` -> `void`

## `org.telegram.messenger.broadcast.RtmpStreamPlayer$StreamRenderersFactory`
- `buildAudioRenderers(Context context, int extensionRendererMode, MediaCodecSelector mediaCodecSelector, boolean enableDecoderFallback, AudioSink audioSink, Handler eventHandler, AudioRendererEventListener eventListener, ArrayList<Renderer> out)` -> `void`
- `buildVideoRenderers(Context context, int extensionRendererMode, MediaCodecSelector mediaCodecSelector, boolean enableDecoderFallback, Handler eventHandler, VideoRendererEventListener eventListener, long allowedVideoJoiningTimeMs, ArrayList<Renderer> out)` -> `void`

## `org.telegram.messenger.broadcast.RtmpStreamPlayer$StreamVideoRenderer`
- `shouldUseDetachedSurface(MediaCodecInfo codecInfo)` -> `boolean`
- `shouldUsePlaceholderSurface(MediaCodecInfo codecInfo)` -> `boolean`

## `org.telegram.messenger.browser.Browser`
- `static IDN_toUnicode(String host)` -> `String`
- `static extractUsername(String link)` -> `String`
- `static formatUrlForDisplay(String url, boolean unicodeHost)` -> `String`
- `static getBrowserPackageName(String browser)` -> `String`
- `static hasAppToOpen(Context context, String url)` -> `boolean`
- `static isBrowserPackageName(String name)` -> `boolean`
- `static isGetPremiumUrl(String url)` -> `boolean`
- `static isInternalUri(Uri uri, boolean[] forceBrowser)` -> `boolean`
- `static isInternalUri(Uri uri, boolean all, boolean[] forceBrowser)` -> `boolean`
- `static isInternalUrl(String url, boolean[] forceBrowser)` -> `boolean`
- `static isInternalUrl(String url, boolean all, boolean[] forceBrowser)` -> `boolean`
- `static isPassportUrl(String url)` -> `boolean`
- `static isPunycodeAllowed(String host)` -> `boolean`
- `static isTMe(String url)` -> `boolean`
- `static isTelegraphUrl(String url, boolean equals)` -> `boolean`
- `static isTelegraphUrl(String url, boolean equals, boolean forceHttps)` -> `boolean`
- `static isTonsite(String url)` -> `boolean`
- `static isTonsitePunycode(String url)` -> `boolean`
- `static openAsInternalIntent(Context context, String url)` -> `boolean`
- `static openAsInternalIntent(Context context, String url, Browser.Progress progress)` -> `boolean`
- `static openAsInternalIntent(Context context, String url, boolean forceNotInternalForApps)` -> `boolean`
- `static openAsInternalIntent(Context context, String url, boolean forceNotInternalForApps, boolean forceRequest, Progress progress)` -> `boolean`
- `static openInExternalApp(Context context, String url, boolean allowIntent)` -> `boolean`
- `static openInExternalBrowser(Context context, String url, boolean allowIntent)` -> `boolean`
- `static openInExternalBrowser(Context context, String url, boolean allowIntent, String browser)` -> `boolean`
- `static openInTelegramBrowser(Context context, String url, Browser.Progress progress)` -> `boolean`
- `static openUrl(Context context, String url)` -> `void`
- `static openUrl(Context context, Uri uri)` -> `void`
- `static openUrl(Context context, String url, boolean allowCustom)` -> `void`
- `static openUrl(Context context, Uri uri, boolean allowCustom)` -> `void`
- `static openUrl(final Context context, final String url, final boolean allowCustom, boolean tryTelegraph)` -> `void`
- `static openUrl(final Context context, Uri uri, final boolean allowCustom, boolean tryTelegraph)` -> `void`
- `static openUrl(final Context context, Uri uri, final boolean allowCustom, boolean tryTelegraph, Progress inCaseLoading)` -> `void`
- `static openUrl(final Context context, Uri uri, boolean _allowCustom, boolean tryTelegraph, boolean forceNotInternalForApps, Progress inCaseLoading, String browser, boolean allowIntent, boolean allowInAppBrowser, boolean forceRequest)` -> `void`
- `static openUrl(final Context context, Uri uri, boolean _allowCustom, boolean tryTelegraph, boolean forceNotInternalForApps, Progress inCaseLoading, String browser, boolean allowIntent, boolean allowInAppBrowser, boolean forceRequest, boolean keepWebAuthTokens)` -> `void`
- `static openUrlInSystemBrowser(Context context, String url)` -> `void`
- `static openUrlInSystemBrowser(Context context, String url, boolean keepWebAuthTokens)` -> `void`
- `static parseWebIntent(String url)` -> `Intent`
- `static replace(Uri originalUri, String newScheme, String newUserInfo, String newHostname, String newPath)` -> `String`
- `static replaceHostname(Uri originalUri, String newHostname, String newScheme)` -> `String`
- `static unbindCustomTabsService(Activity activity)` -> `void`
- `static urlMustNotHaveConfirmation(String url)` -> `boolean`
- `static withoutWebAuthTokens(Uri uri)` -> `Uri`

## `org.telegram.messenger.browser.Browser$Progress`
- `cancel()` -> `void`
- `cancel(boolean replaced)` -> `void`
- `end()` -> `void`
- `end(boolean replaced)` -> `void`
- `init()` -> `void`
- `onCancel(Runnable onCancelListener)` -> `Progress`
- `onEnd(Runnable onEndListener)` -> `Progress`

## `org.telegram.messenger.car.HomeScreen`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `onGetTemplate()` -> `Template`
- `onPause(@NonNull LifecycleOwner owner)` -> `void`
- `onResume(@NonNull LifecycleOwner owner)` -> `void`

## `org.telegram.messenger.car.MusicSongsScreen`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `onGetTemplate()` -> `Template`
- `onPause(@NonNull LifecycleOwner owner)` -> `void`
- `onResume(@NonNull LifecycleOwner owner)` -> `void`

## `org.telegram.messenger.car.TelegramCarAppService`
- `createHostValidator()` -> `HostValidator`
- `onCreateSession()` -> `Session`

## `org.telegram.messenger.car.TelegramCarSession`
- `onCreateScreen(@NonNull Intent intent)` -> `Screen`

## `org.telegram.messenger.chromecast.ChromecastController`
- `static eq(ChromecastMediaVariations a, ChromecastMediaVariations b)` -> `boolean`
- `static eq(ChromecastMedia a, ChromecastMedia b)` -> `boolean`
- `static getInstance()` -> `ChromecastController`
- `isCasting()` -> `boolean`
- `isPlaying(ChromecastMediaVariations media)` -> `boolean`
- `onSessionEnded(@NonNull CastSession castSession, int i)` -> `void`
- `onSessionEnding(@NonNull CastSession castSession)` -> `void`
- `onSessionResumeFailed(@NonNull CastSession castSession, int i)` -> `void`
- `onSessionResumed(@NonNull CastSession castSession, boolean b)` -> `void`
- `onSessionResuming(@NonNull CastSession castSession, @NonNull String s)` -> `void`
- `onSessionStartFailed(@NonNull CastSession castSession, int i)` -> `void`
- `onSessionStarted(@NonNull CastSession castSession, @NonNull String s)` -> `void`
- `onSessionStarting(@NonNull CastSession castSession)` -> `void`
- `onSessionSuspended(@NonNull CastSession castSession, int i)` -> `void`
- `setCover(File file)` -> `String`
- `setCurrentMediaAndCastIfNeeded(ChromecastMediaVariations newMedia)` -> `void`

## `org.telegram.messenger.chromecast.ChromecastController$RemoteMediaClientHandler`
- `close()` -> `void`
- `load(ChromecastMediaVariations media)` -> `void`
- `onAdBreakStatusUpdated()` -> `void`
- `onMediaError(@NonNull MediaError mediaError)` -> `void`
- `onMetadataUpdated()` -> `void`
- `onPreloadStatusUpdated()` -> `void`
- `onQueueStatusUpdated()` -> `void`
- `onSendingRemoteMediaRequest()` -> `void`
- `onStatusUpdated()` -> `void`
- `register()` -> `void`
- `unregister()` -> `void`

## `org.telegram.messenger.chromecast.ChromecastControllerState`
- `getClient()` -> `ChromecastController.RemoteMediaClientHandler`
- `getMedia()` -> `ChromecastMediaVariations`
- `setClient(ChromecastController.RemoteMediaClientHandler c)` -> `void`
- `setCoverFile(File file)` -> `String`
- `setMedia(ChromecastMediaVariations m)` -> `void`

## `org.telegram.messenger.chromecast.ChromecastFileServer`
- `addFileToCast(ChromecastMedia file)` -> `void`
- `getCoverFile()` -> `File`
- `getCoverPath()` -> `String`
- `static getHost()` -> `String`
- `static getUrlToSource(String host, String path)` -> `String`
- `removeFileFromCast(ChromecastMedia file)` -> `void`
- `serve(IHTTPSession session)` -> `Response`
- `setCoverFile(String externalPath, File file)` -> `void`

## `org.telegram.messenger.chromecast.ChromecastFileServer$DataSourceInputStream`
- `available()` -> `int`
- `close()` -> `void`
- `read()` -> `int`
- `read(byte[] b, int off, int len)` -> `int`

## `org.telegram.messenger.chromecast.ChromecastMedia`
- `buildMediaInfo(String host, String options)` -> `MediaInfo`
- `getExternalUri(String host)` -> `String`

## `org.telegram.messenger.chromecast.ChromecastMedia$Builder`
- `build()` -> `ChromecastMedia`
- `static fromUri(Uri internalUri, String externalPath, String mimeType)` -> `Builder`
- `setMetadata(MediaMetadata metadata)` -> `Builder`
- `setSize(int width, int height)` -> `Builder`
- `setSubtitle(String subtitle)` -> `Builder`
- `setTitle(String title)` -> `Builder`

## `org.telegram.messenger.chromecast.ChromecastMediaVariations`
- `getVariation(int index)` -> `ChromecastMedia`
- `getVariationsCount()` -> `int`
- `static of(ChromecastMedia list)` -> `ChromecastMediaVariations`
- `static of(ArrayList<ChromecastMedia> list)` -> `ChromecastMediaVariations`

## `org.telegram.messenger.chromecast.ChromecastMediaVariations$Builder`
- `add(ChromecastMedia media)` -> `Builder`
- `build()` -> `ChromecastMediaVariations`
- `isEmpty()` -> `boolean`

## `org.telegram.messenger.chromecast.ChromecastOptionsProvider`
- `getAdditionalSessionProviders(@NonNull Context context)` -> `List<SessionProvider>`
- `getCastOptions(@NonNull Context context)` -> `CastOptions`

## `org.telegram.messenger.postdrawcompat.ViewOnPostDraw`
- `addOnPostDrawListener(OnPostDrawListener callback)` -> `void`
- `removeOnPostDrawListener(OnPostDrawListener callback)` -> `void`

## `org.telegram.messenger.postdrawcompat.ViewOnPostDrawListener`
- `static addListener(View view, OnPostDrawListener listener)` -> `void`
- `static removeListener(View view, OnPostDrawListener listener)` -> `void`

## `org.telegram.messenger.ringtone.RingtoneDataStore`
- `addTone(TLRPC.Document document)` -> `void`
- `addUploadingTone(String filePath)` -> `void`
- `checkRingtoneSoundsLoaded()` -> `void`
- `contains(long id)` -> `boolean`
- `getDocument(long id)` -> `TLRPC.Document`
- `getSoundPath(long id)` -> `String`
- `isLoaded()` -> `boolean`
- `loadUserRingtones(boolean force)` -> `void`
- `onRingtoneUploaded(String filePath, TLRPC.Document document, boolean error)` -> `void`
- `remove(TLRPC.Document document)` -> `void`
- `saveTones()` -> `void`

## `org.telegram.messenger.ringtone.RingtoneUploader`
- `cancel()` -> `void`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `error(TLRPC.TL_error error)` -> `void`

## `org.telegram.messenger.secretmedia.EncryptedFileDataSource`
- `close()` -> `void`
- `getUri()` -> `Uri`
- `open(DataSpec dataSpec)` -> `long`
- `read(byte[] buffer, int offset, int length)` -> `int`

## `org.telegram.messenger.secretmedia.EncryptedFileInputStream`
- `static decryptBytesWithKeyFile(byte[] bytes, int offset, int length, SecureDocumentKey secureDocumentKey)` -> `void`
- `static decryptBytesWithKeyFile(byte[] bytes, int offset, int length, File keyFile)` -> `void`
- `read(byte[] b, int off, int len)` -> `int`
- `skip(long n)` -> `long`

## `org.telegram.messenger.secretmedia.ExtendedDefaultDataSource`
- `addTransferListener(TransferListener transferListener)` -> `void`
- `close()` -> `void`
- `getResponseHeaders()` -> `Map<String, List<String>>`
- `open(DataSpec dataSpec)` -> `long`
- `read(byte[] buffer, int offset, int readLength)` -> `int`

## `org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory`
- `createDataSource()` -> `ExtendedDefaultDataSource`
- `putDocumentUri(long docId, Uri uri)` -> `void`

## `org.telegram.messenger.simbinding.SimBindActivity`
- `static requestNewCode(BaseFragment codeScreen)` -> `void`

## `org.telegram.messenger.simbinding.SimBindController`
- `beforeLogout(Runnable sendLogOut)` -> `void`
- `static canBindOnThisDevice()` -> `boolean`
- `canTryNative()` -> `boolean`
- `cleanup()` -> `void`
- `debugSendReport(int kind, Utilities.Callback<Boolean> done)` -> `void`
- `static getInstance(int num)` -> `SimBindController`
- `getState()` -> `TLGen_account_SimBindState`
- `static hasNumberPermission()` -> `boolean`
- `isEnabled()` -> `boolean`
- `static isFrozen(int account)` -> `boolean`
- `isFrozen()` -> `boolean`
- `isLimited()` -> `boolean`
- `isLoginStatusNeeded(String phone)` -> `boolean`
- `isPrimary()` -> `boolean`
- `isSecondary()` -> `boolean`
- `loadState()` -> `void`
- `makeLoginStatus(String phone)` -> `TLGen_InputSimStatus`
- `markPrompted()` -> `void`
- `static numberPermission()` -> `String`
- `static onAppBackground()` -> `void`
- `onAppConfig()` -> `void`
- `static onAppForeground()` -> `void`
- `onBindFailed(TLRPC.TL_error error, String codeEntry)` -> `void`
- `onBound(TLGen_Updates updates, int subId, String codeEntry)` -> `void`
- `onLimitedError()` -> `void`
- `onLogin(boolean signedUp, boolean simCheckRequired)` -> `void`
- `onPermissionResult(boolean granted)` -> `void`
- `onRequiredError()` -> `void`
- `onTimerTick()` -> `void`
- `onVerificationPush()` -> `void`
- `onVerifyShown()` -> `void`
- `prepareFlowA(String phoneCodeHash, String code, int smsSubId, Utilities.Callback2<TLGen_InputSimInfo, TLGen_InputSimStatus> done)` -> `void`
- `processUpdate(TLGen_Update_updateSimBindState update)` -> `void`
- `promptToShow()` -> `int`
- `verifyNow(Utilities.Callback<Integer> done)` -> `void`

## `org.telegram.messenger.simbinding.SimBindDiagnostics`
- `add(TLGen_InputSimBindDiagnosticEvent event)` -> `void`
- `beforeLogout(boolean enabled, TLGen_InputSimBindDiagnosticEvent event, Runnable proceed)` -> `void`
- `cleanup()` -> `void`
- `isEnabled()` -> `boolean`
- `static newId()` -> `String`
- `onConfigChanged()` -> `void`
- `onTick()` -> `void`
- `static outcomeOf(TLRPC.TL_error error)` -> `String`
- `setPendingLogin(TLGen_InputSimBindDiagnosticEvent event)` -> `void`

## `org.telegram.messenger.simbinding.SimInfoReader`
- `static hasPhoneStatePermission(Context context)` -> `boolean`
- `static hasTelephony(Context context)` -> `boolean`
- `static read(Context context)` -> `Snapshot`
- `static readSubscriptions(Context context, int[] outReady)` -> `ArrayList<TLGen_InputSimBindDiagnosticSubscription>`
- `static subscriptionIdOfSlot(Context context, int slot)` -> `int`

## `org.telegram.messenger.simbinding.SimInfoReader$Snapshot`
- `carrierOf(int subId)` -> `String`
- `hasSubId(int subId)` -> `boolean`
- `toString()` -> `String`

## `org.telegram.messenger.simbinding.SimStatusReader`
- `static hasNumberPermission(Context context)` -> `boolean`
- `static numberPermission()` -> `String`
- `static numbersMatch(String simNumber, String accountPhone)` -> `boolean`
- `static read(Context context, String accountPhone, int anchorSubId)` -> `Result`
- `static readEnvironment(Context context)` -> `TLGen_InputSimEnvironment`
- `static unknown(Context context)` -> `TLGen_InputSimStatus`

## `org.telegram.messenger.simbinding.SimStatusReader$Result`
- `isMatched()` -> `boolean`
- `matchedSubscriptionId()` -> `int`

## `org.telegram.messenger.support.ArrayUtils`
- `static appendElement(Class<T> kind, T[] array, T element)` -> `T[]`
- `static appendInt(int[] cur, int val)` -> `int[]`
- `static contains(T[] array, T value)` -> `boolean`
- `static contains(int[] array, int value)` -> `boolean`
- `static emptyArray(Class<T> kind)` -> `T[]`
- `static equals(byte[] array1, byte[] array2, int length)` -> `boolean`
- `static idealBooleanArraySize(int need)` -> `int`
- `static idealByteArraySize(int need)` -> `int`
- `static idealCharArraySize(int need)` -> `int`
- `static idealFloatArraySize(int need)` -> `int`
- `static idealIntArraySize(int need)` -> `int`
- `static idealLongArraySize(int need)` -> `int`
- `static idealObjectArraySize(int need)` -> `int`
- `static idealShortArraySize(int need)` -> `int`
- `static indexOf(int[] array, int value)` -> `int`
- `static removeElement(Class<T> kind, T[] array, T element)` -> `T[]`
- `static removeInt(int[] cur, int val)` -> `int[]`
- `static total(long[] array)` -> `long`

## `org.telegram.messenger.support.JobIntentService`
- `dequeueWork()` -> `GenericWorkItem`
- `doStopCurrentWork()` -> `boolean`
- `static enqueueWork(@NonNull Context context, @NonNull Class cls, int jobId, @NonNull Intent work)` -> `void`
- `static enqueueWork(@NonNull Context context, @NonNull ComponentName component, int jobId, @NonNull Intent work)` -> `void`
- `ensureProcessorRunningLocked(boolean reportStarted)` -> `void`
- `static getWorkEnqueuer(Context context, ComponentName cn, boolean hasJobId, int jobId)` -> `WorkEnqueuer`
- `isStopped()` -> `boolean`
- `onBind(@NonNull Intent intent)` -> `IBinder`
- `onCreate()` -> `void`
- `onDestroy()` -> `void`
- `onStartCommand(@Nullable Intent intent, int flags, int startId)` -> `int`
- `onStopCurrentWork()` -> `boolean`
- `processorFinished()` -> `void`
- `setInterruptIfStopped(boolean interruptIfStopped)` -> `void`

## `org.telegram.messenger.support.JobIntentService$CommandProcessor`
- `doInBackground(Void... params)` -> `Void`
- `onCancelled(Void aVoid)` -> `void`
- `onPostExecute(Void aVoid)` -> `void`

## `org.telegram.messenger.support.JobIntentService$CompatWorkEnqueuer`
- `enqueueWork(Intent work)` -> `void`
- `serviceProcessingFinished()` -> `void`
- `serviceProcessingStarted()` -> `void`
- `serviceStartReceived()` -> `void`

## `org.telegram.messenger.support.JobIntentService$CompatWorkItem`
- `complete()` -> `void`
- `getIntent()` -> `Intent`

## `org.telegram.messenger.support.JobIntentService$JobServiceEngineImpl`
- `compatGetBinder()` -> `IBinder`
- `dequeueWork()` -> `GenericWorkItem`
- `onStartJob(JobParameters params)` -> `boolean`
- `onStopJob(JobParameters params)` -> `boolean`

## `org.telegram.messenger.support.JobIntentService$JobServiceEngineImpl$WrapperWorkItem`
- `complete()` -> `void`
- `getIntent()` -> `Intent`

## `org.telegram.messenger.support.JobIntentService$JobWorkEnqueuer`
- `enqueueWork(Intent work)` -> `void`

## `org.telegram.messenger.support.JobIntentService$WorkEnqueuer`
- `ensureJobId(int jobId)` -> `void`
- `serviceProcessingFinished()` -> `void`
- `serviceProcessingStarted()` -> `void`
- `serviceStartReceived()` -> `void`

## `org.telegram.messenger.support.LongSparseIntArray`
- `append(long key, int value)` -> `void`
- `clear()` -> `void`
- `clone()` -> `LongSparseIntArray`
- `delete(long key)` -> `void`
- `get(long key)` -> `int`
- `get(long key, int valueIfKeyNotFound)` -> `int`
- `indexOfKey(long key)` -> `int`
- `indexOfValue(long value)` -> `int`
- `keyAt(int index)` -> `long`
- `put(long key, int value)` -> `void`
- `removeAt(int index)` -> `void`
- `size()` -> `int`
- `valueAt(int index)` -> `int`

## `org.telegram.messenger.support.LongSparseLongArray`
- `append(long key, long value)` -> `void`
- `clear()` -> `void`
- `clone()` -> `LongSparseLongArray`
- `delete(long key)` -> `void`
- `get(long key)` -> `long`
- `get(long key, long valueIfKeyNotFound)` -> `long`
- `indexOfKey(long key)` -> `int`
- `indexOfValue(long value)` -> `int`
- `keyAt(int index)` -> `long`
- `put(long key, long value)` -> `void`
- `removeAt(int index)` -> `void`
- `size()` -> `int`
- `valueAt(int index)` -> `long`

## `org.telegram.messenger.support.SparseLongArray`
- `append(int key, long value)` -> `void`
- `clear()` -> `void`
- `clone()` -> `SparseLongArray`
- `delete(int key)` -> `void`
- `get(int key)` -> `long`
- `get(int key, long valueIfKeyNotFound)` -> `long`
- `indexOfKey(int key)` -> `int`
- `indexOfValue(long value)` -> `int`
- `keyAt(int index)` -> `int`
- `put(int key, long value)` -> `void`
- `removeAt(int index)` -> `void`
- `size()` -> `int`
- `valueAt(int index)` -> `long`

## `org.telegram.messenger.support.customtabs.CustomTabsClient`
- `static connectAndInitialize(Context context, String packageName)` -> `boolean`
- `extraCommand(String commandName, Bundle args)` -> `Bundle`
- `static getPackageName(Context context, @Nullable List<String> packages)` -> `String`
- `static getPackageName(Context context, @Nullable List<String> packages, boolean ignoreDefault)` -> `String`
- `newSession(final CustomTabsCallback callback)` -> `CustomTabsSession`
- `warmup(long flags)` -> `boolean`

## `org.telegram.messenger.support.customtabs.CustomTabsIntent`
- `static getMaxToolbarItems()` -> `int`
- `launchUrl(Context context, Uri url)` -> `void`
- `static setAlwaysUseBrowserUI(Intent intent)` -> `Intent`
- `setUseNewTask()` -> `void`
- `static shouldAlwaysUseBrowserUI(Intent intent)` -> `boolean`

## `org.telegram.messenger.support.customtabs.CustomTabsIntent$Builder`
- `addDefaultShareMenuItem()` -> `Builder`
- `addMenuItem(@NonNull String label, @NonNull PendingIntent pendingIntent)` -> `Builder`
- `addToolbarItem(int id, @NonNull Bitmap icon, @NonNull String description, PendingIntent pendingIntent)` -> `Builder`
- `build()` -> `CustomTabsIntent`
- `enableUrlBarHiding()` -> `Builder`
- `setActionButton(@NonNull Bitmap icon, @NonNull String description, @NonNull PendingIntent pendingIntent, boolean shouldTint)` -> `Builder`
- `setActionButton(@NonNull Bitmap icon, @NonNull String description, @NonNull PendingIntent pendingIntent)` -> `Builder`
- `setCloseButtonIcon(@NonNull Bitmap icon)` -> `Builder`
- `setExitAnimations(@NonNull Context context, @AnimRes int enterResId, @AnimRes int exitResId)` -> `Builder`
- `setInstantAppsEnabled(boolean enabled)` -> `Builder`
- `setSecondaryToolbarViews(@NonNull RemoteViews remoteViews, @Nullable int[] clickableIDs, @Nullable PendingIntent pendingIntent)` -> `Builder`
- `setShowTitle(boolean showTitle)` -> `Builder`
- `setStartAnimations(@NonNull Context context, @AnimRes int enterResId, @AnimRes int exitResId)` -> `Builder`

## `org.telegram.messenger.support.customtabs.CustomTabsService`
- `cleanUpSession(CustomTabsSessionToken sessionToken)` -> `boolean`
- `onBind(Intent intent)` -> `IBinder`

## `org.telegram.messenger.support.customtabs.CustomTabsServiceConnection`
- `onServiceConnected(ComponentName name, IBinder service)` -> `void`

## `org.telegram.messenger.support.customtabs.CustomTabsSession`
- `static createDummySessionForTesting(ComponentName componentName)` -> `CustomTabsSession`
- `getBinder()` -> `IBinder`
- `getComponentName()` -> `ComponentName`
- `mayLaunchUrl(Uri url, Bundle extras, List<Bundle> otherLikelyBundles)` -> `boolean`
- `postMessage(String message, Bundle extras)` -> `int`
- `requestPostMessageChannel(Uri postMessageOrigin)` -> `boolean`
- `setActionButton(@NonNull Bitmap icon, @NonNull String description)` -> `boolean`
- `setSecondaryToolbarViews(@Nullable RemoteViews remoteViews, @Nullable int[] clickableIDs, @Nullable PendingIntent pendingIntent)` -> `boolean`
- `setToolbarItem(int id, @NonNull Bitmap icon, @NonNull String description)` -> `boolean`

## `org.telegram.messenger.support.customtabs.CustomTabsSessionToken`
- `static createDummySessionTokenForTesting()` -> `CustomTabsSessionToken`
- `equals(Object o)` -> `boolean`
- `getCallback()` -> `CustomTabsCallback`
- `getCallbackBinder()` -> `IBinder`
- `static getSessionTokenFromIntent(Intent intent)` -> `CustomTabsSessionToken`
- `hashCode()` -> `int`
- `isAssociatedWith(CustomTabsSession session)` -> `boolean`

## `org.telegram.messenger.support.customtabs.ICustomTabsService$Stub`
- `asBinder()` -> `IBinder`
- `static asInterface(IBinder obj)` -> `ICustomTabsService`
- `onTransact(int code, Parcel data, Parcel reply, int flags)` -> `boolean`

## `org.telegram.messenger.support.customtabs.ICustomTabsService$Stub$Proxy`
- `asBinder()` -> `IBinder`
- `extraCommand(String commandName, Bundle args)` -> `Bundle`
- `getInterfaceDescriptor()` -> `String`
- `mayLaunchUrl(ICustomTabsCallback callback, Uri url, Bundle extras, List<Bundle> otherLikelyBundles)` -> `boolean`
- `newSession(ICustomTabsCallback callback)` -> `boolean`
- `postMessage(ICustomTabsCallback callback, String message, Bundle extras)` -> `int`
- `requestPostMessageChannel(ICustomTabsCallback callback, Uri postMessageOrigin)` -> `boolean`
- `updateVisuals(ICustomTabsCallback callback, Bundle bundle)` -> `boolean`
- `warmup(long flags)` -> `boolean`

## `org.telegram.messenger.support.customtabs.IPostMessageService$Stub`
- `asBinder()` -> `IBinder`
- `static asInterface(IBinder obj)` -> `IPostMessageService`
- `onTransact(int code, Parcel data, Parcel reply, int flags)` -> `boolean`

## `org.telegram.messenger.support.customtabs.IPostMessageService$Stub$Proxy`
- `asBinder()` -> `IBinder`
- `getInterfaceDescriptor()` -> `String`
- `onMessageChannelReady(ICustomTabsCallback callback, Bundle extras)` -> `void`
- `onPostMessage(ICustomTabsCallback callback, String message, Bundle extras)` -> `void`

## `org.telegram.messenger.support.customtabs.PostMessageService`
- `onBind(Intent intent)` -> `IBinder`

## `org.telegram.messenger.support.customtabs.PostMessageServiceConnection`
- `notifyMessageChannelReady(Bundle extras)` -> `boolean`
- `onPostMessageServiceConnected()` -> `void`
- `onPostMessageServiceDisconnected()` -> `void`
- `onServiceConnected(ComponentName name, IBinder service)` -> `void`
- `onServiceDisconnected(ComponentName name)` -> `void`
- `postMessage(String message, Bundle extras)` -> `boolean`
- `unbindFromContext(Context context)` -> `void`

## `org.telegram.messenger.support.customtabsclient.shared.CustomTabsHelper`
- `static addKeepAliveExtra(Context context, Intent intent)` -> `void`
- `static getPackageNameToUse(Context context)` -> `String`
- `static getPackages()` -> `String[]`

## `org.telegram.messenger.support.customtabsclient.shared.KeepAliveService`
- `onBind(Intent intent)` -> `IBinder`

## `org.telegram.messenger.support.customtabsclient.shared.ServiceConnection`
- `onCustomTabsServiceConnected(ComponentName name, CustomTabsClient client)` -> `void`
- `onServiceDisconnected(ComponentName name)` -> `void`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompat`
- `authenticate(@Nullable CryptoObject crypto, int flags, @Nullable CancellationSignal cancel, @NonNull AuthenticationCallback callback, @Nullable Handler handler)` -> `void`
- `static from(Context context)` -> `FingerprintManagerCompat`
- `hasEnrolledFingerprints()` -> `boolean`
- `isHardwareDetected()` -> `boolean`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompat$Api23FingerprintManagerCompatImpl`
- `authenticate(Context context, CryptoObject crypto, int flags, CancellationSignal cancel, AuthenticationCallback callback, Handler handler)` -> `void`
- `hasEnrolledFingerprints(Context context)` -> `boolean`
- `isHardwareDetected(Context context)` -> `boolean`
- `static unwrapCryptoObject(FingerprintManagerCompatApi23.CryptoObject cryptoObject)` -> `CryptoObject`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompat$CryptoObject`
- `getCipher()` -> `Cipher`
- `getMac()` -> `Mac`
- `getSignature()` -> `Signature`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompat$LegacyFingerprintManagerCompatImpl`
- `authenticate(Context context, CryptoObject crypto, int flags, CancellationSignal cancel, AuthenticationCallback callback, Handler handler)` -> `void`
- `hasEnrolledFingerprints(Context context)` -> `boolean`
- `isHardwareDetected(Context context)` -> `boolean`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompatApi23`
- `static authenticate(Context context, CryptoObject crypto, int flags, Object cancel, AuthenticationCallback callback, Handler handler)` -> `void`
- `static hasEnrolledFingerprints(Context context)` -> `boolean`
- `static isHardwareDetected(Context context)` -> `boolean`

## `org.telegram.messenger.support.fingerprint.FingerprintManagerCompatApi23$CryptoObject`
- `getCipher()` -> `Cipher`
- `getMac()` -> `Mac`
- `getSignature()` -> `Signature`

## `org.telegram.messenger.time.FastDateFormat`
- `applyRules(final Calendar calendar, final StringBuffer buf)` -> `StringBuffer`
- `equals(final Object obj)` -> `boolean`
- `format(final Object obj, final StringBuffer toAppendTo, final FieldPosition pos)` -> `StringBuffer`
- `format(final long millis)` -> `String`
- `format(final Date date)` -> `String`
- `format(final Calendar calendar)` -> `String`
- `format(final long millis, final StringBuffer buf)` -> `StringBuffer`
- `format(final Date date, final StringBuffer buf)` -> `StringBuffer`
- `format(final Calendar calendar, final StringBuffer buf)` -> `StringBuffer`
- `static getDateInstance(final int style)` -> `FastDateFormat`
- `static getDateInstance(final int style, final Locale locale)` -> `FastDateFormat`
- `static getDateInstance(final int style, final TimeZone timeZone)` -> `FastDateFormat`
- `static getDateInstance(final int style, final TimeZone timeZone, final Locale locale)` -> `FastDateFormat`
- `static getDateTimeInstance(final int dateStyle, final int timeStyle)` -> `FastDateFormat`
- `static getDateTimeInstance(final int dateStyle, final int timeStyle, final Locale locale)` -> `FastDateFormat`
- `static getDateTimeInstance(final int dateStyle, final int timeStyle, final TimeZone timeZone)` -> `FastDateFormat`
- `static getDateTimeInstance(final int dateStyle, final int timeStyle, final TimeZone timeZone, final Locale locale)` -> `FastDateFormat`
- `static getInstance()` -> `FastDateFormat`
- `static getInstance(final String pattern)` -> `FastDateFormat`
- `static getInstance(final String pattern, final TimeZone timeZone)` -> `FastDateFormat`
- `static getInstance(final String pattern, final Locale locale)` -> `FastDateFormat`
- `static getInstance(final String pattern, final TimeZone timeZone, final Locale locale)` -> `FastDateFormat`
- `getLocale()` -> `Locale`
- `getMaxLengthEstimate()` -> `int`
- `getPattern()` -> `String`
- `static getTimeInstance(final int style)` -> `FastDateFormat`
- `static getTimeInstance(final int style, final Locale locale)` -> `FastDateFormat`
- `static getTimeInstance(final int style, final TimeZone timeZone)` -> `FastDateFormat`
- `static getTimeInstance(final int style, final TimeZone timeZone, final Locale locale)` -> `FastDateFormat`
- `getTimeZone()` -> `TimeZone`
- `hashCode()` -> `int`
- `parse(final String source)` -> `Date`
- `parse(final String source, final ParsePosition pos)` -> `Date`
- `parseObject(final String source, final ParsePosition pos)` -> `Object`
- `toString()` -> `String`

## `org.telegram.messenger.time.FastDateParser`
- `equals(final Object obj)` -> `boolean`
- `getFieldWidth()` -> `int`
- `getLocale()` -> `Locale`
- `getParsePattern()` -> `Pattern`
- `getPattern()` -> `String`
- `getTimeZone()` -> `TimeZone`
- `hashCode()` -> `int`
- `isNextNumber()` -> `boolean`
- `parse(final String source)` -> `Date`
- `parse(final String source, final ParsePosition pos)` -> `Date`
- `parseObject(final String source)` -> `Object`
- `parseObject(final String source, final ParsePosition pos)` -> `Object`
- `toString()` -> `String`

## `org.telegram.messenger.time.FastDateParser$CopyQuotedStrategy`
- `addRegex(final FastDateParser parser, final StringBuilder regex)` -> `boolean`
- `isNumber()` -> `boolean`

## `org.telegram.messenger.time.FastDateParser$NumberStrategy`
- `addRegex(final FastDateParser parser, final StringBuilder regex)` -> `boolean`
- `isNumber()` -> `boolean`
- `modify(final int iValue)` -> `int`
- `setCalendar(final FastDateParser parser, final Calendar cal, final String value)` -> `void`

## `org.telegram.messenger.time.FastDateParser$Strategy`
- `isNumber()` -> `boolean`
- `setCalendar(final FastDateParser parser, final Calendar cal, final String value)` -> `void`

## `org.telegram.messenger.time.FastDateParser$TextStrategy`
- `addRegex(final FastDateParser parser, final StringBuilder regex)` -> `boolean`
- `setCalendar(final FastDateParser parser, final Calendar cal, final String value)` -> `void`

## `org.telegram.messenger.time.FastDateParser$TimeZoneStrategy`
- `addRegex(final FastDateParser parser, final StringBuilder regex)` -> `boolean`
- `setCalendar(final FastDateParser parser, final Calendar cal, final String value)` -> `void`

## `org.telegram.messenger.time.FastDatePrinter`
- `applyRules(final Calendar calendar, final StringBuffer buf)` -> `StringBuffer`
- `equals(final Object obj)` -> `boolean`
- `format(final Object obj, final StringBuffer toAppendTo, final FieldPosition pos)` -> `StringBuffer`
- `format(final long millis)` -> `String`
- `format(final Date date)` -> `String`
- `format(final Calendar calendar)` -> `String`
- `format(final long millis, final StringBuffer buf)` -> `StringBuffer`
- `format(final Date date, final StringBuffer buf)` -> `StringBuffer`
- `format(final Calendar calendar, final StringBuffer buf)` -> `StringBuffer`
- `getLocale()` -> `Locale`
- `getMaxLengthEstimate()` -> `int`
- `getPattern()` -> `String`
- `getTimeZone()` -> `TimeZone`
- `static getTimeZoneDisplay(final TimeZone tz, final boolean daylight, final int style, final Locale locale)` -> `String`
- `hashCode()` -> `int`
- `parsePattern()` -> `List<Rule>`
- `parseToken(final String pattern, final int[] indexRef)` -> `String`
- `selectNumberRule(final int field, final int padding)` -> `NumberRule`
- `toString()` -> `String`

## `org.telegram.messenger.time.FastDatePrinter$CharacterLiteral`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$PaddedNumberField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$StringLiteral`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TextField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TimeZoneDisplayKey`
- `equals(final Object obj)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TimeZoneNameRule`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TimeZoneNumberRule`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TwelveHourField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TwentyFourHourField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TwoDigitMonthField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TwoDigitNumberField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$TwoDigitYearField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$UnpaddedMonthField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FastDatePrinter$UnpaddedNumberField`
- `appendTo(final StringBuffer buffer, final Calendar calendar)` -> `void`
- `appendTo(final StringBuffer buffer, final int value)` -> `void`
- `estimateLength()` -> `int`

## `org.telegram.messenger.time.FormatCache`
- `getDateInstance(final int dateStyle, final TimeZone timeZone, Locale locale)` -> `F`
- `getDateTimeInstance(final int dateStyle, final int timeStyle, final TimeZone timeZone, Locale locale)` -> `F`
- `getInstance()` -> `F`
- `getInstance(final String pattern, TimeZone timeZone, Locale locale)` -> `F`
- `static getPatternForStyle(final Integer dateStyle, final Integer timeStyle, final Locale locale)` -> `String`
- `getTimeInstance(final int timeStyle, final TimeZone timeZone, Locale locale)` -> `F`

## `org.telegram.messenger.time.FormatCache$MultipartKey`
- `equals(final Object obj)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.messenger.time.SunDate`
- `static calculateSunriseSunset(double lat, double lon)` -> `int[]`

## `org.telegram.messenger.utils.BillingUtilities`
- `static cleanupPurchase(Purchase purchase)` -> `void`
- `static clearPurpose(String data_hex)` -> `void`
- `static createDeveloperPayload(TLGen_InputStorePaymentPurpose paymentPurpose, AccountInstance accountInstance)` -> `Pair<String, String>`
- `static extractCurrencyExp(Map<String, Integer> currencyExpMap)` -> `void`
- `static extractDeveloperPayload(Purchase purchase)` -> `Pair<AccountInstance, TLGen_InputStorePaymentPurpose>`
- `static fillTitles(TLGen_payments_CurrencyRates rates)` -> `void`
- `static getPurpose(String data_hex)` -> `TLGen_InputStorePaymentPurpose`
- `static savePurpose(TLGen_InputStorePaymentPurpose paymentPurpose)` -> `String`

## `org.telegram.messenger.utils.BillingUtilities$TL_savedPurpose`
- `static TLdeserialize(InputSerializedData stream, int constructor, boolean exception)` -> `TL_savedPurpose`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `serializeToStream(OutputSerializedData stream)` -> `void`

## `org.telegram.messenger.utils.BitmapsCache`
- `cacheExist()` -> `boolean`
- `cancelCreate()` -> `void`
- `createCache()` -> `void`
- `static decrementTaskCounter()` -> `void`
- `getFrame(Bitmap bitmap, Metadata metadata)` -> `int`
- `getFrame(int index, Bitmap bitmap)` -> `int`
- `getFrameCount()` -> `int`
- `static incrementTaskCounter()` -> `void`
- `isCreated()` -> `boolean`
- `needGenCache()` -> `boolean`
- `recycle()` -> `void`

## `org.telegram.messenger.utils.BitmapsCache$CacheGeneratorSharedTools`
- `allocate(int h, int w)` -> `void`
- `release()` -> `void`

## `org.telegram.messenger.utils.Choreographer60FpsContent`
- `addFrameCallback(FrameCallback callback)` -> `void`
- `addFrameCallback(Runnable callback)` -> `void`
- `addFrameCallback(Runnable callback, int fps)` -> `void`
- `addFrameCallback(FrameCallback callback, int fps)` -> `void`
- `addFrameCallbackOnce(Runnable callback, int fps)` -> `void`
- `doFrame(long frameTimeNanos)` -> `void`
- `static getInstance()` -> `Choreographer60FpsContent`
- `postInvalidateDrawable(Drawable drawable)` -> `void`
- `postInvalidateDrawable30fps(Drawable drawable)` -> `void`
- `postInvalidateView(View view)` -> `void`
- `removeFrameCallback(Runnable callback)` -> `void`
- `removeFrameCallback(FrameCallback callback)` -> `void`
- `removeFrameCallbackOnce(Runnable callback)` -> `void`

## `org.telegram.messenger.utils.CompassHeading`
- `getHeading()` -> `float`
- `hasHeading()` -> `boolean`
- `static isSupported()` -> `boolean`
- `onAccuracyChanged(Sensor sensor, int accuracy)` -> `void`
- `onSensorChanged(SensorEvent event)` -> `void`
- `setLocation(Location location)` -> `void`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.utils.CopyUtilities`
- `static fromHTML(String html)` -> `Spannable`

## `org.telegram.messenger.utils.CopyUtilities$HTMLTagAttributesHandler`
- `characters(char[] ch, int start, int length)` -> `void`
- `endDocument()` -> `void`
- `endElement(String uri, String localName, String qName)` -> `void`
- `endPrefixMapping(String prefix)` -> `void`
- `static getValue(Attributes attributes, String name)` -> `String`
- `handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader)` -> `void`
- `ignorableWhitespace(char[] ch, int start, int length)` -> `void`
- `processingInstruction(String target, String data)` -> `void`
- `setDocumentLocator(Locator locator)` -> `void`
- `skippedEntity(String name)` -> `void`
- `startDocument()` -> `void`
- `startElement(String uri, String localName, String qName, Attributes attributes)` -> `void`
- `startPrefixMapping(String prefix, String uri)` -> `void`

## `org.telegram.messenger.utils.CopyUtilities$HTMLTagHandler`
- `handleTag(boolean opening, String tag, Editable output, Attributes attributes)` -> `boolean`

## `org.telegram.messenger.utils.CountdownTimer`
- `isRunning()` -> `boolean`
- `start(long seconds)` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.utils.CustomHtml`
- `static toHtml(Spanned text)` -> `String`

## `org.telegram.messenger.utils.DebugRecordingCanvas`
- `clearCommands()` -> `void`
- `clipPath(@NonNull Path path)` -> `boolean`
- `clipPath(@NonNull Path path, @NonNull Region.Op op)` -> `boolean`
- `clipRect(@NonNull RectF rect)` -> `boolean`
- `clipRect(@NonNull RectF rect, @NonNull Region.Op op)` -> `boolean`
- `clipRect(@NonNull Rect rect)` -> `boolean`
- `clipRect(@NonNull Rect rect, @NonNull Region.Op op)` -> `boolean`
- `clipRect(float left, float top, float right, float bottom)` -> `boolean`
- `clipRect(float left, float top, float right, float bottom, @NonNull Region.Op op)` -> `boolean`
- `clipRect(int left, int top, int right, int bottom)` -> `boolean`
- `concat(@Nullable Matrix matrix)` -> `void`
- `getClipBounds(@NonNull Rect bounds)` -> `boolean`
- `getCommandCount()` -> `int`
- `getCommands()` -> `List<Command>`
- `logCommands()` -> `void`
- `quickReject(@NonNull RectF rect)` -> `boolean`
- `quickReject(@NonNull RectF rect, @NonNull Canvas.EdgeType type)` -> `boolean`
- `quickReject(float left, float top, float right, float bottom)` -> `boolean`
- `quickReject(float left, float top, float right, float bottom, @NonNull Canvas.EdgeType type)` -> `boolean`
- `quickReject(@NonNull Path path)` -> `boolean`
- `quickReject(@NonNull Path path, @NonNull Canvas.EdgeType type)` -> `boolean`
- `replayAll(@NonNull Canvas target)` -> `void`
- `replayCommands(@NonNull Canvas target, int n)` -> `void`
- `restore()` -> `void`
- `restoreToCount(int saveCount)` -> `void`
- `rotate(float degrees)` -> `void`
- `saveLayer(float left, float top, float right, float bottom, @Nullable Paint paint)` -> `int`
- `saveLayerAlpha(@Nullable RectF bounds, int alpha)` -> `int`
- `saveLayerAlpha(@Nullable RectF bounds, int alpha, int saveFlags)` -> `int`
- `saveLayerAlpha(float left, float top, float right, float bottom, int alpha)` -> `int`
- `saveLayerAlpha(float left, float top, float right, float bottom, int alpha, int saveFlags)` -> `int`
- `scale(float sx, float sy)` -> `void`
- `setDrawFilter(@Nullable DrawFilter filter)` -> `void`
- `setMatrix(@Nullable Matrix matrix)` -> `void`
- `skew(float sx, float sy)` -> `void`
- `translate(float dx, float dy)` -> `void`

## `org.telegram.messenger.utils.DebugRecordingCanvas$GetClipBoundsCmd`
- `replay(@NonNull Canvas c)` -> `void`
- `toString()` -> `String`

## `org.telegram.messenger.utils.DebugRecordingCanvas$QuickRejectCmd`
- `replay(@NonNull Canvas c)` -> `void`
- `toString()` -> `String`

## `org.telegram.messenger.utils.DrawableUtils`
- `static setBounds(Drawable drawable, float x, float y, int gravity)` -> `void`
- `static setBounds(ImageReceiver drawable, float x, float y, int width, int height, int gravity)` -> `void`
- `static setBounds(Drawable drawable, float x, float y, int width, int height, int gravity)` -> `void`
- `static setBounds(Rect rect, float x, float y, int width, int height, int gravity)` -> `void`
- `static setBoundsIncreasePadding(Drawable drawable, RectF bounds)` -> `void`
- `static setBoundsIncreasePadding(Drawable drawable, Rect bounds)` -> `void`
- `static setBoundsIncreasePadding(Drawable drawable, int left, int top, int right, int bottom)` -> `void`

## `org.telegram.messenger.utils.EphemeralMessagesHelper`
- `beforeSendingFinalRequest(TLMethod<?> req, MessageObject msg, Utilities.Callback<TLMethod<?>> send)` -> `boolean`
- `beforeSendingFinalRequest(TLMethod<?> req, List<MessageObject> messages, Utilities.Callback<TLMethod<?>> send)` -> `boolean`
- `static convertEphemeralToFakeDefault(TLGen_EphemeralMessage ephemeralMessage)` -> `TLRPC.TL_message`
- `static convertFakeDefaultToEphemeral(TLRPC.Message message, int topicId)` -> `TLGen_EphemeralMessage`
- `getEphemeralCommandBotId(String text, long dialogId)` -> `long`
- `getEphemeralCommandBotId(String text, List<TLGen_BotInfo> botInfo)` -> `long`
- `getEphemeralCommandBotId(String text, LongSparseArray<TLGen_BotInfo> botInfo)` -> `long`
- `static getInstance(final int num)` -> `EphemeralMessagesHelper`
- `isEphemeralCommand(String text, LongSparseArray<TLGen_BotInfo> botInfo)` -> `boolean`

## `org.telegram.messenger.utils.EphemeralMessagesHelper$EphemeralUpdates`
- `apply(TLGen_Update_updateNewEphemeralMessage update, int currentAccount, AbstractMap<Long, TLGen_User> usersDict, AbstractMap<Long, TLGen_Chat> chatsDict)` -> `void`
- `apply(TLGen_Update_updateEditEphemeralMessage update, int currentAccount, AbstractMap<Long, TLGen_User> usersDict, AbstractMap<Long, TLGen_Chat> chatsDict)` -> `void`
- `apply(TLGen_Update_updateDeleteEphemeralMessages update)` -> `void`

## `org.telegram.messenger.utils.EphemeralMessagesHelper$EphemeralUpdates$StructBuilder`
- `build(int currentAccount, AbstractMap<Long, TLGen_User> usersDict, AbstractMap<Long, TLGen_Chat> chatsDict, int editDate)` -> `void`
- `isEmpty()` -> `boolean`
- `put(TLGen_EphemeralMessage ephemeralMessage)` -> `void`

## `org.telegram.messenger.utils.EphemeralMessagesHelper$WelcomeAnchorsState`
- `getAnchorBindings(long dialogId)` -> `SparseIntArray`
- `put(long dialogId, int messageId, int ephemeralMessageId)` -> `void`
- `remove(long dialogId, int messageId, int ephemeralMessageId)` -> `void`

## `org.telegram.messenger.utils.FrameMetricsOverlayView$Metric`
- `isAvailable()` -> `boolean`

## `org.telegram.messenger.utils.ImmutableByteArrayOutputStream`
- `count()` -> `int`
- `reset()` -> `void`
- `write(int b)` -> `void`
- `write(byte b[], int off, int len)` -> `void`
- `writeInt(int value)` -> `void`
- `writeLong(long value)` -> `void`
- `writeTo(OutputStream out)` -> `void`

## `org.telegram.messenger.utils.LeakDetector`
- `add(@NonNull T object)` -> `void`
- `static getInstance()` -> `LeakDetector`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.utils.PhotoUtilities`
- `static applyPhotoToUser(TLRPC.Photo photo, TLGen_User user, boolean personal)` -> `void`
- `static applyPhotoToUser(TLRPC.PhotoSize smallSize, TLRPC.PhotoSize bigSize, boolean hasVideo, TLGen_User user, boolean personal)` -> `void`
- `static replacePhotoImagesInCache(int currentAccount, TLRPC.Photo photo, TLRPC.Photo photoToReplace)` -> `void`
- `static setImageAsAvatar(MediaController.PhotoEntry entry, BaseFragment baseFragment, Runnable onDone)` -> `void`
- `static showAvatartConstructorForUpdateUserPhoto(ChatActivity chatActivity, TLRPC.VideoSize emojiMarkup)` -> `void`

## `org.telegram.messenger.utils.RadiiUtils`
- `static radiiAreSame(float[] radii)` -> `boolean`

## `org.telegram.messenger.utils.RectFMergeBounding`
- `static mergeOverlapping(List<RectF> positions, int count, List<RectF> output)` -> `int`

## `org.telegram.messenger.utils.RefreshRateController`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.utils.RenderNodeEffects`
- `static createSaturationXRenderEffect(float x)` -> `RenderEffect`
- `static getSaturationX2RenderEffect()` -> `RenderEffect`
- `static getSaturationX3RenderEffect()` -> `RenderEffect`
- `static getSaturationX4RenderEffect()` -> `RenderEffect`

## `org.telegram.messenger.utils.SearchTextWatcher`
- `afterTextChanged(Editable s)` -> `void`
- `beforeTextChanged(CharSequence s, int start, int count, int after)` -> `void`
- `isSearchExpanded()` -> `boolean`
- `onTextChanged(CharSequence s, int start, int before, int count)` -> `void`
- `setDoNotCloseAfterFieldEmpty()` -> `void`
- `toggleSearch(boolean expand)` -> `boolean`

## `org.telegram.messenger.utils.TextWatcherImpl`
- `afterTextChanged(Editable s)` -> `default void`
- `beforeTextChanged(CharSequence s, int start, int count, int after)` -> `default void`
- `onTextChanged(CharSequence s, int start, int before, int count)` -> `default void`

## `org.telegram.messenger.utils.ViewOutlineProviderImpl`
- `static boundsWithPaddingFromViewAndRoundRect(float radius)` -> `ViewOutlineProvider`
- `static boundsWithPaddingRoundRect(int padding, float radius)` -> `ViewOutlineProvider`
- `static boundsWithPaddingRoundRect(int padding)` -> `ViewOutlineProvider`
- `static boundsWithRound(int radius, boolean left, boolean top, boolean right, boolean bottom)` -> `ViewOutlineProvider`
- `static fromDrawable(Drawable drawable)` -> `ViewOutlineProvider`

## `org.telegram.messenger.utils.WindowVisibilityManager`
- `obtainController()` -> `Controller`

## `org.telegram.messenger.utils.WindowVisibilityManager$ControllerImpl`
- `destroy()` -> `void`
- `setHidden(boolean hidden)` -> `void`

## `org.telegram.messenger.utils.tlutils.AmountUtils$Amount`
- `applyPerMille(int perMille)` -> `Amount`
- `asDecimal()` -> `long`
- `asDecimalString()` -> `String`
- `asDouble()` -> `double`
- `asFormatString()` -> `String`
- `asFormatString(char thousandsSeparator)` -> `String`
- `asNano()` -> `long`
- `convertTo(Currency currency)` -> `Amount`
- `convertToUsd()` -> `double`
- `equals(Object o)` -> `boolean`
- `static equals(TL_stars.StarsAmount a, TL_stars.StarsAmount b)` -> `boolean`
- `static equals(Amount a, Amount b)` -> `boolean`
- `formatAsDecimalSpaced()` -> `String`
- `static fromDecimal(long decimal, Currency currency)` -> `Amount`
- `static fromDecimal(double decimal, Currency currency)` -> `Amount`
- `static fromDecimal(String string, Currency currency)` -> `Amount`
- `static fromNano(long nanos, Currency currency)` -> `Amount`
- `static fromUsd(double usd, AmountUtils.Currency currency)` -> `Amount`
- `isRound()` -> `boolean`
- `isZero()` -> `boolean`
- `static of(TL_stars.StarsAmount amount)` -> `Amount`
- `static ofSafe(TL_stars.StarsAmount amount)` -> `Amount`
- `round(int decimals)` -> `Amount`
- `roundUp(int decimals)` -> `Amount`
- `toTl()` -> `TL_stars.StarsAmount`

## `org.telegram.messenger.utils.tlutils.AmountUtils$AmountLimits`
- `check(Amount amount)` -> `int`
- `getMax(Currency currency)` -> `Amount`
- `getMin(Currency currency)` -> `Amount`
- `set(Amount min, Amount max)` -> `void`
- `setAsDecimal(Currency currency, long decimalMin, long decimalMax)` -> `void`
- `setAsNano(Currency currency, long nanoMin, long nanoMax)` -> `void`

## `org.telegram.messenger.utils.tlutils.TLInputAiComposeToneHelper`
- `static equals(TLGen_InputAiComposeTone a, TLGen_InputAiComposeTone b)` -> `boolean`
- `static of(TLGen_AiComposeTone tone)` -> `TLGen_InputAiComposeTone`
- `static ofDefault(String tone)` -> `TLGen_InputAiComposeTone_inputAiComposeToneDefault`

## `org.telegram.messenger.utils.tlutils.TLKeyboardHelper`
- `static getType(TL_keyboard.KeyboardButtonProto button, Class<T> tClass)` -> `T`
- `static isButtonWebView(TL_keyboard.KeyboardButtonProto button)` -> `boolean`
- `static isForceReply(TLRPC.ReplyMarkup replyMarkup)` -> `boolean`
- `static isType(TL_keyboard.KeyboardButtonProto button, Class<T> tClass)` -> `boolean`

## `org.telegram.messenger.utils.tlutils.TLMessageMediaHelper`
- `static getDocument(TLRPC.MessageMedia media)` -> `TLRPC.Document`

## `org.telegram.messenger.utils.tlutils.TLPeerHelper`
- `static ofUser(long userId)` -> `TLGen_Peer`

## `org.telegram.messenger.utils.tlutils.TLWebDomainExceptionHelper`
- `static equalsByDomain(TLGen_WebDomainException a, TLGen_WebDomainException b)` -> `boolean`

## `org.telegram.messenger.utils.tlutils.TlUtils`
- `static applyGroupCallUpdate(TLGen_GroupCall oldGroupCall, TLGen_GroupCall newGroupCall)` -> `TLGen_GroupCall`
- `static calculateAnswerShuffleHash(TLGen_Poll poll, long userId)` -> `void`
- `static findAllInstances(List<?> list, Class<T> tClass)` -> `ArrayList<T>`
- `static findFirstInstance(List<?> list, Class<T> tClass)` -> `T`
- `static getGiftDocument(TL_stars.StarGift gift)` -> `TLRPC.Document`
- `static getGiftDocumentPattern(TL_stars.StarGift gift)` -> `TLRPC.Document`
- `static getInputPeerFromSendMessageRequest(TLObject request)` -> `TLGen_InputPeer`
- `static getInputReplyToFromSendMessageRequest(TLObject request)` -> `TLGen_InputReplyTo`
- `static getMessageFromSendMessageRequest(TLObject request)` -> `String`
- `static getOrCalculateRandomIdFromSendMessageRequest(TLObject request)` -> `long`
- `static getThemeEmoticonOrGiftTitle(TLGen_ChatTheme chatTheme)` -> `String`
- `static isInstance(Object obj, final Class<?>... classes)` -> `boolean`
- `static setInputReplyToFromSendMessageRequest(TLObject request, TLGen_InputReplyTo replyTo)` -> `void`
- `static tlEquals(TLObject object1, TLObject object2)` -> `boolean`
- `static toInputMediaGeo(TLRPC.MessageMedia location)` -> `TLRPC.InputMedia`
- `static validateEntities(ArrayList<TLRPC.MessageEntity> entities, String text)` -> `void`

## `org.telegram.messenger.video.HevcConfigurationBox`
- `_parseDetails(ByteBuffer content)` -> `void`
- `equals(Object o)` -> `boolean`
- `getArrays()` -> `List<HevcDecoderConfigurationRecord.Array>`
- `getAvgFrameRate()` -> `int`
- `getBitDepthChromaMinus8()` -> `int`
- `getBitDepthLumaMinus8()` -> `int`
- `getChromaFormat()` -> `int`
- `getConfigurationVersion()` -> `int`
- `getConstantFrameRate()` -> `int`
- `getContent(ByteBuffer byteBuffer)` -> `void`
- `getContentSize()` -> `long`
- `getGeneral_constraint_indicator_flags()` -> `long`
- `getGeneral_level_idc()` -> `int`
- `getGeneral_profile_compatibility_flags()` -> `long`
- `getGeneral_profile_idc()` -> `int`
- `getGeneral_profile_space()` -> `int`
- `getHevcDecoderConfigurationRecord()` -> `HevcDecoderConfigurationRecord`
- `getLengthSizeMinusOne()` -> `int`
- `getMin_spatial_segmentation_idc()` -> `int`
- `getNumTemporalLayers()` -> `int`
- `getParallelismType()` -> `int`
- `hashCode()` -> `int`
- `isGeneral_tier_flag()` -> `boolean`
- `isTemporalIdNested()` -> `boolean`
- `setHevcDecoderConfigurationRecord(HevcDecoderConfigurationRecord hevcDecoderConfigurationRecord)` -> `void`

## `org.telegram.messenger.video.HevcDecoderConfigurationRecord`
- `equals(Object o)` -> `boolean`
- `getArrays()` -> `List<Array>`
- `getAvgFrameRate()` -> `int`
- `getBitDepthChromaMinus8()` -> `int`
- `getBitDepthLumaMinus8()` -> `int`
- `getChromaFormat()` -> `int`
- `getConfigurationVersion()` -> `int`
- `getConstantFrameRate()` -> `int`
- `getGeneral_constraint_indicator_flags()` -> `long`
- `getGeneral_level_idc()` -> `int`
- `getGeneral_profile_compatibility_flags()` -> `long`
- `getGeneral_profile_idc()` -> `int`
- `getGeneral_profile_space()` -> `int`
- `getLengthSizeMinusOne()` -> `int`
- `getMin_spatial_segmentation_idc()` -> `int`
- `getNumTemporalLayers()` -> `int`
- `getParallelismType()` -> `int`
- `getSize()` -> `int`
- `hashCode()` -> `int`
- `isFrame_only_constraint_flag()` -> `boolean`
- `isGeneral_tier_flag()` -> `boolean`
- `isInterlaced_source_flag()` -> `boolean`
- `isNon_packed_constraint_flag()` -> `boolean`
- `isProgressive_source_flag()` -> `boolean`
- `isTemporalIdNested()` -> `boolean`
- `parse(ByteBuffer content)` -> `void`
- `static parseFromCsd(List<ByteBuffer> csd)` -> `VisualSampleEntry`
- `setArrays(List<Array> arrays)` -> `void`
- `setAvgFrameRate(int avgFrameRate)` -> `void`
- `setBitDepthChromaMinus8(int bitDepthChromaMinus8)` -> `void`
- `setBitDepthLumaMinus8(int bitDepthLumaMinus8)` -> `void`
- `setChromaFormat(int chromaFormat)` -> `void`
- `setConfigurationVersion(int configurationVersion)` -> `void`
- `setConstantFrameRate(int constantFrameRate)` -> `void`
- `setFrame_only_constraint_flag(boolean frame_only_constraint_flag)` -> `void`
- `setGeneral_constraint_indicator_flags(long general_constraint_indicator_flags)` -> `void`
- `setGeneral_level_idc(int general_level_idc)` -> `void`
- `setGeneral_profile_compatibility_flags(long general_profile_compatibility_flags)` -> `void`
- `setGeneral_profile_idc(int general_profile_idc)` -> `void`
- `setGeneral_profile_space(int general_profile_space)` -> `void`
- `setGeneral_tier_flag(boolean general_tier_flag)` -> `void`
- `setInterlaced_source_flag(boolean interlaced_source_flag)` -> `void`
- `setLengthSizeMinusOne(int lengthSizeMinusOne)` -> `void`
- `setMin_spatial_segmentation_idc(int min_spatial_segmentation_idc)` -> `void`
- `setNon_packed_constraint_flag(boolean non_packed_constraint_flag)` -> `void`
- `setNumTemporalLayers(int numTemporalLayers)` -> `void`
- `setParallelismType(int parallelismType)` -> `void`
- `setProgressive_source_flag(boolean progressive_source_flag)` -> `void`
- `setTemporalIdNested(boolean temporalIdNested)` -> `void`
- `toString()` -> `String`
- `write(ByteBuffer byteBuffer)` -> `void`

## `org.telegram.messenger.video.HevcDecoderConfigurationRecord$Array`
- `equals(Object o)` -> `boolean`
- `hashCode()` -> `int`
- `toString()` -> `String`

## `org.telegram.messenger.video.InputSurface`
- `getSurface()` -> `Surface`
- `makeCurrent()` -> `void`
- `release()` -> `void`
- `setPresentationTime(long nsecs)` -> `void`
- `swapBuffers()` -> `boolean`

## `org.telegram.messenger.video.MP4Builder`
- `addTrack(MediaFormat mediaFormat, boolean isAudio)` -> `int`
- `createCtts(Track track, SampleTableBox stbl)` -> `void`
- `createFileTypeBox(boolean hevc)` -> `FileTypeBox`
- `createMovie(Mp4Movie mp4Movie, boolean split, boolean hevc)` -> `MP4Builder`
- `createMovieBox(Mp4Movie movie)` -> `MovieBox`
- `createSidx(Track track, SampleTableBox stbl)` -> `void`
- `createStbl(Track track)` -> `Box`
- `createStco(Track track, SampleTableBox stbl)` -> `void`
- `createStsc(Track track, SampleTableBox stbl)` -> `void`
- `createStsd(Track track, SampleTableBox stbl)` -> `void`
- `createStss(Track track, SampleTableBox stbl)` -> `void`
- `createStsz(Track track, SampleTableBox stbl)` -> `void`
- `createStts(Track track, SampleTableBox stbl)` -> `void`
- `createTrackBox(Track track, Mp4Movie movie)` -> `TrackBox`
- `finishMovie()` -> `void`
- `finishMovie(File into)` -> `void`
- `static gcd(long a, long b)` -> `long`
- `getLastFrameTimestamp(int trackIndex)` -> `long`
- `getTimescale(Mp4Movie mp4Movie)` -> `long`
- `setAllowSyncFiles(boolean allowSyncFiles)` -> `void`
- `writeSampleData(int trackIndex, ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo, boolean writeLength)` -> `long`

## `org.telegram.messenger.video.MP4Builder$InterleaveChunkMdat`
- `getBox(WritableByteChannel writableByteChannel)` -> `void`
- `getContentSize()` -> `long`
- `getOffset()` -> `long`
- `getParent()` -> `Container`
- `getSize()` -> `long`
- `getType()` -> `String`
- `parse(DataSource dataSource, ByteBuffer header, long contentSize, BoxParser boxParser)` -> `void`
- `setContentSize(long contentSize)` -> `void`
- `setDataOffset(long offset)` -> `void`
- `setParent(Container parent)` -> `void`

## `org.telegram.messenger.video.MediaCodecPlayer`
- `ensure(long ms)` -> `boolean`
- `getHeight()` -> `int`
- `getOrientation()` -> `int`
- `getOrientedHeight()` -> `int`
- `getOrientedWidth()` -> `int`
- `getWidth()` -> `int`
- `release()` -> `void`

## `org.telegram.messenger.video.MediaCodecVideoConvertor`
- `convertVideo(ConvertVideoParams convertVideoParams)` -> `boolean`
- `static cutOfNalData(String outputMimeType, ByteBuffer encodedData, MediaCodec.BufferInfo info)` -> `void`
- `getLastFrameTimestamp()` -> `long`

## `org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams`
- `static of(String videoPath, File cacheFile, long videoOffset, int rotationValue, boolean isSecret, int originalWidth, int originalHeight, int resultWidth, int resultHeight, int framerate, int bitrate, int originalBitrate, long startTime, long endTime, long avatarStartTime, boolean needCompress, long duration, MediaController.VideoConvertorListener callback, VideoEditedInfo info)` -> `ConvertVideoParams`

## `org.telegram.messenger.video.MediaCodecVideoConvertor$DecoderFeeder`
- `finish()` -> `void`
- `run()` -> `void`

## `org.telegram.messenger.video.MediaCodecVideoConvertor$EncoderDrainer`
- `finish()` -> `void`
- `rethrowError()` -> `void`
- `run()` -> `void`

## `org.telegram.messenger.video.MediaCodecVideoConvertor$EncoderOutput`
- `discardFromNowOn()` -> `void`
- `drain(long timeoutUs)` -> `boolean`
- `getTrackIndex()` -> `int`
- `isDone()` -> `boolean`

## `org.telegram.messenger.video.MediaCodecVideoConvertor$Muxer`
- `addTrack(MediaFormat format, boolean isAudio)` -> `int`
- `finishMovie()` -> `void`
- `getLastFrameTimestamp(int trackIndex, MediaCodec.BufferInfo bufferInfo)` -> `long`
- `start()` -> `void`
- `writeSampleAndReport(int trackIndex, ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo, boolean writeLength, long ptsFromStart, MediaController.VideoConvertorListener callback, float durationS)` -> `void`
- `writeSampleData(int trackIndex, ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo, boolean writeLength)` -> `long`

## `org.telegram.messenger.video.Mp4Movie`
- `addSample(int trackIndex, long offset, MediaCodec.BufferInfo bufferInfo)` -> `void`
- `addTrack(MediaFormat mediaFormat, boolean isAudio)` -> `int`
- `getCacheFile()` -> `File`
- `getHeight()` -> `int`
- `getLastFrameTimestamp(int trackIndex)` -> `long`
- `getMatrix()` -> `Matrix`
- `getTracks()` -> `ArrayList<Track>`
- `getWidth()` -> `int`
- `setCacheFile(File file)` -> `void`
- `setRotation(int angle)` -> `void`
- `setSize(int w, int h)` -> `void`

## `org.telegram.messenger.video.OutputSurface`
- `awaitNewImage()` -> `void`
- `changeFragmentShader(String fragmentExternalShader, String fragmentShader, boolean is300)` -> `void`
- `getSurface()` -> `Surface`
- `onFrameAvailable(SurfaceTexture st)` -> `void`
- `release()` -> `void`
- `supportsEXTYUV()` -> `boolean`

## `org.telegram.messenger.video.Sample`
- `getOffset()` -> `long`
- `getSize()` -> `long`

## `org.telegram.messenger.video.TextureRenderer`
- `changeFragmentShader(String fragmentExternalShader, String fragmentShader, boolean is300)` -> `void`
- `getTextureId()` -> `int`
- `release()` -> `void`
- `setBreakStrategy(EditTextOutline editText)` -> `void`
- `surfaceCreated()` -> `void`

## `org.telegram.messenger.video.Track`
- `addSample(long offset, MediaCodec.BufferInfo bufferInfo)` -> `void`
- `getCreationTime()` -> `Date`
- `getDuration()` -> `long`
- `getHandler()` -> `String`
- `getHeight()` -> `int`
- `getLastFrameTimestamp()` -> `long`
- `getMediaHeaderBox()` -> `AbstractMediaHeaderBox`
- `getSampleCompositions()` -> `int[]`
- `getSampleDescriptionBox()` -> `SampleDescriptionBox`
- `getSampleDurations()` -> `long[]`
- `getSamples()` -> `ArrayList<Sample>`
- `getSyncSamples()` -> `long[]`
- `getTimeScale()` -> `int`
- `getTrackId()` -> `long`
- `getVolume()` -> `float`
- `getWidth()` -> `int`
- `isAudio()` -> `boolean`
- `prepare()` -> `void`

## `org.telegram.messenger.video.VUIParameters`
- `toString()` -> `String`

## `org.telegram.messenger.video.VUIParameters$BitstreamRestriction`
- `toString()` -> `String`

## `org.telegram.messenger.video.VideoAds`
- `static dropCache()` -> `void`
- `isPopupShown()` -> `boolean`
- `logSponsoredClicked(TLGen_SponsoredMessage ad)` -> `void`
- `logSponsoredShown(TLGen_SponsoredMessage ad)` -> `void`
- `static make(int currentAccount, long dialogId, int msg_id, BulletinFactory bulletinFactory)` -> `VideoAds`
- `setPauseOnPopupCallback(Runnable onPopupCallback)` -> `void`
- `setWaitingPaused(boolean paused)` -> `void`
- `stop()` -> `void`

## `org.telegram.messenger.video.VideoAds$VideoAdsLocation`
- `equals(Object o)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.messenger.video.VideoFramesRewinder`
- `clearCurrent()` -> `void`
- `isReady()` -> `boolean`
- `release()` -> `void`
- `seek(long position, float currentSpeed)` -> `void`
- `setParentView(View view)` -> `void`
- `setup(File file)` -> `void`

## `org.telegram.messenger.video.WebmEncoder`
- `static convert(MediaCodecVideoConvertor.ConvertVideoParams params, int triesLeft)` -> `boolean`

## `org.telegram.messenger.video.WebmEncoder$FrameDrawer`
- `setBreakStrategy(EditTextOutline editText)` -> `void`

## `org.telegram.ui.AccountFrozenAlert`
- `static isSpamBot(int currentAccount, TLGen_User user)` -> `boolean`

## `org.telegram.ui.Adapters.BaseLocationAdapter`
- `isSearching()` -> `boolean`

## `org.telegram.ui.Adapters.DialogsSearchAdapter`
- `addHashtagsFromMessage(CharSequence message)` -> `void`
- `hasRecentSearch()` -> `boolean`
- `loadMoreSearchMessages()` -> `void`
- `loadRecentSearch()` -> `void`
- `static loadRecentSearch(int currentAccount, int dialogsType, OnRecentSearchLoaded callback)` -> `void`
- `putRecentSearch(final long did, TLObject object)` -> `void`
- `static putRecentSearch(int currentAccount, long did)` -> `void`
- `removeAd(TLGen_SponsoredPeer peer)` -> `void`
- `removeAllAds()` -> `void`
- `removeRecentSearch(long did)` -> `void`

## `org.telegram.ui.Adapters.LocationActivityAdapter`
- `fetchLocationAddress()` -> `void`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`
- `setChatLocation(TLGen_ChannelLocation_channelLocation location)` -> `void`
- `setMessageObject(MessageObject messageObject)` -> `void`

## `org.telegram.ui.Adapters.LocationActivitySearchAdapter`
- `isEmpty()` -> `boolean`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.Adapters.MentionsAdapter`
- `addHashtagsFromMessage(CharSequence message)` -> `void`

## `org.telegram.ui.Adapters.SearchAdapterHelper`
- `addGroupMembers(ArrayList<TLObject> participants)` -> `void`
- `addHashtagsFromMessage(CharSequence message)` -> `void`
- `getLastFoundUsername()` -> `String`
- `isSearchInProgress()` -> `boolean`
- `loadRecentHashtags()` -> `boolean`
- `removeUserId(long userId)` -> `void`

## `org.telegram.ui.Adapters.SearchAdapterHelper$SearchAdapterHelperDelegate`
- `canApplySearchResults(int searchId)` -> `default boolean`
- `getExcludeUsers()` -> `default LongSparseArray<TLGen_User>`

## `org.telegram.ui.ArticleViewer`
- `static addBookmark(String url, int currentAccount, FrameLayout container, Sheet sheet, Theme.ResourcesProvider resourcesProvider)` -> `void`
- `cancelCheckLongPress()` -> `void`
- `static checkLayoutForLinks(IArticleViewer parent, WebpageAdapter adapter, MotionEvent event, View parentView, DrawingText drawingText, int layoutX, int layoutY)` -> `boolean`
- `checkLayoutForLinks(MotionEvent event, View parentView)` -> `void`
- `static hasInstance()` -> `boolean`
- `static loadChannel(IArticleViewer parent, final BlockChannelCell cell, WebpageAdapter adapter, TLGen_Chat channel)` -> `void`

## `org.telegram.ui.ArticleViewer$BlockChannelCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.ArticleViewer$BlockRelatedArticlesShadowCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.ArticleViewer$BlockSlideshowCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.ArticleViewer$PageLayout`
- `addProgress(float delta)` -> `void`
- `forward()` -> `void`
- `hasBackButton()` -> `boolean`
- `hasForwardButton()` -> `boolean`
- `loadInstant()` -> `WebInstantView.Loader`

## `org.telegram.ui.ArticleViewer$RealPageBlocksAdapter`
- `isHardwarePlayer(int index)` -> `boolean`
- `isVideo(int index)` -> `boolean`

## `org.telegram.ui.ArticleViewer$Sheet`
- `checkFullyVisible()` -> `void`
- `checkNavColor()` -> `void`
- `isAttachedLightStatusBar()` -> `boolean`
- `isFullSize()` -> `boolean`
- `isFullyVisible()` -> `boolean`
- `isShown()` -> `boolean`
- `saveState()` -> `BottomSheetTabs.WebTabData`

## `org.telegram.ui.ArticleViewer$WebPageUtils`
- `static isVideo(TLObject page, long id)` -> `boolean`
- `static isVideo(TLGen_RichMessage richMessage, TL_iv.PageBlock block)` -> `boolean`
- `static isVideo(TLGen_WebPage page, TL_iv.PageBlock block)` -> `boolean`

## `org.telegram.ui.ArticleViewer$WindowView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.AvatarPreviewPagerIndicator`
- `saveCurrentPageProgress()` -> `void`

## `org.telegram.ui.AvatarPreviewer`
- `static canPreview(Data data)` -> `boolean`
- `static hasVisibleInstance()` -> `boolean`
- `isVisible()` -> `boolean`

## `org.telegram.ui.AvatarPreviewer$ChatInfoLoadTask`
- `load()` -> `void`

## `org.telegram.ui.AvatarPreviewer$InfoLoadTask`
- `cancel()` -> `void`
- `load(Consumer<B> onResult)` -> `void`

## `org.telegram.ui.AvatarPreviewer$UserInfoLoadTask`
- `load()` -> `void`

## `org.telegram.ui.AvatarSpan`
- `static checkSpansParent(CharSequence cs, View parent)` -> `void`
- `setChat(TLGen_Chat chat)` -> `void`
- `setUser(TLGen_User user)` -> `void`

## `org.telegram.ui.BasePermissionsActivity`
- `checkPermissionsResult(int requestCode, String[] permissions, int[] grantResults)` -> `boolean`

## `org.telegram.ui.BoostsActivity$ItemInternal`
- `hashCode()` -> `int`

## `org.telegram.ui.Business.AwayMessagesActivity`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.BusinessChatbotController`
- `load(Utilities.Callback<TLGen_account_ConnectedBots> callback)` -> `void`

## `org.telegram.ui.Business.BusinessIntroActivity`
- `hasChanges()` -> `boolean`
- `isEmpty()` -> `boolean`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Business.BusinessLinksActivity`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Business.BusinessLinksController`
- `canAddNew()` -> `boolean`
- `deleteLinkUndoable(BaseFragment fragment, String slug)` -> `void`
- `editLinkMessage(String slug, String message, ArrayList<TLRPC.MessageEntity> entities, Runnable onDone)` -> `void`
- `editLinkTitle(String slug, String title)` -> `void`
- `load(boolean forceReload)` -> `void`

## `org.telegram.ui.Business.BusinessRecipientsHelper`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.ChatbotSheet`
- `canDismissWithSwipe()` -> `boolean`
- `canDismissWithTouchOutside()` -> `boolean`

## `org.telegram.ui.Business.ChatbotsActivity`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.GreetMessagesActivity`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.LocationActivity`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.OpeningHoursActivity`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Business.QuickRepliesController`
- `canAddNew()` -> `boolean`
- `checkLocalMessages(ArrayList<MessageObject> messages)` -> `void`
- `deleteLocalMessage(int messageId)` -> `void`
- `deleteLocalMessages(ArrayList<Integer> messages)` -> `void`
- `deleteLocalReply(String name)` -> `void`
- `deleteReplies(ArrayList<Integer> ids)` -> `void`
- `hasReplies()` -> `boolean`
- `isNameBusy(String name, int exceptId)` -> `boolean`
- `static isSpecial(String name)` -> `boolean`
- `load()` -> `void`
- `processUpdate(TLGen_Update update, String quick_reply_shortcut, int quick_reply_shortcut_id)` -> `boolean`
- `removeReply(long topicId)` -> `void`
- `sendQuickReplyTo(long dialogId, QuickRepliesController.QuickReply reply)` -> `void`

## `org.telegram.ui.Business.QuickRepliesController$QuickReply`
- `getMessagesCount()` -> `int`
- `getTopMessageId()` -> `int`
- `isSpecial()` -> `boolean`

## `org.telegram.ui.Business.TimezonesController`
- `load()` -> `void`

## `org.telegram.ui.CacheChatsExceptionsFragment$Adapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.CacheControlActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.CacheControlActivity$CacheChartHeader`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.CacheControlActivity$ClearCacheButton`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.CacheControlActivity$DialogFileEntities`
- `addFile(CacheModel.FileInfo file, int type)` -> `void`
- `isEmpty()` -> `boolean`
- `removeFile(CacheModel.FileInfo fileInfo)` -> `void`

## `org.telegram.ui.CacheControlActivity$ListAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.CachedMediaLayout$BaseFilesAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.CachedMediaLayout$MediaAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.CastSync`
- `static check(int type)` -> `void`
- `static isActive()` -> `boolean`
- `static isPlaying()` -> `boolean`
- `static isUpdatePending()` -> `boolean`

## `org.telegram.ui.Cells.AboutLinkCell`
- `processColor(int color)` -> `int`

## `org.telegram.ui.Cells.AdminedChannelCell`
- `hasOverlappingRendering()` -> `boolean`

## `org.telegram.ui.Cells.ArchiveHintCell$Adapter`
- `isViewFromObject(View view, Object object)` -> `boolean`
- `saveState()` -> `Parcelable`

## `org.telegram.ui.Cells.BaseCell`
- `cancelCheckLongPress()` -> `void`
- `hasOverlappingRendering()` -> `boolean`

## `org.telegram.ui.Cells.BotButton`
- `hasPositionFlag(int flag)` -> `boolean`

## `org.telegram.ui.Cells.ChannelRecommendationsCell`
- `checkTouchEvent(MotionEvent ev)` -> `boolean`
- `isExpanded()` -> `boolean`
- `setMessageObject(MessageObject messageObject)` -> `void`

## `org.telegram.ui.Cells.ChatActionCell`
- `checkUnreadReactions(float clipTop, int clipBottom)` -> `boolean`
- `hasButton()` -> `boolean`
- `hasCard()` -> `boolean`
- `hasGradientService()` -> `boolean`
- `hasNoPill()` -> `boolean`
- `markReactionsAsRead()` -> `void`

## `org.telegram.ui.Cells.ChatActionCell$ChatActionCellDelegate`
- `canDrawOutboundsContent()` -> `default boolean`
- `getDialogId()` -> `default long`

## `org.telegram.ui.Cells.ChatCells`
- `static getMessageObject(View view)` -> `MessageObject`
- `static getPrimaryMessageObject(View view)` -> `MessageObject`
- `static isMessageCell(View view)` -> `boolean`
- `static isUngroupedMessageCell(View view)` -> `boolean`

## `org.telegram.ui.Cells.ChatLoadingCell`
- `hasGradientService()` -> `boolean`

## `org.telegram.ui.Cells.ChatMessageBotButtons`
- `checkMotionEvent(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Cells.ChatMessageContact`
- `checkMotionEvent(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Cells.ChatMessageFactCheck`
- `checkMotionEvent(MotionEvent event)` -> `boolean`
- `static isNeeded(ChatMessageCell cell)` -> `boolean`

## `org.telegram.ui.Cells.ChatMessageLinkPreview`
- `checkGameMotionEvent(MotionEvent event)` -> `boolean`
- `checkMotionEvent(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Cells.ChatMessagePoll`
- `checkExplanationMotionEvent(MotionEvent event)` -> `boolean`
- `checkInstantButtonForPoll(boolean animated)` -> `void`
- `checkPollButtonMotionEvent(MotionEvent event)` -> `boolean`
- `checkPollMediaMotionEvent(MotionEvent event)` -> `boolean`
- `setMessageContentIfPoll(final MessageObject messageObject, boolean messageIdChanged)` -> `void`

## `org.telegram.ui.Cells.CheckBoxCell`
- `hasIcon()` -> `boolean`

## `org.telegram.ui.Cells.DialogMeUrlCell`
- `hasOverlappingRendering()` -> `boolean`

## `org.telegram.ui.Cells.FeedItemCell`
- `canShowMore()` -> `boolean`
- `checkFontSize()` -> `void`

## `org.telegram.ui.Cells.FeedPromptCell`
- `addButton(CharSequence text, boolean primary)` -> `PromptButton`
- `addChip(CharSequence text, Drawable icon)` -> `Chip`

## `org.telegram.ui.Cells.GroupMedia`
- `checkBlurBitmap()` -> `void`
- `setMessageObject(MessageObject messageObject, boolean pinnedBottom, boolean pinnedTop)` -> `void`

## `org.telegram.ui.Cells.IMessageCell`
- `shouldDrawAlphaLayer()` -> `default boolean`

## `org.telegram.ui.Cells.Messages.ButtonCardActionLayout`
- `hasBackdropStyle()` -> `boolean`
- `hasButton()` -> `boolean`
- `hasButtonStars()` -> `boolean`
- `isButtonBusy()` -> `boolean`
- `isCardPressable(float x, float y)` -> `boolean`
- `isTextFullWidth()` -> `boolean`

## `org.telegram.ui.Cells.Messages.ChatButtonCardActionCell`
- `cancelCardLongPress()` -> `void`
- `hasButton()` -> `boolean`

## `org.telegram.ui.Cells.Messages.ChatCardActionCell`
- `hasCard()` -> `boolean`

## `org.telegram.ui.Cells.Messages.ChatItemType`
- `isAction()` -> `boolean`

## `org.telegram.ui.Cells.Messages.ChatWalletActionCell`
- `canSwipeGramTransferReply(float x, float y)` -> `boolean`

## `org.telegram.ui.Cells.Messages.NoticeCardActionLayout`
- `hasBackdropStyle()` -> `boolean`
- `hasButtonStars()` -> `boolean`

## `org.telegram.ui.Cells.Messages.OfferCardActionLayout`
- `hasBackdropStyle()` -> `boolean`
- `hasButtonStars()` -> `boolean`

## `org.telegram.ui.Cells.PhotoAttachPhotoCell`
- `canRevealSpoiler()` -> `boolean`

## `org.telegram.ui.Cells.PollEditTextCell`
- `addAttachView()` -> `View`
- `addTextChangedListener(TextWatcher watcher)` -> `void`
- `shouldShowCheckBox()` -> `boolean`

## `org.telegram.ui.Cells.SendLocationCell`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Cells.SharedDocumentCell`
- `requestLayout()` -> `void`

## `org.telegram.ui.Cells.SharedLinkCell`
- `cancelCheckLongPress()` -> `void`

## `org.telegram.ui.Cells.SharedPhotoVideoCell`
- `requestLayout()` -> `void`

## `org.telegram.ui.Cells.SharedPhotoVideoCell2`
- `canRevealSpoiler()` -> `boolean`

## `org.telegram.ui.Cells.TextCell`
- `processColor(int color)` -> `int`

## `org.telegram.ui.Cells.TextDetailCell`
- `hasImage()` -> `boolean`
- `processColor(int color)` -> `int`

## `org.telegram.ui.Cells.TextSelectionHelper`
- `canCopy()` -> `boolean`
- `canCut()` -> `boolean`
- `canPaste()` -> `boolean`
- `canSelect(int newSelection)` -> `boolean`
- `canShowActions()` -> `boolean`
- `canShowQuote()` -> `boolean`
- `cancelTextSelectionRunnable()` -> `void`
- `checkSelectionCancel(MotionEvent e)` -> `void`
- `isInSelectionMode()` -> `boolean`
- `isSelectable(View child)` -> `boolean`
- `isSelected(MessageObject messageObject)` -> `boolean`
- `isTryingSelect()` -> `boolean`

## `org.telegram.ui.Cells.TextSelectionHelper$ArticleTextSelectionHelper`
- `canSelect(int newSelection)` -> `boolean`
- `canShowActions()` -> `boolean`

## `org.telegram.ui.Cells.TextSelectionHelper$ChatListTextSelectionHelper`
- `cancelAllAnimators()` -> `void`
- `checkDataChanged(MessageObject messageObject)` -> `void`

## `org.telegram.ui.Cells.TextSelectionHelper$PathCopyTo`
- `addRect(float left, float top, float right, float bottom, @NonNull Direction dir)` -> `void`

## `org.telegram.ui.Cells.TextSelectionHelper$PathWithSavedBottom`
- `addRect(float left, float top, float right, float bottom, Direction dir)` -> `void`

## `org.telegram.ui.Cells.TextSelectionHelper$ScalablePath`
- `addRect(float left, float top, float right, float bottom, Direction dir)` -> `void`

## `org.telegram.ui.Cells.TextSelectionHelper$TextSelectionOverlay`
- `checkCancel(float lastMotionX, float lastMotionY, boolean inParent)` -> `void`
- `checkCancelAction(MotionEvent ev)` -> `void`
- `checkOnTap(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Cells.UserInfoCell`
- `hasGradientService()` -> `boolean`

## `org.telegram.ui.ChangeNameActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.ChangeUsernameActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.ChangeUsernameActivity$UsernameCell`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.ChannelAdminLogActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `saveScrollPosition(boolean fromTop)` -> `void`

## `org.telegram.ui.ChannelBoostLayout$ItemInternal`
- `hashCode()` -> `int`

## `org.telegram.ui.ChannelCreateActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.ChannelMonetizationLayout$ChannelTransactionsView`
- `hasTransactions()` -> `boolean`
- `hasTransactions(int type)` -> `boolean`

## `org.telegram.ui.ChannelMonetizationLayout$ChannelTransactionsView$Page`
- `checkMore()` -> `void`

## `org.telegram.ui.Charts.BaseChartView`
- `requestLayout()` -> `void`
- `saveState(Bundle outState)` -> `void`

## `org.telegram.ui.ChatBackgroundDrawable`
- `static hash(TLGen_WallPaperSettings settings)` -> `String`

## `org.telegram.ui.ChatEditActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.ChatEditTypeActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `hasActiveLink()` -> `boolean`
- `static hasCollectibleLinks(TLGen_Chat chat)` -> `boolean`

## `org.telegram.ui.ChatLinkActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.ChatPullingDownDrawable`
- `static getNextUnreadDialog(long currentDialogId, int folderId, int filterId)` -> `TLGen_Dialog`
- `static getNextUnreadDialog(long currentDialogId, int folderId, int filterId, boolean searchNext, int[] params)` -> `TLGen_Dialog`

## `org.telegram.ui.ChatRightsEditActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.ChatUsersActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canBeginSlide()` -> `boolean`
- `hasSelectType()` -> `boolean`
- `saveState()` -> `DiffCallback`

## `org.telegram.ui.ChatUsersActivity$SearchAdapter`
- `removeUserId(long userId)` -> `void`

## `org.telegram.ui.ChooseChannelFragment`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.CodeFieldContainer`
- `processNextPressed()` -> `void`

## `org.telegram.ui.CodeNumberField`
- `requestFocus(int direction, Rect previouslyFocusedRect)` -> `boolean`

## `org.telegram.ui.Components.AIEditorAlert$Tabs`
- `addTab(int iconResId, CharSequence text, Utilities.Callback<Integer> onClick)` -> `Tab`
- `addTab(String emoji, CharSequence text, Long documentId, Utilities.Callback<Integer> onClick)` -> `Tab`
- `addTab(TLGen_AiComposeTone tone, Utilities.Callback<TLGen_AiComposeTone> onClick)` -> `Tab`

## `org.telegram.ui.Components.AdminLogFilterAlert2`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.AiAlways`
- `static request(int account, CharSequence text, Setting s, Utilities.Callback2<CharSequence, TLRPC.TL_error> done)` -> `int`

## `org.telegram.ui.Components.AiAlways$SendFx`
- `addMirror(View v)` -> `void`
- `isBusy()` -> `boolean`
- `removeMirror(View v)` -> `void`

## `org.telegram.ui.Components.AlertsCreator`
- `static checkFormattedDateInput(ButtonWithCounterView button, NumberPicker dayPicker, NumberPicker monthPicker, NumberPicker hourPicker, NumberPicker minutePicker)` -> `long`
- `static checkPollCloseCustomDeadline(TextView button, NumberPicker dayPicker, NumberPicker hourPicker, NumberPicker minutePicker)` -> `void`
- `static checkRestrictedInviteUsers(int currentAccount, TLGen_Chat currentChat, TLGen_messages_InvitedUsers invitedUsers)` -> `void`
- `static checkScheduleDate(TextView button, TextView infoText, int type, NumberPicker dayPicker, NumberPicker hourPicker, NumberPicker minutePicker)` -> `boolean`
- `static checkScheduleDate(TextView button, TextView infoText, long maxDate, int type, NumberPicker dayPicker, NumberPicker hourPicker, NumberPicker minutePicker)` -> `boolean`
- `static checkScheduleDate(TextView button, TextView infoText, long minDateSeconds, long maxDate, int type, NumberPicker dayPicker, NumberPicker hourPicker, NumberPicker minutePicker)` -> `boolean`
- `static checkSlowMode(Context context, int currentAccount, long did, boolean few)` -> `boolean`
- `static processError(int currentAccount, TLRPC.TL_error error, BaseFragment fragment, TLObject request, Object... args)` -> `Dialog`

## `org.telegram.ui.Components.AttachSheetDialog`
- `canDismissWithTouchOutside()` -> `boolean`
- `canSheetContentTakeDragDown(@NonNull View target)` -> `boolean`
- `cancelSheetAnimation()` -> `void`

## `org.telegram.ui.Components.AttachSheetDialog$RootView`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.Components.AttachSheetMetrics`
- `put(float value)` -> `void`

## `org.telegram.ui.Components.AvatarConstructorFragment`
- `cancelExpandAnimator()` -> `void`

## `org.telegram.ui.Components.AvatarConstructorFragment$BackgroundGradient`
- `hashCode()` -> `int`

## `org.telegram.ui.Components.AvatarConstructorFragment$PreviewView`
- `hasAnimation()` -> `boolean`

## `org.telegram.ui.Components.AvatarsDrawable`
- `setShowSavedMessages(boolean showSavedMessages)` -> `void`

## `org.telegram.ui.Components.BackButtonMenu`
- `static addToPulledDialogs(BaseFragment thisFragment, int stackIndex, TLGen_Chat chat, TLGen_User user, TLRPC.TL_forumTopic topic, long dialogId, int folderId, int filterId)` -> `void`
- `static getStackedHistoryDialogs(BaseFragment thisFragment, long ignoreDialogId)` -> `ArrayList<PulledDialog>`

## `org.telegram.ui.Components.BottomSheetWithRecyclerListView`
- `canDismissWithSwipe()` -> `boolean`
- `canHighlightChildAt(View child, float x, float y)` -> `boolean`
- `saveScrollPosition()` -> `void`

## `org.telegram.ui.Components.BottomSheetWithRecyclerListView$Params$Builder`
- `hasFixedSize(boolean hasFixedSize)` -> `Builder`

## `org.telegram.ui.Components.BubbleCounterPath`
- `static addBubbleRect(Path path, RectF bounds, float radius)` -> `void`

## `org.telegram.ui.Components.Bulletin`
- `static addDelegate(BaseFragment fragment, @NonNull Delegate delegate)` -> `void`
- `static addDelegate(FrameLayout containerLayout, @NonNull Delegate delegate)` -> `void`
- `isPillStyle()` -> `boolean`
- `isShowing()` -> `boolean`
- `static removeDelegate(BaseFragment fragment)` -> `void`
- `static removeDelegate(FrameLayout containerLayout)` -> `void`

## `org.telegram.ui.Components.Bulletin$BulletinWindow$BulletinWindowLayout`
- `addView(View child)` -> `void`
- `removeView(View child)` -> `void`

## `org.telegram.ui.Components.Bulletin$Layout`
- `addCallback(@NonNull Callback callback)` -> `void`
- `canHaveGlassBackground()` -> `boolean`
- `removeCallback(@NonNull Callback callback)` -> `void`

## `org.telegram.ui.Components.BulletinFactory`
- `static canShowBulletin(BaseFragment fragment)` -> `boolean`

## `org.telegram.ui.Components.ButtonBounce`
- `isPressed()` -> `boolean`
- `isPressedProgress()` -> `float`

## `org.telegram.ui.Components.ButtonSpan$TextViewButtons`
- `addButton(ButtonSpan span)` -> `void`

## `org.telegram.ui.Components.CanvasButton`
- `addRect(RectF rectF)` -> `void`
- `cancelRipple()` -> `void`
- `checkTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Components.ChannelMembershipMenu`
- `add(int icon, CharSequence text, Runnable action)` -> `ChannelMembershipMenu`
- `add(int icon, CharSequence text, boolean destructive, Runnable action)` -> `ChannelMembershipMenu`
- `hasMenuGlassStroke()` -> `boolean`
- `isMenuFromPillBelow()` -> `boolean`
- `isShowing()` -> `boolean`

## `org.telegram.ui.Components.ChatAvatarContainer`
- `canSearch()` -> `boolean`
- `checkAndUpdateAvatar()` -> `void`
- `hasVisibleAvatar()` -> `boolean`

## `org.telegram.ui.Components.ChatGreetingsView`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.ChatReplyContainer$Layout`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.ChatSearchTabs`
- `onShownUpdate(boolean finish)` -> `void`

## `org.telegram.ui.Components.CheckBox2`
- `hasIcon()` -> `boolean`

## `org.telegram.ui.Components.CheckBoxBase`
- `cancelCheckAnimator()` -> `void`
- `isChecked()` -> `boolean`

## `org.telegram.ui.Components.CornerPath`
- `addRect(@NonNull RectF rect, @NonNull Direction dir)` -> `void`
- `addRect(float left, float top, float right, float bottom, @NonNull Direction dir)` -> `void`

## `org.telegram.ui.Components.Crop.CropGestureDetector`
- `isDragging()` -> `boolean`
- `isScaling()` -> `boolean`

## `org.telegram.ui.Components.Crop.CropTransform`
- `hasViewTransform()` -> `boolean`
- `isMirrored()` -> `boolean`

## `org.telegram.ui.Components.Crop.CropView`
- `static editBitmap(Context context, String path, Bitmap b, Canvas canvas, Bitmap canvasBitmap, Bitmap.CompressFormat format, Matrix stateMatrix, int contentWidth, int contentHeight, float stateScale, float rotation, float orientationOnly, float scale, boolean mirror, ArrayList<VideoEditedInfo.MediaEntity> entities, boolean clear)` -> `void`

## `org.telegram.ui.Components.CustomPhoneKeyboardView`
- `canScrollHorizontally(int direction)` -> `boolean`
- `checkFindEditText()` -> `void`

## `org.telegram.ui.Components.CustomPopupMenu`
- `isShowing()` -> `boolean`

## `org.telegram.ui.Components.DeleteMessagesBottomSheet`
- `static bannedRightsOr(TLRPC.TL_chatBannedRights left, TLRPC.TL_chatBannedRights right)` -> `TLRPC.TL_chatBannedRights`
- `canHighlightChildAt(View child, float x, float y)` -> `boolean`

## `org.telegram.ui.Components.DeleteMessagesBottomSheet$Action`
- `isExpandable()` -> `boolean`
- `isOneSelected()` -> `boolean`
- `isPresent()` -> `boolean`

## `org.telegram.ui.Components.DialogsBotsAdapter`
- `checkBottom()` -> `void`

## `org.telegram.ui.Components.DialogsBotsAdapter$PopularBots`
- `load()` -> `void`

## `org.telegram.ui.Components.DialogsChannelsAdapter`
- `checkBottom()` -> `void`
- `getChat(int position)` -> `TLGen_Chat`

## `org.telegram.ui.Components.DialogsItemAnimator`
- `canReuseUpdatedViewHolder(ViewHolder viewHolder, List<Object> payloads)` -> `boolean`
- `cancelAll(List<ViewHolder> viewHolders)` -> `void`
- `isRunning()` -> `boolean`

## `org.telegram.ui.Components.EarListener`
- `isRaised()` -> `boolean`

## `org.telegram.ui.Components.EdgeEffectTrackerFactory`
- `addEdgeEffectListener(OnEdgeEffectListener listener)` -> `void`
- `hasVisibleEdges()` -> `boolean`
- `removeEdgeEffectListener(OnEdgeEffectListener listener)` -> `void`

## `org.telegram.ui.Components.EdgeEffectTrackerFactory$TrackingEdgeEffect`
- `isVisible()` -> `boolean`

## `org.telegram.ui.Components.EditTextBoldCursor`
- `addTextChangedListener(TextWatcher watcher)` -> `void`
- `hasErrorText()` -> `boolean`
- `removeCallbacks(Runnable action)` -> `boolean`
- `removeTextChangedListener(TextWatcher watcher)` -> `void`
- `shouldShowQuoteButton()` -> `boolean`

## `org.telegram.ui.Components.EditTextCaption`
- `addStyle(int flag, int start, int end)` -> `void`
- `removeStyle(int flag, int start, int end)` -> `void`

## `org.telegram.ui.Components.EllipsizeSpanAnimator`
- `addView(View view)` -> `void`
- `removeView(View view)` -> `void`

## `org.telegram.ui.Components.EmbedBottomSheet`
- `canDismissWithSwipe()` -> `boolean`
- `canDismissWithTouchOutside()` -> `boolean`

## `org.telegram.ui.Components.EmptyTextProgressView`
- `hasOverlappingRendering()` -> `boolean`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.FillLastGridLayoutManager`
- `canScrollVertically()` -> `boolean`
- `onItemsUpdated(RecyclerView recyclerView, int positionStart, int itemCount)` -> `void`
- `onItemsUpdated(RecyclerView recyclerView, int positionStart, int itemCount, Object payload)` -> `void`
- `shouldCalcLastItemHeight()` -> `boolean`

## `org.telegram.ui.Components.FillLastLinearLayoutManager`
- `canScrollVertically()` -> `boolean`
- `onItemsUpdated(RecyclerView recyclerView, int positionStart, int itemCount)` -> `void`
- `onItemsUpdated(RecyclerView recyclerView, int positionStart, int itemCount, Object payload)` -> `void`

## `org.telegram.ui.Components.FilterGLThread`
- `requestRender(final boolean updateBlur)` -> `void`
- `requestRender(final boolean updateBlur, final boolean force, boolean surface)` -> `void`

## `org.telegram.ui.Components.FilterShaders`
- `static loadShader(int type, String shaderCode)` -> `int`
- `onVideoFrameUpdate(float[] m)` -> `void`
- `requestUpdateBlurTexture()` -> `void`

## `org.telegram.ui.Components.FilterTabsView`
- `addTab(int id, int stableId, String text, ArrayList<TLRPC.MessageEntity> entities, boolean noanimate, boolean isDefault, boolean isLocked)` -> `void`
- `addTab(int id, int stableId, CharSequence text, boolean noanimate, boolean isDefault, boolean isLocked)` -> `void`
- `checkTabsCounter()` -> `void`
- `hasTab(int id)` -> `boolean`
- `removeTabs()` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.FiltersListBottomSheet`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.FlickerLoadingView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.FloatSeekBarAccessibilityDelegate`
- `canScrollBackward(View host)` -> `boolean`
- `canScrollForward(View host)` -> `boolean`

## `org.telegram.ui.Components.FloatingDebug.FloatingDebugController`
- `static isActive()` -> `boolean`

## `org.telegram.ui.Components.FloatingDebug.FloatingDebugView`
- `saveConfig()` -> `void`

## `org.telegram.ui.Components.ForegroundDetector`
- `addListener(Listener listener)` -> `void`
- `isBackground()` -> `boolean`
- `isForeground()` -> `boolean`
- `isWasInBackground(boolean reset)` -> `boolean`
- `removeListener(Listener listener)` -> `void`

## `org.telegram.ui.Components.Forum.ForumBubbleDrawable`
- `addParent(View view)` -> `void`

## `org.telegram.ui.Components.Forum.ForumUtilities`
- `static getChatActivityForTopic(BaseFragment baseFragment, long chatId, TLRPC.TL_forumTopic topic, int fromMessageId, Bundle args)` -> `ChatActivity`
- `static isTopicCreateMessage(MessageObject message)` -> `boolean`

## `org.telegram.ui.Components.Forum.MessageTopicButton`
- `checkTouchEvent(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Components.FragmentContextView`
- `checkCall(boolean create)` -> `void`
- `checkImport(boolean create)` -> `void`
- `onPanTranslationUpdate(float y)` -> `void`

## `org.telegram.ui.Components.FragmentContextViewWavesDrawable`
- `addParent(View parent)` -> `void`
- `removeParent(View parent)` -> `void`

## `org.telegram.ui.Components.FragmentContextViewWavesDrawable$WeavingState`
- `checkColor()` -> `void`

## `org.telegram.ui.Components.FragmentFloatingButton`
- `addAdditionalView(View view)` -> `void`

## `org.telegram.ui.Components.FragmentSearchField`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `addSearchFilter(FiltersView.MediaFilterData filter)` -> `void`
- `removeSearchFilter(FiltersView.MediaFilterData filter)` -> `void`

## `org.telegram.ui.Components.FragmentSpansContainer`
- `addSpan(final GroupCreateSpan span)` -> `void`
- `removeAllSpans(boolean animated)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`
- `requestChildRectangleOnScreen(View child, Rect rectangle, boolean immediate)` -> `boolean`

## `org.telegram.ui.Components.FragmentSpansContainer$SpansContainer`
- `addSpan(final GroupCreateSpan span)` -> `void`
- `removeAllSpans(boolean animated)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`

## `org.telegram.ui.Components.GestureDetector2`
- `isLongpressEnabled()` -> `boolean`

## `org.telegram.ui.Components.GestureDetector2$OnDoubleTapListener`
- `canDoubleTap(MotionEvent e)` -> `default boolean`

## `org.telegram.ui.Components.GestureDetectorFixDoubleTap`
- `isLongpressEnabled()` -> `boolean`

## `org.telegram.ui.Components.GestureDetectorFixDoubleTap$GestureDetectorCompatImplBase`
- `isLongpressEnabled()` -> `boolean`

## `org.telegram.ui.Components.GestureDetectorFixDoubleTap$OnGestureListener`
- `hasDoubleTap(MotionEvent e)` -> `boolean`

## `org.telegram.ui.Components.GroupCreateSpan`
- `cancelDeleteAnimation()` -> `void`

## `org.telegram.ui.Components.GroupedPhotosListView`
- `hasPhotos()` -> `boolean`

## `org.telegram.ui.Components.HashtagsSearchAdapter`
- `cancel()` -> `void`
- `checkBottom()` -> `void`

## `org.telegram.ui.Components.ImageUpdater`
- `cancel()` -> `void`
- `isCanceled()` -> `boolean`
- `isUploadingImage()` -> `boolean`
- `processEntry(MediaController.PhotoEntry photoEntry)` -> `void`
- `setUser(TLGen_User user)` -> `void`

## `org.telegram.ui.Components.ImageUpdater$ImageUpdaterDelegate`
- `canFinishFragment()` -> `default boolean`

## `org.telegram.ui.Components.IntSeekBarAccessibilityDelegate`
- `canScrollBackward(View host)` -> `boolean`
- `canScrollForward(View host)` -> `boolean`

## `org.telegram.ui.Components.IntSize`
- `hashCode()` -> `int`

## `org.telegram.ui.Components.InviteLinkBottomSheet`
- `canDismissWithSwipe()` -> `boolean`
- `loadUsers()` -> `void`

## `org.telegram.ui.Components.InviteLinkBottomSheet$TimerPrivacyCell`
- `cancelTimer()` -> `void`

## `org.telegram.ui.Components.InviteMembersBottomSheet`
- `canGenerateLink()` -> `boolean`
- `hasLink()` -> `boolean`

## `org.telegram.ui.Components.InviteMembersBottomSheet$SpansContainer`
- `addSpan(final GroupCreateSpan span, boolean animated)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`

## `org.telegram.ui.Components.ItemOptions`
- `add(CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, CharSequence text, CharSequence subtext, Runnable onClickListener)` -> `ItemOptions`
- `add(Drawable icon, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, CharSequence text, boolean isRed, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, CharSequence text, int color, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, CharSequence text, int iconColorKey, int textColorKey, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, Drawable iconDrawable, CharSequence text, int iconColorKey, int textColorKey, Runnable onClickListener)` -> `ItemOptions`
- `add(int iconResId, Drawable iconDrawable, CharSequence text, CharSequence subtext, int iconColorKey, int textColorKey, Runnable onClickListener)` -> `ItemOptions`
- `add()` -> `ActionBarMenuSubItem`
- `add(ActionBarMenuSubItem subItem)` -> `void`
- `add(CharSequence text, CharSequence subtext, Runnable onClickListener)` -> `ItemOptions`
- `addAccount(int account, boolean checked, Runnable onClickListener)` -> `ItemOptions`
- `static addAlbumsItemOptions(ItemOptions options, StoriesController.StoriesCollections collections, HashSet<Integer> checkedSet, boolean canAddNewAlbum, Runnable onAlbumAdd, Utilities.Callback<StoriesController.StoryAlbum> onChange)` -> `void`
- `addBot(TLGen_AttachMenuBot bot, Runnable onClickListener, Runnable onLongClickRunnable)` -> `ItemOptions`
- `addChat(TLObject obj, boolean checked, Runnable onClickListener)` -> `ItemOptions`
- `addChecked(boolean checked, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addChecked(boolean checked, int iconResId, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addChecked(boolean checked, Drawable icon, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addChecked(boolean checked, CharSequence text, Runnable onClickListener, Runnable onLongClickRunnable)` -> `ItemOptions`
- `addChecked(boolean checked, int iconResId, CharSequence text, Runnable onClickListener, Runnable onLongClickRunnable)` -> `ItemOptions`
- `addChecked(boolean checked, int iconResId, Drawable icon, CharSequence text, Runnable onClickListener, Runnable onLongClickRunnable)` -> `ItemOptions`
- `addChecked()` -> `ActionBarMenuSubItem`
- `addCheckedIf(boolean condition, boolean checked, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addCheckedIf(boolean condition, boolean checked, CharSequence text, Runnable onClickListener, Runnable onLongClickRunnable)` -> `ItemOptions`
- `addDialog(int currentAccount, long dialogId, Runnable onClickListener)` -> `ItemOptions`
- `addFrom(ActionBarPopupWindow.ActionBarPopupWindowLayout popupLayout, ActionBar.ActionBarMenuOnItemClick clickListener)` -> `ItemOptions`
- `addGap()` -> `ItemOptions`
- `addGapIf(boolean condition)` -> `ItemOptions`
- `addIf(boolean condition, int iconResId, CharSequence text, boolean isRed, Runnable onClickListener)` -> `ItemOptions`
- `addIf(boolean condition, int iconResId, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addIf(boolean condition, int iconResId, Drawable iconDrawable, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addProfile(TLObject obj, CharSequence subtitle, Runnable onClickListener)` -> `ItemOptions`
- `addProfileCustom(TLObject obj, CharSequence text, Runnable onClickListener)` -> `ItemOptions`
- `addSpaceGap()` -> `ItemOptions`
- `addSpaceGap(boolean vertical)` -> `ItemOptions`
- `addText(CharSequence text, int textSizeDp)` -> `ItemOptions`
- `addText(CharSequence text, int textSizeDp, int maxWidth)` -> `ItemOptions`
- `addText(CharSequence text, int textSizeDp, Typeface typeface, int maxWidth)` -> `ItemOptions`
- `addView(View view)` -> `ItemOptions`
- `addView(View view, LinearLayout.LayoutParams lp)` -> `ItemOptions`
- `isShown()` -> `boolean`
- `putCheck()` -> `ItemOptions`
- `putPremiumLock(Runnable onLockClick)` -> `ItemOptions`

## `org.telegram.ui.Components.LinkActionView`
- `loadUsers(TLGen_ExportedChatInvite invite, long chatId)` -> `void`

## `org.telegram.ui.Components.LinkActionView$Delegate`
- `editLink()` -> `default void`
- `removeLink()` -> `default void`

## `org.telegram.ui.Components.LinkPath`
- `addRect(float left, float top, float right, float bottom, @NonNull Direction dir)` -> `void`
- `isUsingRoundRect()` -> `boolean`

## `org.telegram.ui.Components.LinkSpanDrawable$LinkCollector`
- `addLink(LinkSpanDrawable link)` -> `void`
- `addLink(LinkSpanDrawable link, Object obj)` -> `void`
- `addLoading(LoadingDrawable loadingDrawable)` -> `void`
- `addLoading(LoadingDrawable loadingDrawable, Object obj)` -> `void`
- `isEmpty()` -> `boolean`
- `removeLink(LinkSpanDrawable link)` -> `void`
- `removeLink(LinkSpanDrawable link, boolean animated)` -> `void`
- `removeLoading(LoadingDrawable loadingDrawable, boolean animated)` -> `void`

## `org.telegram.ui.Components.LinkSpanDrawable$LinksTextView`
- `hasLinks()` -> `boolean`
- `processColor(int color)` -> `int`

## `org.telegram.ui.Components.MarkdownParser`
- `static isDiff(MessageObject msg)` -> `boolean`
- `static isExtensionDiff(String ext)` -> `boolean`
- `static isExtensionMarkdown(String ext)` -> `boolean`
- `static isMarkdown(MessageObject msg)` -> `boolean`
- `static isMarkdown(ArrayList<TL_iv.PageBlock> blocks)` -> `boolean`
- `static isMimeDiff(String mime)` -> `boolean`
- `static isMimeMarkdown(String mime)` -> `boolean`

## `org.telegram.ui.Components.MediaActivity`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.Components.MemberRequestsBottomSheet`
- `isNeedRestoreDialog()` -> `boolean`

## `org.telegram.ui.Components.MentionsContainerView`
- `canOpen()` -> `boolean`
- `onPanTransitionUpdate(float translationY)` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.MentionsContainerView$Delegate`
- `addEmojiToRecent(String code)` -> `default void`
- `sendBotInlineResult(TLGen_BotInlineResult botInlineResult, boolean notify, int scheduleDate)` -> `default void`

## `org.telegram.ui.Components.MentionsContainerView$MentionsListView`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.MenuToItemOptions`
- `add(int groupId, int itemId, int order, CharSequence title)` -> `MenuItem`
- `add(int groupId, int itemId, int order, int titleRes)` -> `MenuItem`
- `add(CharSequence title)` -> `MenuItem`
- `add(int titleRes)` -> `MenuItem`
- `addIntentOptions(int groupId, int itemId, int order, ComponentName caller, Intent[] specifics, Intent intent, int flags, MenuItem[] outSpecificItems)` -> `int`
- `addSubMenu(CharSequence title)` -> `SubMenu`
- `addSubMenu(int titleRes)` -> `SubMenu`
- `addSubMenu(int groupId, int itemId, int order, CharSequence title)` -> `SubMenu`
- `addSubMenu(int groupId, int itemId, int order, int titleRes)` -> `SubMenu`
- `hasVisibleItems()` -> `boolean`
- `isShortcutKey(int keyCode, KeyEvent event)` -> `boolean`
- `removeGroup(int groupId)` -> `void`
- `removeItem(int id)` -> `void`

## `org.telegram.ui.Components.MessagePreviewView`
- `removeForward()` -> `void`
- `removeLink()` -> `void`
- `removeQuote()` -> `void`
- `removeReply()` -> `void`

## `org.telegram.ui.Components.MessagePreviewView$TabsView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `addTab(int id, String text)` -> `void`

## `org.telegram.ui.Components.MessagePreviewView$ToggleButton`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.NoClipCanvas`
- `isOpaque()` -> `boolean`
- `save()` -> `int`
- `saveLayer(@Nullable RectF bounds, @Nullable Paint paint, int saveFlags)` -> `int`
- `saveLayerAlpha(@Nullable RectF bounds, int alpha, int saveFlags)` -> `int`
- `saveLayerAlpha(float left, float top, float right, float bottom, int alpha)` -> `int`
- `saveLayerAlpha(float left, float top, float right, float bottom, int alpha, int saveFlags)` -> `int`

## `org.telegram.ui.Components.NumberPicker`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.NumberPicker$PressedStateHelper`
- `cancel()` -> `void`

## `org.telegram.ui.Components.OtherDocumentPlaceholderDrawable`
- `checkFileExist()` -> `void`

## `org.telegram.ui.Components.OutlineTextContainerView`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.Paint.Brush`
- `isEraser()` -> `boolean`

## `org.telegram.ui.Components.Paint.Brush$Eraser`
- `isEraser()` -> `boolean`

## `org.telegram.ui.Components.Paint.Input`
- `process(MotionEvent event, float scale)` -> `void`

## `org.telegram.ui.Components.Paint.PaintTypeface$NameRecord`
- `read(RandomAccessFile reader, int offset)` -> `String`

## `org.telegram.ui.Components.Paint.Painting`
- `isPaused()` -> `boolean`

## `org.telegram.ui.Components.Paint.PhotoFace`
- `isSufficient()` -> `boolean`

## `org.telegram.ui.Components.Paint.Point`
- `add(Point point)` -> `Point`

## `org.telegram.ui.Components.Paint.RenderState`
- `addPoint(PointF point, float size, float angle, float alpha, int index)` -> `boolean`
- `read()` -> `float`

## `org.telegram.ui.Components.Paint.RenderView`
- `shouldDraw()` -> `boolean`

## `org.telegram.ui.Components.Paint.RenderView$CanvasInternal`
- `requestRender()` -> `void`

## `org.telegram.ui.Components.Paint.ShapeDetector`
- `static isLearning(Context context)` -> `boolean`

## `org.telegram.ui.Components.Paint.ShapeInput`
- `process(MotionEvent event, float scale)` -> `void`

## `org.telegram.ui.Components.Paint.UndoStore`
- `canUndo()` -> `boolean`

## `org.telegram.ui.Components.Paint.Views.CaptionsView`
- `addSegment(long start, long end, CharSequence text, int[] words)` -> `void`
- `canEdit()` -> `boolean`
- `editNeighbour(int delta)` -> `boolean`

## `org.telegram.ui.Components.Paint.Views.EntityView`
- `hasPanned()` -> `boolean`
- `hasTouchDown()` -> `boolean`

## `org.telegram.ui.Components.Paint.Views.EntityView$EntityViewDelegate`
- `isEntityDeletable()` -> `default boolean`

## `org.telegram.ui.Components.Paint.Views.LPhotoPaintView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.Paint.Views.LinkPreview$WebPagePreview`
- `isPreviewEmpty()` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.ui.Components.Paint.Views.LinkView`
- `hasColor()` -> `boolean`

## `org.telegram.ui.Components.Paint.Views.LocationView`
- `hasColor()` -> `boolean`

## `org.telegram.ui.Components.Paint.Views.MaskPaintView`
- `canUndo()` -> `boolean`
- `onRenderViewAlphaUpdate(ValueAnimator animation)` -> `void`

## `org.telegram.ui.Components.Paint.Views.PhotoView`
- `deleteSegmentedFile()` -> `void`
- `hasSegmentedImage()` -> `boolean`
- `saveSegmentedImage(int currentAccount)` -> `File`

## `org.telegram.ui.Components.Paint.Views.WeatherView`
- `hasColor()` -> `boolean`

## `org.telegram.ui.Components.PaintingOverlay`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.PathAnimator`
- `addSvgKeyFrame(String svg, float ms)` -> `void`

## `org.telegram.ui.Components.PermanentLinkBottomSheet`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.Components.PermissionRequest`
- `static canAskPermission(String permission)` -> `boolean`
- `static hasPermission(String permission)` -> `boolean`
- `static requestPermission(String permission, Utilities.Callback<Boolean> whenDone)` -> `void`
- `static requestPermissions(String[] permissions, Utilities.Callback<int[]> whenDone)` -> `void`

## `org.telegram.ui.Components.PhonebookShareAlert`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.PhotoCropView`
- `cancelThumbAnimation()` -> `void`

## `org.telegram.ui.Components.PhotoFilterView`
- `hasChanges()` -> `boolean`
- `shouldDrawCurvesPass()` -> `boolean`
- `shouldShowOriginal()` -> `boolean`

## `org.telegram.ui.Components.PhotoFilterView$CurvesToolValue`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `shouldBeSkipped()` -> `boolean`

## `org.telegram.ui.Components.PhotoFilterView$CurvesValue`
- `isDefault()` -> `boolean`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`
- `saveValues()` -> `void`

## `org.telegram.ui.Components.PillMenu`
- `addRow(View row, int heightDp, Runnable action)` -> `PillMenu`
- `hasMenuGlassStroke()` -> `boolean`
- `isMenuCentered()` -> `boolean`
- `isMenuFromPillBelow()` -> `boolean`
- `isShowing()` -> `boolean`

## `org.telegram.ui.Components.PollVotesAlert`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.PopupSwipeBackLayout`
- `addOnSwipeBackProgressListener(OnSwipeBackProgressListener onSwipeBackProgressListener)` -> `void`

## `org.telegram.ui.Components.PostRunnableHolder`
- `cancel(Runnable runnable)` -> `void`

## `org.telegram.ui.Components.PostsSearchContainer`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.Premium.CarouselView$DrawingObject`
- `checkTap(float x, float y)` -> `boolean`

## `org.telegram.ui.Components.Premium.GLIcon.CoolDiamondIcon`
- `isReady()` -> `boolean`

## `org.telegram.ui.Components.Premium.GLIcon.GLIconRenderer`
- `static checkGlError(String glOperation, int program)` -> `void`
- `static loadShader(int type, String shaderSrc)` -> `int`

## `org.telegram.ui.Components.Premium.GLIcon.GLIconTextureView`
- `cancelAnimatons()` -> `void`
- `cancelIdleAnimation()` -> `void`
- `onSurfaceTextureUpdated(SurfaceTexture surface)` -> `void`

## `org.telegram.ui.Components.Premium.GLIcon.Icon3D`
- `loadFromAsset(Context context, String name)` -> `String`

## `org.telegram.ui.Components.Premium.GLIcon.WalletDiamondTextureView$Engine`
- `add(Target target)` -> `void`
- `remove(Target target)` -> `void`
- `requestFrame()` -> `void`

## `org.telegram.ui.Components.Premium.PremiumButtonView`
- `checkCounterView()` -> `void`

## `org.telegram.ui.Components.Premium.PremiumFeatureBottomSheet`
- `canDismissWithSwipe()` -> `boolean`
- `checkTopOffset()` -> `void`

## `org.telegram.ui.Components.Premium.PremiumGradient`
- `checkIconColors()` -> `void`

## `org.telegram.ui.Components.Premium.boosts.BoostDialogs`
- `static checkReduceQuantity(List<Integer> sliderValues, Context context, Theme.ResourcesProvider resourcesProvider, List<TLGen_PremiumGiftCodeOption> list, TLGen_PremiumGiftCodeOption selected, Utilities.Callback<TLGen_PremiumGiftCodeOption> onSuccess)` -> `boolean`
- `static checkReduceUsers(Context context, Theme.ResourcesProvider resourcesProvider, List<TLGen_PremiumGiftCodeOption> list, TLGen_PremiumGiftCodeOption selected)` -> `boolean`
- `static processApplyGiftCodeError(TLRPC.TL_error error, FrameLayout containerLayout, Theme.ResourcesProvider resourcesProvider, Runnable share)` -> `void`

## `org.telegram.ui.Components.Premium.boosts.BoostPagerBottomSheet`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.Premium.boosts.BoostRepository`
- `static checkGiftCode(String slug, Utilities.Callback<TLRPC.TL_payments_checkedGiftCode> onDone, Utilities.Callback<TLRPC.TL_error> onError)` -> `void`
- `static isGoogleBillingAvailable()` -> `boolean`
- `static isMultiBoostsAvailable()` -> `boolean`
- `static loadChatParticipants(long chatId, int guid, String query, int offset, int count, Utilities.Callback<List<TLGen_InputPeer>> onDone)` -> `void`
- `static loadCountries(Utilities.Callback<Pair<Map<String, List<TLGen_help_Country>>, List<String>>> onDone)` -> `void`
- `static loadCountriesForPolls(Utilities.Callback<Pair<Map<String, List<TLGen_help_Country>>, List<String>>> onDone)` -> `void`
- `static loadGiftOptions(int currentAccount, TLGen_Chat chat, Utilities.Callback<List<TLGen_PremiumGiftCodeOption>> onDone)` -> `int`
- `static loadParticipantsCount(Utilities.Callback<HashMap<Long, Integer>> callback)` -> `void`
- `static saveGiftOptionsToCache(int currentAccount, List<TLGen_PremiumGiftCodeOption> options)` -> `void`

## `org.telegram.ui.Components.Premium.boosts.SelectorBottomSheet`
- `hasChanges()` -> `boolean`

## `org.telegram.ui.Components.Premium.boosts.adapters.BoostAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.Components.Premium.boosts.adapters.SelectorAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.Components.Premium.boosts.adapters.SelectorAdapter$Item`
- `getDialogId()` -> `long`

## `org.telegram.ui.Components.Premium.boosts.cells.BaseCell`
- `markChecked(RecyclerListView recyclerListView)` -> `void`

## `org.telegram.ui.Components.Premium.boosts.cells.msg.GiveawayMessageCell`
- `checkMotionEvent(MotionEvent event)` -> `boolean`
- `setMessageContent(MessageObject messageObject, int parentWidth, int forwardedNameWidth)` -> `void`

## `org.telegram.ui.Components.Premium.boosts.cells.msg.GiveawayResultsMessageCell`
- `checkMotionEvent(MotionEvent event)` -> `boolean`
- `setMessageContent(MessageObject messageObject, int parentWidth, int forwardedNameWidth)` -> `void`

## `org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorSearchCell`
- `requestChildRectangleOnScreen(View child, Rect rectangle, boolean immediate)` -> `boolean`

## `org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorSearchCell$SpansContainer`
- `removeAllSpans(boolean animated)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`

## `org.telegram.ui.Components.ProximitySheet`
- `hasOverlappingRendering()` -> `boolean`
- `processTouchEvent(MotionEvent ev, boolean intercept)` -> `boolean`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.Components.PullForegroundDrawable`
- `isDraw()` -> `boolean`

## `org.telegram.ui.Components.QuoteCollapseButton`
- `isPressed()` -> `boolean`

## `org.telegram.ui.Components.QuoteHighlight`
- `addRect(float left, float top, float right, float bottom, @NonNull Direction dir)` -> `void`
- `addRect(float left, float top, float right, float bottom)` -> `void`

## `org.telegram.ui.Components.QuoteSpan`
- `isMyNewlineHack(CharSequence cs)` -> `boolean`
- `static putQuote(Spannable spannable, int start, int end, boolean collapse)` -> `int`
- `static putQuoteToEditable(Editable editable, int start, int end, boolean collapsed)` -> `int`

## `org.telegram.ui.Components.QuoteSpan$Block`
- `hasButton()` -> `boolean`

## `org.telegram.ui.Components.RLottieDiceDrawable`
- `hasBaseDice()` -> `boolean`
- `loadFrameRunnableImpl(Bitmap bitmap, boolean needClearBitmap)` -> `int`

## `org.telegram.ui.Components.RLottieDrawable`
- `addParentView(ImageReceiver parent)` -> `void`
- `checkCacheCancel()` -> `void`
- `checkChoreographer()` -> `void`
- `checkRunningTasks()` -> `void`
- `hasBitmap()` -> `boolean`
- `hasParentView()` -> `boolean`
- `hasVibrationPattern()` -> `boolean`
- `loadFrameRunnableImpl(Bitmap bitmap, boolean needClearBitmap)` -> `int`
- `removeParentView(ImageReceiver parent)` -> `void`

## `org.telegram.ui.Components.RLottieNative`
- `isRecycled()` -> `boolean`

## `org.telegram.ui.Components.RadialProgress`
- `isDrawCheckDrawable()` -> `boolean`

## `org.telegram.ui.Components.RadialProgressView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.ReactedHeaderView`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.RecyclerAnimationScrollHelper`
- `cancel()` -> `void`

## `org.telegram.ui.Components.RecyclerItemsEnterAnimator`
- `cancel()` -> `void`

## `org.telegram.ui.Components.RecyclerListView`
- `addEdgeEffectListener(Runnable listener)` -> `void`
- `addOverlayView(View view, FrameLayout.LayoutParams layoutParams)` -> `void`
- `canHighlightChildAt(View child, float x, float y)` -> `boolean`
- `canScrollVertically(int direction)` -> `boolean`
- `cancelClickRunnables(boolean uncheck)` -> `void`
- `checkIfEmpty()` -> `void`
- `checkSection(boolean force)` -> `void`
- `hasActiveEdgeEffects()` -> `boolean`
- `hasOverlappingRendering()` -> `boolean`
- `hasSections()` -> `boolean`
- `removeHighlightRow()` -> `void`
- `removeOverlayView(View view)` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.RecyclerListView$FastScroll`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.RecyclerListView$OnItemClickListenerExtended`
- `hasDoubleTap(View view, int position)` -> `default boolean`

## `org.telegram.ui.Components.RecyclerListView$SectionsAdapter`
- `isEnabled(ViewHolder holder)` -> `boolean`

## `org.telegram.ui.Components.RecyclerPagerView`
- `canScroll(MotionEvent event)` -> `boolean`
- `onTabAnimationUpdate(boolean manual)` -> `void`

## `org.telegram.ui.Components.ReplaceableIconDrawable`
- `addView(View view)` -> `void`
- `removeView(View view)` -> `void`

## `org.telegram.ui.Components.ReplyMessageLine`
- `check(MessageObject messageObject, TLGen_User currentUser, TLGen_Chat currentChat, Theme.ResourcesProvider resourcesProvider, final int type)` -> `int`
- `hasSticker()` -> `boolean`

## `org.telegram.ui.Components.ScamDrawable`
- `checkText()` -> `void`

## `org.telegram.ui.Components.ScrollSlidingTabStrip`
- `addEmojiTab(int id, Emoji.EmojiDrawable emojiDrawable, TLRPC.Document emojiSticker)` -> `View`
- `addIconTab(int id, Drawable drawable)` -> `FrameLayout`
- `addStickerIconTab(int id, Drawable drawable)` -> `StickerTabView`
- `addStickerTab(TLGen_Chat chat)` -> `void`
- `addStickerTab(TLObject thumb, TLRPC.Document sticker, TLRPC.TL_messages_stickerSet parentObject)` -> `View`
- `cancelLongPress()` -> `void`
- `cancelPositionAnimation()` -> `void`
- `checkLongPress(MotionEvent ev)` -> `boolean`
- `removeTabs()` -> `void`

## `org.telegram.ui.Components.ScrollSlidingTextTabStrip`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `addTextTab(final int id, CharSequence text)` -> `void`
- `addTextTab(final int id, CharSequence text, SparseArray<View> viewsCache)` -> `void`
- `hasTab(int id)` -> `boolean`
- `processColor(int color)` -> `int`
- `removeTabs()` -> `SparseArray<View>`

## `org.telegram.ui.Components.ScrollSlidingTextTabStrip$ScrollSlidingTabStripDelegate`
- `canReorder(int page)` -> `default boolean`

## `org.telegram.ui.Components.Scroller`
- `isFinished()` -> `boolean`
- `isScrollingInDirection(float xvel, float yvel)` -> `boolean`

## `org.telegram.ui.Components.SearchDownloadsContainer`
- `checkItemsFloodWait()` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.SearchField`
- `processTouchEvent(MotionEvent event)` -> `void`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.Components.SearchTagsList`
- `hasFilters()` -> `boolean`
- `onShownUpdate(boolean finish)` -> `void`

## `org.telegram.ui.Components.SearchTagsList$Item`
- `hash()` -> `long`

## `org.telegram.ui.Components.SearchViewPager`
- `addSearchFilter(FiltersView.MediaFilterData filter)` -> `boolean`
- `cancelEnterAnimation()` -> `void`
- `removeSearchFilter(FiltersView.MediaFilterData filterData)` -> `void`

## `org.telegram.ui.Components.SectionsScrollView`
- `addOnOverscrollChangedListener(OnOverscrollChangedListener listener)` -> `void`
- `hasActiveOverscroll()` -> `boolean`
- `removeOnOverscrollChangedListener(OnOverscrollChangedListener listener)` -> `void`

## `org.telegram.ui.Components.SeekBar`
- `isDragging()` -> `boolean`
- `onTimestampUpdate(URLSpanNoUnderline link)` -> `void`

## `org.telegram.ui.Components.SeekBarWaveform`
- `isDragging()` -> `boolean`
- `isStartDraging()` -> `boolean`
- `setMessageObject(MessageObject object)` -> `void`

## `org.telegram.ui.Components.ShareAlert`
- `canDismissWithSwipe()` -> `boolean`
- `sendInternal(boolean withSound)` -> `void`

## `org.telegram.ui.Components.ShareTopView`
- `hasLink()` -> `boolean`

## `org.telegram.ui.Components.SharedMediaLayout`
- `addActionButtons()` -> `boolean`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `addPagesOverlay(View view, int height)` -> `void`
- `canClickButtonInside()` -> `boolean`
- `canEditStories()` -> `boolean`
- `canShowSearchItem()` -> `boolean`
- `canZoomIn()` -> `boolean`
- `canZoomOut()` -> `boolean`
- `checkTabsAnimationInProgress()` -> `boolean`
- `hasInternet()` -> `boolean`
- `hasReorderChanges()` -> `boolean`
- `hasSimpleOptions()` -> `boolean`
- `onActionModeSelectedUpdate(SparseArray<MessageObject> messageObjects)` -> `void`
- `processColor(int color)` -> `int`
- `saveAndStopAlbumsReorder()` -> `void`
- `sendTabsOrder()` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$EmptyStubView`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$GroupUsersSearchAdapter`
- `removeUserId(long userId)` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$MediaGridZoom`
- `canZoom(float x, float y)` -> `boolean`
- `cancelClicks()` -> `void`
- `isCellsTopFixed()` -> `boolean`

## `org.telegram.ui.Components.SharedMediaLayout$MoreRecommendationsCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$SavedMessagesSearchAdapter`
- `loadMore()` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$SharedMediaData`
- `addMessage(MessageObject messageObject, int loadIndex, boolean isNew, boolean enc)` -> `boolean`
- `deleteMessage(int mid, int loadIndex)` -> `MessageObject`
- `getMessages()` -> `ArrayList<MessageObject>`

## `org.telegram.ui.Components.SharedMediaLayout$SharedMediaListView`
- `checkHighlightCell(SharedPhotoVideoCell2 cell)` -> `void`

## `org.telegram.ui.Components.SharedMediaLayout$SharedMediaPreloader`
- `addDelegate(SharedMediaPreloaderDelegate delegate)` -> `void`
- `getMergeDialogId()` -> `long`
- `hasSharedMedia()` -> `boolean`
- `isMediaWasLoaded()` -> `boolean`
- `removeDelegate(SharedMediaPreloaderDelegate delegate)` -> `void`

## `org.telegram.ui.Components.SharingLocationsAlert`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.SiblingRecyclerPagerLayout`
- `canStartPageSwipe()` -> `boolean`

## `org.telegram.ui.Components.SizeNotifierFrameLayout`
- `addDelegate(SizeNotifierFrameLayoutDelegate delegate)` -> `void`
- `onUpdateBackgroundDrawable(Drawable drawable)` -> `void`
- `removeDelegate(SizeNotifierFrameLayoutDelegate delegate)` -> `void`

## `org.telegram.ui.Components.SlideView`
- `hasCustomKeyboard()` -> `boolean`
- `saveStateParams(Bundle bundle)` -> `void`

## `org.telegram.ui.Components.SlidingTabView`
- `addTextTab(final int position, String title)` -> `void`

## `org.telegram.ui.Components.SlotsDrawable`
- `loadFrameRunnableImpl(Bitmap bitmap, boolean needClearBitmap)` -> `int`

## `org.telegram.ui.Components.SpannableStringLight`
- `static isFieldsAvailable()` -> `boolean`
- `removeSpan(Object what)` -> `void`

## `org.telegram.ui.Components.StableAnimator`
- `addUpdateListener(AnimatorUpdateListener listener)` -> `void`

## `org.telegram.ui.Components.Stardust`
- `isAlive()` -> `boolean`

## `org.telegram.ui.Components.SubstringLayoutAnimator`
- `cancel()` -> `void`

## `org.telegram.ui.Components.Switch`
- `processColor(int color)` -> `int`

## `org.telegram.ui.Components.TableLayout`
- `addChild(int x, int y, int colspan, int rowspan)` -> `void`
- `addChild(TLGen_PageTableCell cell, int x, int y, int colspan)` -> `void`
- `static canStretch(int flexibility)` -> `boolean`
- `removeAllChildrens()` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.TableLayout$Assoc`
- `put(K key, V value)` -> `void`

## `org.telegram.ui.Components.TableLayout$Axis`
- `isOrderPreserved()` -> `boolean`

## `org.telegram.ui.Components.TableLayout$Interval`
- `hashCode()` -> `int`

## `org.telegram.ui.Components.TableLayout$LayoutParams`
- `hashCode()` -> `int`

## `org.telegram.ui.Components.TableLayout$Spec`
- `hashCode()` -> `int`

## `org.telegram.ui.Components.TableView`
- `addFullRow(CharSequence text)` -> `TableRowFullContent`
- `addFullRow(CharSequence text, ArrayList<TLRPC.MessageEntity> entities)` -> `void`
- `addRow(CharSequence title, View content)` -> `TableRow`
- `addRow(CharSequence title, CharSequence text)` -> `TableRow`
- `addRow(CharSequence title, CharSequence text, ButtonSpan.TextViewButtons[] textViewRef)` -> `TableRow`
- `addRow(CharSequence title, CharSequence text, TableRowTitle[] titleRef, ButtonSpan.TextViewButtons[] textViewRef)` -> `TableRow`
- `addRow(CharSequence title, CharSequence text, CharSequence buttonText, Runnable buttonOnClick)` -> `TableRow`
- `addRow(CharSequence title, CharSequence text, CharSequence buttonText, Runnable buttonOnClick, Integer buttonColor)` -> `TableRow`
- `addRowDateTime(CharSequence title, int date)` -> `TableRow`
- `addRowLink(CharSequence title, CharSequence value, Runnable onClick)` -> `TableRow`
- `addRowLink(CharSequence title, CharSequence value, Runnable onClick, CharSequence buttonText, Runnable buttonOnClick)` -> `TableRow`
- `addRowMonospaced(CharSequence title, CharSequence text, int textFontSizeDp, Runnable copyButton)` -> `TableRow`
- `addRowMonospaced(CharSequence title, CharSequence text, int textFontSizeDp, Runnable copyButton, CharSequence buttonText, Runnable buttonOnClick)` -> `TableRow`
- `addRowUnpadded(CharSequence title, View content)` -> `TableRow`
- `addRowUser(CharSequence title, final int currentAccount, final long did, Runnable onClick)` -> `TableRow`
- `addRowUser(CharSequence title, final int currentAccount, final long did, Runnable onClick, CharSequence buttonText, Runnable buttonOnClick)` -> `TableRow`
- `addRowUserWithEmojiStatus(CharSequence title, final int currentAccount, final long did, Runnable onClick)` -> `TableRow`
- `addWalletAddressRow(CharSequence title, CharSequence text, Runnable onCopy)` -> `TableRow`

## `org.telegram.ui.Components.Text`
- `isEmpty()` -> `boolean`
- `isMultiline()` -> `boolean`

## `org.telegram.ui.Components.TextStyleSpan`
- `isMono()` -> `boolean`
- `isSpoiler()` -> `boolean`
- `isSpoilerRevealed()` -> `boolean`

## `org.telegram.ui.Components.TextViewSwitcher`
- `addView(View child, int index, ViewGroup.LayoutParams params)` -> `void`

## `org.telegram.ui.Components.ThanosEffect`
- `cancel(View view)` -> `void`

## `org.telegram.ui.Components.ThanosEffect$DrawingThread`
- `cancel(View view)` -> `void`
- `requestDraw()` -> `void`

## `org.telegram.ui.Components.ThanosEffect$DrawingThread$Animation`
- `isDead()` -> `boolean`

## `org.telegram.ui.Components.TimelineDetailFrames`
- `isLoading()` -> `boolean`
- `load(int index)` -> `void`

## `org.telegram.ui.Components.TimelinePrecisionZoom`
- `isActive()` -> `boolean`
- `isZoomed()` -> `boolean`
- `static markTipShown()` -> `void`
- `static shouldShowTip()` -> `boolean`

## `org.telegram.ui.Components.TopViewCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.TopicsSidePanel`
- `cancelAnimation()` -> `void`

## `org.telegram.ui.Components.TopicsTabsView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `hasTopics()` -> `boolean`

## `org.telegram.ui.Components.TopicsTabsView$HorizontalTabView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.TopicsTabsView$VerticalTabView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.TranscribeButton`
- `static canTranscribeTrial(MessageObject messageObject)` -> `boolean`
- `static isFreeTranscribeInChat(MessageObject messageObject)` -> `boolean`
- `static isSecret(MessageObject messageObject)` -> `boolean`
- `static isStale(MessageObject messageObject)` -> `boolean`
- `static isTranscribing(MessageObject messageObject)` -> `boolean`
- `static isVideoTranscriptionOpen(MessageObject messageObject)` -> `boolean`

## `org.telegram.ui.Components.TranslateAlert2`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.TranslateAlert3$Header`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.TranslateAlert3$Header$Factory`
- `isClickable()` -> `boolean`

## `org.telegram.ui.Components.TranslateAlert3$Text`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.TranslateAlert3$Text$Factory`
- `isClickable()` -> `boolean`

## `org.telegram.ui.Components.TranslateButton`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Components.UItem$UItemFactory`
- `isClickable()` -> `boolean`
- `isShadow()` -> `boolean`

## `org.telegram.ui.Components.UndoView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `canUndo()` -> `boolean`

## `org.telegram.ui.Components.UniversalAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`
- `isReorderItem(int position)` -> `boolean`
- `static isShadow(int viewType)` -> `boolean`
- `shouldApplyBackground(int viewType)` -> `boolean`

## `org.telegram.ui.Components.UniversalFragment`
- `saveScrollPosition()` -> `void`

## `org.telegram.ui.Components.UniversalRecyclerView`
- `onLayoutUpdate()` -> `void`

## `org.telegram.ui.Components.UsersAlertBase`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.Components.VerticalPositionAutoAnimator`
- `addUpdateListener(DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener)` -> `void`

## `org.telegram.ui.Components.VideoEditTextureView`
- `onSurfaceTextureUpdated(SurfaceTexture surface)` -> `void`

## `org.telegram.ui.Components.VideoForwardDrawable`
- `addTime(long time)` -> `void`

## `org.telegram.ui.Components.VideoMessageTrimDust`
- `hasPicture()` -> `boolean`
- `isFlying()` -> `boolean`
- `isSweeping()` -> `boolean`

## `org.telegram.ui.Components.VideoMessageViewOnce`
- `isAnimating()` -> `boolean`
- `isOn()` -> `boolean`
- `islandFire(float heat)` -> `float3`

## `org.telegram.ui.Components.ViewPagerFixed`
- `addMoreTabs()` -> `void`
- `addOnScrollListener(@NonNull OnScrollListener listener)` -> `void`
- `addOnTabAnimationUpdateListener(OnTabAnimationUpdateListener listener)` -> `void`
- `canScroll(MotionEvent e)` -> `boolean`
- `canScrollBackward(MotionEvent e)` -> `boolean`
- `canScrollForward(MotionEvent e)` -> `boolean`
- `canScrollHorizontally(int direction)` -> `boolean`
- `cancelTouches()` -> `void`
- `checkTabsAnimationInProgress()` -> `boolean`
- `onTabAnimationUpdate(boolean manual)` -> `void`
- `onTabAnimationUpdateInternal(boolean manual)` -> `void`
- `removeOnScrollListener(@NonNull OnScrollListener listener)` -> `void`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.Components.ViewPagerFixed$Adapter`
- `canReorder(int position)` -> `boolean`
- `canScrollTo(int position)` -> `boolean`
- `hasStableId()` -> `boolean`

## `org.telegram.ui.Components.ViewPagerFixed$TabsView`
- `addTab(int id, CharSequence text)` -> `void`
- `removeTabs()` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.Components.ViewPagerFixed$TabsView$TabsViewDelegate`
- `canPerformActions()` -> `default boolean`
- `canReorder(int position)` -> `default boolean`

## `org.telegram.ui.Components.WebPagePreviewView`
- `static hasPreview(TLGen_WebPage webPage)` -> `boolean`

## `org.telegram.ui.Components.WebPlayerView`
- `canHandleUrl(String url)` -> `boolean`
- `loadVideo(String url, TLRPC.Photo thumb, Object parentObject, String originalUrl, boolean autoplay)` -> `boolean`
- `onSurfaceTextureUpdated(SurfaceTexture surfaceTexture)` -> `void`

## `org.telegram.ui.Components.WebPlayerView$ControlsView`
- `requestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`

## `org.telegram.ui.Components.WidgetSandboxPlayer`
- `isVisible()` -> `boolean`

## `org.telegram.ui.Components.chat.ChatInputViewsContainer`
- `checkInsets()` -> `void`

## `org.telegram.ui.Components.dialogs.DialogMediaIconsHelper`
- `static addDialogMediaSpan(CharSequence charSequence, @DrawableRes int iconRes, boolean biDiIsolate)` -> `CharSequence`

## `org.telegram.ui.Components.inset.WindowInsetsInAppController`
- `requestInAppKeyboardHeightIncludeNavbar(int inAppKeyboardHeight)` -> `default void`

## `org.telegram.ui.Components.inset.WindowInsetsStateHolder`
- `isAnimating()` -> `boolean`
- `isSystemImeAnimating()` -> `boolean`
- `requestInAppKeyboardHeight(int inAppKeyboardHeight)` -> `void`

## `org.telegram.ui.Components.poll.FileState`
- `checkState()` -> `void`
- `isExists()` -> `boolean`
- `isLoading()` -> `boolean`

## `org.telegram.ui.Components.poll.PollAttachedMediaPack`
- `static hasWrongInputMediaTypes(TLRPC.TL_inputMediaPoll inputMediaPoll)` -> `boolean`
- `remove(int index)` -> `void`
- `removeAnswerAndShift(int index)` -> `void`
- `static removeInputMedia(TLRPC.TL_inputMediaPoll inputMediaPoll, int index)` -> `void`
- `static setMessageMedia(TLRPC.TL_messageMediaPoll mediaPoll, int index, TLRPC.MessageMedia media)` -> `void`

## `org.telegram.ui.Components.poll.PollContentDrawable`
- `checkColors(boolean isOut)` -> `void`
- `checkFileState()` -> `void`

## `org.telegram.ui.Components.poll.RecentVotersCell$VotesList`
- `load()` -> `void`

## `org.telegram.ui.Components.poll.WebPageLoader`
- `isLoading(String url)` -> `boolean`

## `org.telegram.ui.Components.poll.buttons.PollAddButtonDrawable`
- `checkMotionPressed(int x, int y)` -> `int`

## `org.telegram.ui.Components.poll.sheets.PollStatisticsBottomSheet`
- `static loadStatistics(int currentAccount, long dialogId, int messageId, Utilities.Callback<TLGen_stats_PollStats> onResult)` -> `int`

## `org.telegram.ui.Components.quickforward.QuickShareAvatarCell`
- `onAnimationUpdate(@NonNull ValueAnimator animation)` -> `void`

## `org.telegram.ui.Components.spoilers.SpoilerEffect`
- `addPoints(SpoilerEffectBitmapFactory.PointsBuffer[] buffers)` -> `void`
- `static addSpoilers(TextView tv, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers)` -> `void`
- `static addSpoilers(TextView tv, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers, ArrayList<QuoteSpan.Block> quoteBlocks)` -> `void`
- `static addSpoilers(@Nullable View v, Layout textLayout, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers)` -> `void`
- `static addSpoilers(@Nullable View v, Layout textLayout, int left, int right, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers)` -> `void`
- `static addSpoilers(@Nullable View v, Layout textLayout, Spanned spannable, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers)` -> `void`
- `static addSpoilers(@Nullable View v, Layout textLayout, int layoutLeft, int layoutRight, Spanned spannable, @Nullable Stack<SpoilerEffect> spoilersPool, List<SpoilerEffect> spoilers, ArrayList<QuoteSpan.Block> quoteBlocks)` -> `void`
- `hasColor()` -> `boolean`
- `hasRipplePath()` -> `boolean`
- `shouldInvalidateColor()` -> `boolean`

## `org.telegram.ui.Components.spoilers.SpoilerEffectBitmapFactory`
- `checkUpdate()` -> `void`

## `org.telegram.ui.ComposeDrawable`
- `addView(View view)` -> `void`

## `org.telegram.ui.ContactAddActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canFinishFragment()` -> `boolean`

## `org.telegram.ui.ContactsActivity`
- `addOrRemoveSelectedContact(UserCell cell)` -> `boolean`
- `addOrRemoveSelectedContact(ProfileSearchCell cell)` -> `boolean`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canParentTabsSlide(MotionEvent ev, boolean forward)` -> `boolean`

## `org.telegram.ui.ContentPreviewViewer`
- `static hasInstance()` -> `boolean`
- `isVisible()` -> `boolean`

## `org.telegram.ui.ContentPreviewViewer$ContentPreviewViewerDelegate`
- `addCaptionToGif(Object gif, Object parent, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `default void`
- `addToFavoriteSelected(String emoji)` -> `default void`
- `canAddCaption(TLRPC.Document document)` -> `default boolean`
- `canDeleteSticker(TLRPC.Document document)` -> `default boolean`
- `canEditSticker()` -> `default boolean`
- `canSchedule()` -> `default boolean`
- `canSendSticker()` -> `default boolean`
- `canSetAsStatus(TLRPC.Document document)` -> `default Boolean`
- `deleteSticker(TLRPC.Document document)` -> `default void`
- `editSticker(TLRPC.Document document)` -> `default void`
- `getPollMessageObject()` -> `default MessageObject`
- `isInScheduleMode()` -> `default boolean`
- `isPhotoEditor()` -> `default boolean`
- `isReplacedSticker()` -> `default boolean`
- `isSettingIntroSticker()` -> `default boolean`
- `isStickerEditor()` -> `default boolean`
- `remove(SendMessagesHelper.ImportingSticker sticker)` -> `default void`
- `removeFromRecent(TLRPC.Document document)` -> `default void`
- `sendEmoji(TLRPC.Document emoji)` -> `default void`
- `sendGif(Object gif, Object parent, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `default void`
- `sendIntroSticker()` -> `default void`
- `sendSticker(String emoji)` -> `default void`
- `sendSticker(TLRPC.Document sticker, String query, Object parent, boolean notify, int scheduleDate, int scheduleRepeatPeriod)` -> `default void`

## `org.telegram.ui.CountrySelectActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.CountrySelectActivity$Country`
- `hashCode()` -> `int`

## `org.telegram.ui.DataAutoDownloadActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.DataUsage2Activity$ListView`
- `checkInsets()` -> `void`

## `org.telegram.ui.DataUsage2Activity$ListView$Adapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.Delegates.MemberRequestsDelegate`
- `hasAllImporters()` -> `boolean`
- `loadMembers()` -> `void`

## `org.telegram.ui.Delegates.MemberRequestsDelegate$Adapter`
- `removeItem(TLGen_ChatInviteImporter item)` -> `void`

## `org.telegram.ui.DialogCacheBottomSheet`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.DialogOrContactPickerActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.Dictation.Dictation`
- `static canReplaceVoice(Context context)` -> `boolean`
- `static isEnabled()` -> `boolean`
- `static isSimulated()` -> `boolean`

## `org.telegram.ui.Dictation.DictationAi`
- `cancel()` -> `void`

## `org.telegram.ui.Dictation.DictationAsr`
- `static addListener(Runnable r)` -> `void`
- `static deleteAll()` -> `void`
- `static hasUpdate(Model m)` -> `boolean`
- `static isAllowed(int account)` -> `boolean`
- `static isAutoDetect()` -> `boolean`
- `static isDownloaded(Model m)` -> `boolean`
- `static isDownloading(Model m)` -> `boolean`
- `static isHighPerformance()` -> `boolean`
- `static isLanguageDownloaded(String lang)` -> `boolean`
- `static isLanguageDownloading(String lang)` -> `boolean`
- `static isLanguageEnabled(String lang)` -> `boolean`
- `static isLanguageUserDownloaded(String lang)` -> `boolean`
- `static isLanguageUserDownloading(String lang)` -> `boolean`
- `static isLidPicking()` -> `boolean`
- `static isLoaded(Model m)` -> `boolean`
- `static isLocalTranscription(int account)` -> `boolean`
- `static isLocalTranscriptionAvailable(int account)` -> `boolean`
- `static isManual(Model m)` -> `boolean`
- `static isParagraphs()` -> `boolean`
- `static isShowDetected()` -> `boolean`
- `static isSupported()` -> `boolean`
- `static isUsable()` -> `boolean`
- `static markLanguageDownloaded(String lang)` -> `void`
- `static pinToFastCores()` -> `void`
- `static removeListener(Runnable r)` -> `void`

## `org.telegram.ui.Dictation.DictationAsr$Context`
- `isEmpty()` -> `boolean`

## `org.telegram.ui.Dictation.DictationAsr$Session`
- `cancel()` -> `void`

## `org.telegram.ui.Dictation.DictationController`
- `cancelEmbedded()` -> `void`
- `isActive()` -> `boolean`
- `isBusy()` -> `boolean`
- `isEmbedded()` -> `boolean`
- `isFinishing()` -> `boolean`
- `isListening()` -> `boolean`
- `static readableTone(int accent, int bg, boolean dark)` -> `int`
- `sendEmbedded()` -> `void`

## `org.telegram.ui.Dictation.DictationGlow`
- `static isDark(int windowBackground)` -> `boolean`

## `org.telegram.ui.Dictation.DictationGlowConfig`
- `static addListener(Listener l)` -> `void`
- `static isContrast()` -> `boolean`
- `static load()` -> `void`
- `static removeListener(Listener l)` -> `void`

## `org.telegram.ui.Dictation.DictationLanguages`
- `static request(int currentAccount, long dialogId)` -> `void`

## `org.telegram.ui.Dictation.DictationLid`
- `static delete(Context context)` -> `void`
- `static isReady()` -> `boolean`
- `static saveLanguage(String lang)` -> `void`

## `org.telegram.ui.Dictation.DictationModels`
- `static canAutoDownload()` -> `boolean`
- `static hasModels()` -> `boolean`
- `static hasUpdate(TLGen_TranscriptionModel m, File f)` -> `boolean`
- `static isModel(TLGen_TranscriptionModel m)` -> `boolean`

## `org.telegram.ui.Dictation.DictationOverlay`
- `addMenu(org.telegram.ui.Gifts.GiftMarketMorphMenu menu)` -> `void`

## `org.telegram.ui.Dictation.DictationRebuild`
- `isActive()` -> `boolean`

## `org.telegram.ui.Dictation.DictationRecognizer`
- `cancel()` -> `void`
- `isSimulated()` -> `boolean`

## `org.telegram.ui.Dictation.DictationTextAnimator`
- `isAnimating()` -> `boolean`

## `org.telegram.ui.Dictation.DictationTranscript`
- `static isNewPhrase(String prev, String next)` -> `boolean`
- `isOpen(int id)` -> `boolean`

## `org.telegram.ui.Dictation.FitHintText`
- `isVisible()` -> `boolean`

## `org.telegram.ui.Dictation.LiveCaptions`
- `static isAvailable()` -> `boolean`
- `static isEnabled()` -> `boolean`
- `isRunning()` -> `boolean`

## `org.telegram.ui.Dictation.LiveCaptions$Speaker`
- `checkLanguage()` -> `void`

## `org.telegram.ui.EditWidgetActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.EnableTopicsActivity$TopicsLayoutSwitcher`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.ExternalActionActivity`
- `checkPasscode(final Intent intent, final boolean isNew, final boolean restore, final boolean fromPassword, final int intentAccount, int state)` -> `boolean`

## `org.telegram.ui.FilterChatlistActivity`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.FilterChatlistActivity$InviteLinkCell`
- `deleteLink()` -> `void`
- `editname()` -> `void`

## `org.telegram.ui.FilterCreateActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static canAddToFolder(TLGen_Chat chat)` -> `boolean`
- `canBeginSlide()` -> `boolean`
- `hasAnimatedEmojis(CharSequence cs)` -> `boolean`
- `loadInvites()` -> `void`
- `static processErrors(TLRPC.TL_error err, BaseFragment fragment, BulletinFactory factory)` -> `boolean`
- `static saveFilterToServer(MessagesController.DialogFilter filter, int newFilterFlags, String newFilterName, ArrayList<TLRPC.MessageEntity> newFilterNameEntities, boolean newFilterNoanimate, int newFilterColor, ArrayList<Long> newAlwaysShow, ArrayList<Long> newNeverShow, LongSparseIntArray newPinned, boolean creatingNew, boolean atBegin, boolean hasUserChanged, boolean resetUnreadCounter, boolean progress, BaseFragment fragment, Runnable onFinish)` -> `void`

## `org.telegram.ui.FilterCreateActivity$ItemInner`
- `isShadow()` -> `boolean`

## `org.telegram.ui.FilterCreateActivity$LinkCell`
- `deleteLink()` -> `void`

## `org.telegram.ui.FilterCreateActivity$ListAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.FilteredSearchView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.FilteredSearchView$MessageHashId`
- `hashCode()` -> `int`

## `org.telegram.ui.FiltersSetupActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.FiltersSetupActivity$ListAdapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.FiltersSetupActivity$TextCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.GradientHeaderActivity`
- `saveScrollPosition()` -> `void`

## `org.telegram.ui.GroupCreateActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.GroupCreateFinalActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.GroupInviteActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.IArticleViewer`
- `canStartSelection(View block)` -> `boolean`
- `checkLayoutForLinks(MotionEvent event, View parentView)` -> `void`

## `org.telegram.ui.IdenticonActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.IntroActivity`
- `hasForceLightStatusBar()` -> `boolean`

## `org.telegram.ui.IntroActivity$IntroAdapter`
- `isViewFromObject(View view, @NonNull Object object)` -> `boolean`
- `saveState()` -> `Parcelable`

## `org.telegram.ui.InviteContactsActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.InviteContactsActivity$SpansContainer`
- `addSpan(final GroupCreateSpan span)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`

## `org.telegram.ui.KeepMediaPopupView$ExceptionsView`
- `requestLayout()` -> `void`

## `org.telegram.ui.LanguageSelectActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.LaunchActivity`
- `addOnUserLeaveHintListener(Runnable callback)` -> `void`
- `addOverlayPasscodeView(PasscodeView overlay)` -> `void`
- `canSelectStories()` -> `boolean`
- `checkAppUpdate(boolean force, Browser.Progress progress)` -> `void`
- `checkFrameMetrics()` -> `void`
- `static checkFreeDiscSpaceStatic(final int force)` -> `void`
- `checkSystemBarColors(boolean useCurrentFragment, boolean checkStatusBar, boolean checkNavigationBar)` -> `void`
- `getVisibleDialog()` -> `Dialog`
- `isLightNavigationBar()` -> `boolean`
- `removeOnUserLeaveHintListener(Runnable callback)` -> `void`
- `removeOverlayPasscodeView(PasscodeView overlay)` -> `void`

## `org.telegram.ui.LauncherIconController`
- `static isEnabled(LauncherIcon icon)` -> `boolean`

## `org.telegram.ui.LinkEditActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.LinkManager`
- `getMessagesController()` -> `MessagesController`
- `getUserConfig()` -> `UserConfig`
- `static isWebAppLink(String url)` -> `boolean`

## `org.telegram.ui.LocationActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.LocationActivity$MapTextureListener`
- `onSurfaceTextureUpdated(@NonNull SurfaceTexture surface)` -> `void`

## `org.telegram.ui.LogoutActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.MainTabsActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canBeginSlide()` -> `boolean`
- `canScrollBackward(MotionEvent ev)` -> `boolean`
- `canScrollForward(MotionEvent ev)` -> `boolean`
- `onViewPagerTabAnimationUpdate(boolean manual)` -> `void`

## `org.telegram.ui.MainTabsActivity$TabFragmentDelegate`
- `canParentTabsSlide(MotionEvent ev, boolean forward)` -> `default boolean`

## `org.telegram.ui.MainTabsLayout`
- `addTabToIgnoreClick(View v)` -> `void`

## `org.telegram.ui.ManageLinksActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `deleteLink(TLGen_ExportedChatInvite invite)` -> `void`
- `editLink(TLGen_ExportedChatInvite invite)` -> `void`

## `org.telegram.ui.MessageSeenView`
- `requestLayout()` -> `void`

## `org.telegram.ui.MessageStatisticActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.MultiLayoutTypingAnimator`
- `isFadeBlock(Block block)` -> `boolean`
- `isFinished()` -> `boolean`
- `isRunning()` -> `boolean`

## `org.telegram.ui.MultiLayoutTypingAnimator$Block`
- `isTypingDisabled()` -> `default boolean`

## `org.telegram.ui.NewContactBottomSheet`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static saveContact(Context context, String phone, String firstName, String lastName, String notes, AccountInfo into)` -> `boolean`

## `org.telegram.ui.NewsActivity`
- `static addDontTranslateChips(FeedPromptCell.Prompt block, int account, java.util.Set<String> picked)` -> `void`

## `org.telegram.ui.NewsActivity$MorphValue`
- `cancel()` -> `void`
- `isRunning()` -> `boolean`

## `org.telegram.ui.NewsAds`
- `static hasLabelDots()` -> `boolean`
- `static isLabelBold()` -> `boolean`

## `org.telegram.ui.NewsAds$Queue`
- `isLoading()` -> `boolean`
- `load(int classGuid, Runnable onLoaded)` -> `void`
- `markClicked(Ad ad, boolean media)` -> `void`
- `markViewed(Ad ad)` -> `void`

## `org.telegram.ui.NewsHiddenChannelsActivity`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.NewsHints`
- `static isArchiveAnswered(int account)` -> `boolean`
- `static isFoldersAnswered(int account)` -> `boolean`
- `static isPinchHintDone(int account)` -> `boolean`
- `static isTranslateAnswered(int account)` -> `boolean`

## `org.telegram.ui.NewsTranslator`
- `check(TLRPC.Message m)` -> `void`
- `static isActive(int account)` -> `boolean`

## `org.telegram.ui.NewsTranslator$Cache`
- `load(Runnable then)` -> `void`
- `put(String key, String from, TLRPC.TL_textWithEntities text)` -> `void`

## `org.telegram.ui.OrientationController`
- `requestPortrait()` -> `Request`

## `org.telegram.ui.PasskeysActivity`
- `added(TLGen_Passkey passkey)` -> `void`

## `org.telegram.ui.PassportActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static checkSecret(byte[] secret, Long id)` -> `boolean`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.PaymentFormActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.PhotoAlbumPickerActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.PhotoPickerActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `onPanTranslationUpdate(float y)` -> `void`

## `org.telegram.ui.PhotoPickerActivity$PhotoPickerActivityDelegate`
- `canFinishFragment()` -> `default boolean`

## `org.telegram.ui.PhotoPickerSearchActivity`
- `addThemeColorKeys(java.util.HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.PinchToZoomHelper`
- `checkPinchToZoom(MotionEvent ev, View child, ImageReceiver image, View textureViewContainer, View textureView, MessageObject messageObject)` -> `boolean`
- `checkPinchToZoom(MotionEvent ev, View child, ImageReceiver image, View textureViewContainer, View textureView, MessageObject messageObject, int spoilerEffect2Index)` -> `boolean`
- `isInOverlayMode()` -> `boolean`
- `isInOverlayModeFor(View child)` -> `boolean`

## `org.telegram.ui.PollCreateActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `deleteItem(View v)` -> `void`

## `org.telegram.ui.PremiumPreviewFragment`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.PrivacyControlActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.PrivacyUsersActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `loadBlocked()` -> `PrivacyUsersActivity`

## `org.telegram.ui.ProxyListActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.QrShare.QrBackdrops`
- `load(@Nullable Runnable onDone)` -> `void`

## `org.telegram.ui.QrShare.QrCodeLayer`
- `isAnimating()` -> `boolean`

## `org.telegram.ui.QrShare.QrRender`
- `static hasEffects()` -> `boolean`
- `static hasNodes()` -> `boolean`

## `org.telegram.ui.QrShare.QrScanOverlay`
- `static checkGalleryPermission(@Nullable android.app.Activity activity)` -> `boolean`
- `static readQr(Bitmap bitmap, Utilities.CallbackReturn<String, Boolean> accept)` -> `String`

## `org.telegram.ui.QrShare.QrShareActivity`
- `canBeginSlide()` -> `boolean`

## `org.telegram.ui.QrShare.QrShareView`
- `canConsumeBack()` -> `boolean`
- `cancelFree(String error)` -> `void`
- `hasOverlappingRendering()` -> `boolean`
- `removePickAt(int i)` -> `void`

## `org.telegram.ui.RecyclerListViewScroller`
- `cancel()` -> `void`
- `isRunning()` -> `boolean`

## `org.telegram.ui.ReportBottomSheet`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.RestrictedLanguagesSelectActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static checkRestrictedLanguages(boolean accountsChanged)` -> `void`

## `org.telegram.ui.RightSlidingDialogContainer`
- `hasFragment()` -> `boolean`
- `removeView(View view)` -> `void`
- `removeViewInLayout(View view)` -> `void`

## `org.telegram.ui.SecretMediaViewer`
- `getCurrentMessageObject()` -> `MessageObject`
- `static hasInstance()` -> `boolean`
- `isShowingImage(MessageObject object)` -> `boolean`
- `isVisible()` -> `boolean`

## `org.telegram.ui.SelectChatUserSheet$ParticipantsList`
- `cancel()` -> `void`
- `load()` -> `void`

## `org.telegram.ui.SessionsActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `loadSessions(boolean silent)` -> `void`

## `org.telegram.ui.Stars.BotStarsController`
- `hasTransactions(long did)` -> `boolean`
- `hasTransactions(long did, int type)` -> `boolean`
- `isLoadingTransactions(long did, int type)` -> `boolean`
- `isStarsBalanceAvailable(long did)` -> `boolean`
- `isTONBalanceAvailable(long did)` -> `boolean`
- `loadAdminedBots()` -> `void`
- `loadAdminedChannels()` -> `void`
- `loadTransactions(long did, int type)` -> `void`
- `onUpdate(TLGen_Update_updateStarsRevenueStatus update)` -> `void`

## `org.telegram.ui.Stars.BotStarsController$ChannelConnectedBots`
- `cancel()` -> `void`
- `check()` -> `void`
- `isLoading()` -> `boolean`
- `load()` -> `void`

## `org.telegram.ui.Stars.BotStarsController$ChannelSuggestedBots`
- `cancel()` -> `void`
- `check()` -> `void`
- `isLoading()` -> `boolean`
- `load()` -> `void`
- `remove(long did)` -> `void`

## `org.telegram.ui.Stars.StarsController`
- `canBuy(TLGen_InputPeer purposePeer)` -> `boolean`
- `canUseTon()` -> `boolean`
- `getPaidReactionsDialogId(MessageObject messageObject)` -> `long`
- `getPaidReactionsDialogId(MessageId id, TLGen_MessageReactions reactions)` -> `long`
- `getUserStarGift(TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback<TLGen_SavedStarGift> got)` -> `void`
- `hasInsufficientSubscriptions()` -> `boolean`
- `hasPendingPaidReactions(MessageObject messageObject)` -> `boolean`
- `hasSubscriptions()` -> `boolean`
- `hasTransactions()` -> `boolean`
- `hasTransactions(int type)` -> `boolean`
- `static isEnoughAmount(int currentAccount, AmountUtils.Amount amount)` -> `boolean`
- `isLoadingSubscriptions()` -> `boolean`
- `isLoadingTransactions(int type)` -> `boolean`
- `loadInsufficientSubscriptions()` -> `void`
- `loadStarGifts()` -> `void`
- `loadSubscriptions()` -> `void`
- `loadTransactions(int type)` -> `void`
- `processUpdateMonoForumNoPaidException(long channelId, long userId, boolean nopaidMessagesException)` -> `void`
- `removeProfileGiftLocally(long dialogId, TLGen_SavedStarGift gift)` -> `void`
- `sendPaidReaction(MessageObject messageObject, ChatActivity chatActivity)` -> `StarsController.PendingPaidReactions`
- `sendPaidReaction(MessageObject messageObject, ChatActivity chatActivity, long amount, boolean affect, boolean checkBalance, Long peer)` -> `StarsController.PendingPaidReactions`

## `org.telegram.ui.Stars.StarsController$MessageId`
- `hashCode()` -> `int`

## `org.telegram.ui.Stars.StarsController$PaidMessagesToast`
- `isUndoRunning()` -> `boolean`
- `isVisible()` -> `boolean`
- `send()` -> `void`

## `org.telegram.ui.Stars.StarsIntroActivity`
- `static addAvailabilityRow(TableView tableView, int currentAccount, TL_stars.StarGift gift, Theme.ResourcesProvider resourcesProvider)` -> `void`
- `static addStatusRow(TableView tableView, int currentAccount, long user_id, int msg_id, Theme.ResourcesProvider resourcesProvider, Runnable openUpgrade)` -> `void`
- `isSwipeBackEnabled(MotionEvent event)` -> `boolean`
- `saveScrollPosition()` -> `void`

## `org.telegram.ui.StatisticActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static putColorFromData(ChartViewData chartViewData, ArrayList<ThemeDescription> arrayList, ThemeDescription.ThemeDescriptionDelegate themeDelegate)` -> `void`

## `org.telegram.ui.StatisticActivity$ChartCell`
- `loadData(ChartViewData viewData)` -> `void`

## `org.telegram.ui.StatisticActivity$ChartViewData`
- `load(int accountId, int classGuid, int dc, Utilities.Callback0Return<BaseChartCell> findMe)` -> `void`

## `org.telegram.ui.StatisticActivity$RecentPostInfo`
- `isStory()` -> `boolean`

## `org.telegram.ui.StatisticActivity$UniversalChartCell`
- `loadData(ChartViewData data)` -> `void`

## `org.telegram.ui.Storage.CacheModel`
- `add(int addToType, FileInfo fileInfo)` -> `void`
- `isEmpty()` -> `boolean`
- `isSelected(FileInfo file)` -> `boolean`
- `isSelected(long dialogId)` -> `boolean`
- `remove(CacheControlActivity.DialogFileEntities dialogEntities)` -> `void`
- `removeSelectedFiles()` -> `CacheControlActivity.DialogFileEntities`

## `org.telegram.ui.TON.GramEarningsWithdraw`
- `static isAvailable(int currentAccount)` -> `boolean`
- `static loadAvailable(int currentAccount, Utilities.Callback2<Long, TLRPC.TL_error> done)` -> `void`
- `static loadBalance(int currentAccount, Utilities.Callback2<Long, TLRPC.TL_error> done)` -> `void`
- `static loadForPurchase(int currentAccount, Utilities.Callback2<Long, TLRPC.TL_error> done)` -> `void`

## `org.telegram.ui.TON.TONIntroActivity`
- `isSwipeBackEnabled(MotionEvent event)` -> `boolean`
- `saveScrollPosition()` -> `void`

## `org.telegram.ui.TooManyCommunitiesActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.TooManyCommunitiesActivity$SearchAdapter`
- `processSearch(String query, int id)` -> `void`

## `org.telegram.ui.TopicsFragment`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `checkUi_listViewPadding()` -> `void`
- `sendReorder()` -> `void`

## `org.telegram.ui.TopicsFragment$Adapter`
- `isEnabled(RecyclerView.ViewHolder holder)` -> `boolean`

## `org.telegram.ui.TopicsFragment$TopicsRecyclerView`
- `addView(View child, int index, ViewGroup.LayoutParams params)` -> `void`
- `requestLayout()` -> `void`

## `org.telegram.ui.TwoStepVerificationActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `static canHandleCurrentPassword(TLGen_account_Password password, boolean login)` -> `boolean`

## `org.telegram.ui.TwoStepVerificationSetupActivity`
- `addFragmentToClose(BaseFragment fragment)` -> `void`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.UserInfoActivity`
- `hasChanges()` -> `boolean`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.UserInfoActivity$AdminedChannelsFetcher`
- `fetch()` -> `void`

## `org.telegram.ui.UsernameAssign`
- `static isInWallet(int currentAccount, String username)` -> `boolean`
- `static isOwnedByWallet(int currentAccount, String username, TLGen_fragment_CollectibleInfo info)` -> `boolean`
- `static loadTargets(int currentAccount, BottomSheet card)` -> `OwnTargets`
- `static requestAssign(int currentAccount, String username, TLObject target, Utilities.Callback2<TLObject, TLRPC.TL_error> done)` -> `int`

## `org.telegram.ui.UsernameAssign$Targets`
- `add(OwnTargets own)` -> `void`

## `org.telegram.ui.UsernameBotPayment`
- `static isPending(int currentAccount, String username)` -> `boolean`

## `org.telegram.ui.UsersSelectActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.UsersSelectActivity$SpansContainer`
- `addSpan(final GroupCreateSpan span, boolean animated)` -> `void`
- `removeSpan(final GroupCreateSpan span)` -> `void`

## `org.telegram.ui.ViewPagerActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `canScrollBackward(MotionEvent ev)` -> `boolean`
- `canScrollForward(MotionEvent ev)` -> `boolean`
- `onViewPagerTabAnimationUpdate(boolean manual)` -> `void`
- `putFragmentAtPosition(int position, BaseFragment fragment)` -> `void`

## `org.telegram.ui.ViewPagerActivity$ViewPagerActivityPagerLayout`
- `canScrollBackward(MotionEvent e)` -> `boolean`
- `canScrollForward(MotionEvent e)` -> `boolean`
- `onTabAnimationUpdate(boolean manual)` -> `void`

## `org.telegram.ui.Wallet.CollectibleCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.GramWallet`
- `static addressEquals(String first, String second)` -> `boolean`
- `canEnableBackup()` -> `boolean`
- `canExportPhrase()` -> `boolean`
- `canSend()` -> `boolean`
- `cantAccessWallet()` -> `boolean`
- `hasPendingOutgoing()` -> `boolean`
- `hasPendingStaking()` -> `boolean`
- `hasWaltBalance()` -> `boolean`
- `isBackupEnabled()` -> `boolean`
- `static isCancelled(String error)` -> `boolean`
- `static isCraftable(TL_wallet.nftItem nft)` -> `boolean`
- `isGaslessAvailable()` -> `boolean`
- `isMissing()` -> `boolean`
- `isReady()` -> `boolean`
- `isStateLoaded()` -> `boolean`
- `onUpdate(TLGen_Update_updateWalletState update)` -> `void`
- `onUpdate(TLGen_Update_updateWalletGaslessInfo update)` -> `void`
- `onUpdate(TLGen_Update_updateSentWalletTransaction update)` -> `void`
- `send(String address, long amount, String comment, Utilities.Callback<String> whenSent)` -> `void`
- `send(String address, long amount, String comment, byte[] comment_recipient_public_key, Utilities.Callback<String> whenSent)` -> `void`
- `send(TLGen_User user, String address, long amount, Utilities.Callback<String> whenSent)` -> `void`
- `send(TLGen_User user, String address, long amount, String comment, Utilities.Callback<String> whenSent)` -> `void`
- `send(TLGen_User user, String address, long amount, String comment, byte[] comment_recipient_public_key, Utilities.Callback<String> whenSent)` -> `void`
- `send(TLGen_User user, String address, long amount, String comment, byte[] commentPublicKey, String domain, Utilities.Callback<String> whenSent)` -> `void`
- `send(TLGen_User user, String address, long amount, String comment, byte[] commentPublicKey, String domain, Utilities.Callback<String> whenSent, Utilities.Callback<TL_wallet.walletTransaction> whenQueued)` -> `void`
- `sendNFT(String address, TL_wallet.nftItem collectible, Utilities.Callback<String> whenSent)` -> `void`
- `sendNFT(TLGen_User user, String address, TL_wallet.nftItem collectible, Utilities.Callback<String> whenSent)` -> `void`
- `sendNFT(TLGen_User user, String address, TL_wallet.nftItem collectible, String comment, Utilities.Callback<String> whenSent)` -> `void`
- `sendPreparedMessage(PreparedMessage message, Utilities.Callback<String> whenSent, Utilities.Callback<Boolean> whenCompleted)` -> `void`
- `sendPreparedMessage(PreparedMessage message, Utilities.Callback<String> whenSent, Utilities.Callback<Boolean> whenCompleted, Runnable whenBroadcast)` -> `void`

## `org.telegram.ui.Wallet.GramWallet$CollectiblesList`
- `cancel()` -> `void`
- `isCompleteSince(long since)` -> `boolean`
- `isEndReached()` -> `boolean`
- `isLoaded()` -> `boolean`
- `isLoading()` -> `boolean`
- `isSending(String address)` -> `boolean`
- `load()` -> `void`

## `org.telegram.ui.Wallet.GramWallet$EmulationRequest`
- `cancel()` -> `void`
- `cancel()` -> `void`

## `org.telegram.ui.Wallet.GramWallet$PreparedMessage`
- `isSignable()` -> `boolean`

## `org.telegram.ui.Wallet.GramWallet$SecretPhrase`
- `isEmpty()` -> `boolean`

## `org.telegram.ui.Wallet.GramWallet$TransactionsList`
- `cancel()` -> `void`
- `hasEndReached()` -> `boolean`
- `isEndReached()` -> `boolean`
- `isLoading()` -> `boolean`
- `load()` -> `void`

## `org.telegram.ui.Wallet.GramWalletPolling`
- `isRunning()` -> `boolean`

## `org.telegram.ui.Wallet.GramWalletStaking`
- `cancelPrepare()` -> `boolean`
- `hasPendingPayout()` -> `boolean`
- `hasPosition()` -> `boolean`
- `isAwaitingPayout(TL_wallet.walletTransaction t)` -> `boolean`
- `isEnabled()` -> `boolean`
- `isUpdating()` -> `boolean`
- `load(boolean force)` -> `void`
- `loadedSince(long elapsedRealtime)` -> `boolean`

## `org.telegram.ui.Wallet.GramWalletStorage`
- `static addChangeListener(Runnable listener)` -> `void`
- `isProtectedByFingerprint()` -> `boolean`
- `static removeChangeListener(Runnable listener)` -> `void`

## `org.telegram.ui.Wallet.GramWalletStreaming`
- `isRunning()` -> `boolean`

## `org.telegram.ui.Wallet.GramWalletTonConnect`
- `isLoadingSessions()` -> `boolean`
- `load(long sessionId, int messageId, Utilities.Callback2<Pending, String> callback)` -> `void`
- `markProcessed(long sessionId, int messageId)` -> `void`
- `onSessionUpdate(TLGen_TonConnectSession session)` -> `void`
- `static requestText(Context context, CharSequence text, int size, Theme.ResourcesProvider provider)` -> `TextView`
- `requestsProof(ConnectRequest context)` -> `boolean`

## `org.telegram.ui.Wallet.GramWalletTonConnect$Pending`
- `isBusy()` -> `boolean`
- `isProcessed()` -> `boolean`

## `org.telegram.ui.Wallet.NavBottomSheet`
- `addPage(View page)` -> `NavBottomSheet`
- `canDismissWithSwipe()` -> `boolean`
- `canSwipeToBack(MotionEvent event)` -> `boolean`

## `org.telegram.ui.Wallet.NewBottomSheet`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.TransactionCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.TransactionCell$SmartWalletAddressFormatter`
- `add(String address)` -> `void`

## `org.telegram.ui.Wallet.WalletActionLayout`
- `isDiamondDragging()` -> `boolean`
- `isDiamondTouch(float x, float y)` -> `boolean`
- `setCardUser(int account, long userId, boolean animated)` -> `void`

## `org.telegram.ui.Wallet.WalletActivity`
- `canBeginSlide()` -> `boolean`
- `isSupportEdgeToEdge()` -> `boolean`
- `static isWalletQrLink(Uri uri)` -> `boolean`

## `org.telegram.ui.Wallet.WalletActivity$LearnCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.WalletActivity$TabsView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.WalletActivity$WalletHeaderSnapHelper`
- `cancelGesture()` -> `void`

## `org.telegram.ui.Wallet.WalletActivity$WalletNestedLayout`
- `cancelChildTouches()` -> `void`

## `org.telegram.ui.Wallet.WalletAddressChipsSpan`
- `static isChips(CharSequence text)` -> `boolean`

## `org.telegram.ui.Wallet.WalletCard2DMaterial`
- `static isPrepared(int icon)` -> `boolean`

## `org.telegram.ui.Wallet.WalletChatSendTransition`
- `cancel()` -> `void`

## `org.telegram.ui.Wallet.WalletDiamondView`
- `canAnimateFlight()` -> `boolean`
- `canAnimateIntro()` -> `boolean`

## `org.telegram.ui.Wallet.WalletEngine2`
- `static isEncryptedComment(JSONObject message)` -> `boolean`
- `static isFailedPhase(SendPhase phase)` -> `boolean`
- `static isFinalPhase(SendPhase phase)` -> `boolean`
- `static isPendingPhase(SendPhase phase)` -> `boolean`
- `static isTgWalletSecretPhrase(@Nullable SecretPhrase secretPhrase)` -> `boolean`
- `static isValidAddress(@Nullable String address)` -> `boolean`
- `static isValidRecipientAddress(@Nullable String address)` -> `boolean`

## `org.telegram.ui.Wallet.WalletEngine2$HttpTransport`
- `cancel(long id)` -> `void`

## `org.telegram.ui.Wallet.WalletKeysBackupFragment`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Wallet.WalletKeysBackupFragment$LocalWalletCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.WalletSendEnterAmount`
- `isSupportEdgeToEdge()` -> `boolean`
- `setAllowOpenChat()` -> `WalletSendEnterAmount`

## `org.telegram.ui.Wallet.WalletSendSelectSender`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Wallet.WalletSendTransition`
- `cancel()` -> `void`

## `org.telegram.ui.Wallet.WalletStakeFragment`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Wallet.WalletTonConnectSessionsFragment`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.Wallet.WalletTonConnectSessionsFragment$TONConnectionCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.Wallet.WalletWordCell`
- `hasError()` -> `boolean`
- `requestFieldFocus()` -> `void`

## `org.telegram.ui.WallpapersListActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.WallpapersListActivity$SearchAdapter`
- `loadMoreResults()` -> `void`

## `org.telegram.ui.WebviewActivity`
- `addThemeColorKeys(HashSet<Integer> keys)` -> `void`

## `org.telegram.ui.WrappedResourceProvider`
- `hasGradientService()` -> `boolean`

## `org.telegram.ui.bots.AffiliateProgramFragment`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.bots.AgentChipMenu`
- `hasButtonGlass()` -> `boolean`
- `hasMenuGlassStroke()` -> `boolean`
- `isMenuAlignedStart()` -> `boolean`
- `isMenuFromPillBelow()` -> `boolean`
- `isShowing()` -> `boolean`

## `org.telegram.ui.bots.AgentModelBar`
- `static shouldShow(int currentAccount, long dialogId)` -> `boolean`

## `org.telegram.ui.bots.AgentModelMenu$Content`
- `checkLoadMore()` -> `void`

## `org.telegram.ui.bots.BotBiometry`
- `load()` -> `void`
- `static removeBot(Context context, int currentAccount, long botId)` -> `void`
- `requestToken(String reason, Utilities.Callback2<Boolean, String> whenDecrypted)` -> `void`
- `save()` -> `void`

## `org.telegram.ui.bots.BotCommandsMenuView`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.bots.BotDownloads`
- `cancel(FileDownload file)` -> `void`
- `hasFiles()` -> `boolean`
- `isDownloading()` -> `boolean`
- `save()` -> `void`

## `org.telegram.ui.bots.BotDownloads$FileDownload`
- `cancel()` -> `void`
- `isDownloaded()` -> `boolean`
- `isDownloading()` -> `boolean`
- `isOver()` -> `boolean`

## `org.telegram.ui.bots.BotInvite`
- `static canInvite(TLGen_User bot)` -> `boolean`

## `org.telegram.ui.bots.BotLocation`
- `checkObject()` -> `JSONObject`
- `load()` -> `void`
- `request(Utilities.Callback2<Boolean, Boolean> whenDone)` -> `void`
- `requestObject(Utilities.Callback<JSONObject> whenDone)` -> `void`
- `save()` -> `void`

## `org.telegram.ui.bots.BotShareSheet`
- `static loadWebPagePreview(int currentAccount, String url, Utilities.Callback<TLGen_WebPage> whenLoaded)` -> `Runnable`

## `org.telegram.ui.bots.BotStorage`
- `static isSecuredSupported()` -> `boolean`

## `org.telegram.ui.bots.BotWebViewAttachedSheet`
- `checkNavBarColor()` -> `void`
- `static deleteBot(int currentAccount, long botId, Runnable onDone)` -> `void`
- `static hasPrivacy(int currentAccount, long botId, Utilities.Callback<Boolean> whenDone)` -> `void`
- `static hasPrivacy(TLGen_UserFull userFull)` -> `boolean`
- `static hasPrivacyCommand(TLGen_UserFull userFull)` -> `boolean`
- `isAttachedLightStatusBar()` -> `boolean`
- `isFullSize()` -> `boolean`
- `isFullyVisible()` -> `boolean`
- `isShown()` -> `boolean`
- `requestWebView(BaseFragment fragment, WebViewRequestProps props)` -> `void`
- `saveState()` -> `BottomSheetTabs.WebTabData`

## `org.telegram.ui.bots.BotWebViewMenuContainer`
- `addColorKeys(java.util.HashSet<Integer> colors)` -> `void`
- `hasSavedText()` -> `boolean`
- `saveState()` -> `BottomSheetTabs.WebTabData`

## `org.telegram.ui.bots.BotWebViewSheet`
- `checkNavBarColor()` -> `void`
- `static deleteBot(int currentAccount, long botId, Runnable onDone)` -> `void`
- `requestWebView(BaseFragment fragment, WebViewRequestProps props)` -> `void`
- `requestWebView(BaseFragment fragment, int currentAccount, String name, String url)` -> `void`
- `saveState()` -> `BottomSheetTabs.WebTabData`

## `org.telegram.ui.bots.BotWebViewSheet$WindowView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.community.CommunityCreateActivity$CommunityHeaderView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.community.CommunityEditActivity`
- `saveSelfArgs(Bundle args)` -> `void`

## `org.telegram.ui.community.CommunitySheet`
- `canClickButtonInside()` -> `boolean`
- `canDismissWithSwipe()` -> `boolean`

## `org.telegram.ui.community.CommunityUtils`
- `static getCommunityChatType(int currentAccount, long dialogId)` -> `CommunityChatType`
- `static getCommunityChatType(TLGen_Chat chat, TLGen_User user, TLGen_Dialog dialog, TLGen_CommunityPeer peer)` -> `CommunityChatType`

## `org.telegram.ui.community.CommunityUtils$PendingRequests`
- `checkLoadNext(UniversalRecyclerView listView)` -> `void`
- `isEmpty()` -> `boolean`
- `isFinished()` -> `boolean`
- `isLoading()` -> `boolean`
- `isSingle()` -> `boolean`
- `loadNext()` -> `void`
- `markAsViewed()` -> `void`

## `org.telegram.ui.community.cells.CommunityLinkView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.community.cells.CommunityLinkView2`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.community.cells.CommunityPendingRequestCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.community.cells.CommunityRequestsCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.BlockRow`
- `isChecklist()` -> `boolean`
- `isInList()` -> `boolean`
- `isInQuote()` -> `boolean`
- `isOrdered()` -> `boolean`

## `org.telegram.ui.iv.MediaUploadState`
- `isPending()` -> `boolean`
- `isReady()` -> `boolean`

## `org.telegram.ui.iv.RichButtonRowCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichCaptionController`
- `isPressOnCaption(int localX, int localY)` -> `boolean`
- `requestFocus()` -> `void`

## `org.telegram.ui.iv.RichCommand$View`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichContainer`
- `isDetails()` -> `boolean`
- `isList()` -> `boolean`
- `isQuote()` -> `boolean`

## `org.telegram.ui.iv.RichDetailsCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `requestEditFocus()` -> `void`

## `org.telegram.ui.iv.RichDividerCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichDocumentCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichEditText`
- `addStyle(int flag, int start, int end)` -> `void`
- `deleteToEndSilently(int from)` -> `void`
- `removeStyle(int flag, int start, int end)` -> `void`
- `requestEditFocus()` -> `void`
- `requestEditFocusRebuild()` -> `void`

## `org.telegram.ui.iv.RichEditor$Button`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichEditorLimits`
- `isWithin(AppGlobalConfig config)` -> `boolean`

## `org.telegram.ui.iv.RichEditorListView`
- `addBlock(TL_iv.PageBlock block)` -> `void`
- `addMediaToRow(BlockRow row, MediaController.PhotoEntry entry)` -> `void`
- `addRichMessage(TLGen_RichMessage richMessage)` -> `void`
- `canCreateInlineButtonOnSelection()` -> `boolean`
- `canIndentRow(int idx)` -> `boolean`
- `canIndentSelection()` -> `boolean`
- `canIndentTarget(BlockRow row)` -> `boolean`
- `canOutdentRow(int idx)` -> `boolean`
- `canOutdentSelection()` -> `boolean`
- `canOutdentTarget(BlockRow row)` -> `boolean`
- `canRedo()` -> `boolean`
- `canUndo()` -> `boolean`
- `hasAnyText()` -> `boolean`
- `hasPendingUploads()` -> `boolean`
- `loadHtml(String html)` -> `void`
- `loadHtml(CharSequence before, String html, CharSequence after)` -> `void`
- `loadRichMessage(TLGen_RichMessage richMessage)` -> `void`
- `onLayoutUpdate()` -> `void`

## `org.telegram.ui.iv.RichEditorListView$BlockButtonEdit`
- `delete()` -> `void`
- `getUserId()` -> `long`

## `org.telegram.ui.iv.RichInlineButtonSpan`
- `static isSupported(TL_keyboard.InlineButtonType type)` -> `boolean`
- `removeNestedReplacementSpans(Spannable text)` -> `void`

## `org.telegram.ui.iv.RichMapCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `static hasGeo(TL_iv.pageBlockMap map)` -> `boolean`

## `org.telegram.ui.iv.RichMathCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichMediaCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.iv.RichMediaConverter`
- `cancel()` -> `void`
- `static hasAnimatedMediaEntities(MediaController.PhotoEntry entry)` -> `boolean`
- `isFinished()` -> `boolean`

## `org.telegram.ui.iv.RichMediaItem`
- `hasImage()` -> `boolean`
- `isEmpty()` -> `boolean`

## `org.telegram.ui.iv.RichMediaUploader`
- `cancel()` -> `void`
- `isCancelled()` -> `boolean`
- `isFinished()` -> `boolean`
- `isVideo()` -> `boolean`

## `org.telegram.ui.iv.RichMessageConvert`
- `static isLossy(List<BlockRow> rows)` -> `boolean`
- `static isLossy(List<BlockRow> rows, Map<Long, TL_iv.RichText> quoteAuthors)` -> `boolean`

## `org.telegram.ui.iv.RichTableCell`
- `addCellToSelection(TLGen_PageTableCell cell)` -> `void`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `addColumn()` -> `void`
- `addRow()` -> `void`
- `editTextForChildPos(int childPos)` -> `RichEditText`
- `hasCellSelection()` -> `boolean`

## `org.telegram.ui.iv.RichTextCell`
- `addColorKeys(HashSet<Integer> colors)` -> `void`
- `static readAuthorPlain(TL_iv.PageBlock block)` -> `String`
- `static readAuthorStyled(TL_iv.PageBlock block)` -> `CharSequence`
- `static readPlainText(TL_iv.PageBlock block)` -> `String`
- `static readStyledText(TL_iv.PageBlock block)` -> `CharSequence`
- `requestEditFocus()` -> `void`

## `org.telegram.ui.iv.RichTextStyle`
- `static hasDate(CharSequence cs, int from, int to)` -> `boolean`
- `static hasLink(CharSequence cs, int from, int to)` -> `boolean`
- `static hasStyle(CharSequence cs, int from, int to, int flag)` -> `boolean`
- `static isEmpty(TL_iv.RichText rt)` -> `boolean`
- `static removeDate(android.text.Spannable sb, int from, int to)` -> `void`
- `static removeLink(android.text.Spannable sb, int from, int to)` -> `void`

## `org.telegram.ui.iv.TableModel`
- `addColumn()` -> `void`
- `addRow()` -> `void`
- `deleteColumns(java.util.Set<Integer> colsToDelete)` -> `boolean`
- `deleteRows(java.util.Set<Integer> rowsToDelete)` -> `boolean`
- `isAnchor(int r, int c)` -> `boolean`
- `static readPlainText(TLGen_PageTableCell cell)` -> `String`
- `static readStyledText(TLGen_PageTableCell cell)` -> `CharSequence`

## `org.telegram.ui.web.AddressBarList$BookmarkView`
- `addColorKeys(HashSet<Integer> colors)` -> `void`

## `org.telegram.ui.web.AddressBarList$BookmarksList`
- `delete(ArrayList<Integer> ids)` -> `void`
- `load()` -> `void`

## `org.telegram.ui.web.BookmarksFragment`
- `deleteSelectedMessages()` -> `void`
- `isSelected(MessageObject msg)` -> `boolean`
- `isSupportEdgeToEdge()` -> `boolean`

## `org.telegram.ui.web.BotWebViewContainer`
- `checkCreateWebView()` -> `void`
- `hasUserPermissions()` -> `boolean`
- `loadFlickerAndSettingsItem(int currentAccount, long botId, ActionBarMenuSubItem settingsItem)` -> `void`
- `loadUrl(int currentAccount, String url)` -> `void`
- `loadUrl(int currentAccount, String url, boolean sameOrigin)` -> `void`
- `onInvoiceStatusUpdate(String slug, String status)` -> `void`
- `onInvoiceStatusUpdate(String slug, String status, boolean ignoreCurrentCheck)` -> `void`

## `org.telegram.ui.web.BotWebViewContainer$Delegate`
- `isClipboardAvailable()` -> `default boolean`

## `org.telegram.ui.web.BotWebViewContainer$MyWebView`
- `canGoBack()` -> `boolean`
- `checkCachedMetaProperties(String url)` -> `void`
- `loadData(@NonNull String data, @Nullable String mimeType, @Nullable String encoding)` -> `void`
- `loadDataWithBaseURL(@Nullable String baseUrl, @NonNull String data, @Nullable String mimeType, @Nullable String encoding, @Nullable String historyUrl)` -> `void`
- `loadUrl(@NonNull String url)` -> `void`
- `loadUrl(@NonNull String url, @NonNull Map<String, String> additionalHttpHeaders)` -> `void`
- `loadUrl(String url, WebMetadataCache.WebMetadata meta)` -> `void`

## `org.telegram.ui.web.MHTML$BoundedInputStream`
- `read()` -> `int`
- `read(byte[] b, int off, int len)` -> `int`

## `org.telegram.ui.web.MHTML$QuotedPrintableInputStream`
- `read()` -> `int`
- `read(byte[] b, int off, int len)` -> `int`

## `org.telegram.ui.web.WebInstantView`
- `static addLastSpace(TL_iv.RichText text)` -> `TL_iv.RichText`
- `static addNewLine(TL_iv.RichText text)` -> `TL_iv.RichText`
- `static cancelLoadPhoto(ImageReceiver imageReceiver)` -> `void`
- `isInline(JSONArray content)` -> `boolean`
- `static loadPhoto(WebPhoto photo, ImageReceiver imageReceiver, Runnable receivedSize)` -> `void`
- `readHTML(String url, InputStream stream, Utilities.Callback<JSONObject> whenDone)` -> `void`

## `org.telegram.ui.web.WebInstantView$Loader`
- `cancel()` -> `void`
- `isDone()` -> `boolean`

## `org.telegram.ui.web.WebMetadataCache`
- `load()` -> `void`
- `save(WebMetadata meta)` -> `void`
- `save()` -> `void`

## `org.telegram.ui.web.WebMetadataCache$MetadataFile`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.ui.web.WebMetadataCache$WebMetadata`
- `readParams(InputSerializedData stream, boolean exception)` -> `void`

## `org.telegram.utils.code.highlight.CodeHighlighting`
- `static getHighlighted(CharSequence text, String language)` -> `SpannableString`
- `static getLanguages()` -> `Set<String>`
- `static getTextSizeDecrement(int codeLength)` -> `int`
- `static highlight(Spannable text, int start, int end, String language, int type, TextStyleSpan.TextStyleRun style, boolean smallerSize)` -> `void`
- `static highlightEditable(CharSequence text, String language, Utilities.Callback<SpannableString> whenDone)` -> `void`
- `static highlightMasked(Spannable text, String masked, String language, Runnable whenDone)` -> `void`
- `static prepare()` -> `void`

## `org.telegram.utils.code.highlight.CodeHighlighting$CacheKey`
- `equals(Object object)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.utils.code.highlight.CodeHighlighting$LockedSpannableString`
- `getSpanEnd(Object what)` -> `int`
- `getSpanFlags(Object what)` -> `int`
- `getSpanStart(Object what)` -> `int`
- `getSpans(int queryStart, int queryEnd, Class<T> kind)` -> `T[]`
- `nextSpanTransition(int start, int limit, Class kind)` -> `int`
- `unlock()` -> `void`

## `org.telegram.utils.code.highlight.CodeHighlighting$LockedWithFallbackSpannableString`
- `getSpanEnd(Object what)` -> `int`
- `getSpanFlags(Object what)` -> `int`
- `getSpanStart(Object what)` -> `int`
- `getSpans(int queryStart, int queryEnd, Class<T> kind)` -> `T[]`
- `nextSpanTransition(int start, int limit, Class kind)` -> `int`

## `org.telegram.utils.code.highlight.CodeHighlighting$Span`
- `updateDrawState(TextPaint p)` -> `void`

## `org.telegram.utils.code.highlight.CodeHighlighting$SyntaxFontSpan`
- `updateMeasureState(TextPaint paint)` -> `void`

## `org.telegram.utils.code.highlight.PrismaHighlighter`
- `close()` -> `void`
- `getLanguages()` -> `String[]`
- `highlight(String text, String language)` -> `int[]`
- `tokenize(String text, String language)` -> `Tokenization`

## `org.telegram.utils.code.highlight.PrismaHighlighter$Tokenization`
- `alias(int index)` -> `String`
- `aliasId(int index)` -> `int`
- `copyStyledRanges()` -> `int[]`
- `end(int index)` -> `int`
- `estimatedBytes()` -> `long`
- `legacyRanges()` -> `int[]`
- `parent(int index)` -> `int`
- `size()` -> `int`
- `start(int index)` -> `int`
- `styledRanges()` -> `int[]`
- `type(int index)` -> `String`
- `typeId(int index)` -> `int`

## `org.telegram.utils.code.highlight.PrismaHighlightingService`
- `close()` -> `void`
- `getLanguages()` -> `Set<String>`
- `static normalizeLanguage(String language)` -> `String`
- `prepare()` -> `void`
- `request(String text, String language, Callback callback)` -> `Request`

## `org.telegram.utils.code.highlight.PrismaHighlightingService$Key`
- `equals(Object other)` -> `boolean`
- `hashCode()` -> `int`

## `org.telegram.utils.code.highlight.PrismaHighlightingService$Request`
- `cancel()` -> `void`
- `deliver(Result result)` -> `void`
- `isCancelled()` -> `boolean`

## `org.telegram.utils.code.highlight.PrismaTokenStyles`
- `static legacyGroup(int style)` -> `int`
- `resolve(PrismaHighlighter.Tokenization tokens)` -> `int[]`

## `org.telegram.utils.code.highlight.PrismaTokenStyles$RangeBuilder`
- `add(int start, int end, int style)` -> `void`
- `finish()` -> `int[]`

## `org.telegram.utils.file.pgm.PGMImage`
- `static read(InputStream in)` -> `Bitmap`
- `static read(InputStream in, List<String> comments)` -> `Bitmap`
- `static write(Bitmap bmp, OutputStream out)` -> `void`
- `static write(Bitmap bmp, OutputStream out, List<String> comments)` -> `void`

## `org.telegram.utils.file.pkpass.PkPassCard`
- `static placeholderHeight(int width)` -> `int`

## `org.telegram.utils.file.pkpass.PkPassLoader`
- `static canPreview(int account, TLRPC.Document document)` -> `boolean`
- `static get(long documentId)` -> `PkPass`
- `static isDisabled(int account)` -> `boolean`
- `static isFailed(long documentId)` -> `boolean`
- `static isPkPass(TLRPC.Document document)` -> `boolean`
- `static load(int account, MessageObject messageObject, Runnable onDone)` -> `void`
- `static markFailed(long documentId)` -> `void`

## `org.telegram.utils.file.pkpass.PkPassParser`
- `static parse(File file, String lang, float density)` -> `PkPass`

## `org.telegram.utils.grid.GridSpacing`
- `getCellLeft(int column)` -> `int`
- `getCellSize()` -> `int`
- `getColumns()` -> `int`
- `getContentWidth()` -> `int`
- `getGap()` -> `int`
- `getPaddingLeft()` -> `int`
- `getPaddingRight()` -> `int`
- `static scaledGap(int width, int sidePadding, int columns, int maxGap, float share)` -> `int`
- `update(int width, int sidePadding, int columns, int gap)` -> `boolean`

## `org.telegram.utils.grid.GridZoomController`
- `canStartPinch(float focusX, float focusY)` -> `boolean`
- `cancel()` -> `void`
- `finishNow()` -> `void`
- `getGesture()` -> `GridZoomGesture`
- `getModel()` -> `GridZoomModel`
- `isActive()` -> `boolean`
- `isHoldingList()` -> `boolean`
- `onListLayout()` -> `void`
- `onPinch(float scale, float focusX, float focusY)` -> `void`
- `onPinchBegin(float focusX, float focusY)` -> `boolean`
- `onPinchCandidate()` -> `void`
- `onPinchEnd(float velocity)` -> `void`
- `onTouchDown()` -> `boolean`
- `onTouchReleased()` -> `void`
- `syncContent()` -> `void`

## `org.telegram.utils.grid.GridZoomGesture`
- `isTracking()` -> `boolean`
- `onInterceptTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e)` -> `boolean`
- `onRequestDisallowInterceptTouchEvent(boolean disallowIntercept)` -> `void`
- `onTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e)` -> `void`
- `reset()` -> `void`

## `org.telegram.utils.grid.GridZoomModel`
- `alphaOf(int draw)` -> `float`
- `cellsTopOf(int grid)` -> `float`
- `columnsOf(int grid)` -> `int`
- `firstRowOf(int grid, float[] out)` -> `void`
- `focusKey()` -> `int`
- `getCell()` -> `float`
- `getCellHeight(int columns)` -> `int`
- `getCellHeight()` -> `float`
- `getCellSize(int columns)` -> `int`
- `getCellsTop()` -> `float`
- `getContentLeft()` -> `float`
- `getContentWidth()` -> `float`
- `getCounts()` -> `int[]`
- `getGap()` -> `float`
- `getHeaderHeight()` -> `int`
- `getItemCount()` -> `int`
- `getLargeColumns()` -> `int`
- `getLeadCount()` -> `int`
- `getMaxCell()` -> `float`
- `getMinCell()` -> `float`
- `getPitch()` -> `float`
- `getProgress()` -> `float`
- `getRowPitch()` -> `float`
- `getSmallColumns()` -> `int`
- `hasTile()` -> `boolean`
- `isCount(int columns)` -> `boolean`
- `itemsBetween(float top, float bottom, int[] out)` -> `boolean`
- `static leadKey(int index)` -> `int`
- `nearestColumns()` -> `int`
- `nearestColumns(float size)` -> `int`
- `nextCount(int columns)` -> `int`
- `pairRowsOf(int key, int[] out)` -> `void`
- `placeOf(int grid, int key, float[] out)` -> `boolean`
- `previousCount(int columns)` -> `int`
- `rebase(int key, int[] rows)` -> `void`
- `rowsAt(int columns)` -> `int`
- `setCell(float size)` -> `void`
- `setColumnState(int columns, int cellSize, int gap, int left, int contentWidth, int footerHeight)` -> `void`
- `setColumnState(int columns, int cellSize, int cellHeight, int gap, int left, int contentWidth, int footerHeight)` -> `void`
- `setContent(boolean hasTile, int leadCount, int itemCount, int headerHeight, int bottomPadding)` -> `void`
- `setFocus(float x, float y)` -> `void`
- `setFrame(boolean topFixed, float maxTop, float height)` -> `void`
- `slotOf(int key)` -> `int`
- `start(int columns, float cellsTop)` -> `void`
- `tileHeightOf(int grid)` -> `float`
- `wholeColumns()` -> `int`
- `wholeGrid()` -> `int`
- `wholeOffsetOf(int key, int columns)` -> `float`

## `org.telegram.utils.grid.GridZoomRenderer`
- `isActive()` -> `boolean`

## `org.telegram.utils.grid.GridZoomRenderer$Host`
- `getBackgroundColor()` -> `default int`
- `getFirstRowCornerRadius()` -> `default int`

## `org.telegram.utils.json.SafeJson`
- `static nestsDeeper(String json, int maxDepth)` -> `boolean`
- `static parseArray(String json)` -> `JSONArray`
- `static parseObject(String json)` -> `JSONObject`

## `org.telegram.utils.localization.Localization`
- `get(int resNameHash)` -> `String`
- `getByResId(Context context, @StringRes int resId)` -> `String`
- `getByResName(String resName)` -> `String`
- `getByResNameOrResId(Context context, String resName, @StringRes int resId)` -> `String`

## `org.telegram.utils.localization.Localization$Builder`
- `addLocalization(HashMap<String, String> localization)` -> `Builder`
- `addLocalization(Localization localization)` -> `Builder`
- `addResLocalization(Context context, String localizationAssetPath)` -> `Builder`
- `build()` -> `Localization`

## `org.telegram.utils.proxy.WebProxyConnectionTester`
- `checkProxy(ProxySettings settings, RequestTimeDelegate delegate, TestImplementation testImplementation)` -> `void`
- `static getInstance()` -> `WebProxyConnectionTester`

## `org.telegram.utils.proxy.WebProxyTransport`
- `static isSupported()` -> `boolean`
- `static isValidSecret(String value)` -> `boolean`
- `static normalizeHost(String value)` -> `String`
- `onBecameBackground()` -> `void`
- `onBecameForeground()` -> `void`
- `static start(String address, String secret)` -> `int`
- `static startConnectionCheck(String address, String secret, ReadyCallback readyCallback)` -> `int`
- `static stop()` -> `void`
- `static stopConnectionCheck()` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoCodecRecorder`
- `static createVideoEncoderFormat(int outputWidth, int outputHeight, int videoBitrate, int videoFrameRate)` -> `MediaFormat`
- `static getPrependedHeaderSize(@NonNull MediaFormat format)` -> `int`
- `getTimeOriginNs()` -> `long`
- `getVideoFrameRate()` -> `int`
- `isStarted()` -> `boolean`
- `onFrameSubmitted(long presentationTimeUs, long submittedNs)` -> `void`
- `prepare()` -> `Surface`
- `requestStop()` -> `long`
- `requestSyncFrame()` -> `void`
- `startRecording(@NonNull Runnable audioReadyListener, @NonNull Runnable videoReadyListener)` -> `void`
- `stop()` -> `void`
- `static supportsSize(int width, int height, int frameRate)` -> `boolean`

## `org.telegram.utils.recorder.round.RoundVideoDiagnostics`
- `error(@NonNull String message, @NonNull Throwable error)` -> `void`
- `isEnabled()` -> `boolean`
- `log(@NonNull String message)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoDisplayLog`
- `add(long frameUs, boolean instant, TLGen_VideoMessageTrackEventData data)` -> `void`
- `build(int timescale, int frameWidth, int frameHeight)` -> `TLGen_VideoMessageDisplayMetadata`
- `keepRange(long startUs, long endUs)` -> `void`
- `onVideoSample(long sourceUs, long outputUs)` -> `void`
- `startFile()` -> `void`
- `startSegment()` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoFramePacking`
- `static frameHeight(int side)` -> `int`
- `static slot(int slot, int side, int frameHeight, int[] out)` -> `void`
- `static track(int left, int top, int side)` -> `TLGen_VideoMessageMappedTrack`

## `org.telegram.utils.recorder.round.RoundVideoGlProcessor`
- `armFlip()` -> `void`
- `beginCameraSwitch(@NonNull RoundVideoSession.CameraFacing from, @NonNull RoundVideoSession.CameraFacing to)` -> `void`
- `configureSecondaryInput(@NonNull Size size, int cropSize, boolean timestampRealtime)` -> `void`
- `getCameraSurface()` -> `Surface`
- `getSecondaryCameraSurface()` -> `Surface`
- `isPipCutShown()` -> `boolean`
- `isShapeTurning()` -> `boolean`
- `onCameraSessionConfigured()` -> `void`
- `onPreviewShown(long timestampNs)` -> `void`
- `setDisplay(int frameHeight, @NonNull RoundVideoDisplayState state, @NonNull RoundVideoDisplayLog log, @NonNull Runnable syncFrameRequest)` -> `void`
- `setDisplayRotation(int degrees)` -> `void`
- `setDualPip(boolean on, float cx, float cy, float radius, float alpha, float swap)` -> `void`
- `setDualSwapTimeline(float from, float to, long startUptimeMs)` -> `void`
- `setFirstFrameListener(@Nullable Runnable listener)` -> `void`
- `setKeyframeListener(int size, @Nullable KeyframeListener listener)` -> `void`
- `setPreviewReveal(boolean enabled)` -> `void`
- `setPreviewShapeByView(boolean byView)` -> `void`
- `setSecondaryInputActive(boolean secondary)` -> `void`
- `setSecondaryInputActive(boolean secondary, @Nullable Runnable firstSelectedFrameListener)` -> `void`
- `setShapeRadii(@Nullable float[] radii)` -> `void`
- `setWindowFrameCost(long costNs)` -> `void`
- `start()` -> `Surface`
- `startRecording(long timeOriginNs)` -> `void`
- `stop()` -> `void`
- `stopRecordingAt(long presentationTimeUs)` -> `void`
- `updateInputConfiguration(@NonNull Size size, int cropSize, boolean timestampRealtime)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoMp4Writer`
- `closeForReplacement()` -> `void`
- `createPreview(@NonNull File previewFile)` -> `void`
- `finish()` -> `void`
- `getDurationMs()` -> `long`
- `getEncoderFrameRate()` -> `int`
- `getFile()` -> `File`
- `getFrameHeight()` -> `int`
- `getFrameWidth()` -> `int`
- `static sameCodecSpecificData(@Nullable MediaFormat first, @NonNull MediaFormat second, @NonNull String... keys)` -> `boolean`
- `setDisplayLog(@Nullable RoundVideoDisplayLog log)` -> `void`
- `setEncoderFrameRate(int frameRate)` -> `void`
- `setTrackFormat(boolean video, @NonNull MediaFormat format)` -> `void`
- `writeSample(boolean video, @NonNull ByteBuffer source, @NonNull MediaCodec.BufferInfo sourceInfo, long timelineOffsetUs)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoMp4Writer$TrackTimeline`
- `add(long sourcePresentationTimeUs, long outputPresentationTimeUs)` -> `void`
- `nextPresentationTimeUs()` -> `long`
- `startSegment()` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoOverlayRenderer`
- `captureFlipFace(int cameraTexture, @NonNull float[] textureMatrix, boolean newFace)` -> `void`
- `captureSwitchFrame(int cameraTexture, @NonNull float[] textureMatrix, boolean newFrame)` -> `void`
- `static createCameraTextureBuffer(Size inputSize, int sourceCropSize, boolean swapAxes, int displayRotation)` -> `FloatBuffer`
- `static createProgram(int vertexShader, int fragmentShader)` -> `int`
- `static createShader(int type, @NonNull String source)` -> `int`
- `finishCameraSwitch(long frameTimeNs)` -> `void`
- `getSwitchTargetBlurRadiusPx()` -> `float`
- `probeCameraFrameMax(int cameraTexture, @NonNull float[] textureMatrix)` -> `int`
- `release()` -> `void`
- `render(int cameraTexture, @NonNull float[] textureMatrix, long frameTimeNs, int outputWidth, int outputHeight)` -> `void`
- `renderCameraSlot(int cameraTexture, @NonNull float[] textureMatrix, @NonNull FloatBuffer coordinates, int x, int y, int side)` -> `void`
- `renderPreview(int cameraTexture, @NonNull float[] textureMatrix, int outputWidth, int outputHeight)` -> `void`
- `renderPreviewReveal(int cameraTexture, @NonNull float[] textureMatrix, float radiusPx, float alpha, int outputWidth, int outputHeight)` -> `void`
- `renderSwitch(float oldBlurRadius, float newBlur, float mix, int outputWidth, int outputHeight)` -> `void`
- `renderTurn(@NonNull RoundVideoTurnRenderer turn, float g, float oldBlur, float newShown, int radiiTexture, int outputWidth, int outputHeight, boolean file)` -> `void`
- `setDisplayRotation(int degrees)` -> `void`
- `static swapsTextureAxes(float[] matrix)` -> `boolean`
- `updateInputConfiguration(@NonNull Size inputSize, int sourceCropSize)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoOverlayRenderer$Program`
- `release()` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoRemuxer`
- `static copyRange(@NonNull File source, @NonNull RoundVideoMp4Writer writer, long requestedStartMs, long requestedEndMs, boolean includeAudio, @NonNull EncoderConfig config)` -> `Result`
- `static erase(@NonNull File file)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoSession`
- `armFlip()` -> `void`
- `cancel()` -> `boolean`
- `finish(boolean includeAudio)` -> `boolean`
- `static flushPendingPlayerRelease()` -> `void`
- `getRecordedDurationMs()` -> `long`
- `getVideoBitrate()` -> `int`
- `isDualPipAvailable()` -> `boolean`
- `isDualRuledOut()` -> `boolean`
- `static isDualRuledOutByDevice(@NonNull Context context)` -> `boolean`
- `isPipCutShown()` -> `boolean`
- `isPreviewComposed()` -> `boolean`
- `isShapeTurning()` -> `boolean`
- `pausePreview()` -> `boolean`
- `pauseRecording()` -> `boolean`
- `pauseWhenRecordingStarts()` -> `boolean`
- `playPreview()` -> `boolean`
- `release()` -> `void`
- `resumeRecording()` -> `boolean`
- `seekPreview(long positionMs)` -> `boolean`
- `setCameraFacing(@NonNull CameraFacing facing)` -> `boolean`
- `setDisplayDual(boolean dual, boolean swapped)` -> `void`
- `setDisplayPipCorner(int corner)` -> `void`
- `setDisplayPipDrag(boolean dragging, float x, float y)` -> `void`
- `setDisplayShape(int shape)` -> `void`
- `setDualPip(boolean on, float cx, float cy, float radius, float alpha, float swap)` -> `void`
- `setDualSwapTimeline(float from, float to, long startUptimeMs)` -> `void`
- `setFlashEnabled(boolean enabled)` -> `boolean`
- `setMainFacing(@Nullable CameraFacing facing)` -> `void`
- `setPreviewMuted(boolean muted)` -> `boolean`
- `setPreviewShapeByView(boolean byView)` -> `void`
- `setShapeRadii(@Nullable float[] radii)` -> `void`
- `setTrimRange(long startMs, long endMs)` -> `boolean`
- `setWindowFrameCost(long costNs)` -> `void`
- `setZoom(float progress)` -> `boolean`
- `start()` -> `boolean`

## `org.telegram.utils.recorder.round.RoundVideoSession$FrameRate`
- `getValue()` -> `int`

## `org.telegram.utils.recorder.round.RoundVideoSession$Listener`
- `onCameraCapabilitiesChanged(@NonNull CameraCapabilities capabilities)` -> `default void`
- `onCameraSwitchCompleted(@NonNull CameraFacing facing)` -> `default void`
- `onCameraSwitchFirstFrame()` -> `default void`
- `onCameraSwitchStarted(@NonNull CameraFacing facing)` -> `default void`
- `onCompleted(@NonNull Result result)` -> `default void`
- `onError(@NonNull Exception error)` -> `default void`
- `onLivePreviewFirstFrame()` -> `default void`
- `onPreviewFirstFrame()` -> `default void`
- `onPreviewPlaybackChanged(boolean playing)` -> `default void`
- `onPreviewProgress(long positionMs, long durationMs)` -> `default void`
- `onPreviewReady(long durationMs, long trimStartMs, long trimEndMs)` -> `default void`
- `onStateChanged(@NonNull StateInfo stateInfo)` -> `default void`

## `org.telegram.utils.recorder.round.RoundVideoSession$OutputListener`
- `onBytesAvailable(long outputId, @NonNull File file, long offset, long length)` -> `default void`
- `onOutputCompleted(long outputId, @NonNull File file, long finalSize, long durationMs, boolean hasAudio)` -> `default void`
- `onOutputError(long outputId, @NonNull Exception error)` -> `default void`
- `onOutputInvalidated(long outputId, @NonNull OutputInvalidationReason reason)` -> `default void`
- `onOutputStarted(long outputId, @NonNull File file)` -> `default void`

## `org.telegram.utils.recorder.round.RoundVideoSession$OutputResolution`
- `getSize()` -> `int`

## `org.telegram.utils.recorder.round.RoundVideoSession$Result`
- `getDurationMs()` -> `long`
- `getFrameHeight()` -> `int`
- `getFrameWidth()` -> `int`
- `getOutputId()` -> `long`
- `hasAudio()` -> `boolean`

## `org.telegram.utils.recorder.round.RoundVideoSession$StateInfo`
- `canControlCamera()` -> `boolean`
- `canControlPreview()` -> `boolean`
- `canFinish()` -> `boolean`
- `canPauseRecording()` -> `boolean`
- `canResumeRecording()` -> `boolean`
- `getMaximumDurationMs()` -> `long`
- `getRecordedDurationMs()` -> `long`
- `getRecordingStartedAtRealtimeMs()` -> `long`
- `getTrimEndMs()` -> `long`
- `getTrimStartMs()` -> `long`
- `getZoomProgress()` -> `float`
- `isCameraSwitching()` -> `boolean`
- `isFlashEnabled()` -> `boolean`
- `isPreviewPlaying()` -> `boolean`

## `org.telegram.utils.recorder.round.RoundVideoShapeRenderer`
- `cut(int width, int height)` -> `void`
- `radiiTextureId()` -> `int`
- `release()` -> `void`
- `uploadRadii(@NonNull float[] radii)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoSwitchTimingStore`
- `static getAverageMs(@NonNull RoundVideoSession.CameraFacing from, @NonNull RoundVideoSession.CameraFacing to)` -> `int`
- `static recordAndGetAverageMs(@NonNull RoundVideoSession.CameraFacing from, @NonNull RoundVideoSession.CameraFacing to, int durationMs)` -> `int`

## `org.telegram.utils.recorder.round.RoundVideoTranscoder`
- `static transcode(@NonNull File source, long decodeFromUs, long startUs, long endUs, int outputWidth, int outputHeight, int videoBitrate, int videoFrameRate, @NonNull Sink sink)` -> `int`

## `org.telegram.utils.recorder.round.RoundVideoTranscoder$CollectingSink`
- `onFormat(@NonNull MediaFormat format)` -> `void`
- `onSample(@NonNull ByteBuffer data, @NonNull MediaCodec.BufferInfo info)` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoTranscoder$FrameRenderer`
- `awaitFrame()` -> `void`
- `getInputSurface()` -> `Surface`
- `release()` -> `void`

## `org.telegram.utils.recorder.round.RoundVideoTurnRenderer`
- `static ease(float g)` -> `float`
- `release()` -> `void`

## `org.telegram.utils.roundvideo.Mp4Timescale`
- `static read(File file)` -> `int`
- `static readTrack(File file)` -> `long[]`

## `org.telegram.utils.roundvideo.RoundVideoDualLayout`
- `static corner(boolean left, boolean bottom)` -> `int`
- `static cornerX(int corner, float distance)` -> `float`
- `static cornerY(int corner, float distance)` -> `float`
- `static isBottom(int corner)` -> `boolean`
- `static isLeft(int corner)` -> `boolean`
- `static swap(float k, float pipX, float pipY, float pipRadius, float[] grower, float[] shrinker)` -> `void`
- `static swapEase(float s)` -> `float`
- `static swapLayerFade(float k)` -> `float`
- `static window(float x, float y, float out, float[] result)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoEffect`
- `static forMessage(MessageObject messageObject, File file)` -> `RoundVideoEffect`
- `static outputSide(int inputWidth, int inputHeight, float trackScale)` -> `int`
- `setTrack(RoundVideoTimeline timeline, long trackDurationMs)` -> `void`
- `toGlShaderProgram(Context context, boolean useHdr)` -> `GlShaderProgram`

## `org.telegram.utils.roundvideo.RoundVideoEffect$Program`
- `configure(int inputWidth, int inputHeight)` -> `Size`
- `release()` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoExport`
- `static export(MessageObject message, File source, AtomicBoolean cancelled, @Nullable Utilities.Callback<Float> onProgress)` -> `File`
- `static isNeeded(MessageObject message)` -> `boolean`

## `org.telegram.utils.roundvideo.RoundVideoRadii`
- `release()` -> `void`
- `texture(float[] shape)` -> `int`

## `org.telegram.utils.roundvideo.RoundVideoRenderer`
- `getInsetOutline(float x, float y, float size, float inset)` -> `Path`
- `getState()` -> `RoundVideoState`
- `getTrack(float x, float y, float size, float inset)` -> `Path`
- `isPlainCircle()` -> `boolean`
- `static layerMatrix(RoundVideoState.Layer layer, int frameWidth, int frameHeight, float x, float y, float size, Matrix out)` -> `void`
- `layerPath(RoundVideoState.Layer layer, float x, float y, float size, Path out)` -> `void`
- `static offsetInwards(float[] edge, float cx, float cy, float inset, float[] scratch, float[] out)` -> `void`
- `static orientFrame(int width, int height, int orientation, int invert, Matrix out)` -> `boolean`
- `radiusAt(float angle)` -> `float`
- `setDefault(int frameWidth, int frameHeight)` -> `void`
- `setTime(RoundVideoTimeline timeline, long timeMs)` -> `void`
- `static toPath(float[] points, Path out)` -> `void`
- `trackPoint(float x, float y, float size, float inset, float progress, float[] out)` -> `void`
- `trackProgress(float x, float y, float size, float inset, float progress, Path out)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoRenderer$InsetContour`
- `update(float[] weights, float x, float y, float size, float inset)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoShapes`
- `static contour(float[] weights, float cx, float cy, float size, float[] out)` -> `void`
- `static cos(int i)` -> `float`
- `static mixedRadius(float[] weights, int i)` -> `float`
- `static outline(Path path, float[] radii, float cx, float cy, float r)` -> `void`
- `static profile(int shape)` -> `float[]`
- `static radius(int shape, int i)` -> `float`
- `static sin(int i)` -> `float`

## `org.telegram.utils.roundvideo.RoundVideoState`
- `addDraw(int layer, float alpha)` -> `void`
- `clearDraws()` -> `void`
- `isDrawn(int layer)` -> `boolean`
- `same(RoundVideoState o)` -> `boolean`
- `set(RoundVideoState o)` -> `void`
- `setDefault(int frameWidth, int frameHeight)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoState$Layer`
- `cropSquare(float width, float height, float seamInset, float[] out)` -> `void`
- `hasSource()` -> `boolean`
- `same(Layer o)` -> `boolean`
- `set(Layer o)` -> `void`
- `setShape(float[] weights, float amount)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoTimebase`
- `static get(long documentId)` -> `int`
- `static getDurationMs(long documentId)` -> `long`
- `static request(long documentId, File file, Runnable onReady)` -> `void`

## `org.telegram.utils.roundvideo.RoundVideoTimeline`
- `static centredSquare(int frameWidth, int frameHeight, RoundVideoState.Layer out)` -> `void`
- `static compile(TLGen_VideoMessageDisplayMetadata metadata, int frameWidth, int frameHeight, int timebase)` -> `RoundVideoTimeline`
- `static cubicBezier(float t, float x1, float y1, float x2, float y2)` -> `float`
- `static ease(float t)` -> `float`
- `evaluate(long timeMs, RoundVideoState out)` -> `void`
- `getLastEventMs()` -> `long`
- `getTrackScale()` -> `float`
- `ptsToMs(long pts)` -> `long`

## `org.telegram.utils.roundvideo.RoundVideoTimeline$Channel`
- `add(long time, long dur, float[] target)` -> `void`
- `target(float[] out)` -> `float[]`
- `valueAt(long time, float[] out)` -> `float[]`

## `org.telegram.utils.roundvideo.ShownFrameClock`
- `getShownFrameMs(long nowNs)` -> `long`
- `onVideoFrameAboutToBeRendered(long presentationTimeUs, long releaseTimeNs, Format format, @Nullable MediaFormat mediaFormat)` -> `void`
- `reset()` -> `void`

## `org.telegram.utils.server.config.ConfigBoolean`
- `static builder()` -> `Builder`

## `org.telegram.utils.server.config.ConfigBoolean$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigBoolean`
- `defaultValue(boolean defaultValue)` -> `Builder`

## `org.telegram.utils.server.config.ConfigBooleanImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `boolean`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigBuilder`
- `absentPolicy()` -> `AbsentPolicy`
- `ifAbsent(@NonNull AbsentPolicy absentPolicy)` -> `B`
- `name(@NonNull String name)` -> `B`
- `register(@NonNull ConfigRegistry registry, @NonNull ConfigEntry entry)` -> `void`
- `requireInRange(boolean inRange, Object defaultValue)` -> `void`
- `requireName()` -> `String`
- `storageKey(@NonNull String storageKey)` -> `B`

## `org.telegram.utils.server.config.ConfigDouble`
- `static builder()` -> `Builder`

## `org.telegram.utils.server.config.ConfigDouble$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigDouble`
- `defaultValue(double defaultValue)` -> `Builder`
- `precision(double precision)` -> `Builder`
- `range(double min, double max)` -> `Builder`

## `org.telegram.utils.server.config.ConfigDoubleImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `double`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigEntry`
- `addListener(@NonNull Runnable listener)` -> `void`
- `collectListeners(@NonNull Collection<Runnable> out)` -> `void`
- `key()` -> `String`
- `removeListener(@NonNull Runnable listener)` -> `void`
- `setStorageKey(@NonNull String storageKey)` -> `void`
- `storageKey()` -> `String`

## `org.telegram.utils.server.config.ConfigFloat`
- `static builder()` -> `Builder`

## `org.telegram.utils.server.config.ConfigFloat$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigFloat`
- `defaultValue(float defaultValue)` -> `Builder`
- `range(float min, float max)` -> `Builder`

## `org.telegram.utils.server.config.ConfigFloatImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `float`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigInt`
- `static builder()` -> `Builder`

## `org.telegram.utils.server.config.ConfigInt$Builder`
- `acceptBoolean(int valueForTrue)` -> `Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigInt`
- `defaultValue(int defaultValue)` -> `Builder`
- `defaultValue(@NonNull IntSupplier defaultValue)` -> `Builder`
- `range(int min, int max)` -> `Builder`

## `org.telegram.utils.server.config.ConfigIntImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `int`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigLong`
- `static builder()` -> `Builder`

## `org.telegram.utils.server.config.ConfigLong$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigLong`
- `defaultValue(long defaultValue)` -> `Builder`
- `range(long min, long max)` -> `Builder`

## `org.telegram.utils.server.config.ConfigLongImpl`
- `get()` -> `long`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigLongSet`
- `static builder()` -> `Builder`
- `contains(long id)` -> `default boolean`

## `org.telegram.utils.server.config.ConfigLongSet$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigLongSet`
- `defaultValue(@NonNull Set<Long> defaultValue)` -> `Builder`

## `org.telegram.utils.server.config.ConfigLongSetImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `Set<Long>`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigRegistry`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue_jsonObject object)` -> `boolean`
- `dispatchChanges()` -> `void`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `register(@NonNull ConfigEntry entry)` -> `void`

## `org.telegram.utils.server.config.ConfigString`
- `static builder()` -> `Builder`
- `is(@Nullable String value)` -> `default boolean`

## `org.telegram.utils.server.config.ConfigString$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigString`
- `defaultValue(@Nullable String defaultValue)` -> `Builder`

## `org.telegram.utils.server.config.ConfigStringImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `String`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigStringSet`
- `static builder()` -> `Builder`
- `contains(@NonNull String value)` -> `default boolean`

## `org.telegram.utils.server.config.ConfigStringSet$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigStringSet`
- `defaultValue(@NonNull Set<String> defaultValue)` -> `Builder`

## `org.telegram.utils.server.config.ConfigStringSetImpl`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `get()` -> `Set<String>`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `toString()` -> `String`

## `org.telegram.utils.server.config.ConfigTime`
- `static builder()` -> `Builder`
- `getMillis()` -> `default long`
- `getSeconds()` -> `default long`

## `org.telegram.utils.server.config.ConfigTime$Builder`
- `build(@NonNull ConfigRegistry registry)` -> `ConfigTime`
- `defaultValue(long defaultValue)` -> `Builder`
- `defaultValue(@NonNull LongSupplier defaultValue)` -> `Builder`
- `range(long min, long max)` -> `Builder`
- `unit(@NonNull TimeUnit unit)` -> `Builder`

## `org.telegram.utils.server.config.ConfigTimeImpl`
- `get(@NonNull TimeUnit timeUnit)` -> `long`
- `toString()` -> `String`

## `org.telegram.utils.server.config.LongValueEntry`
- `apply(@NonNull SharedPreferences.Editor editor, @NonNull TLGen_JSONValue json)` -> `boolean`
- `applyAbsent(@NonNull SharedPreferences.Editor editor)` -> `boolean`
- `load(@NonNull SharedPreferences preferences)` -> `void`
- `value()` -> `long`

## `org.telegram.utils.twidget.WidgetAttackRunner`
- `run()` -> `void`

## `org.telegram.utils.twidget.WidgetAttackRunner$Run`
- `actionCount()` -> `int`
- `actionsText()` -> `String`
- `awaitLoaded(long timeoutMs)` -> `void`
- `haptics()` -> `int`
- `hapticsAfter(int count)` -> `int`
- `hapticsBefore(int count)` -> `int`
- `onAction(JSONObject action)` -> `void`
- `onDiagnostics(JSONObject value)` -> `void`
- `onFailure(String message)` -> `void`
- `onFrame(WidgetSandboxSession session)` -> `void`
- `onGesture(boolean x, boolean y, boolean hold)` -> `void`
- `onLeak(String leak)` -> `void`

## `org.telegram.utils.twidget.WidgetBootRunner`
- `run()` -> `void`
- `setExpect(int ms)` -> `WidgetBootRunner`
- `setHold(int ms)` -> `WidgetBootRunner`

## `org.telegram.utils.twidget.WidgetCanvas`
- `read(int x, int y, int width, int height)` -> `byte[]`
- `release()` -> `void`
- `run(int width, int height, int[] ops, Resources resources)` -> `void`
- `snapshot()` -> `Bitmap`

## `org.telegram.utils.twidget.WidgetCanvas$Blend`
- `static apply(Paint target, int index)` -> `void`

## `org.telegram.utils.twidget.WidgetConformanceRunner`
- `static hostileClientCheck(android.content.Context context, Progress progress)` -> `Runnable`
- `static poolCheck(android.content.Context context, Progress progress)` -> `Runnable`
- `static read(File file)` -> `String`
- `run()` -> `void`

## `org.telegram.utils.twidget.WidgetConformanceRunner$Bubble`
- `down(float x, float y)` -> `void`
- `hold(long ms, float x, float y)` -> `void`
- `move(float x, float y)` -> `void`
- `release()` -> `void`
- `tap(float[] at, long holdMs)` -> `void`
- `up(float x, float y)` -> `void`

## `org.telegram.utils.twidget.WidgetConformanceRunner$Run`
- `await(Utilities.CallbackReturn<JSONObject, Boolean> until, long timeoutMs)` -> `void`
- `awaitClaim(long timeoutMs)` -> `boolean[]`
- `awaitDead(long timeoutMs)` -> `void`
- `checks(JSONArray ids)` -> `int[]`
- `dead()` -> `String`
- `onAction(JSONObject action)` -> `void`
- `onDiagnostics(JSONObject diagnostics)` -> `void`
- `onFailure(String message)` -> `void`
- `onFrame(WidgetSandboxSession session)` -> `void`
- `onGesture(boolean x, boolean y, boolean hold)` -> `void`
- `onRequest(long id, String data, boolean wallet)` -> `void`
- `onVerdict(String json)` -> `void`
- `settle(JSONArray ids, int[] before)` -> `void`

## `org.telegram.utils.twidget.WidgetDisplayList`
- `cursor()` -> `Cursor`
- `static invalid()` -> `IllegalArgumentException`
- `static parse(byte[] bytes, int maxCommands)` -> `WidgetDisplayList`
- `string(int index)` -> `String`
- `stringBytes(int index)` -> `int`
- `static toJson(byte[] bytes)` -> `String`

## `org.telegram.utils.twidget.WidgetDisplayList$Cursor`
- `count(int max, int words)` -> `int`
- `f()` -> `float`
- `floats(float[] out, int n)` -> `void`
- `i()` -> `int`
- `op(int start, int k)` -> `int`
- `ops(int n)` -> `int`
- `rect(RectF out)` -> `RectF`
- `skip(int words)` -> `void`

## `org.telegram.utils.twidget.WidgetEngine`
- `static attackScan(boolean enabled)` -> `void`
- `static conformance(boolean enabled)` -> `void`
- `static current()` -> `WidgetEngine`
- `hung(long session)` -> `void`
- `static limits(byte[] json)` -> `void`
- `static utf8(String value)` -> `byte[]`

## `org.telegram.utils.twidget.WidgetEngineBackend`
- `canvasRead(int id, int x, int y, int width, int height)` -> `byte[]`
- `canvasRelease(int id)` -> `void`
- `canvasRun(int id, int width, int height, int[] ops)` -> `void`
- `createFont(byte[] encodedFamilies, float size, int weight, boolean italic, byte[] encodedFeatures)` -> `float[]`
- `formatIntl(byte[] request)` -> `byte[]`
- `loadImage(int id, byte[] encodedUrl)` -> `float[]`
- `record(byte[] encodedList, byte[] encodedComposition, double nativeClock, int width, int height, float density, float layoutMs, int passes, int builds)` -> `void`
- `recordLayer(int index, int version, byte[] encodedList)` -> `void`
- `selectableText(byte[] encodedRuns)` -> `void`
- `signal(int kind, byte[] message)` -> `void`
- `state(int bits, float delay)` -> `void`

## `org.telegram.utils.twidget.WidgetEngineBackend$Stats`
- `static start()` -> `void`

## `org.telegram.utils.twidget.WidgetEnginePreload`
- `doPreload(ApplicationInfo appInfo)` -> `void`

## `org.telegram.utils.twidget.WidgetEngineService`
- `static isEngineProcess()` -> `boolean`
- `onBind(Intent intent)` -> `IBinder`
- `onCreate()` -> `void`
- `onUnbind(Intent intent)` -> `boolean`
- `static preload(String apk)` -> `void`

## `org.telegram.utils.twidget.WidgetEngineService$Memory`
- `static sessionEnded()` -> `void`
- `static sessionStarted()` -> `void`
- `static start()` -> `void`

## `org.telegram.utils.twidget.WidgetFileGate`
- `static instance()` -> `WidgetFileGate`
- `onTransact(int code, Parcel data, Parcel reply, int flags)` -> `boolean`

## `org.telegram.utils.twidget.WidgetFrameNode$Node`
- `beginRecording()` -> `Canvas`
- `canDraw(Canvas canvas)` -> `boolean`
- `discard()` -> `void`
- `endRecording()` -> `void`
- `recorded()` -> `boolean`

## `org.telegram.utils.twidget.WidgetFrameNode$PictureNode`
- `beginRecording()` -> `Canvas`

## `org.telegram.utils.twidget.WidgetGate`
- `answered(boolean answered)` -> `void`
- `static copyText(String text)` -> `boolean`
- `haptic(boolean visible)` -> `boolean`
- `static link(String url, boolean telegram)` -> `boolean`
- `press()` -> `void`
- `privileged(boolean visible)` -> `boolean`
- `request(String data, boolean withWallet, boolean visible)` -> `boolean`
- `static storageCommit(String commit)` -> `boolean`
- `walletCall(String call, boolean visible)` -> `boolean`

## `org.telegram.utils.twidget.WidgetGestureArbiter`
- `static action(int verdict)` -> `int`
- `cancel()` -> `void`
- `static cancel(int verdict)` -> `boolean`
- `down(double t, double x, double y, boolean claimX, boolean claimY, boolean hold)` -> `int`
- `down(double t, double x, double y, boolean claimX, boolean claimY, boolean hold, boolean mouse, int button)` -> `int`
- `static edge(int verdict)` -> `boolean`
- `static gesture(int verdict)` -> `int`
- `holdDeadline()` -> `double`
- `move(double t, double x, double y)` -> `int`
- `static owner(int verdict)` -> `int`
- `release()` -> `void`
- `tick(double t)` -> `int`
- `up(double t, double x, double y)` -> `int`

## `org.telegram.utils.twidget.WidgetHostileClientCheck`
- `run()` -> `void`

## `org.telegram.utils.twidget.WidgetHostileClientCheck$DisplayList`
- `backdrop(float x, float y, float w, float h, float blur)` -> `void`
- `bytes()` -> `byte[]`
- `bytes(int padding)` -> `byte[]`
- `fill(float x, float y, float w, float h, int color)` -> `void`
- `filter(float x, float y, float w, float h, int kind, float amount)` -> `void`
- `group(float x, float y, float w, float h, float opacity)` -> `void`
- `groupPop()` -> `void`
- `pop()` -> `void`
- `text(float x, float y, int font, int string)` -> `void`

## `org.telegram.utils.twidget.WidgetHostileClientCheck$Tally`
- `call(Call call)` -> `void`

## `org.telegram.utils.twidget.WidgetMedia`
- `static anchorBottom(String url, WidgetSandboxMessage message)` -> `boolean`
- `static attach(String url, RichWidgetBlock block)` -> `boolean`
- `static contentHeightPx(String url, WidgetSandboxMessage message, int widthPx)` -> `int`
- `static detach(String url, RichWidgetBlock block)` -> `void`
- `static find(String url)` -> `WidgetSandboxMessage`
- `static heightSource(String url, WidgetSandboxMessage message, int widthPx)` -> `String`
- `static isPreview(String url)` -> `boolean`
- `static isWidget(TLRPC.MessageMedia media)` -> `boolean`
- `static isWidgetUrl(String url)` -> `boolean`
- `static onAppPaused(boolean paused)` -> `void`
- `static onDataEdited(int account, long dialogId, int messageId, String publicData, long publicDataHash, String chatData)` -> `void`
- `static onHeightsCleared(int account)` -> `void`
- `static onHidden(WidgetSandboxMessage message)` -> `void`
- `static onKillSwitch()` -> `void`
- `static onMessageSent(int account, long dialogId, int oldId, int newId)` -> `void`
- `static onProfileDataEdited(int account, long botId, String chatData)` -> `void`
- `static onShown(WidgetSandboxMessage message)` -> `void`
- `static onStateCleared(int account)` -> `void`
- `static previewRichMessage(int account, TLGen_BotInlineResult result)` -> `TLGen_RichMessage`
- `static previewUrl(int account, TLGen_BotInlineResult result)` -> `String`
- `static profileWidget(int account, long botId, TLGen_BotProfileWidget widget)` -> `WidgetSandboxMessage`
- `static register(String url, RichWidgetBlock block)` -> `void`
- `static registered(String url)` -> `RichWidgetBlock`
- `static releasePage(WidgetSandboxMessage message)` -> `void`
- `static richMessage(MessageObject object, TLRPC.TL_messageMediaWidget media)` -> `TLGen_RichMessage`
- `static setPage(WidgetSandboxMessage message, PageHost host)` -> `void`
- `static whenShownHeightsKnown(Runnable then, long limitMs)` -> `void`
- `static widgetWidthPx(String url, int bubbleWidthPx)` -> `int`

## `org.telegram.utils.twidget.WidgetMedia$Entry`
- `storageKey()` -> `String`

## `org.telegram.utils.twidget.WidgetMedia$Heights`
- `anchorBottom()` -> `boolean`
- `load(ArrayList<int[]> rows)` -> `void`
- `near(int width)` -> `int`
- `nearest(int width)` -> `int[]`
- `put(int width, int height)` -> `boolean`
- `put(int width, int height, boolean anchorBottom)` -> `boolean`

## `org.telegram.utils.twidget.WidgetMedia$Poll`
- `key()` -> `String`

## `org.telegram.utils.twidget.WidgetPng`
- `static decodeBroken(byte[] bytes)` -> `Bitmap`

## `org.telegram.utils.twidget.WidgetPoolCheck`
- `run()` -> `void`

## `org.telegram.utils.twidget.WidgetPoolCheck$Widget`
- `await(long ms)` -> `boolean`
- `close()` -> `void`
- `live()` -> `boolean`
- `onDiagnostics(JSONObject diagnostics)` -> `void`
- `onEngineDied()` -> `void`
- `onEngineEvicted()` -> `void`
- `onFailure(String message)` -> `void`
- `onFrame(WidgetSandboxSession session)` -> `void`
- `onGesture(boolean x, boolean y, boolean hold)` -> `void`
- `process()` -> `int`
- `show(boolean shown)` -> `void`
- `start()` -> `Widget`

## `org.telegram.utils.twidget.WidgetRemoteEngine`
- `answerRequest(long session, long request, int failure, byte[] result)` -> `void`
- `background()` -> `void`
- `create(Context context, String html, String theme, float width, float density, int cpuMultiplier, String locale, String storage, String sdk, String stoppedLabel, boolean visible, WidgetSandboxBackend backend)` -> `long`
- `data(long session, byte[] data)` -> `void`
- `debugCallback(long session)` -> `IWidgetEngineCallback`
- `debugDrop()` -> `void`
- `debugNoFilter(boolean noFilter)` -> `void`
- `debugProcessOf(long session)` -> `int`
- `debugState()` -> `String`
- `destroy(long session)` -> `void`
- `expect()` -> `void`
- `hover(long session, int action, float x, float y, int modifiers)` -> `void`
- `hung(long session)` -> `void`
- `prewarm(Context context)` -> `void`
- `repaint(long session)` -> `void`
- `safeArea(long session, byte[] area)` -> `void`
- `theme(long session, byte[] theme)` -> `void`
- `tick(long session, float timeMs, boolean frame, boolean animate, boolean paint)` -> `void`
- `touch(long session, int action, float x, float y, int pointer, boolean primary, boolean mouse, int modifiers, int button)` -> `void`
- `visible(long session, boolean visible)` -> `void`
- `width(long session, float width)` -> `void`

## `org.telegram.utils.twidget.WidgetRemoteEngine$Client`
- `canvasRead(int id, int x, int y, int width, int height)` -> `byte[]`
- `canvasRelease(int id)` -> `void`
- `canvasRun(int id, int width, int height, int[] ops)` -> `void`
- `defineFont(int id, byte[] families, float size, int weight, boolean italic, byte[] features)` -> `float[]`
- `defineImage(int id, int width, int height, byte[] pixels)` -> `void`
- `deleteFont(int id)` -> `void`
- `part(byte[] value)` -> `void`
- `record(byte[] list, byte[] composition, double clock, int width, int height, float density, float layoutMs, int passes, int builds)` -> `void`
- `recordLayer(int index, int version, byte[] list)` -> `void`
- `selectableText(byte[] runs)` -> `void`
- `signal(int kind, byte[] message)` -> `void`
- `state(int bits, float delay)` -> `void`
- `textWidth(int id, byte[] text)` -> `float`

## `org.telegram.utils.twidget.WidgetRemoteEngine$EngineProcess`
- `full()` -> `boolean`
- `onBindingDied(ComponentName name)` -> `void`
- `onNullBinding(ComponentName name)` -> `void`
- `onServiceConnected(ComponentName name, IBinder binder)` -> `void`
- `onServiceDisconnected(ComponentName name)` -> `void`

## `org.telegram.utils.twidget.WidgetSandboxBackend`
- `static checkJsonDepth(String json)` -> `void`
- `createFont(byte[] encodedFamilies, float size, int weight, boolean italic, byte[] encodedFeatures)` -> `float[]`
- `static decodeImage(String url, long imageBytes)` -> `Bitmap`
- `defineFont(int id, byte[] encodedFamilies, float size, int weight, boolean italic, byte[] encodedFeatures)` -> `float[]`
- `defineImage(int id, int width, int height, byte[] pixels)` -> `void`
- `static featureSettings(String features)` -> `String`
- `formatIntl(byte[] request)` -> `byte[]`
- `loadImage(int id, byte[] encodedUrl)` -> `float[]`
- `static metrics(int id, Paint device, float density, Rect bounds)` -> `float[]`
- `record(byte[] encodedList, byte[] encodedComposition, double nativeClock, int width, int height, float density, float layoutMs, int passes, int builds)` -> `void`
- `recordLayer(int index, int version, byte[] encodedList)` -> `void`
- `selectableText(byte[] encodedRuns)` -> `void`
- `session()` -> `WidgetSandboxSession`
- `signal(int kind, byte[] message)` -> `void`
- `state(int bits, float delay)` -> `void`
- `static text(byte[] value)` -> `String`
- `static typeface(String families, int weight, boolean italic)` -> `Typeface`

## `org.telegram.utils.twidget.WidgetSandboxIntl`
- `static format(String json)` -> `String`

## `org.telegram.utils.twidget.WidgetSandboxMessage`
- `activate()` -> `void`
- `anchorBottom()` -> `boolean`
- `answerRequest(long id, int failure, String result)` -> `void`
- `dark()` -> `boolean`
- `dropSnapshot()` -> `void`
- `ensureDisplayList()` -> `void`
- `failure()` -> `String`
- `forget()` -> `void`
- `frame()` -> `WidgetSandboxSession.Frame`
- `frameWidthPx()` -> `int`
- `hasLoadedFrame()` -> `boolean`
- `hasSession()` -> `boolean`
- `hasSnapshot()` -> `boolean`
- `hasTheme()` -> `boolean`
- `heightPx()` -> `int`
- `hover(int action, float x, float y, int modifiers)` -> `void`
- `isActive()` -> `boolean`
- `onAction(JSONObject action)` -> `void`
- `onCopyText(String text)` -> `void`
- `onCursor(String cursor)` -> `void`
- `onDiagnostics(JSONObject diagnostics)` -> `void`
- `onEngineDied()` -> `void`
- `onEngineEvicted()` -> `void`
- `onFailure(String message)` -> `void`
- `onFrame(WidgetSandboxSession from)` -> `void`
- `onGesture(boolean x, boolean y, boolean hold)` -> `void`
- `onRequest(long id, String data, boolean wallet)` -> `void`
- `onStorageCommit(String area, JSONObject values)` -> `void`
- `onWallet(long id, JSONObject call)` -> `void`
- `onWatchPublicData(boolean on)` -> `void`
- `release()` -> `void`
- `reload()` -> `void`
- `static safeAreaJson(float bottom, float corner)` -> `String`
- `scriptsRunning()` -> `boolean`
- `session()` -> `WidgetSandboxSession`
- `sessions()` -> `int`
- `setContext(String context)` -> `void`
- `setDarkTheme(boolean dark)` -> `void`
- `setData(String data)` -> `void`
- `setEvents(Events events)` -> `void`
- `setPageGeometry(float top, float bottom, float left, float right, float chromeTop, float chromeBottom, float viewportHeight)` -> `void`
- `setPaused(boolean paused)` -> `void`
- `setProcessKey(long key)` -> `void`
- `setSafeArea(float bottom, float corner, boolean exact)` -> `void`
- `setSdk(String locale, String storage)` -> `void`
- `setTheme(String theme)` -> `void`
- `setVisible(boolean visible)` -> `void`
- `setWidthPx(int width)` -> `void`
- `touch(int action, float x, float y, int pointer, boolean primary, boolean mouse, int modifiers, int button)` -> `void`
- `unbind(WidgetSandboxPlayer player)` -> `void`
- `unload()` -> `void`
- `watchesPublicData()` -> `boolean`

## `org.telegram.utils.twidget.WidgetSandboxMessage$Events`
- `onCopyText(WidgetSandboxMessage message, String text)` -> `default void`
- `onEngineDied(WidgetSandboxMessage message, boolean restart)` -> `default void`
- `onLoadedFrame(WidgetSandboxMessage message)` -> `default void`
- `onRequest(WidgetSandboxMessage message, long id, String data, boolean wallet)` -> `default void`
- `onResized(WidgetSandboxMessage message)` -> `default void`
- `onStorageCommit(WidgetSandboxMessage message, String area, JSONObject values)` -> `default void`
- `onWallet(WidgetSandboxMessage message, long id, JSONObject call)` -> `default void`
- `onWatchPublicData(WidgetSandboxMessage message)` -> `default void`

## `org.telegram.utils.twidget.WidgetSandboxNative`
- `static available()` -> `boolean`
- `static loadError()` -> `String`

## `org.telegram.utils.twidget.WidgetSandboxPainter`
- `beginFrame(int width, int height)` -> `void`
- `static lineStyle(Paint paint, float width, int cap, int join, float miter, float[] dashes, float dashOffset)` -> `void`
- `paint(Canvas canvas, WidgetDisplayList list, Resources resources, float density, float left, float top, float right, float bottom)` -> `void`

## `org.telegram.utils.twidget.WidgetSandboxPainter$Effects`
- `static backdrop(WidgetSandboxPainter painter, State s, WidgetDisplayList list, int end, Filters functions, RectF box, float[] corners, Resources resources, float density)` -> `void`
- `static beginFilter(WidgetSandboxPainter painter, FilterFrame frame, RectF box, Filters functions, float density)` -> `Canvas`
- `static effect(Filters functions, float density, Shader.TileMode edges)` -> `RenderEffect`
- `static endFilter(FilterFrame frame, float density)` -> `void`

## `org.telegram.utils.twidget.WidgetSandboxPainter$Filters`
- `size()` -> `int`

## `org.telegram.utils.twidget.WidgetSandboxPainter$State`
- `push()` -> `void`
- `push(boolean layer)` -> `void`

## `org.telegram.utils.twidget.WidgetSandboxResources`
- `static prepare(Context context)` -> `File`
- `static read(InputStream stream)` -> `String`

## `org.telegram.utils.twidget.WidgetSandboxSession`
- `answerRequest(long request, int failure, String result)` -> `void`
- `close()` -> `void`
- `closed()` -> `boolean`
- `static disabledByConfig()` -> `boolean`
- `dump()` -> `String`
- `engineSession()` -> `long`
- `ensureDisplayList()` -> `void`
- `static expectSession()` -> `void`
- `failure()` -> `String`
- `frame()` -> `Frame`
- `hasLoadedFrame()` -> `boolean`
- `hover(int action, float x, float y, int modifiers)` -> `void`
- `loaded()` -> `boolean`
- `onEngineDied()` -> `void`
- `onEngineEvicted()` -> `void`
- `onRecorded(float parseMs, float canvasMs)` -> `void`
- `onWorkerFrame(WidgetFrameNode node, Layer[] layers, double clockOffset, int width, int height, float layout, float record, int passes, int builds, int ops, WidgetText text)` -> `void`
- `onWorkerSignal(int kind, String message)` -> `void`
- `onWorkerState(int bits, float delay)` -> `void`
- `static prewarmEngine(Context context)` -> `void`
- `static processKey(int account, long botId)` -> `long`
- `releaseScripts()` -> `void`
- `scriptsReleased()` -> `boolean`
- `setAttackListener(Utilities.Callback<String> listener)` -> `void`
- `setConformanceListener(Utilities.Callback<String> listener)` -> `void`
- `setDarkTheme(boolean dark)` -> `void`
- `setData(String data)` -> `void`
- `static setDebugNoFilter(boolean noFilter)` -> `void`
- `static setDebugProcesses(int max, boolean zygote)` -> `void`
- `static setInProcessEngine(boolean inProcess)` -> `void`
- `setListener(Listener listener)` -> `void`
- `setProcessKey(long key)` -> `void`
- `setSafeArea(String area)` -> `void`
- `setSdk(String json)` -> `void`
- `setStressListener(Utilities.Callback2<Integer, String> listener)` -> `void`
- `setTheme(String theme)` -> `void`
- `setVisible(boolean visible)` -> `void`
- `setWidthPx(int width)` -> `void`
- `setWorkListener(Utilities.Callback<float[]> listener)` -> `void`
- `shown()` -> `boolean`
- `start(int widthPx, boolean holdScripts)` -> `void`
- `touch(int action, float x, float y, int pointer, boolean primary)` -> `void`
- `touch(int action, float x, float y, int pointer, boolean primary, boolean mouse, int modifiers, int button)` -> `void`
- `widthPx()` -> `int`

## `org.telegram.utils.twidget.WidgetSandboxSession$Frame`
- `recorded()` -> `boolean`

## `org.telegram.utils.twidget.WidgetSandboxSession$Listener`
- `onAction(JSONObject action)` -> `default void`
- `onCopyText(String text)` -> `default void`
- `onCursor(String cursor)` -> `default void`
- `onEngineDied()` -> `default void`
- `onEngineEvicted()` -> `default void`
- `onRequest(long id, String data, boolean wallet)` -> `default void`
- `onStorageCommit(String area, JSONObject values)` -> `default void`
- `onWallet(long id, JSONObject call)` -> `default void`
- `onWatchPublicData(boolean on)` -> `default void`

## `org.telegram.utils.twidget.WidgetStressRunner`
- `run()` -> `void`
- `setDrag(boolean drag)` -> `WidgetStressRunner`

## `org.telegram.utils.twidget.WidgetStressRunner$Probe`
- `noteDead(JSONObject diagnostics, long created)` -> `void`
- `on(int kind, String message)` -> `void`

## `org.telegram.utils.twidget.WidgetStressRunner$Recorder`
- `doFrame(long nanos)` -> `void`
- `frames(double seconds)` -> `JSONObject`
- `noteGap(double gap)` -> `void`
- `renderer()` -> `JSONObject`
- `start()` -> `void`
- `stop()` -> `void`

## `org.telegram.utils.twidget.WidgetText`
- `static parse(String json, Fonts fonts, float density)` -> `WidgetText`

## `org.telegram.utils.wallpaper.WallpaperFiles`
- `static copy(File fromFile, File toFile)` -> `boolean`
- `static deleteLegacyFiles()` -> `void`
- `static getPicturesDirectory()` -> `File`
- `static saveBitmap(Bitmap bitmap, Bitmap.CompressFormat format, int quality, File toFile)` -> `boolean`
- `static setPicturesDirectory(File dir, File legacyDir)` -> `void`
- `static themePicture(String link)` -> `File`
- `static userPicture(String name)` -> `File`

## `org.telegram.utils.wallpaper.WallpaperImageStore`
- `static contains(String name)` -> `boolean`
- `static load(String name)` -> `Bitmap`
- `static photoName(long wallpaperId)` -> `String`
- `static save(String name, Bitmap bitmap)` -> `boolean`
- `static setDirectory(File dir)` -> `void`
- `static thumbName(long themeId)` -> `String`

## `org.telegram.utils.wallpaper.WallpaperMaskLoader`
- `didReceivedNotification(int id, int account, Object... args)` -> `void`
- `static getPatternName(TLGen_WallPaper wallPaper)` -> `String`
- `static load(int account, TLGen_WallPaper wallPaper, Utilities.Callback<WallpaperBitmapHolder> callback)` -> `void`
- `static load(int account, String slug, @Nullable TLRPC.Document document, @Nullable Object parentObject, @Nullable Utilities.Callback<WallpaperBitmapHolder> callback)` -> `void`

## `org.telegram.utils.wallpaper.WallpaperMaskStore`
- `static contains(Key key)` -> `boolean`
- `static isBundled(String slug)` -> `boolean`
- `static load(Key key)` -> `WallpaperBitmapHolder`
- `static loadBundled()` -> `WallpaperBitmapHolder`
- `static loadLocal(String slug)` -> `WallpaperBitmapHolder`
- `static loadOrCreate(Key key, Source source)` -> `WallpaperBitmapHolder`
- `static screenWidth()` -> `int`
- `static setDirectory(File dir)` -> `void`

## `org.telegram.utils.wallpaper.WallpaperMaskStore$Key`
- `fileName()` -> `String`
- `static of(String slug)` -> `Key`
- `static of(String slug, int width)` -> `Key`
- `static ofBundled()` -> `Key`

## `org.telegram.utils.wallpaper.drawable.AgslRenderers`
- `static dark()` -> `WallpaperRenderer`
- `static darkSolid()` -> `WallpaperRenderer`
- `static light()` -> `WallpaperRenderer`
- `static lightBlack()` -> `WallpaperRenderer`
- `static lightSolid()` -> `WallpaperRenderer`
- `static lightWhiteHigh()` -> `WallpaperRenderer`
- `static lightWhiteLow()` -> `WallpaperRenderer`
- `static lightWhiteMixed()` -> `WallpaperRenderer`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`
- `main(float2 p)` -> `half4`

## `org.telegram.utils.wallpaper.drawable.AgslRenderers$Base`
- `gradientMatrixChanged(WallpaperFrame f)` -> `boolean`
- `setupPattern(WallpaperFrame f)` -> `void`

## `org.telegram.utils.wallpaper.drawable.ComposeRenderers`
- `static light()` -> `WallpaperRenderer`

## `org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable`
- `static addPixelsListener(@NonNull PixelsListener listener)` -> `void`
- `hasPattern()` -> `boolean`

## `org.telegram.utils.wallpaper.drawable.ShaderCache`
- `static isOne(float x)` -> `boolean`
- `setNearest(boolean nearest)` -> `void`
- `setup(Bitmap b)` -> `boolean`
- `static toBitmapSpace(Matrix bitmapToCanvas, float[] out)` -> `void`

## `org.telegram.utils.wallpaper.drawable.WallpaperFrame`
- `darkenedGradient()` -> `Bitmap`
- `darkenedSolid()` -> `int`
- `invertedMask()` -> `Bitmap`
- `softLight()` -> `Bitmap`
- `softLightSolid()` -> `int`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$Darkened`
- `static darken(int c, float k)` -> `int`
- `get(Bitmap gradient, float k)` -> `Bitmap`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$InvertedMask`
- `get(Bitmap mask)` -> `Bitmap`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$PatternMask`
- `get(Bitmap patternBitmap, @Nullable Bitmap giftBitmap, @Nullable List<WallpaperGiftPatternPosition> positions, int giftIndex)` -> `Bitmap`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$SoftLight`
- `get(Bitmap gradient, int color)` -> `Bitmap`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$SoftLightSolid`
- `get(int base, int color)` -> `int`

## `org.telegram.utils.wallpaper.drawable.WallpaperMemos$Source`
- `changed(@Nullable Bitmap b)` -> `boolean`
- `set(@Nullable Bitmap b)` -> `void`

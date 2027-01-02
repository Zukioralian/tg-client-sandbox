/*
 * This is the source code of Telegram for Android v. 5.x.x.
 * It is licensed under GNU GPL v. 2 or later.
 * You should have received a copy of the license in this archive (see LICENSE).
 *
 * Copyright Nikolai Kudashov, 2013-2018.
 */

package org.telegram.ui;

import org.telegram.ui.Opexgram.dt2;

import org.telegram.ui.Opexgram.ys2;

import org.telegram.ui.Opexgram.ns2;

import org.telegram.ui.Opexgram.j10;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.LocaleController.formatPluralString;
import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.ui.Components.Premium.LimitReachedBottomSheet.TYPE_BOOSTS_FOR_USERS;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.content.Context;
import android.util.Log;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.Cursor;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StatFs;
import android.os.StrictMode;
import android.os.SystemClock;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Base64;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.arch.core.util.Function;
import androidx.collection.LongSparseArray;
import androidx.core.app.ActivityCompat;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;

import com.google.android.gms.common.api.Status;
import com.google.common.primitives.Longs;
import com.google.firebase.appindexing.Action;
import com.google.firebase.appindexing.FirebaseUserActions;
import com.google.firebase.appindexing.builders.AssistActionBuilder;

import org.telegram.PhoneFormat.PhoneFormat;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.AnimationNotificationsLocker;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.AutoDeleteMediaTask;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.BetaUpdate;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.BotGuardHelper;
import org.telegram.messenger.BotWebViewVibrationEffect;
import org.telegram.messenger.BuildConfig;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.ContactsLoadingObserver;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.FingerprintController;
import org.telegram.messenger.FlagSecureReason;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.OpenAttachedMenuBotReceiver;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.SharedPrefsHelper;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.utils.pip.PipCoordinator;
import org.telegram.messenger.utils.FrameMetricsOverlayView;
import org.telegram.messenger.utils.LeakDetector;
import org.telegram.messenger.utils.WindowVisibilityManager;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheetTabs;
import org.telegram.ui.ActionBar.BottomSheetTabsOverlay;
import org.telegram.ui.ActionBar.DrawerLayoutContainer;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.ActionBar.ThemeColors;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.LanguageCell;
import org.telegram.utils.twidget.WidgetMedia;
import org.telegram.ui.Components.ActivityWindowEmptyBackgroundDrawable;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AppIconBulletinLayout;
import org.telegram.ui.Components.AttachBotIntroTopView;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.BatteryDrawable;
import org.telegram.ui.Components.BlockingUpdateView;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.Easings;
import org.telegram.ui.Components.EmbedBottomSheet;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.FireworksOverlay;
import org.telegram.ui.Components.FloatingDebug.FloatingDebugController;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Forum.ForumUtilities;
import org.telegram.ui.Components.GroupCallPip;
import org.telegram.ui.Components.JoinGroupAlert;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.PasscodeViewDialog;
import org.telegram.ui.Components.PhonebookShareAlert;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.boosts.BoostPagerBottomSheet;
import org.telegram.ui.Components.Premium.boosts.GiftInfoBottomSheet;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.Components.SharingLocationsAlert;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.StickerSetBulletinLayout;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TermsOfServiceView;
import org.telegram.ui.Components.ThemeRevealView;
import org.telegram.ui.Components.TextStyleSpan;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider;
import org.telegram.ui.Components.poll.PollAttachedMediaPack;
import org.telegram.ui.Components.spoilers.SpoilerEffect2;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.Components.voip.VoIPPiPView;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Stars.ISuperRipple;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stars.SuperRipple;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesListPlaceProvider;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.Wallet.GramWalletStorageAuth;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletSendSelectSender;
import org.telegram.ui.bots.BotWebViewAttachedSheet;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.bots.WebViewRequestProps;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.HashSet;
import android.content.DialogInterface;
import android.graphics.Point;
import android.media.AudioAttributes;
import org.telegram.ui.Opexgram.a01;
import org.telegram.ui.Opexgram.wr2;
import org.telegram.ui.Opexgram.a02;
import org.telegram.ui.Opexgram.b52;
import org.telegram.ui.Opexgram.b9;
import org.telegram.ui.Opexgram.bl4;
import org.telegram.ui.Opexgram.bq2;
import org.telegram.ui.Opexgram.ct2;
import org.telegram.ui.Opexgram.cw0;
import org.telegram.ui.Opexgram.da;
import org.telegram.ui.Opexgram.e32;
import org.telegram.ui.Opexgram.ew6;
import org.telegram.ui.Opexgram.g30;
import org.telegram.ui.Opexgram.jb2;
import org.telegram.ui.Opexgram.kh4;
import org.telegram.ui.Opexgram.l77;
import org.telegram.ui.Opexgram.ln1;
import org.telegram.ui.Opexgram.m33;
import org.telegram.ui.Opexgram.ml2;
import org.telegram.ui.Opexgram.mw6;
import org.telegram.ui.Opexgram.nu1;
import org.telegram.ui.Opexgram.o20;
import org.telegram.ui.Opexgram.o52;
import org.telegram.ui.Opexgram.o72;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.os2;
import org.telegram.ui.Opexgram.p20;
import org.telegram.ui.Opexgram.p8;
import org.telegram.ui.Opexgram.pa4;
import org.telegram.ui.Opexgram.pk0;
import org.telegram.ui.Opexgram.py1;
import org.telegram.ui.Opexgram.r9;
import org.telegram.ui.Opexgram.rq5;
import org.telegram.ui.Opexgram.s42;
import org.telegram.ui.Opexgram.s47;
import org.telegram.ui.Opexgram.ui1;
import org.telegram.ui.Opexgram.uj;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.wl;
import org.telegram.ui.Opexgram.wq2;
import org.telegram.ui.Opexgram.x01;
import org.telegram.ui.Opexgram.x93;
import org.telegram.ui.Opexgram.xu0;
import org.telegram.ui.Opexgram.xx8;
import org.telegram.ui.Opexgram.xz;
import org.telegram.ui.Opexgram.yb;
import org.telegram.ui.Opexgram.yz4;
import org.telegram.ui.Opexgram.za;

import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.MediaStreamTrack;
import org.telegram.ui.Opexgram.vy1;
import org.telegram.ui.Opexgram.f30;
import org.telegram.ui.Opexgram.g10;
import org.telegram.ui.Opexgram.nd;
import org.telegram.ui.Opexgram.lt2;
import org.telegram.ui.Opexgram.fj1;
import org.telegram.messenger.R.raw;
import org.telegram.messenger.R.string;
import org.telegram.messenger.R.style;

public class LaunchActivity extends BasePermissionsActivity implements INavigationLayout.INavigationLayoutDelegate, NotificationCenter.NotificationCenterDelegate, DialogsActivity.DialogsActivityDelegate {
    public final static String EXTRA_FORCE_NOT_INTERNAL_APPS = "force_not_internal_apps";
    public final static String EXTRA_VOIP_ANSWER_TOKEN = "voip_answer_token";
    // only our own call notifications know it, so other apps can't answer calls via the exported activity
    public final static String VOIP_ANSWER_TOKEN = UUID.randomUUID().toString();
    public final static String EXTRA_FORCE_REQUEST = "force_request";
    public final static Pattern PREFIX_T_ME_PATTERN = Pattern.compile("^(?:http(?:s|)://|)([A-z0-9-]+?)\\.t\\.me");

    public static boolean isActive;
    private static int activeInstanceCount;
    public static boolean isResumed;
    public static Runnable onResumeStaticCallback;

    private static final String EXTRA_ACTION_TOKEN = "actions.fulfillment.extra.ACTION_TOKEN";
    public ArrayList<INavigationLayout> sheetFragmentsStack = new ArrayList<>();

    private boolean finished;
    private String videoPath;
    private String voicePath;
    private CharSequence sendingText;
    private ArrayList<SendMessagesHelper.SendingMediaInfo> photoPathsArray;
    private ArrayList<String> documentsPathsArray;
    private ArrayList<Uri> documentsUrisArray;
    private Uri exportingChatUri;
    private String documentsMimeType;
    private ArrayList<String> documentsOriginalPathsArray;
    private ArrayList<TLGen_User> contactsToSend;
    private Uri contactsToSendUri;
    private int currentConnectionState;
    private final ArrayList<BaseFragment> mainFragmentsStack = new ArrayList<>();
    private final ArrayList<BaseFragment> layerFragmentsStack = new ArrayList<>();
    private final ArrayList<BaseFragment> rightFragmentsStack = new ArrayList<>();
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private ArrayList<Parcelable> importingStickers;
    private ArrayList<String> importingStickersEmoji;
    private String importingStickersSoftware;

    private ActionMode visibleActionMode;

    private boolean wasMutedByAdminRaisedHand;

    private ThemeRevealView themeSwitchImageView;
    private ImageView themeSwitchSunView;
    public ActionBarLayout actionBarLayout;
    private ActionBarLayout layersActionBarLayout;
    public ActionBarLayout rightActionBarLayout;
    private RelativeLayout launchLayout;
    private FrameLayout shadowTablet;
    private SizeNotifierFrameLayout backgroundTablet;
    public FrameLayout frameLayout;
    private FireworksOverlay fireworksOverlay;
    private BottomSheetTabsOverlay bottomSheetTabsOverlay;
    public DrawerLayoutContainer drawerLayoutContainer;
    private PasscodeViewDialog passcodeDialog;
    private List<PasscodeView> overlayPasscodeViews = new ArrayList<>();
    private TermsOfServiceView termsOfServiceView;
    private BlockingUpdateView blockingUpdateView;
    public final ArrayList<Dialog> visibleDialogs = new ArrayList<>();
    private Dialog proxyErrorDialog;
    private SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow selectAnimatedEmojiDialog;
    private View rippleAbove;
    public Dialog getVisibleDialog() {
        for (int i = visibleDialogs.size() - 1; i >= 0; --i) {
            Dialog dialog = visibleDialogs.get(i);
            if (dialog.isShowing()) {
                return dialog;
            }
        }
        return null;
    }

    public FrameLayout getFrameLayout() {
        return frameLayout;
    }

    private Dialog localeDialog;
    private boolean loadingLocaleDialog;
    private HashMap<String, String> systemLocaleStrings;
    private HashMap<String, String> englishLocaleStrings;

    private Intent passcodeSaveIntent;
    private boolean passcodeSaveIntentIsNew;
    private boolean passcodeSaveIntentIsRestore;

    private boolean tabletFullSize;
    private boolean checkLayoutPending;

    private String loadingThemeFileName;
    private String loadingThemeWallpaperName;
    private TLGen_WallPaper_wallPaper loadingThemeWallpaper;
    private Theme.ThemeInfo loadingThemeInfo;
    private TLRPC.TL_theme loadingTheme;
    private boolean loadingThemeAccent;
    private AlertDialog loadingThemeProgressDialog;

    private boolean isNavigationBarColorFrozen = false;
    private List<Runnable> onUserLeaveHintListeners = new ArrayList();

    private boolean navigateToPremiumBot;
    public Runnable navigateToPremiumGiftCallback;

    private Runnable lockRunnable;

    private static final int PLAY_SERVICES_REQUEST_CHECK_SETTINGS = 140;
    public static final int SCREEN_CAPTURE_REQUEST_CODE = 520;
    public static final int WEBVIEW_SHARE_API_REQUEST_CODE = 521;

    public static final int BLUETOOTH_CONNECT_TYPE = 0;
    private SparseIntArray requestedPermissions = new SparseIntArray();
    private int requsetPermissionsPointer = 5934;
    public static boolean systemBlurEnabled;
    private Consumer<Boolean> blurListener = new Consumer<Boolean>() {
        @Override
        public void accept(Boolean aBoolean) {
            systemBlurEnabled = aBoolean;
        }
    };

    private FlagSecureReason flagSecureReason;
    private BroadcastReceiver debugThemeReceiver;
    private boolean debugInstantThemeSwitch;
    private WindowAnimatedInsetsProvider rootAnimatedInsetsListener;

    public static LaunchActivity instance;

    public boolean voipLaunchedInBackground;

    public WindowAnimatedInsetsProvider getRootAnimatedInsetsListener() {
        return rootAnimatedInsetsListener;
    }

    private FrameMetricsOverlayView frameMetricsOverlayView;
    // private RefreshRateController refreshRateController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isActive = true;
        activeInstanceCount++;
        if (BuildVars.DEBUG_VERSION) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(StrictMode.getVmPolicy())
                .detectLeakedClosableObjects()
                .penaltyLog()
                .build());
        }
        if (BuildConfig.DEBUG_PRIVATE_VERSION) {
            LeakDetector.getInstance().start();
        }

        instance = this;
        ApplicationLoader.postInitApplication();
        AndroidUtilities.checkDisplaySize(this, getResources().getConfiguration());
        currentAccount = UserConfig.selectedAccount;
        if (BuildVars.DEBUG_VERSION || BuildVars.DEBUG_PRIVATE_VERSION) {
            registerDebugThemeReceiver();
        }
        if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
            Intent intent = getIntent();
            boolean isProxy = false;
            if (intent != null && intent.getAction() != null) {
                if (Intent.ACTION_SEND.equals(intent.getAction()) || Intent.ACTION_SEND_MULTIPLE.equals(intent.getAction())) {
                    super.onCreate(savedInstanceState);
                    finish();
                    return;
                } else if (Intent.ACTION_VIEW.equals(intent.getAction())) {
                    Uri uri = intent.getData();
                    if (uri != null) {
                        String url = uri.toString().toLowerCase();
                        isProxy = url.startsWith("tg:proxy") || url.startsWith("tg://proxy")
                                || url.startsWith("tg:webproxy") || url.startsWith("tg://webproxy")
                                || url.startsWith("tg:socks") || url.startsWith("tg://socks");
                    }
                }
            }
        }
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setTheme(R.style.Theme_TMessages);
        try {
            setTaskDescription(new ActivityManager.TaskDescription(null, null, Theme.getColor(Theme.key_actionBarDefault) | 0xff000000));
        } catch (Throwable ignore) {

        }
        getWindow().setBackgroundDrawable(new ActivityWindowEmptyBackgroundDrawable());
        getWindow().setFormat(PixelFormat.OPAQUE);

        flagSecureReason = new FlagSecureReason(getWindow(), () -> SharedConfig.passcodeHash.length() > 0 && !SharedConfig.allowScreenCapture);
        flagSecureReason.attach();

        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 24) {
            AndroidUtilities.isInMultiwindow = isInMultiWindowMode();
        }
        Theme.createCommonChatResources();
        Theme.createDialogsResources(this);
        if (SharedConfig.passcodeHash.length() != 0 && SharedConfig.appLocked) {
            SharedConfig.lastPauseTime = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        AndroidUtilities.fillStatusBarHeight(this, false);
        actionBarLayout = new ActionBarLayout(this, true);

        frameLayout = new ActivityContentLayout(this);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        setContentView(frameLayout);
        rootAnimatedInsetsListener = new WindowAnimatedInsetsProvider(frameLayout);
        PipCoordinator.getInstance().onActivityCreate(this, createActivityVisibilityController(false));

        themeSwitchImageView = new ThemeRevealView(this);
        themeSwitchImageView.setVisibility(View.GONE);

        drawerLayoutContainer = new DrawerLayoutContainer(this);
        drawerLayoutContainer.setActionBarLayout(actionBarLayout);
        drawerLayoutContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            private boolean wasPortrait;

            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                boolean portrait = (b - t) > (r - l);
                if (portrait != wasPortrait) {
                    AndroidUtilities.runOnUIThread(() -> {
                        if (selectAnimatedEmojiDialog != null) {
                            selectAnimatedEmojiDialog.dismiss();
                            selectAnimatedEmojiDialog = null;
                        }
                    });
                    wasPortrait = portrait;
                }
            }
        });
        drawerLayoutContainer.setClipChildren(false);
        drawerLayoutContainer.setClipToPadding(false);

        frameLayout.addView(drawerLayoutContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        themeSwitchSunView = new ImageView(this) {
            @Override
            protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                invalidate();
            }
        };
        themeSwitchSunView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(themeSwitchSunView, LayoutHelper.createFrame(48, 48));
        themeSwitchSunView.setVisibility(View.GONE);
        frameLayout.addView(bottomSheetTabsOverlay = new BottomSheetTabsOverlay(this));
        frameLayout.addView(fireworksOverlay = new FireworksOverlay(this) {
            {
                setVisibility(GONE);
            }

            @Override
            public void start(boolean withStars) {
                setVisibility(VISIBLE);
                super.start(withStars);
            }

            @Override
            protected void onStop() {
                super.onStop();
                setVisibility(GONE);
            }
        });
        setupActionBarLayout();
        drawerLayoutContainer.setParentActionBarLayout(actionBarLayout);
        actionBarLayout.setDrawerLayoutContainer(drawerLayoutContainer);
        actionBarLayout.setFragmentStack(mainFragmentsStack);
        actionBarLayout.setFragmentStackChangedListener(() -> {
            checkSystemBarColors(true, false);
            if (getLastFragment() != null && getLastFragment().getLastStoryViewer() != null) {
                getLastFragment().getLastStoryViewer().updatePlayingMode();
            }
        });
        actionBarLayout.setDelegate(this);
        Theme.loadWallpaper(true);

        checkCurrentAccount();
        updateCurrentConnectionState(currentAccount);
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.closeOtherAppActivities, this);

        currentConnectionState = ConnectionsManager.getInstance(currentAccount).getConnectionState();

        if (globalObserversGroup != null) {
            globalObserversGroup.removeAllObservers();
            globalObserversGroup = null;
        }
        globalObserversGroup = NotificationCenter.getGlobalInstance()
            .createObserversGroup(this)
            .add(NotificationCenter.needShowAlert)
            .add(NotificationCenter.reloadInterface)
            .add(NotificationCenter.suggestedLangpack)
            .add(NotificationCenter.didSetNewTheme)
            .add(NotificationCenter.needSetDayNightTheme)
            .add(NotificationCenter.needCheckSystemBarColors)
            .add(NotificationCenter.closeOtherAppActivities)
            .add(NotificationCenter.didSetPasscode)
            .add(NotificationCenter.didSetNewWallpapper)
            .add(NotificationCenter.screenStateChanged)
            .add(NotificationCenter.showBulletin)
            .add(NotificationCenter.requestPermissions)
            .add(NotificationCenter.billingConfirmPurchaseError)
            .add(NotificationCenter.tlSchemeParseException)
            .add(NotificationCenter.memoryLeakFoundException);

        LiteMode.addOnPowerSaverAppliedListener(onPowerSaverCallback = this::onPowerSaver);
        if (actionBarLayout.getFragmentStack().isEmpty() && (layersActionBarLayout == null || layersActionBarLayout.getFragmentStack().isEmpty())) {
            if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
                actionBarLayout.addFragmentToStack(getClientNotActivatedFragment());
            } else {
                MainTabsActivity mainTabsActivity = new MainTabsActivity();
                actionBarLayout.addFragmentToStack(mainTabsActivity);
            }

            try {
                if (savedInstanceState != null) {
                    String fragmentName = savedInstanceState.getString("fragment");
                    if (fragmentName != null) {
                        Bundle args = savedInstanceState.getBundle("args");
                        switch (fragmentName) {
                            case "chat":
                                if (args != null) {
                                    ChatActivity chat = new ChatActivity(args);
                                    long topicId = savedInstanceState.getLong("topic_id");
                                    long chatId = args.getLong("chat_id");
                                    if (topicId != 0 && chatId != 0) {
                                        TLGen_Chat currentChat = MessagesController.getInstance(currentAccount).getChat(chatId);
                                        if (ChatObject.isForum(currentChat) && !ChatObject.areTabsEnabled(currentChat) && !ChatObject.isSidebarEnabled(currentChat)) {
                                            Bundle topicsArgs = new Bundle();
                                            topicsArgs.putLong("chat_id", chatId);
                                            BaseFragment topicsOrChat = TopicsFragment.getTopicsOrChat(this, topicsArgs);
                                            if (topicsOrChat instanceof TopicsFragment) {
                                                actionBarLayout.addFragmentToStack(topicsOrChat);
                                            }
                                        }
                                        ForumUtilities.applyTopic(chat, MessagesStorage.TopicKey.of(-chatId, topicId));
                                    }
                                    if (actionBarLayout.addFragmentToStack(chat)) {
                                        chat.restoreSelfArgs(savedInstanceState);
                                    }
                                }
                                break;
                            case "settings": {
                                args.putLong("user_id", UserConfig.getInstance(currentAccount).clientUserId);
                                ProfileActivity settings = new ProfileActivity(args);
                                actionBarLayout.addFragmentToStack(settings);
                                settings.restoreSelfArgs(savedInstanceState);
                                break;
                            }
                            case "settings2": {
                                actionBarLayout.addFragmentToStack(new SettingsActivity());
                                break;
                            }
                            case "group":
                                if (args != null) {
                                    GroupCreateFinalActivity group = new GroupCreateFinalActivity(args);
                                    if (actionBarLayout.addFragmentToStack(group)) {
                                        group.restoreSelfArgs(savedInstanceState);
                                    }
                                }
                                break;
                            case "channel":
                                if (args != null) {
                                    ChannelCreateActivity channel = new ChannelCreateActivity(args);
                                    if (actionBarLayout.addFragmentToStack(channel)) {
                                        channel.restoreSelfArgs(savedInstanceState);
                                    }
                                }
                                break;
                            case "chat_profile":
                                if (args != null) {
                                    ProfileActivity profile = new ProfileActivity(args);
                                    if (actionBarLayout.addFragmentToStack(profile)) {
                                        profile.restoreSelfArgs(savedInstanceState);
                                    }
                                }
                                break;
                            case "wallpapers": {
                                WallpapersListActivity settings = new WallpapersListActivity(WallpapersListActivity.TYPE_ALL);
                                actionBarLayout.addFragmentToStack(settings);
                                settings.restoreSelfArgs(savedInstanceState);
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                FileLog.e(e);
            }
        }
        checkLayout();
        checkSystemBarColors();
        handleIntent(getIntent(), false, savedInstanceState != null, false, null, true, true);
        try {
            String os1 = Build.DISPLAY;
            String os2 = Build.USER;
            if (os1 != null) {
                os1 = os1.toLowerCase();
            } else {
                os1 = "";
            }
            if (os2 != null) {
                os2 = os1.toLowerCase();
            } else {
                os2 = "";
            }
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("OS name " + os1 + " " + os2);
            }
            if ((os1.contains("flyme") || os2.contains("flyme")) && Build.VERSION.SDK_INT <= 24) {
                AndroidUtilities.incorrectDisplaySizeFix = true;
                final View view = getWindow().getDecorView().getRootView();
                view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener = () -> {
                    int height = view.getMeasuredHeight();
                    FileLog.d("height = " + height + " displayHeight = " + AndroidUtilities.displaySize.y);
                    height -= AndroidUtilities.navigationBarHeight;
                    height -= AndroidUtilities.statusBarHeight;
                    if (height > dp(100) && height < AndroidUtilities.displaySize.y && height + dp(100) > AndroidUtilities.displaySize.y) {
                        AndroidUtilities.displaySize.y = height;
                        if (BuildVars.LOGS_ENABLED) {
                            FileLog.d("fix display size y to " + AndroidUtilities.displaySize.y);
                        }
                    }
                });
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        MediaController.getInstance().setBaseActivity(this, true);
        ApplicationLoader.startAppCenter(this);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            FingerprintController.checkKeyReady();
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
            if (am.isBackgroundRestricted() && System.currentTimeMillis() - SharedConfig.BackgroundActivityPrefs.getLastCheckedBackgroundActivity() >= 86400000L && SharedConfig.BackgroundActivityPrefs.getDismissedCount() < 3) {
                AlertsCreator.createBackgroundActivityDialog(this).show();
                SharedConfig.BackgroundActivityPrefs.setLastCheckedBackgroundActivity(System.currentTimeMillis());
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                        @Override
                        public void onViewAttachedToWindow(View v) {
                            getWindowManager().addCrossWindowBlurEnabledListener(blurListener);
                        }

                        @Override
                        public void onViewDetachedFromWindow(View v) {
                            getWindowManager().removeCrossWindowBlurEnabledListener(blurListener);
                        }
                    });
        }

        Bulletin.addDelegate(frameLayout, new Bulletin.Delegate() {
            @Override
            public int getBottomOffset(int tag) {
                return AndroidUtilities.navigationBarHeight + dp(16);
            }
        });

        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);

        AndroidUtilities.enableEdgeToEdge(this);

        BackupAgent.requestBackup();

        RestrictedLanguagesSelectActivity.checkRestrictedLanguages(false);
        if (Build.VERSION.SDK_INT >= 34) {
            if (onBackAnimationCallback == null) {
                onBackAnimationCallback =  new OnBackAnimationCallback() {
                    private AnimationNotificationsLocker locker = new AnimationNotificationsLocker();
                    private boolean locked;

                    private boolean started = false;
                    private boolean invoked = false;

                    @Override
                    public void onBackInvoked() {
                        invoked = true;
                        if (locked) {
                            locker.unlock();
                            locked = false;
                        }

                        if (AndroidUtilities.isTablet()) {
                            onBackPressed();
                            return;
                        }
                        if (!onBackPressed(true))
                            return;
                        if (actionBarLayout != null) {
                            actionBarLayout.onBackInvoked();
                        } else {
                            onBackPressed();
                        }
                    }

                    @Override
                    public void onBackStarted(@NonNull BackEvent backEvent) {
                        started = true;
                        invoked = false;
                        predictiveBackStarted = false;
                    }

                    private void onBackStartedInternal(BackEvent backEvent) {
                        if (AndroidUtilities.isTablet()) return;
                        if (!onBackPressed(false)) return;
                        if (actionBarLayout != null) {
                            boolean started = actionBarLayout.onBackStarted(backEvent.getTouchX(), backEvent.getTouchY());
                            if (started && !locked) {
                                locker.lock();
                                locked = true;
                            }
                        }
                    }

                    private static final float LAZY_START = 0.015f;
                    private boolean predictiveBackStarted;
                    private boolean predictiveBackInvoked;

                    @Override
                    public void onBackProgressed(@NonNull BackEvent backEvent) {
                        if (started && invoked) return;

                        final float progress = backEvent.getProgress();
                        if (!predictiveBackStarted && progress > LAZY_START) {
                            predictiveBackStarted = true;
                            onBackStartedInternal(backEvent);
                        }

                        final float fixedProgress = Math.max(0, progress - LAZY_START) / (1 - LAZY_START);

                        if (AndroidUtilities.isTablet()) return;
                        if (actionBarLayout != null) {
                            actionBarLayout.onBackProgress(fixedProgress);
                        }
                    }

                    @Override
                    public void onBackCancelled() {
                        started = false;
                        invoked = false;
                        if (locked) {
                            locker.unlock();
                            locked = false;
                        }

                        if (AndroidUtilities.isTablet()) return;
                        if (actionBarLayout != null) {
                            actionBarLayout.onBackCancelled();
                        }
                    }
                };
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                (OnBackAnimationCallback) onBackAnimationCallback
            );
        } else if (Build.VERSION.SDK_INT >= 33) {
            if (onBackInvokedCallback == null) {
                onBackInvokedCallback = new OnBackInvokedCallback() {
                    @Override
                    public void onBackInvoked() {
                        if (AndroidUtilities.isTablet()) {
                            onBackPressed();
                            return;
                        }
                        if (!onBackPressed(true))
                            return;
                        if (actionBarLayout != null) {
                            actionBarLayout.onBackInvoked();
                        } else {
                            onBackPressed();
                        }
                    }
                };
            }
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                (OnBackInvokedCallback) onBackInvokedCallback
            );
        }

        //if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        //    refreshRateController = new RefreshRateController(this);
        //}
        checkFrameMetrics();
    }

    public void checkFrameMetrics() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            if (frameMetricsOverlayView == null && SharedConfig.frameMetricsEnabled) {
                frameMetricsOverlayView = FrameMetricsOverlayView.attachToActivityCorner(this,
                        Gravity.CENTER_VERTICAL | Gravity.START, 12, frameLayout);
            }
            if (frameMetricsOverlayView != null && !SharedConfig.frameMetricsEnabled) {
                frameMetricsOverlayView.detach();
                frameMetricsOverlayView = null;
            }
        }
    }

    private Object onBackAnimationCallback;
    private Object onBackInvokedCallback;

    public static void showAttachMenuBot(LaunchActivity launchActivity, int currentAccount, TLGen_AttachMenuBot_attachMenuBot attachMenuBot, String startApp, boolean sidemenu) {
        BaseFragment lastFragment = getLastFragment();
        if (lastFragment == null) return;
        WebViewRequestProps props = WebViewRequestProps.of(currentAccount, attachMenuBot.bot_id, attachMenuBot.bot_id, attachMenuBot.short_name, null, BotWebViewAttachedSheet.TYPE_SIMPLE_WEB_VIEW_BUTTON, 0, 0L, false, null, false, startApp, null, BotWebViewSheet.FLAG_FROM_SIDE_MENU, false, false);
        if (launchActivity.getBottomSheetTabs() != null && launchActivity.getBottomSheetTabs().tryReopenTab(props) != null) {
            return;
        }
        TLGen_User bot = MessagesController.getInstance(currentAccount).getUser(attachMenuBot.bot_id);
        final String restriction_reason = bot == null ? null : MessagesController.getInstance(currentAccount).getRestrictionReason(bot.restriction_reason);
        if (!TextUtils.isEmpty(restriction_reason)) {
            MessagesController.getInstance(currentAccount).showCantOpenAlert(lastFragment, restriction_reason);
            return;
        }

        BotWebViewSheet webViewSheet = new BotWebViewSheet(launchActivity, lastFragment.getResourceProvider());
        webViewSheet.setNeedsContext(false);
        webViewSheet.setDefaultFullsize(sidemenu);
        webViewSheet.setParentActivity(launchActivity);
        webViewSheet.requestWebView(lastFragment, props);
        webViewSheet.show();
    }

    @Override
    public void onThemeProgress(float progress) {
        if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            ArticleViewer.getInstance().updateThemeColors(progress);
        }
        if (PhotoViewer.hasInstance()) {
            PhotoViewer.getInstance().updateColors();
        }
    }

    private void setupActionBarLayout() {
        int i = drawerLayoutContainer.indexOfChild(launchLayout) != -1 ? drawerLayoutContainer.indexOfChild(launchLayout) : drawerLayoutContainer.indexOfChild(actionBarLayout.getView());
        if (i != -1) {
            drawerLayoutContainer.removeViewAt(i);
        }
        if (AndroidUtilities.isTablet()) {
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

            launchLayout = new RelativeLayout(this) {
                private Insets insets = Insets.NONE;

                {
                    ViewCompat.setOnApplyWindowInsetsListener(this, (v, i) -> {
                        final Insets newInsets = AndroidUtilities.getDefaultWindowInsets(i, false);
                        if (!insets.equals(newInsets)) {
                            insets = newInsets;
                            requestLayout();
                        }

                        for (int a = 0, N = getChildCount(); a < N; a++) {
                            final View child = getChildAt(a);
                            ViewCompat.dispatchApplyWindowInsets(child, i);
                        }

                        return i;
                    });
                }

                private boolean inLayout;
                @Override
                public void requestLayout() {
                    if (inLayout) return;
                    super.requestLayout();
                }
                @Override
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    inLayout = true;
                    final int width = MeasureSpec.getSize(widthMeasureSpec);
                    final int height = MeasureSpec.getSize(heightMeasureSpec);
                    setMeasuredDimension(width, height);

                    // fragments are distributed between stacks only in checkLayout(), so follow its decision
                    // and re-run it if the split condition changed without a configuration change (e.g. on folds)
                    if (isTabletSplitMode() == tabletFullSize && !checkLayoutPending) {
                        checkLayoutPending = true;
                        AndroidUtilities.runOnUIThread(() -> {
                            checkLayoutPending = false;
                            final boolean wasFullSize = tabletFullSize;
                            checkLayout();
                            if (wasFullSize != tabletFullSize) {
                                requestLayout();
                            }
                        });
                    }
                    if (!tabletFullSize) {
                        final int leftWidth = AndroidUtilities.getTabletLeftFragmentSize(width, insets.left, insets.right);
                        actionBarLayout.getView().measure(MeasureSpec.makeMeasureSpec(leftWidth, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
                        rightActionBarLayout.getView().measure(MeasureSpec.makeMeasureSpec(width - leftWidth, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
                    } else {
                        actionBarLayout.getView().measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
                    }
                    backgroundTablet.measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
                    shadowTablet.measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
                    layersActionBarLayout.getView().measure(
                        MeasureSpec.makeMeasureSpec(Math.min(dp(500), width - dp(16)), MeasureSpec.EXACTLY),
                        MeasureSpec.makeMeasureSpec(height - insets.top - insets.bottom - dp(16), MeasureSpec.EXACTLY)
                    );

                    inLayout = false;
                }

                @Override
                protected void onLayout(boolean changed, int l, int t, int r, int b) {
                    final int width = getMeasuredWidth();
                    final int height = getMeasuredHeight();
                    if (!tabletFullSize) {
                        final int leftWidth = AndroidUtilities.getTabletLeftFragmentSize(width, insets.left, insets.right);
                        actionBarLayout.getView().layout(0, 0, actionBarLayout.getView().getMeasuredWidth(), actionBarLayout.getView().getMeasuredHeight());
                        rightActionBarLayout.getView().layout(leftWidth, 0, leftWidth + rightActionBarLayout.getView().getMeasuredWidth(), rightActionBarLayout.getView().getMeasuredHeight());
                    } else {
                        actionBarLayout.getView().layout(0, 0, actionBarLayout.getView().getMeasuredWidth(), actionBarLayout.getView().getMeasuredHeight());
                    }
                    final int x = (width - layersActionBarLayout.getView().getMeasuredWidth()) / 2;
                    final int y = insets.top + dp(8);
                    layersActionBarLayout.getView().layout(x, y, x + layersActionBarLayout.getView().getMeasuredWidth(), y + layersActionBarLayout.getView().getMeasuredHeight());
                    backgroundTablet.layout(0, 0, backgroundTablet.getMeasuredWidth(), backgroundTablet.getMeasuredHeight());
                    shadowTablet.layout(0, 0, shadowTablet.getMeasuredWidth(), shadowTablet.getMeasuredHeight());
                }

                @Override
                protected void dispatchDraw(Canvas canvas) {
                    if (layersActionBarLayout != null) {
                        layersActionBarLayout.parentDraw(this, canvas);
                    }
                    super.dispatchDraw(canvas);
                }
            };
            if (i != -1) {
                drawerLayoutContainer.addView(launchLayout, i, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
            } else {
                drawerLayoutContainer.addView(launchLayout, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
            }

            backgroundTablet = new SizeNotifierFrameLayout(this) {
                @Override
                protected boolean isActionBarVisible() {
                    return false;
                }

                // compact mode chats have a plain background, so does the empty tablet pane
                private ColorDrawable compactBackground;

                @Override
                protected Drawable getNewDrawable() {
                    if (SharedConfig.compactMode) {
                        final int color = Theme.getColor(Theme.key_chat_compact_background);
                        if (compactBackground == null || compactBackground.getColor() != color) {
                            compactBackground = new ColorDrawable(color);
                        }
                        return compactBackground;
                    }
                    return super.getNewDrawable();
                }

                @Override
                protected boolean getNewDrawableMotion() {
                    return !SharedConfig.compactMode && super.getNewDrawableMotion();
                }
            };
            backgroundTablet.setOccupyStatusBar(false);
            backgroundTablet.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());
            launchLayout.addView(backgroundTablet, LayoutHelper.createRelative(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

            ViewGroup parent = (ViewGroup) actionBarLayout.getView().getParent();
            if (parent != null) {
                parent.removeView(actionBarLayout.getView());
            }
            launchLayout.addView(actionBarLayout.getView());

            rightActionBarLayout = new ActionBarLayout(this, false);
            rightActionBarLayout.setIsRightLayout();
            rightActionBarLayout.setFragmentStack(rightFragmentsStack);
            rightActionBarLayout.setDelegate(this);
            launchLayout.addView(rightActionBarLayout.getView());

            shadowTablet = new FrameLayout(this);
            shadowTablet.setVisibility(layerFragmentsStack.isEmpty() ? View.GONE : View.VISIBLE);
            shadowTablet.setBackgroundColor(0x3f000000);
            launchLayout.addView(shadowTablet);
            shadowTablet.setOnTouchListener((v, event) -> {
                if (!actionBarLayout.getFragmentStack().isEmpty() && event.getAction() == MotionEvent.ACTION_UP) {
                    float x = event.getX();
                    float y = event.getY();
                    int[] location = new int[2];
                    layersActionBarLayout.getView().getLocationOnScreen(location);
                    int viewX = location[0];
                    int viewY = location[1];

                    if (layersActionBarLayout.checkTransitionAnimation() || x > viewX && x < viewX + layersActionBarLayout.getView().getWidth() && y > viewY && y < viewY + layersActionBarLayout.getView().getHeight()) {
                        return false;
                    } else {
                        if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                            for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                                layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                                a--;
                            }
                            layersActionBarLayout.closeLastFragment(true);
                        }
                        return true;
                    }
                }
                return false;
            });

            shadowTablet.setOnClickListener(v -> {

            });

            layersActionBarLayout = new ActionBarLayout(this, false);
            layersActionBarLayout.setIsLayersLayout();
            layersActionBarLayout.setRemoveActionBarExtraHeight(true);
            layersActionBarLayout.setBackgroundView(shadowTablet);
            layersActionBarLayout.setUseAlphaAnimations(true);
            layersActionBarLayout.setFragmentStack(layerFragmentsStack);
            layersActionBarLayout.setDelegate(this);
            layersActionBarLayout.setDrawerLayoutContainer(drawerLayoutContainer);

            final View layersView = layersActionBarLayout.getView();
            layersView.setVisibility(layerFragmentsStack.isEmpty() ? View.GONE : View.VISIBLE);
            launchLayout.addView(layersView);
        } else {
            ViewGroup parent = (ViewGroup) actionBarLayout.getView().getParent();
            if (parent != null) {
                parent.removeView(actionBarLayout.getView());
            }

            actionBarLayout.setFragmentStack(mainFragmentsStack);
            if (i != -1) {
                drawerLayoutContainer.addView(actionBarLayout.getView(), i, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            } else {
                drawerLayoutContainer.addView(actionBarLayout.getView(), new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            }
        }
        FloatingDebugController.setActive(this, SharedConfig.isFloatingDebugActive, false);
    }

    private BaseFragment getClientNotActivatedFragment() {
        if (LoginActivity.loadCurrentState(false, currentAccount).getInt("currentViewNum", 0) != 0) {
            return new LoginActivity();
        }
        return new IntroActivity();
    }

    public FireworksOverlay getFireworksOverlay() {
        return fireworksOverlay;
    }

    public BottomSheetTabsOverlay getBottomSheetTabsOverlay() {
        return bottomSheetTabsOverlay;
    }

    private void checkSystemBarColors() {
        checkSystemBarColors(false, true, !isNavigationBarColorFrozen);
    }

    private void checkSystemBarColors(boolean useCurrentFragment) {
        checkSystemBarColors(useCurrentFragment, true, !isNavigationBarColorFrozen);
    }

    private void checkSystemBarColors(boolean checkStatusBar, boolean checkNavigationBar) {
        checkSystemBarColors(false, checkStatusBar, checkNavigationBar);
    }

    public void checkSystemBarColors(boolean useCurrentFragment, boolean checkStatusBar, boolean checkNavigationBar) {
        BaseFragment currentFragment = !mainFragmentsStack.isEmpty() ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null;
        if (currentFragment != null && (currentFragment.isRemovingFromStack() || currentFragment.isInPreviewMode())) {
            currentFragment = mainFragmentsStack.size() > 1 ? mainFragmentsStack.get(mainFragmentsStack.size() - 2) : null;
        }
        boolean forceLightStatusBar = currentFragment != null && currentFragment.hasForceLightStatusBar();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkStatusBar) {
                boolean enable;
                if (currentFragment != null) {
                    enable = currentFragment.isLightStatusBar();
                    if (currentFragment.getParentLayout() instanceof ActionBarLayout) {
                        ActionBarLayout actionBarLayout1 = (ActionBarLayout) currentFragment.getParentLayout();
                        if (actionBarLayout1.getSheetFragment(false) != null && actionBarLayout1.getSheetFragment(false).getLastSheet() != null) {
//                            BaseFragment sheetFragment = actionBarLayout1.getSheetFragment(false);
                            BaseFragment.AttachedSheet sheet = actionBarLayout1.getSheetFragment(false).getLastSheet();
                            if (sheet.isShown()) {
                                enable = sheet.isAttachedLightStatusBar();
                            }
                        } else if (currentFragment.sheetsStack != null && !currentFragment.sheetsStack.isEmpty()) {
                            BaseFragment.AttachedSheet sheet = currentFragment.sheetsStack.get(currentFragment.sheetsStack.size() - 1);
                            if (sheet.isShown()) {
                                enable = sheet.isAttachedLightStatusBar();
                            }
                        }
                    }
                } else {
                    int color = Theme.getColor(Theme.key_actionBarDefault, null, true);
                    enable = ColorUtils.calculateLuminance(color) > 0.7f;
                }
                AndroidUtilities.setLightStatusBar(this, enable);
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && checkNavigationBar && (!useCurrentFragment || currentFragment == null || !currentFragment.isInPreviewMode())) {
                int color = currentFragment != null && useCurrentFragment ? currentFragment.getNavigationBarColor() : Theme.getColor(Theme.key_windowBackgroundGray, null, true);

                int mode = 0; // 0 - default, 1 - light, 2 - dark
                if (currentFragment instanceof ChatActivity) {
                    ChatActivity chatActivity = (ChatActivity) currentFragment;
                    mode = chatActivity.isShouldHaveLightNavigationBarIcons() ? 2 : 1;
                }

                if (getBottomSheetTabs() != null && getBottomSheetTabs().getHeight(false) > 0) {
                    mode = 0;
                }

                if (actionBarLayout.getSheetFragment(false) != null) {
                    BaseFragment sheetFragment = actionBarLayout.getSheetFragment(false);
                    if (sheetFragment.sheetsStack != null) {
                        for (int i = 0; i < sheetFragment.sheetsStack.size(); ++i) {
                            BaseFragment.AttachedSheet sheet = sheetFragment.sheetsStack.get(i);
                            if (sheet.attachedToParent()) {
                                color = sheet.getNavigationBarColor(color);
                                mode = 0;
                            }
                        }
                    }
                }
                for (BotWebViewSheet sheet : BotWebViewSheet.activeSheets) {
                    color = sheet.getNavigationBarColor(color);
                    mode = 0;
                }
                setNavigationBarColor(color);
                AndroidUtilities.setLightNavigationBar(this, mode == 0 && AndroidUtilities.computePerceivedBrightness(color) >= .721f || mode == 1);
            }
        }
        if (checkStatusBar) {
            getWindow().setStatusBarColor(0);
        }
    }

    public FrameLayout getMainContainerFrameLayout() {
        return frameLayout;
    }

    public static MainTabsActivity L(Void value) {
        return new MainTabsActivity();
    }

    public static boolean L2() {
        return SharedConfig.passcodeHash.length() > 0 && !SharedConfig.allowScreenCapture;
    }

    private boolean switchingAccount;
    public void switchToAccount(int account, boolean removeAll) {
        switchToAccount(account, removeAll, obj -> new MainTabsActivity());
    }

    public void switchToAccount(int account, boolean removeAll, GenericProvider<Void, MainTabsActivity> dialogsActivityProvider) {
        if (account == UserConfig.selectedAccount || !UserConfig.isValidAccount(account)) {
            return;
        }
        switchingAccount = true;

        ConnectionsManager.getInstance(currentAccount).setAppPaused(true, false);
        UserConfig.selectedAccount = account;
        UserConfig.getInstance(0).saveConfig(false);

        checkCurrentAccount();
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.activeAccountChanged, account);
        if (AndroidUtilities.isTablet()) {
            layersActionBarLayout.removeAllFragments();
            rightActionBarLayout.removeAllFragments();
            if (!tabletFullSize) {
                if (rightActionBarLayout.getFragmentStack().isEmpty()) {
                    backgroundTablet.setVisibility(View.VISIBLE);
                }
                rightActionBarLayout.getView().setVisibility(View.GONE);
            }
            layersActionBarLayout.getView().setVisibility(View.GONE);
        }
        if (removeAll) {
            actionBarLayout.removeAllFragments();
        } else {
            actionBarLayout.removeFragmentFromStack(0);
        }
        MainTabsActivity mainTabsActivity = dialogsActivityProvider.provide(null);
        actionBarLayout.addFragmentToStack(mainTabsActivity, INavigationLayout.FORCE_ATTACH_VIEW_AS_FIRST);
        actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
        if (AndroidUtilities.isTablet()) {
            layersActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
            rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
        }
        if (!ApplicationLoader.mainInterfacePaused) {
            ConnectionsManager.getInstance(currentAccount).setAppPaused(false, false);
        }
        if (UserConfig.getInstance(account).unacceptedTermsOfService != null) {
            showTosActivity(account, UserConfig.getInstance(account).unacceptedTermsOfService);
        }
        updateCurrentConnectionState(currentAccount);

        switchingAccount = false;
    }

    private void switchToAvailableAccountOrLogout() {
        int account = -1;
        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
            if (UserConfig.getInstance(a).isClientActivated()) {
                account = a;
                break;
            }
        }
        if (termsOfServiceView != null) {
            termsOfServiceView.setVisibility(View.GONE);
        }
        if (account != -1) {
            switchToAccount(account, true);
        } else {
            RestrictedLanguagesSelectActivity.checkRestrictedLanguages(true);
            clearFragments();
            actionBarLayout.rebuildLogout();
            if (AndroidUtilities.isTablet()) {
                layersActionBarLayout.rebuildLogout();
                rightActionBarLayout.rebuildLogout();
            }
            presentFragment(new IntroActivity().setOnLogout());
        }
    }

    public void clearFragments() {
        for (BaseFragment fragment : mainFragmentsStack) {
            fragment.onFragmentDestroy();
        }
        mainFragmentsStack.clear();
        if (AndroidUtilities.isTablet()) {
            for (BaseFragment fragment : layerFragmentsStack) {
                fragment.onFragmentDestroy();
            }
            layerFragmentsStack.clear();
            for (BaseFragment fragment : rightFragmentsStack) {
                fragment.onFragmentDestroy();
            }
            rightFragmentsStack.clear();
        }
    }

    public int getMainFragmentsCount() {
        return mainFragmentsStack.size();
    }

    private NotificationCenter.ObserversGroup observersGroup;
    private NotificationCenter.ObserversGroup globalObserversGroup;

    private void checkCurrentAccount() {
        if (currentAccount == UserConfig.selectedAccount && observersGroup != null) {
            return;
        }

        if (observersGroup != null) {
            observersGroup.removeAllObservers();
            observersGroup = null;
        }

        currentAccount = UserConfig.selectedAccount;
        observersGroup = NotificationCenter.getInstance(currentAccount)
            .createObserversGroup(this)
            .add(NotificationCenter.openBoostForUsersDialog)
            .add(NotificationCenter.appDidLogout)
            .add(NotificationCenter.mainUserInfoChanged)
            .add(NotificationCenter.attachMenuBotsDidLoad)
            .add(NotificationCenter.didUpdateConnectionState)
            .add(NotificationCenter.needShowAlert)
            .add(NotificationCenter.wasUnableToFindCurrentLocation)
            .add(NotificationCenter.openArticle)
            .add(NotificationCenter.hasNewContactsToImport)
            .add(NotificationCenter.needShowPlayServicesAlert)
            .add(NotificationCenter.fileLoaded)
            .add(NotificationCenter.fileLoadFailed)
            .add(NotificationCenter.historyImportProgressChanged)
            .add(NotificationCenter.groupCallUpdated)
            .add(NotificationCenter.stickersImportComplete)
            .add(NotificationCenter.currentUserShowLimitReachedDialog)
            .add(NotificationCenter.currentUserPremiumStatusChanged)
            .add(NotificationCenter.chatSwitchedForum)
            .add(NotificationCenter.guardBotDecisionResult);
    }

    private boolean isTabletSplitMode() {
        return !AndroidUtilities.isInMultiwindow && (!AndroidUtilities.isSmallTablet() || getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE);
    }

    private void checkLayout() {
        if (!AndroidUtilities.isTablet() || rightActionBarLayout == null || AndroidUtilities.getWasTablet() != null && AndroidUtilities.getWasTablet() != AndroidUtilities.isTabletForce()) {
            return;
        }

        if (isTabletSplitMode()) {
            tabletFullSize = false;
            List<BaseFragment> fragmentStack = actionBarLayout.getFragmentStack();
            if (fragmentStack.size() >= 2) {
                for (int a = 1; a < fragmentStack.size(); a++) {
                    BaseFragment chatFragment = fragmentStack.get(a);
                    if (chatFragment instanceof ChatActivity) {
                        ((ChatActivity) chatFragment).setIgnoreAttachOnPause(true);
                        ((ChatActivity) chatFragment).setKeepVoiceRecordingOnPause(true);
                    }
                    chatFragment.onPause();
                    chatFragment.onFragmentDestroy();
                    chatFragment.setParentLayout(null);
                    fragmentStack.remove(chatFragment);
                    rightActionBarLayout.addFragmentToStack(chatFragment);
                    a--;
                }
                if (passcodeDialog == null || passcodeDialog.passcodeView.getVisibility() != View.VISIBLE) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
            }
            rightActionBarLayout.getView().setVisibility(rightActionBarLayout.getFragmentStack().isEmpty() ? View.GONE : View.VISIBLE);
            backgroundTablet.setVisibility(rightActionBarLayout.getFragmentStack().isEmpty() ? View.VISIBLE : View.GONE);
        } else {
            tabletFullSize = true;
            List<BaseFragment> fragmentStack = rightActionBarLayout.getFragmentStack();
            if (!fragmentStack.isEmpty()) {
                for (int a = 0; a < fragmentStack.size(); a++) {
                    BaseFragment chatFragment = fragmentStack.get(a);
                    if (chatFragment instanceof ChatActivity) {
                        ((ChatActivity) chatFragment).setIgnoreAttachOnPause(true);
                        ((ChatActivity) chatFragment).setKeepVoiceRecordingOnPause(true);
                    }
                    chatFragment.onPause();
                    chatFragment.onFragmentDestroy();
                    chatFragment.setParentLayout(null);
                    fragmentStack.remove(chatFragment);
                    actionBarLayout.addFragmentToStack(chatFragment);
                    a--;
                }
                if (passcodeDialog == null || passcodeDialog.passcodeView.getVisibility() != View.VISIBLE) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
            }
            rightActionBarLayout.getView().setVisibility(View.GONE);
            backgroundTablet.setVisibility(!actionBarLayout.getFragmentStack().isEmpty() ? View.GONE : View.VISIBLE);
        }
    }

    private void showUpdateActivity(int account, TLGen_help_AppUpdate_appUpdate update, boolean check) {
        if (blockingUpdateView == null) {
            blockingUpdateView = new BlockingUpdateView(LaunchActivity.this);
            drawerLayoutContainer.addView(blockingUpdateView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
        }
        blockingUpdateView.show(account, update, check);
    }

    private void showTosActivity(int account, TLGen_help_TermsOfService tos) {
        if (termsOfServiceView == null) {
            termsOfServiceView = new TermsOfServiceView(this);
            termsOfServiceView.setAlpha(0f);
            drawerLayoutContainer.addView(termsOfServiceView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
            termsOfServiceView.setDelegate(new TermsOfServiceView.TermsOfServiceViewDelegate() {
                @Override
                public void onAcceptTerms(int account) {
                    UserConfig.getInstance(account).unacceptedTermsOfService = null;
                    UserConfig.getInstance(account).saveConfig(false);
                    if (!mainFragmentsStack.isEmpty()) {
                        mainFragmentsStack.get(mainFragmentsStack.size() - 1).onResume();
                    }
                    termsOfServiceView.animate()
                            .alpha(0f)
                            .setDuration(150)
                            .setInterpolator(AndroidUtilities.accelerateInterpolator)
                            .withEndAction(() -> termsOfServiceView.setVisibility(View.GONE))
                            .start();
                }

                @Override
                public void onDeclineTerms(int account) {
                    termsOfServiceView.setVisibility(View.GONE);
                }
            });
        }
        TLGen_help_TermsOfService currentTos = UserConfig.getInstance(account).unacceptedTermsOfService;
        if (currentTos != tos && (currentTos == null || !currentTos.id.data.equals(tos.id.data))) {
            UserConfig.getInstance(account).unacceptedTermsOfService = tos;
            UserConfig.getInstance(account).saveConfig(false);
        }
        termsOfServiceView.show(account, tos);
        termsOfServiceView.animate().alpha(1f).setDuration(150).setInterpolator(AndroidUtilities.decelerateInterpolator).setListener(null).start();
    }

    public void showPasscodeActivity(boolean fingerprint, boolean animated, int x, int y, Runnable onShow, Runnable onStart) {
        if (drawerLayoutContainer == null || isFinishing()) {
            return;
        }
        if (passcodeDialog == null) {
            passcodeDialog = new PasscodeViewDialog(this);
        }
        if (selectAnimatedEmojiDialog != null) {
            selectAnimatedEmojiDialog.dismiss();
            selectAnimatedEmojiDialog = null;
        }
        SharedConfig.appLocked = true;
        if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
            SecretMediaViewer.getInstance().closePhoto(false, false);
        } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().closePhoto(false, true);
        } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            ArticleViewer.getInstance().close(false, true);
        }
        StoryRecorder.destroyInstance();
        MessageObject messageObject = MediaController.getInstance().getPlayingMessageObject();
        if (messageObject != null && messageObject.isRoundVideo()) {
            MediaController.getInstance().cleanupPlayer(true, true);
        }
        passcodeDialog.show();
        passcodeDialog.passcodeView.onShow(overlayPasscodeViews.isEmpty() && fingerprint, animated, x, y, () -> {
            actionBarLayout.getView().setVisibility(View.INVISIBLE);
            if (AndroidUtilities.isTablet()) {
                if (layersActionBarLayout != null && layersActionBarLayout.getView() != null && layersActionBarLayout.getView().getVisibility() == View.VISIBLE) {
                    layersActionBarLayout.getView().setVisibility(View.INVISIBLE);
                }
                if (rightActionBarLayout != null && rightActionBarLayout.getView() != null) {
                    rightActionBarLayout.getView().setVisibility(View.INVISIBLE);
                }
            }
            if (onShow != null) {
                onShow.run();
            }
        }, onStart);
        for (int i = 0; i < overlayPasscodeViews.size(); i++) {
            PasscodeView overlay = overlayPasscodeViews.get(i);
            overlay.onShow(fingerprint && i == overlayPasscodeViews.size() - 1, animated, x, y, null, null);
        }
        SharedConfig.isWaitingForPasscodeEnter = true;
        PasscodeView.PasscodeViewDelegate delegate = view -> {
            SharedConfig.isWaitingForPasscodeEnter = false;
            if (passcodeSaveIntent != null) {
                handleIntent(passcodeSaveIntent, passcodeSaveIntentIsNew, passcodeSaveIntentIsRestore, true, null, false, true);
                passcodeSaveIntent = null;
            }
            actionBarLayout.getView().setVisibility(View.VISIBLE);
            actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
            actionBarLayout.updateTitleOverlay();
            if (AndroidUtilities.isTablet()) {
                // the tablet layouts may be missing while the tablet mode has just changed (fold / unfold)
                if (layersActionBarLayout != null) {
                    layersActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    if (layersActionBarLayout.getView().getVisibility() == View.INVISIBLE) {
                        layersActionBarLayout.getView().setVisibility(View.VISIBLE);
                    }
                }
                if (rightActionBarLayout != null) {
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.getView().setVisibility(View.VISIBLE);
                }
            }
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.passcodeDismissed, view);
            try {
                NotificationsController.getInstance(UserConfig.selectedAccount).showNotifications();
            } catch (Exception e) {
                FileLog.e(e);
            }
        };
        passcodeDialog.passcodeView.setDelegate(delegate);
        for (PasscodeView overlay : overlayPasscodeViews) {
            overlay.setDelegate(delegate);
        }
        try {
            NotificationsController.getInstance(UserConfig.selectedAccount).showNotifications();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public boolean allowShowFingerprintDialog(PasscodeView passcodeView) {
        return overlayPasscodeViews.isEmpty() && this.passcodeDialog != null ? passcodeView == this.passcodeDialog.passcodeView : overlayPasscodeViews.get(overlayPasscodeViews.size() - 1) == passcodeView;
    }

    private boolean handleIntent(Intent intent, boolean isNew, boolean restore, boolean fromPassword) {
        return handleIntent(intent, isNew, restore, fromPassword, null, true, false);
    }

    @SuppressLint("Range")
    private boolean handleIntent(Intent intent, boolean isNew, boolean restore, boolean fromPassword, Browser.Progress progress, boolean rebuildFragments, boolean openedTelegram) {
        if (GiftInfoBottomSheet.handleIntent(intent, progress)) {
            return true;
        }
        if (GiftRecipientSheet.handleIntent(intent, progress)) {
            return true;
        }
        if (AndroidUtilities.handleProxyIntent(this, intent, true)) {
            return true;
        }
        if (intent == null || !Intent.ACTION_MAIN.equals(intent.getAction())) {
            if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
                PhotoViewer.getInstance().closePhoto(false, true);
            }
            StoryRecorder.destroyInstance();
//            dismissAllWeb();
        }
        if (webviewShareAPIDoneListener != null) {
            webviewShareAPIDoneListener.run(true);
            webviewShareAPIDoneListener = null;
        }
        int flags = intent.getFlags();
        String action = intent.getAction();
        final int[] intentAccount = new int[]{intent.getIntExtra("currentAccount", UserConfig.selectedAccount)};
        switchToAccount(intentAccount[0], true);
        final boolean isVoipIntent = action != null && action.equals("voip");
        final boolean isVoipAnswerIntent = action != null && action.equals("voip_answer");
        if ((isVoipIntent || isVoipAnswerIntent) && !isNew && ApplicationLoader.mainInterfacePaused) {
            voipLaunchedInBackground = true;
        }
        if (!fromPassword && (AndroidUtilities.needShowPasscode(true) || SharedConfig.isWaitingForPasscodeEnter)) {
            showPasscodeActivity(true, false, -1, -1, null, null);
            UserConfig.getInstance(currentAccount).saveConfig(false);
            if (!isVoipIntent && !isVoipAnswerIntent) {
                passcodeSaveIntent = intent;
                passcodeSaveIntentIsNew = isNew;
                passcodeSaveIntentIsRestore = restore;
                return false;
            }
        }
        boolean pushOpened = false;
        long push_user_id = 0;
        long push_chat_id = 0;
        long[] push_story_dids = null;
        int push_story_id = -1;
        long push_topic_id = 0;
        int push_enc_id = 0;
        int push_msg_id = 0;
        int open_settings = 0;
        int open_widget_edit = -1;
        int open_widget_edit_type = -1;
        int open_new_dialog = 0;
        long dialogId = 0;
        boolean showDialogsList = false;
        boolean showPlayer = false;
        boolean showLocations = false;
        boolean showGroupVoip = false;
        boolean showCallLog = false;
        boolean audioCallUser = false;
        boolean videoCallUser = false;
        boolean needCallAlert = false;
        boolean newContact = false;
        boolean newContactAlert = false;
        boolean scanQr = false;
        boolean openBot = false;
        long botId = 0;
        long botType = -1;
        String searchQuery = null;
        String callSearchQuery = null;
        String newContactName = null;
        String newContactPhone = null;
        String conferenceSlug = null;
        boolean forceNotInternalForApps = intent.getBooleanExtra(EXTRA_FORCE_NOT_INTERNAL_APPS, false);
        boolean forceRequest = intent.getBooleanExtra(EXTRA_FORCE_REQUEST, false);

        photoPathsArray = null;
        videoPath = null;
        voicePath = null;
        sendingText = null;
        documentsPathsArray = null;
        documentsOriginalPathsArray = null;
        documentsMimeType = null;
        documentsUrisArray = null;
        exportingChatUri = null;
        contactsToSend = null;
        contactsToSendUri = null;
        importingStickers = null;
        importingStickersEmoji = null;
        importingStickersSoftware = null;

        if ((flags & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) == 0) {
            if (intent != null && intent.getAction() != null && !restore) {
                if (Intent.ACTION_SEND.equals(intent.getAction())) {
                    if (SharedConfig.directShare && intent != null && intent.getExtras() != null && !intent.hasCategory(Intent.CATEGORY_BROWSABLE)) {
                        dialogId = intent.getExtras().getLong("dialogId", 0);
                        String hash = null;
                        if (dialogId == 0) {
                            try {
                                String id = intent.getExtras().getString(ShortcutManagerCompat.EXTRA_SHORTCUT_ID);
                                if (id != null) {
                                    List<ShortcutInfoCompat> list = ShortcutManagerCompat.getDynamicShortcuts(ApplicationLoader.applicationContext);
                                    for (int a = 0, N = list.size(); a < N; a++) {
                                        ShortcutInfoCompat info = list.get(a);
                                        if (id.equals(info.getId())) {
                                            Bundle extras = info.getIntent().getExtras();
                                            dialogId = extras.getLong("dialogId", 0);
                                            hash = extras.getString("hash", null);
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable e) {
                                FileLog.e(e);
                            }
                        } else {
                            hash = intent.getExtras().getString("hash", null);
                        }
                        if (SharedConfig.directShareHash == null || !SharedConfig.directShareHash.equals(hash)) {
                            dialogId = 0;
                        }
                    }

                    boolean error = false;
                    String type = intent.getType();
                    if (type != null && type.equals(ContactsContract.Contacts.CONTENT_VCARD_TYPE)) {
                        try {
                            Uri uri = (Uri) intent.getExtras().get(Intent.EXTRA_STREAM);
                            if (uri != null) {
                                contactsToSend = AndroidUtilities.loadVCardFromStream(uri, currentAccount, false, null, null);
                                if (contactsToSend.size() > 5) {
                                    contactsToSend = null;
                                    documentsUrisArray = new ArrayList<>();
                                    documentsUrisArray.add(uri);
                                    documentsMimeType = type;
                                } else {
                                    contactsToSendUri = uri;
                                }
                            } else {
                                error = true;
                            }
                        } catch (Exception e) {
                            FileLog.e(e);
                            error = true;
                        }
                    } else {
                        String text = intent.getStringExtra(Intent.EXTRA_TEXT);
                        if (text == null) {
                            CharSequence textSequence = intent.getCharSequenceExtra(Intent.EXTRA_TEXT);
                            if (textSequence != null) {
                                text = textSequence.toString();
                            }
                        }
                        String subject = intent.getStringExtra(Intent.EXTRA_SUBJECT);

                        if (!TextUtils.isEmpty(text)) {
                            if ((text.startsWith("http://") || text.startsWith("https://")) && !TextUtils.isEmpty(subject)) {
                                text = subject + "\n" + text;
                            }
                            sendingText = text;
                        } else if (!TextUtils.isEmpty(subject)) {
                            sendingText = subject;
                        }

                        Parcelable parcelable = intent.getParcelableExtra(Intent.EXTRA_STREAM);
                        if (parcelable != null) {
                            String path;
                            if (!(parcelable instanceof Uri)) {
                                parcelable = Uri.parse(parcelable.toString());
                            }
                            Uri uri = (Uri) parcelable;
                            if (uri != null) {
                                if (AndroidUtilities.isInternalUri(uri)) {
                                    error = true;
                                }
                            }
                            if (!error && uri != null) {
                                if (type != null && type.startsWith("image/") || uri.toString().toLowerCase().endsWith(".jpg")) {
                                    if (photoPathsArray == null) {
                                        photoPathsArray = new ArrayList<>();
                                    }
                                    SendMessagesHelper.SendingMediaInfo info = new SendMessagesHelper.SendingMediaInfo();
                                    info.uri = uri;
                                    photoPathsArray.add(info);
                                } else {
                                    String originalPath = uri.toString();
                                    if (dialogId == 0 && originalPath != null) {
                                        if (BuildVars.LOGS_ENABLED) {
                                            FileLog.d("export path = " + originalPath);
                                        }
                                        Set<String> exportUris = MessagesController.getInstance(intentAccount[0]).config.exportUri.get();
                                        String fileName = FileLoader.fixFileName(MediaController.getFileName(uri));
                                        for (String u : exportUris) {
                                            try {
                                                Pattern pattern = Pattern.compile(u);
                                                if (pattern.matcher(originalPath).find() || pattern.matcher(fileName).find()) {
                                                    exportingChatUri = uri;
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                FileLog.e(e);
                                            }
                                        }
                                        if (exportingChatUri == null) {
                                            if (originalPath.startsWith("content://com.kakao.talk") && originalPath.endsWith("KakaoTalkChats.txt")) {
                                                exportingChatUri = uri;
                                            }
                                        }
                                    }
                                    if (exportingChatUri == null) {
                                        path = AndroidUtilities.getPath(uri);
                                        if (!BuildVars.NO_SCOPED_STORAGE) {
                                            path = MediaController.copyFileToCache(uri, "file");
                                        }
                                        if (path != null) {
                                            if (path.startsWith("file:")) {
                                                path = path.replace("file://", "");
                                            }
                                            if (type != null && type.startsWith("video/")) {
                                                videoPath = path;
                                            } else if (type != null && type.startsWith("audio/ogg") && type.contains("codecs=opus") && MediaController.isOpusFile(path) == 1) {
                                                voicePath = path;
                                            } else {
                                                if (documentsPathsArray == null) {
                                                    documentsPathsArray = new ArrayList<>();
                                                    documentsOriginalPathsArray = new ArrayList<>();
                                                }
                                                documentsPathsArray.add(path);
                                                documentsOriginalPathsArray.add(uri.toString());
                                            }
                                        } else {
                                            if (documentsUrisArray == null) {
                                                documentsUrisArray = new ArrayList<>();
                                            }
                                            documentsUrisArray.add(uri);
                                            documentsMimeType = type;
                                        }
                                    }
                                }
                            }
                        } else if (sendingText == null) {
                            error = true;
                        }
                    }
                    if (error) {
                        Toast.makeText(this, LocaleController.getString(R.string.UnsupportedContent), Toast.LENGTH_SHORT).show();
                    }
                } else if ("org.telegram.messenger.CREATE_STICKER_PACK".equals(intent.getAction())) {
                    try {
                        importingStickers = intent.getParcelableArrayListExtra(Intent.EXTRA_STREAM);
                        importingStickersEmoji = intent.getStringArrayListExtra("STICKER_EMOJIS");
                        importingStickersSoftware = intent.getStringExtra("IMPORTER");
                    } catch (Throwable e) {
                        FileLog.e(e);
                        importingStickers = null;
                        importingStickersEmoji = null;
                        importingStickersSoftware = null;
                    }
                } else if (Intent.ACTION_SEND_MULTIPLE.equals(intent.getAction())) {
                    boolean error = false;
                    try {
                        ArrayList<Parcelable> uris = intent.getParcelableArrayListExtra(Intent.EXTRA_STREAM);
                        String type = intent.getType();
                        if (uris != null) {
                            for (int a = 0; a < uris.size(); a++) {
                                Parcelable parcelable = uris.get(a);
                                if (!(parcelable instanceof Uri)) {
                                    parcelable = Uri.parse(parcelable.toString());
                                }
                                Uri uri = (Uri) parcelable;
                                if (uri != null) {
                                    if (AndroidUtilities.isInternalUri(uri)) {
                                        uris.remove(a);
                                        a--;
                                    }
                                }
                            }
                            if (uris.isEmpty()) {
                                uris = null;
                            }
                        }
                        if (uris != null) {
                            if (type != null && (type.startsWith("image/") || type.startsWith("video/"))) {
                                for (int a = 0; a < uris.size(); a++) {
                                    Parcelable parcelable = uris.get(a);
                                    if (!(parcelable instanceof Uri)) {
                                        parcelable = Uri.parse(parcelable.toString());
                                    }
                                    Uri uri = (Uri) parcelable;
                                    if (photoPathsArray == null) {
                                        photoPathsArray = new ArrayList<>();
                                    }
                                    SendMessagesHelper.SendingMediaInfo info = new SendMessagesHelper.SendingMediaInfo();
                                    info.uri = uri;
                                    final String itemType = getContentResolver().getType(uri);
                                    info.isVideo = itemType != null ? itemType.startsWith("video/") : type.startsWith("video/");
                                    photoPathsArray.add(info);
                                }
                            } else {
                                Set<String> exportUris = MessagesController.getInstance(intentAccount[0]).config.exportUri.get();
                                for (int a = 0; a < uris.size(); a++) {
                                    Parcelable parcelable = uris.get(a);
                                    if (!(parcelable instanceof Uri)) {
                                        parcelable = Uri.parse(parcelable.toString());
                                    }
                                    Uri uri = (Uri) parcelable;
                                    final String itemType = getContentResolver().getType(uri);
                                    if (itemType != null && (itemType.startsWith("image/") || itemType.startsWith("video/"))) {
                                        if (photoPathsArray == null) {
                                            photoPathsArray = new ArrayList<>();
                                        }
                                        SendMessagesHelper.SendingMediaInfo info = new SendMessagesHelper.SendingMediaInfo();
                                        info.uri = uri;
                                        info.isVideo = itemType.startsWith("video/");
                                        photoPathsArray.add(info);
                                        continue;
                                    }
                                    String path = AndroidUtilities.getPath(uri);
                                    String originalPath = parcelable.toString();
                                    if (originalPath == null) {
                                        originalPath = path;
                                    }

                                    if (BuildVars.LOGS_ENABLED) {
                                        FileLog.d("export path = " + originalPath);
                                    }
                                    if (dialogId == 0 && originalPath != null && exportingChatUri == null) {
                                        boolean ok = false;
                                        String fileName = FileLoader.fixFileName(MediaController.getFileName(uri));
                                        for (String u : exportUris) {
                                            try {
                                                Pattern pattern = Pattern.compile(u);
                                                if (pattern.matcher(originalPath).find() || pattern.matcher(fileName).find()) {
                                                    exportingChatUri = uri;
                                                    ok = true;
                                                    break;
                                                }
                                            } catch (Exception e) {
                                                FileLog.e(e);
                                            }
                                        }
                                        if (ok) {
                                            continue;
                                        } else if (originalPath.startsWith("content://com.kakao.talk") && originalPath.endsWith("KakaoTalkChats.txt")) {
                                            exportingChatUri = uri;
                                            continue;
                                        }
                                    }
                                    if (!BuildVars.NO_SCOPED_STORAGE) {
                                        path = MediaController.copyFileToCache(uri, "file");
                                    }
                                    if (path != null) {
                                        if (path.startsWith("file:")) {
                                            path = path.replace("file://", "");
                                        }
                                        if (documentsPathsArray == null) {
                                            documentsPathsArray = new ArrayList<>();
                                            documentsOriginalPathsArray = new ArrayList<>();
                                        }
                                        documentsPathsArray.add(path);
                                        documentsOriginalPathsArray.add(originalPath);
                                    } else {
                                        if (documentsUrisArray == null) {
                                            documentsUrisArray = new ArrayList<>();
                                        }
                                        documentsUrisArray.add(uri);
                                        documentsMimeType = type;
                                    }
                                }
                            }
                        } else {
                            error = true;
                        }
                    } catch (Exception e) {
                        FileLog.e(e);
                        error = true;
                    }
                    if (error) {
                        Toast.makeText(this, LocaleController.getString(R.string.UnsupportedContent), Toast.LENGTH_SHORT).show();
                    }
                } else if (Intent.ACTION_VIEW.equals(intent.getAction())) {
                    Uri data = intent.getData();

                    final LinkManager linkManager = new LinkManager(this, intentAccount[0], progress, openedTelegram);
                    if (linkManager.handle(data)) {
                        if (intent.hasExtra(EXTRA_ACTION_TOKEN)) {
                            final boolean success = true;
                            final Action assistAction = new AssistActionBuilder()
                                .setActionToken(intent.getStringExtra(EXTRA_ACTION_TOKEN))
                                .setActionStatus(success ? Action.Builder.STATUS_TYPE_COMPLETED : Action.Builder.STATUS_TYPE_FAILED)
                                .build();
                            FirebaseUserActions.getInstance(this).end(assistAction);
                            intent.removeExtra(EXTRA_ACTION_TOKEN);
                        }
                        return true;
                    }

                    if (data != null) {
                        String username = null;
                        String referrer = null;
                        String login = null;
                        String group = null;
                        String sticker = null;
                        String emoji = null;
                        HashMap<String, String> auth = null;
                        String unsupportedUrl = null;
                        String botAppMaybe = null;
                        String startApp = null;
                        String botUser = null;
                        String botChat = null;
                        String botChannel = null;
                        String botChatAdminParams = null;
                        String message = null;
                        String phone = null;
                        String game = null;
                        String voicechat = null;
                        String auctionSlug = null;
                        String stargiftPreviewSlug = null;
                        boolean videochat = false;
                        String livestream = null;
                        String phoneHash = null;
                        String lang = null;
                        String theme = null;
                        String code = null;
                        String contactToken = null;
                        String noPaidMessagesToken = null;
                        String folderSlug = null;
                        String chatLinkSlug = null;
                        TLGen_WallPaper_wallPaper wallPaper = null;
                        String inputInvoiceSlug = null;
                        String uniqueGiftSlug = null;
                        Integer messageId = null;
                        Long channelId = null;
                        Long threadId = null;
                        String text = null;
                        boolean isBoost = false;
                        Integer commentId = null;
                        int videoTimestamp = -1;
                        boolean hasUrl = false;
                        String setAsAttachBot = null;
                        String attachMenuBotToOpen = null;
                        String attachMenuBotChoose = null;
                        Integer taskId = null;
                        byte[] optionId = null;
                        boolean botCompact = false;
                        boolean botFullscreen = false;
                        boolean openProfile = false;
                        boolean openDirect = false;
                        int storyId = 0;
                        boolean liveStory = false;
                        int storyAlbumId = 0;
                        int giftCollectionId = 0;
                        final String scheme = data.getScheme();
                        if (scheme != null) {
                            switch (scheme) {
                                case "tonsite":
                                    Browser.openUrl(this, data);
                                    intent.setAction(null);
                                    if (progress != null) {
                                        progress.end();
                                    }
                                    return false;
                                case "http":
                                case "https": {
                                    String host = data.getHost().toLowerCase();
                                    Matcher prefixMatcher = PREFIX_T_ME_PATTERN.matcher(host);
                                    boolean isPrefix = prefixMatcher.find();
                                    if (host.equals("telegram.me") || host.equals("t.me") || host.equals("telegram.dog") || isPrefix) {
                                        if (isPrefix) {
                                            data = Uri.parse("https://t.me/" + prefixMatcher.group(1) + (TextUtils.isEmpty(data.getPath()) ? "" : data.getPath()) + (TextUtils.isEmpty(data.getQuery()) ? "" : "?" + data.getQuery()));
                                        }
                                        String path = data.getPath();
                                        if (path != null && path.length() > 1) {
                                            path = path.substring(1);
                                            if (path.startsWith("$")) {
                                                inputInvoiceSlug = path.substring(1);
                                            } else if (path.startsWith("invoice/")) {
                                                inputInvoiceSlug = path.substring(path.indexOf('/') + 1);
                                            } else if (path.startsWith("nft/")) {
                                                uniqueGiftSlug = path.substring(path.indexOf('/') + 1);
                                            } else if (path.startsWith("bg/")) {
                                                wallPaper = new TLGen_WallPaper_wallPaper();
                                                wallPaper.settings = new TLGen_WallPaperSettings_wallPaperSettings();
                                                wallPaper.slug = path.replace("bg/", "");
                                                boolean ok = false;
                                                if (wallPaper.slug != null && wallPaper.slug.length() == 6) {
                                                    try {
                                                        wallPaper.settings.background_color = Integer.parseInt(wallPaper.slug, 16) | 0xff000000;
                                                        wallPaper.slug = null;
                                                        ok = true;
                                                    } catch (Exception ignore) {

                                                    }
                                                } else if (wallPaper.slug != null && wallPaper.slug.length() >= 13 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(6))) {
                                                    try {
                                                        wallPaper.settings.background_color = Integer.parseInt(wallPaper.slug.substring(0, 6), 16) | 0xff000000;
                                                        wallPaper.settings.second_background_color = Integer.parseInt(wallPaper.slug.substring(7, 13), 16) | 0xff000000;
                                                        if (wallPaper.slug.length() >= 20 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(13))) {
                                                            wallPaper.settings.third_background_color = Integer.parseInt(wallPaper.slug.substring(14, 20), 16) | 0xff000000;
                                                        }
                                                        if (wallPaper.slug.length() == 27 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(20))) {
                                                            wallPaper.settings.fourth_background_color = Integer.parseInt(wallPaper.slug.substring(21), 16) | 0xff000000;
                                                        }
                                                        try {
                                                            String rotation = data.getQueryParameter("rotation");
                                                            if (!TextUtils.isEmpty(rotation)) {
                                                                wallPaper.settings.rotation = Utilities.parseInt(rotation);
                                                            }
                                                        } catch (Exception ignore) {

                                                        }
                                                        wallPaper.slug = null;
                                                        ok = true;
                                                    } catch (Exception ignore) {

                                                    }
                                                }
                                                if (!ok) {
                                                    String mode = data.getQueryParameter("mode");
                                                    if (mode != null) {
                                                        mode = mode.toLowerCase();
                                                        String[] modes = mode.split(" ");
                                                        if (modes != null && modes.length > 0) {
                                                            for (int a = 0; a < modes.length; a++) {
                                                                if ("blur".equals(modes[a])) {
                                                                    wallPaper.settings.blur = true;
                                                                } else if ("motion".equals(modes[a])) {
                                                                    wallPaper.settings.motion = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    String intensity = data.getQueryParameter("intensity");
                                                    if (!TextUtils.isEmpty(intensity)) {
                                                        wallPaper.settings.intensity = Utilities.parseInt(intensity);
                                                    } else {
                                                        wallPaper.settings.intensity = 50;
                                                    }
                                                    try {
                                                        String bgColor = data.getQueryParameter("bg_color");
                                                        if (!TextUtils.isEmpty(bgColor)) {
                                                            wallPaper.settings.background_color = Integer.parseInt(bgColor.substring(0, 6), 16) | 0xff000000;
                                                            if (bgColor.length() >= 13) {
                                                                wallPaper.settings.second_background_color = Integer.parseInt(bgColor.substring(7, 13), 16) | 0xff000000;
                                                                if (bgColor.length() >= 20 && AndroidUtilities.isValidWallChar(bgColor.charAt(13))) {
                                                                    wallPaper.settings.third_background_color = Integer.parseInt(bgColor.substring(14, 20), 16) | 0xff000000;
                                                                }
                                                                if (bgColor.length() == 27 && AndroidUtilities.isValidWallChar(bgColor.charAt(20))) {
                                                                    wallPaper.settings.fourth_background_color = Integer.parseInt(bgColor.substring(21), 16) | 0xff000000;
                                                                }
                                                            }
                                                        } else {
                                                            wallPaper.settings.background_color = 0xffffffff;
                                                        }
                                                    } catch (Exception ignore) {

                                                    }
                                                    try {
                                                        String rotation = data.getQueryParameter("rotation");
                                                        if (!TextUtils.isEmpty(rotation)) {
                                                            wallPaper.settings.rotation = Utilities.parseInt(rotation);
                                                        }
                                                    } catch (Exception ignore) {

                                                    }
                                                }
                                            } else if (path.startsWith("login/")) {
                                                int intCode = Utilities.parseInt(path.replace("login/", ""));
                                                if (intCode != 0) {
                                                    code = "" + intCode;
                                                }
                                            } else if (path.startsWith("joinchat/")) {
                                                group = path.replace("joinchat/", "");
                                            } else if (path.startsWith("+")) {
                                                group = path.replace("+", "");
                                                if (AndroidUtilities.isNumeric(group)) {
                                                    username = group;
                                                    group = null;
                                                    noPaidMessagesToken = data.getQueryParameter("free");
                                                }
                                                text = data.getQueryParameter("text");
                                            } else if (path.startsWith("addstickers/")) {
                                                sticker = path.replace("addstickers/", "");
                                            } else if (path.startsWith("auction/")) {
                                                auctionSlug = path.replace("auction/", "");
                                            } else if (path.startsWith("stargift_auction/")) {
                                                auctionSlug = path.replace("stargift_auction/", "");
                                            } else if (path.startsWith("stargift_preview/")) {
                                                stargiftPreviewSlug = path.replace("stargift_preview/", "");
                                            } else if (path.startsWith("call/")) {
                                                conferenceSlug = path.replace("call/", "");
                                            } else if (path.startsWith("addemoji/")) {
                                                emoji = path.replace("addemoji/", "");
                                            } else if (path.startsWith("msg/") || path.startsWith("share/")) {
                                                message = data.getQueryParameter("url");
                                                if (message == null) {
                                                    message = "";
                                                }
                                                if (data.getQueryParameter("text") != null) {
                                                    if (message.length() > 0) {
                                                        hasUrl = true;
                                                        message += "\n";
                                                    }
                                                    message += data.getQueryParameter("text");
                                                }
                                                if (message.length() > 4096 * 4) {
                                                    message = message.substring(0, 4096 * 4);
                                                }
                                                while (message.endsWith("\n")) {
                                                    message = message.substring(0, message.length() - 1);
                                                }
                                            } else if (path.startsWith("confirmphone")) {
                                                phone = data.getQueryParameter("phone");
                                                phoneHash = data.getQueryParameter("hash");
                                            } else if (path.startsWith("setlanguage/")) {
                                                lang = path.substring(12);
                                            } else if (path.startsWith("addtheme/")) {
                                                theme = path.substring(9);
                                            } else if (path.equalsIgnoreCase("boost") || path.startsWith("boost/")) {
                                                isBoost = true;
                                                String c = data.getQueryParameter("c");
                                                List<String> segments = data.getPathSegments();
                                                if (segments.size() >= 2) {
                                                    username = segments.get(1);
                                                } else if (!TextUtils.isEmpty(c)) {
                                                    channelId = Utilities.parseLong(c);
                                                }
                                            } else if (path.startsWith("c/")) {
                                                List<String> segments = data.getPathSegments();
                                                if (segments.size() >= 3) {
                                                    channelId = Utilities.parseLong(segments.get(1));
                                                    messageId = Utilities.parseInt(segments.get(2));
                                                    if (messageId == 0 || channelId == 0) {
                                                        messageId = null;
                                                        channelId = null;
                                                    }
                                                    threadId = Utilities.parseLong(data.getQueryParameter("thread"));
                                                    if (threadId == 0) {
                                                        threadId = null;
                                                    }
                                                    if (threadId == null) {
                                                        threadId = Utilities.parseLong(data.getQueryParameter("topic"));
                                                        if (threadId == 0) {
                                                            threadId = null;
                                                        }
                                                    }
                                                    if (threadId == null && messageId != null && segments.size() >= 4) {
                                                        threadId = (long) (int) messageId;
                                                        messageId = Utilities.parseInt(segments.get(3));
                                                    }
                                                }
                                                if (data.getQuery() != null && segments.size() == 2) {
                                                    isBoost = data.getQuery().equals("boost");
                                                    channelId = Utilities.parseLong(segments.get(1));
                                                }
                                                if (data.getQueryParameter("task") != null) {
                                                    taskId = Utilities.parseInt(data.getQueryParameter("task"));
                                                }
                                                optionId = PollAttachedMediaPack.getOptionIdQueryParameter(data, "option");
                                            } else if (path.startsWith("contact/")) {
                                                contactToken = path.substring(8);
                                                noPaidMessagesToken = data.getQueryParameter("free");
                                            } else if (path.startsWith("folder/")) {
                                                folderSlug = path.substring(7);
                                            } else if (path.startsWith("addlist/")) {
                                                folderSlug = path.substring(8);
                                            } else if (path.startsWith("m/")) {
                                                chatLinkSlug = path.substring(2);
                                            } else if (path.length() >= 1) {
                                                botAppMaybe = null;
                                                ArrayList<String> segments = new ArrayList<>(data.getPathSegments());
                                                if (segments.size() > 0 && segments.get(0).equals("s")) {
                                                    segments.remove(0);
                                                }
                                                if (segments.size() > 0) {
                                                    username = segments.get(0);
                                                    noPaidMessagesToken = data.getQueryParameter("free");
                                                    if (segments.size() >= 3 && "c".equals(segments.get(1))) {
                                                        try {
                                                            giftCollectionId = Integer.parseInt(segments.get(2));
                                                        } catch (Exception ignore) {}
                                                    } else if (segments.size() >= 3 && "a".equals(segments.get(1))) {
                                                        try {
                                                            storyAlbumId = Integer.parseInt(segments.get(2));
                                                        } catch (Exception ignore) {}
                                                    } else if (segments.size() >= 3 && "s".equals(segments.get(1))) {
                                                        if ("live".equalsIgnoreCase(segments.get(2))) {
                                                            liveStory = true;
                                                        } else {
                                                            try {
                                                                storyId = Integer.parseInt(segments.get(2));
                                                            } catch (Exception ignore) {}
                                                        }
                                                    } else if (segments.size() > 1) {
                                                        botAppMaybe = segments.get(1);
                                                        startApp = data.getQueryParameter("startapp");
                                                        try {
                                                            messageId = Utilities.parseInt(segments.get(1));
                                                            if (messageId == 0) {
                                                                messageId = null;
                                                            }
                                                        } catch (NumberFormatException ignored) {
                                                            messageId = null;
                                                        }
                                                    } else if (segments.size() == 1) {
                                                        startApp = data.getQueryParameter("startapp");
                                                    }
                                                    if (data.getQueryParameter("task") != null) {
                                                        taskId = Utilities.parseInt(data.getQueryParameter("task"));
                                                    }
                                                    optionId = PollAttachedMediaPack.getOptionIdQueryParameter(data, "option");
                                                }
                                                if (messageId != null) {
                                                    videoTimestamp = getTimestampFromLink(data);
                                                }
                                                botUser = data.getQueryParameter("start");
                                                botChat = data.getQueryParameter("startgroup");
                                                if (!TextUtils.isEmpty(username)) {
                                                    referrer = data.getQueryParameter("ref");
                                                    if (TextUtils.isEmpty(referrer) && !TextUtils.isEmpty(botUser)) {
                                                        for (String prefix : MessagesController.getInstance(intentAccount[0]).starrefStartParamPrefixes) {
                                                            if (botUser.startsWith(prefix)) {
                                                                referrer = botUser.substring(prefix.length());
                                                                break;
                                                            }
                                                        }
                                                    } else if (TextUtils.isEmpty(referrer) && !TextUtils.isEmpty(startApp)) {
                                                        for (String prefix : MessagesController.getInstance(intentAccount[0]).starrefStartParamPrefixes) {
                                                            if (startApp.startsWith(prefix)) {
                                                                referrer = startApp.substring(prefix.length());
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                botChannel = data.getQueryParameter("startchannel");
                                                botChatAdminParams = data.getQueryParameter("admin");
                                                game = data.getQueryParameter("game");
                                                openDirect = data.getBooleanQueryParameter("direct", false);
                                                voicechat = data.getQueryParameter("voicechat");
                                                videochat = data.getBooleanQueryParameter("videochat", false);
                                                livestream = data.getQueryParameter("livestream");
                                                setAsAttachBot = data.getQueryParameter("startattach");
                                                attachMenuBotChoose = data.getQueryParameter("choose");
                                                attachMenuBotToOpen = data.getQueryParameter("attach");
                                                botCompact = TextUtils.equals(data.getQueryParameter("mode"), "compact");
                                                botFullscreen = TextUtils.equals(data.getQueryParameter("mode"), "fullscreen");
                                                openProfile = data.getBooleanQueryParameter("profile", false);
                                                threadId = Utilities.parseLong(data.getQueryParameter("thread"));
                                                text = data.getQueryParameter("text");
                                                if (data.getQuery() != null) {
                                                    isBoost = data.getQuery().equals("boost");
                                                }
//                                                storyId = Utilities.parseInt(data.getQueryParameter("story"));
                                                if (threadId == 0) {
                                                    threadId = null;
                                                }
                                                if (threadId == null) {
                                                    threadId = Utilities.parseLong(data.getQueryParameter("topic"));
                                                    if (threadId == 0) {
                                                        threadId = null;
                                                    }
                                                }
                                                if (threadId == null && messageId != null && segments.size() >= 3) {
                                                    threadId = (long) (int) messageId;
                                                    messageId = Utilities.parseInt(segments.get(2));
                                                }
                                                commentId = Utilities.parseInt(data.getQueryParameter("comment"));
                                                if (commentId == 0) {
                                                    commentId = null;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                }
                                case "tg": {
                                    String url = data.toString();
                                    if (url.startsWith("tg:premium_offer") || url.startsWith("tg://premium_offer")) {
                                        String finalUrl = url.replace("tg:premium_offer", "tg://premium_offer");
                                        AndroidUtilities.runOnUIThread(() -> {
                                        if (!actionBarLayout.getFragmentStack().isEmpty()) {
                                            BaseFragment fragment = actionBarLayout.getFragmentStack().get(0);
                                            Uri uri = Uri.parse(finalUrl);
                                            fragment.presentFragment(new PremiumPreviewFragment(uri.getQueryParameter("ref")));
                                        }});
                                    } else if (url.startsWith("tg:resolve") || url.startsWith("tg://resolve")) {
                                        url = url.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        username = data.getQueryParameter("domain");
                                        if (username == null) {
                                            username = data.getQueryParameter("phone");
                                            if (username != null && username.startsWith("+")) {
                                                username = username.substring(1);
                                            }
                                        }
                                        String albumIdStr = data.getQueryParameter("album");
                                        if (albumIdStr != null) {
                                            try {
                                                storyAlbumId = Integer.parseInt(albumIdStr);
                                            } catch (Exception ignore) {}
                                        }
                                        botAppMaybe = data.getQueryParameter("appname");
                                        startApp = data.getQueryParameter("startapp");
                                        openProfile = data.getBooleanQueryParameter("profile", false);
                                        noPaidMessagesToken = data.getQueryParameter("free");
                                        if ("telegrampassport".equals(username)) {
                                            username = null;
                                            auth = new HashMap<>();
                                            String scope = data.getQueryParameter("scope");
                                            if (!TextUtils.isEmpty(scope) && scope.startsWith("{") && scope.endsWith("}")) {
                                                auth.put("nonce", data.getQueryParameter("nonce"));
                                            } else {
                                                auth.put("payload", data.getQueryParameter("payload"));
                                            }
                                            auth.put("bot_id", data.getQueryParameter("bot_id"));
                                            auth.put("scope", scope);
                                            auth.put("public_key", data.getQueryParameter("public_key"));
                                            auth.put("callback_url", data.getQueryParameter("callback_url"));
                                        } else {
                                            botUser = data.getQueryParameter("start");
                                            botChat = data.getQueryParameter("startgroup");
                                            botChannel = data.getQueryParameter("startchannel");
                                            botChatAdminParams = data.getQueryParameter("admin");
                                            if (data.getQueryParameter("task") != null) {
                                                taskId = Utilities.parseInt(data.getQueryParameter("task"));
                                            }
                                            optionId = PollAttachedMediaPack.getOptionIdQueryParameter(data, "option");
                                            game = data.getQueryParameter("game");
                                            voicechat = data.getQueryParameter("voicechat");
                                            videochat = data.getBooleanQueryParameter("videochat", false);
                                            livestream = data.getQueryParameter("livestream");
                                            setAsAttachBot = data.getQueryParameter("startattach");
                                            attachMenuBotChoose = data.getQueryParameter("choose");
                                            attachMenuBotToOpen = data.getQueryParameter("attach");
                                            messageId = Utilities.parseInt(data.getQueryParameter("post"));
                                            storyId = Utilities.parseInt(data.getQueryParameter("story"));
                                            giftCollectionId = Utilities.parseInt(data.getQueryParameter("collection"));
                                            openDirect = data.getBooleanQueryParameter("direct", false);
                                            if (messageId == 0) {
                                                messageId = null;
                                            }
                                            threadId = Utilities.parseLong(data.getQueryParameter("thread"));
                                            if (threadId == 0) {
                                                threadId = null;
                                            }
                                            if (threadId == null) {
                                                threadId = Utilities.parseLong(data.getQueryParameter("topic"));
                                                if (threadId == 0) {
                                                    threadId = null;
                                                }
                                            }
                                            text = data.getQueryParameter("text");
                                            commentId = Utilities.parseInt(data.getQueryParameter("comment"));
                                            if (commentId == 0) {
                                                commentId = null;
                                            }
                                        }
                                        if (!TextUtils.isEmpty(username)) {
                                            referrer = data.getQueryParameter("ref");
                                            if (TextUtils.isEmpty(referrer) && !TextUtils.isEmpty(botUser)) {
                                                for (String prefix : MessagesController.getInstance(intentAccount[0]).starrefStartParamPrefixes) {
                                                    if (botUser.startsWith(prefix)) {
                                                        referrer = botUser.substring(prefix.length());
                                                        break;
                                                    }
                                                }
                                            } else if (TextUtils.isEmpty(referrer) && !TextUtils.isEmpty(startApp)) {
                                                for (String prefix : MessagesController.getInstance(intentAccount[0]).starrefStartParamPrefixes) {
                                                    if (startApp.startsWith(prefix)) {
                                                        referrer = startApp.substring(prefix.length());
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (url.startsWith("tg:invoice") || url.startsWith("tg://invoice")) {
                                        url = url.replace("tg:invoice", "tg://invoice");
                                        data = Uri.parse(url);
                                        inputInvoiceSlug = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:stargift_auction") || url.startsWith("tg://stargift_auction")) {
                                        url = url.replace("tg:stargift_auction", "tg://stargift_auction");
                                        data = Uri.parse(url);
                                        auctionSlug = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:nft") || url.startsWith("tg://nft")) {
                                        url = url.replace("tg:nft", "tg://nft");
                                        data = Uri.parse(url);
                                        uniqueGiftSlug = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:contact") || url.startsWith("tg://contact")) {
                                        url = url.replace("tg:contact", "tg://contact");
                                        data = Uri.parse(url);
                                        contactToken = data.getQueryParameter("token");
                                        noPaidMessagesToken = data.getQueryParameter("free");
                                    } else if (url.startsWith("tg:privatepost") || url.startsWith("tg://privatepost")) {
                                        url = url.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        messageId = Utilities.parseInt(data.getQueryParameter("post"));
                                        channelId = Utilities.parseLong(data.getQueryParameter("channel"));
                                        if (messageId == 0 || channelId == 0) {
                                            messageId = null;
                                            channelId = null;
                                        }
                                        threadId = Utilities.parseLong(data.getQueryParameter("thread"));
                                        if (threadId == 0) {
                                            threadId = null;
                                        }
                                        if (threadId == null) {
                                            threadId = Utilities.parseLong(data.getQueryParameter("topic"));
                                            if (threadId == 0) {
                                                threadId = null;
                                            }
                                        }
                                        commentId = Utilities.parseInt(data.getQueryParameter("comment"));
                                        if (commentId == 0) {
                                            commentId = null;
                                        }
                                    } else if (url.startsWith("tg:bg") || url.startsWith("tg://bg")) {
                                        url = url.replace("tg:bg", "tg://telegram.org").replace("tg://bg", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        wallPaper = new TLGen_WallPaper_wallPaper();
                                        wallPaper.settings = new TLGen_WallPaperSettings_wallPaperSettings();
                                        wallPaper.slug = data.getQueryParameter("slug");
                                        if (wallPaper.slug == null) {
                                            wallPaper.slug = data.getQueryParameter("color");
                                        }
                                        boolean ok = false;
                                        if (wallPaper.slug != null && wallPaper.slug.length() == 6) {
                                            try {
                                                wallPaper.settings.background_color = Integer.parseInt(wallPaper.slug, 16) | 0xff000000;
                                                wallPaper.slug = null;
                                                ok = true;
                                            } catch (Exception ignore) {

                                            }
                                        } else if (wallPaper.slug != null && wallPaper.slug.length() >= 13 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(6))) {
                                            try {
                                                wallPaper.settings.background_color = Integer.parseInt(wallPaper.slug.substring(0, 6), 16) | 0xff000000;
                                                wallPaper.settings.second_background_color = Integer.parseInt(wallPaper.slug.substring(7, 13), 16) | 0xff000000;
                                                if (wallPaper.slug.length() >= 20 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(13))) {
                                                    wallPaper.settings.third_background_color = Integer.parseInt(wallPaper.slug.substring(14, 20), 16) | 0xff000000;
                                                }
                                                if (wallPaper.slug.length() == 27 && AndroidUtilities.isValidWallChar(wallPaper.slug.charAt(20))) {
                                                    wallPaper.settings.fourth_background_color = Integer.parseInt(wallPaper.slug.substring(21), 16) | 0xff000000;
                                                }
                                                try {
                                                    String rotation = data.getQueryParameter("rotation");
                                                    if (!TextUtils.isEmpty(rotation)) {
                                                        wallPaper.settings.rotation = Utilities.parseInt(rotation);
                                                    }
                                                } catch (Exception ignore) {

                                                }
                                                wallPaper.slug = null;
                                                ok = true;
                                            } catch (Exception ignore) {

                                            }
                                        }
                                        if (!ok) {
                                            String mode = data.getQueryParameter("mode");
                                            if (mode != null) {
                                                mode = mode.toLowerCase();
                                                String[] modes = mode.split(" ");
                                                if (modes != null && modes.length > 0) {
                                                    for (int a = 0; a < modes.length; a++) {
                                                        if ("blur".equals(modes[a])) {
                                                            wallPaper.settings.blur = true;
                                                        } else if ("motion".equals(modes[a])) {
                                                            wallPaper.settings.motion = true;
                                                        }
                                                    }
                                                }
                                            }
                                            wallPaper.settings.intensity = Utilities.parseInt(data.getQueryParameter("intensity"));
                                            try {
                                                String bgColor = data.getQueryParameter("bg_color");
                                                if (!TextUtils.isEmpty(bgColor)) {
                                                    wallPaper.settings.background_color = Integer.parseInt(bgColor.substring(0, 6), 16) | 0xff000000;
                                                    if (bgColor.length() >= 13) {
                                                        wallPaper.settings.second_background_color = Integer.parseInt(bgColor.substring(8, 13), 16) | 0xff000000;
                                                        if (bgColor.length() >= 20 && AndroidUtilities.isValidWallChar(bgColor.charAt(13))) {
                                                            wallPaper.settings.third_background_color = Integer.parseInt(bgColor.substring(14, 20), 16) | 0xff000000;
                                                        }
                                                        if (bgColor.length() == 27 && AndroidUtilities.isValidWallChar(bgColor.charAt(20))) {
                                                            wallPaper.settings.fourth_background_color = Integer.parseInt(bgColor.substring(21), 16) | 0xff000000;
                                                        }
                                                    }
                                                }
                                            } catch (Exception ignore) {

                                            }
                                            try {
                                                String rotation = data.getQueryParameter("rotation");
                                                if (!TextUtils.isEmpty(rotation)) {
                                                    wallPaper.settings.rotation = Utilities.parseInt(rotation);
                                                }
                                            } catch (Exception ignore) {

                                            }
                                        }
                                    } else if (url.startsWith("tg:join") || url.startsWith("tg://join")) {
                                        url = url.replace("tg:join", "tg://telegram.org").replace("tg://join", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        group = data.getQueryParameter("invite");
                                    } else if (url.startsWith("tg:addstickers") || url.startsWith("tg://addstickers")) {
                                        url = url.replace("tg:addstickers", "tg://telegram.org").replace("tg://addstickers", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        sticker = data.getQueryParameter("set");
                                    } else if (url.startsWith("tg:addemoji") || url.startsWith("tg://addemoji")) {
                                        url = url.replace("tg:addemoji", "tg://telegram.org").replace("tg://addemoji", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        emoji = data.getQueryParameter("set");
                                    } else if (url.startsWith("tg:msg") || url.startsWith("tg://msg") || url.startsWith("tg://share") || url.startsWith("tg:share")) {
                                        url = url.replace("tg:msg", "tg://telegram.org").replace("tg://msg", "tg://telegram.org").replace("tg://share", "tg://telegram.org").replace("tg:share", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        message = data.getQueryParameter("url");
                                        if (message == null) {
                                            message = "";
                                        }
                                        if (data.getQueryParameter("text") != null) {
                                            if (message.length() > 0) {
                                                hasUrl = true;
                                                message += "\n";
                                            }
                                            message += data.getQueryParameter("text");
                                        }
                                        if (message.length() > 4096 * 4) {
                                            message = message.substring(0, 4096 * 4);
                                        }
                                        while (message.endsWith("\n")) {
                                            message = message.substring(0, message.length() - 1);
                                        }
                                    } else if (url.startsWith("tg:confirmphone") || url.startsWith("tg://confirmphone")) {
                                        url = url.replace("tg:confirmphone", "tg://telegram.org").replace("tg://confirmphone", "tg://telegram.org");
                                        data = Uri.parse(url);

                                        phone = data.getQueryParameter("phone");
                                        phoneHash = data.getQueryParameter("hash");
                                    } else if (url.startsWith("tg:login") || url.startsWith("tg://login")) {
                                        url = url.replace("tg:login", "tg://telegram.org").replace("tg://login", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        login = data.getQueryParameter("token");
                                        int intCode = Utilities.parseInt(data.getQueryParameter("code"));
                                        if (intCode != 0) {
                                            code = "" + intCode;
                                        }
                                    } else if (url.startsWith("tg:openmessage") || url.startsWith("tg://openmessage")) {
                                        url = url.replace("tg:openmessage", "tg://telegram.org").replace("tg://openmessage", "tg://telegram.org");
                                        data = Uri.parse(url);

                                        String userID = data.getQueryParameter("user_id");
                                        String chatID = data.getQueryParameter("chat_id");
                                        String msgID = data.getQueryParameter("message_id");
                                        String accountUserID = data.getQueryParameter("account_user_id");
                                        if (userID != null) {
                                            try {
                                                push_user_id = Long.parseLong(userID);
                                            } catch (NumberFormatException ignore) {}
                                        } else if (chatID != null) {
                                            try {
                                                push_chat_id = Long.parseLong(chatID);
                                            } catch (NumberFormatException ignore) {}
                                        }
                                        if (msgID != null) {
                                            try {
                                                push_msg_id = Integer.parseInt(msgID);
                                            } catch (NumberFormatException ignore) {}
                                        }
                                        if (accountUserID != null) {
                                            try {
                                                long wantUserId = Long.parseLong(accountUserID);
                                                for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
                                                    UserConfig cfg = UserConfig.getInstance(a);
                                                    if (cfg.isClientActivated() && cfg.getClientUserId() == wantUserId) {
                                                        intentAccount[0] = a;
                                                        switchToAccount(a, true);
                                                        break;
                                                    }
                                                }
                                            } catch (NumberFormatException ignore) {}
                                        }
                                    } else if (url.startsWith("tg:passport") || url.startsWith("tg://passport") || url.startsWith("tg:secureid")) {
                                        url = url.replace("tg:passport", "tg://telegram.org").replace("tg://passport", "tg://telegram.org").replace("tg:secureid", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        auth = new HashMap<>();
                                        String scope = data.getQueryParameter("scope");
                                        if (!TextUtils.isEmpty(scope) && scope.startsWith("{") && scope.endsWith("}")) {
                                            auth.put("nonce", data.getQueryParameter("nonce"));
                                        } else {
                                            auth.put("payload", data.getQueryParameter("payload"));
                                        }
                                        auth.put("bot_id", data.getQueryParameter("bot_id"));
                                        auth.put("scope", scope);
                                        auth.put("public_key", data.getQueryParameter("public_key"));
                                        auth.put("callback_url", data.getQueryParameter("callback_url"));
                                    } else if (url.startsWith("tg:setlanguage") || url.startsWith("tg://setlanguage")) {
                                        url = url.replace("tg:setlanguage", "tg://telegram.org").replace("tg://setlanguage", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        lang = data.getQueryParameter("lang");
                                    } else if (url.startsWith("tg:addtheme") || url.startsWith("tg://addtheme")) {
                                        url = url.replace("tg:addtheme", "tg://telegram.org").replace("tg://addtheme", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        theme = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:settings") || url.startsWith("tg://settings")) {
                                        if (url.contains("themes") || url.contains("theme")) {
                                            open_settings = 2;
                                        } else if (url.contains("devices")) {
                                            open_settings = 3;
                                        } else if (url.contains("folders")) {
                                            open_settings = 4;
                                        } else if (url.contains("change_number")) {
                                            open_settings = 5;
                                        } else if (url.contains("language")) {
                                            open_settings = 10;
                                        } else if (url.contains("auto_delete")) {
                                            open_settings = 11;
                                        } else if (url.contains("phone_privacy")) {
                                            open_settings = 14;
                                        } else if (url.contains("privacy")) {
                                            open_settings = 12;
                                        } else if (url.contains("?enablelogs")) {
                                            open_settings = 7;
                                        } else if (url.contains("?sendlogs")) {
                                            open_settings = 8;
                                        } else if (url.contains("?disablelogs")) {
                                            open_settings = 9;
                                        } else if (url.contains("premium_sms")) {
                                            open_settings = 13;
                                        } else if (url.contains("login_email")) {
                                            open_settings = 15;
                                        } else {
                                            open_settings = 1;
                                        }
                                    } else if ((url.startsWith("tg:search") || url.startsWith("tg://search"))) {
                                        url = url.replace("tg:search", "tg://telegram.org").replace("tg://search", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        searchQuery = data.getQueryParameter("query");
                                        if (searchQuery != null) {
                                            searchQuery = searchQuery.trim();
                                        } else {
                                            searchQuery = "";
                                        }
                                    } else if ((url.startsWith("tg:calllog") || url.startsWith("tg://calllog"))) {
                                        showCallLog = true;
                                    } else if ((url.startsWith("tg:call") || url.startsWith("tg://call"))) {
                                        if (UserConfig.getInstance(currentAccount).isClientActivated()) {
                                            final String extraForceCall = "extra_force_call";
                                            final String slug = data.getQueryParameter("slug");
                                            if (!TextUtils.isEmpty(slug)) {
                                                conferenceSlug = slug;
                                            } else if (ContactsController.getInstance(currentAccount).contactsLoaded || intent.hasExtra(extraForceCall)) {
                                                final String callFormat = data.getQueryParameter("format");
                                                final String callUserName = data.getQueryParameter("name");
                                                final String callPhone = data.getQueryParameter("phone");
                                                final List<TLGen_Contact> contacts = findContacts(callUserName, callPhone, false);

                                                if (contacts.isEmpty() && callPhone != null) {
                                                    newContactName = callUserName;
                                                    newContactPhone = callPhone;
                                                    newContactAlert = true;
                                                } else {
                                                    if (contacts.size() == 1) {
                                                        push_user_id = contacts.get(0).user_id;
                                                    }

                                                    if (push_user_id == 0) {
                                                        callSearchQuery = callUserName != null ? callUserName : "";
                                                    }

                                                    if ("video".equalsIgnoreCase(callFormat)) {
                                                        videoCallUser = true;
                                                    } else {
                                                        audioCallUser = true;
                                                    }

                                                    needCallAlert = true;
                                                }
                                            } else {
                                                final Intent copyIntent = new Intent(intent);
                                                copyIntent.removeExtra(EXTRA_ACTION_TOKEN);
                                                copyIntent.putExtra(extraForceCall, true);
                                                ContactsLoadingObserver.observe((contactsLoaded) -> handleIntent(copyIntent, true, false, false), 1000);
                                            }
                                        }
                                    } else if ((url.startsWith("tg:scanqr") || url.startsWith("tg://scanqr"))) {
                                        scanQr = true;
                                    } else if ((url.startsWith("tg:addcontact") || url.startsWith("tg://addcontact"))) {
                                        url = url.replace("tg:addcontact", "tg://telegram.org").replace("tg://addcontact", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        newContactName = data.getQueryParameter("name");

                                        // use getQueryParameters to keep the "+" sign
                                        List<String> phoneParams = data.getQueryParameters("phone");
                                        if (phoneParams != null && phoneParams.size() > 0) {
                                            newContactPhone = phoneParams.get(0);
                                        }
                                        newContact = true;
                                    } else if (url.startsWith("tg:addlist") || url.startsWith("tg://addlist")) {
                                        url = url.replace("tg:addlist", "tg://telegram.org").replace("tg://addlist", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        folderSlug = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:message") || url.startsWith("tg://message")) {
                                        url = url.replace("tg:message", "tg://telegram.org").replace("tg://message", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        chatLinkSlug = data.getQueryParameter("slug");
                                    } else if (url.startsWith("tg:stars_topup") || url.startsWith("tg://stars_topup")) {
                                        url = url.replace("tg:stars_topup", "tg://telegram.org").replace("tg://stars_topup", "tg://telegram.org");
                                        data = Uri.parse(url);
                                        long balance = 0;
                                        try {
                                            balance = (int) Long.parseLong(data.getQueryParameter("balance"));
                                            if (balance < 0 || balance >= Integer.MAX_VALUE) balance = 0;
                                        } catch (Exception e) {
                                            FileLog.e(e);
                                        }
                                        String purpose = data.getQueryParameter("purpose");
                                        StarsController.getInstance(intentAccount[0]).showStarsTopup(this, balance, purpose);
                                    } else if (url.startsWith("tg:ton") || url.startsWith("tg://ton")) {
                                        if (progress != null) {
                                            progress.end();
                                        }
                                        // the built-in wallet, as the settings' Money row; without it the Gram Earnings
                                        if (MessagesController.getInstance(intentAccount[0]).config.walletAvailable.get()) {
                                            presentFragment(new org.telegram.ui.Wallet.WalletActivity());
                                        } else {
                                            presentFragment(new TONIntroActivity());
                                        }
                                        return pushOpened;


                                    } else if (url.startsWith("tg:stars") || url.startsWith("tg://stars")) {
                                        if (progress != null) {
                                            progress.end();
                                        }
                                        presentFragment(new StarsIntroActivity());
                                        return pushOpened;
                                    } else if (url.startsWith("tg:send_gift") || url.startsWith("tg://send_gift")) {
                                        String toParam = data.getQueryParameter("to");
                                        if (toParam != null && toParam.startsWith("@")) {
                                            toParam = toParam.substring(1);
                                        }
                                        final String to = toParam;
                                        if (TextUtils.isEmpty(to)) {
                                            if (progress != null) {
                                                progress.end();
                                            }
                                            GiftRecipientSheet.open(BirthdayController.getInstance(currentAccount).getState());
                                            return pushOpened;
                                        }

                                        long toId = 0;
                                        try {
                                            toId = Long.parseLong(to);
                                        } catch (Exception e) {}

                                        if (toId != 0) {
                                            if (progress != null) {
                                                progress.end();
                                            }
                                            final TLObject obj = MessagesController.getInstance(currentAccount).getUserOrChat(toId);
                                            if (obj == null) {
                                                BaseFragment lastFragment = LaunchActivity.getLastFragment();
                                                if (lastFragment != null) {
                                                    if (lastFragment instanceof ChatActivity) {
                                                        ((ChatActivity) lastFragment).shakeContent();
                                                    }
                                                }
                                                return pushOpened;
                                            }
                                            new GiftSheet(this, intentAccount[0], toId, null)
                                                .show();
                                            return pushOpened;
                                        }

                                        if (progress != null) {
                                            progress.init();
                                        }
                                        final Runnable cancel = MessagesController.getInstance(intentAccount[0]).getUserNameResolver().resolve(to, null, (peerId) -> {
                                            if (progress != null) {
                                                progress.end();
                                            }

                                            final TLObject obj = peerId == null ? null : MessagesController.getInstance(currentAccount).getUserOrChat(peerId);
                                            if (obj == null) {
                                                BaseFragment lastFragment = LaunchActivity.getLastFragment();
                                                if (lastFragment != null) {
                                                    if (lastFragment instanceof ChatActivity) {
                                                        ((ChatActivity) lastFragment).shakeContent();
                                                    }
                                                }
                                                return;
                                            }

                                            new GiftSheet(this, intentAccount[0], peerId, null)
                                                .show();
                                        });
                                        if (progress != null && cancel != null) {
                                            progress.onCancel(cancel);
                                        }

                                        return pushOpened;
                                    } else {
                                        unsupportedUrl = url.replace("tg://", "").replace("tg:", "");
                                        int index;
                                        if ((index = unsupportedUrl.indexOf('?')) >= 0) {
                                            unsupportedUrl = unsupportedUrl.substring(0, index);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                        if (intent.hasExtra(EXTRA_ACTION_TOKEN)) {
                            final boolean success = UserConfig.getInstance(currentAccount).isClientActivated() && "tg".equals(scheme) && unsupportedUrl == null;
                            final Action assistAction = new AssistActionBuilder()
                                    .setActionToken(intent.getStringExtra(EXTRA_ACTION_TOKEN))
                                    .setActionStatus(success ? Action.Builder.STATUS_TYPE_COMPLETED : Action.Builder.STATUS_TYPE_FAILED)
                                    .build();
                            FirebaseUserActions.getInstance(this).end(assistAction);
                            intent.removeExtra(EXTRA_ACTION_TOKEN);
                        }
                        if (code != null || UserConfig.getInstance(currentAccount).isClientActivated()) {
                            if (phone != null || phoneHash != null) {
                                AlertDialog cancelDeleteProgressDialog = new AlertDialog(LaunchActivity.this, AlertDialog.ALERT_TYPE_SPINNER);
                                cancelDeleteProgressDialog.setCanCancel(false);
                                cancelDeleteProgressDialog.show();

                                TLMethod_account_sendConfirmPhoneCode req = new TLMethod_account_sendConfirmPhoneCode();
                                req.hash = phoneHash;
                                req.settings = new TLGen_CodeSettings();
                                req.settings.allow_flashcall = false;
                                req.settings.allow_app_hash = req.settings.allow_firebase = PushListenerController.GooglePushListenerServiceProvider.INSTANCE.hasServices();
                                SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", Activity.MODE_PRIVATE);
                                if (req.settings.allow_app_hash) {
                                    preferences.edit().putString("sms_hash", BuildVars.getSmsHash()).apply();
                                } else {
                                    preferences.edit().remove("sms_hash").apply();
                                }

                                Bundle params = new Bundle();
                                params.putString("phone", phone);

                                String finalPhone = phone;
                                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                                    cancelDeleteProgressDialog.dismiss();
                                    if (error == null) {
                                        presentFragment(new LoginActivity().cancelAccountDeletion(finalPhone, params, (TLGen_auth_SentCode_sentCode) response));
                                    } else {
                                        AlertsCreator.processError(currentAccount, error, getActionBarLayout().getLastFragment(), req);
                                    }
                                }), ConnectionsManager.RequestFlagFailOnServerErrors);
                            } else if (username != null || group != null || sticker != null || emoji != null || contactToken != null || folderSlug != null || message != null || game != null || voicechat != null || videochat || auth != null || unsupportedUrl != null || lang != null || code != null || wallPaper != null || inputInvoiceSlug != null || uniqueGiftSlug != null || channelId != null || theme != null || login != null || chatLinkSlug != null || auctionSlug != null || stargiftPreviewSlug != null) {
                                if (message != null && message.startsWith("@")) {
                                    message = " " + message;
                                }
                                if (username != null && !TextUtils.isEmpty(noPaidMessagesToken)) {
                                    openNoPaidMessagesLink(intentAccount[0], username, noPaidMessagesToken, progress);
                                } else if (contactToken != null && !TextUtils.isEmpty(noPaidMessagesToken)) {
                                    openNoPaidMessagesContactLink(intentAccount[0], contactToken, noPaidMessagesToken, progress);
                                } else {
                                    runLinkRequest(intentAccount[0], username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, login, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, 0, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, startApp, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, auctionSlug, stargiftPreviewSlug, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, taskId, openDirect, optionId);
                                }
                            } else {
                                try (Cursor cursor = getContentResolver().query(intent.getData(), null, null, null, null)) {
                                    if (cursor != null) {
                                        if (cursor.moveToFirst()) {
                                            long userId = cursor.getLong(cursor.getColumnIndex(ContactsContract.Data.DATA4));
                                            int accountId = Utilities.parseInt(cursor.getString(cursor.getColumnIndex(ContactsContract.RawContacts.ACCOUNT_NAME)));
                                            for (int a = -1; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
                                                int i = a == -1 ? intentAccount[0] : a;
                                                if ((a == -1 && MessagesStorage.getInstance(i).containsLocalDialog(userId)) || UserConfig.getInstance(i).getClientUserId() == accountId) {
                                                    intentAccount[0] = i;
                                                    switchToAccount(intentAccount[0], true);
                                                    break;
                                                }
                                            }
                                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                                            push_user_id = userId;
                                            String mimeType = cursor.getString(cursor.getColumnIndex(ContactsContract.Data.MIMETYPE));
                                            if (TextUtils.equals(mimeType, "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call")) {
                                                audioCallUser = true;
                                            } else if (TextUtils.equals(mimeType, "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call.video")) {
                                                videoCallUser = true;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    FileLog.e(e);
                                }
                            }
                        }
                    }
                } else if (intent.getAction().equals("org.telegram.messenger.OPEN_ACCOUNT")) {
                    open_settings = 1;
                } else if (intent.getAction().equals("new_dialog")) {
                    open_new_dialog = 1;
                } else if (intent.getAction().startsWith("com.tmessages.openchat")) {
//                    Integer chatIdInt = intent.getIntExtra("chatId", 0);
                    long chatId = intent.getLongExtra("chatId", 0);
//                    Integer userIdInt = intent.getIntExtra("userId", 0);
                    long[] storyDialogIds = intent.getLongArrayExtra("storyDialogIds");
                    int storyId = intent.getIntExtra("storyId", -1);
                    long userId = intent.getLongExtra("userId", 0);
                    int encId = intent.getIntExtra("encId", 0);
                    int widgetId = intent.getIntExtra("appWidgetId", 0);
                    long topicId = intent.getLongExtra("topicId", 0);
                    final String oauth_url = intent.getStringExtra("oauth_url");
                    if (oauth_url != null) {
                        final TLMethod_messages_requestUrlAuth req = new TLMethod_messages_requestUrlAuth();
                        req.url = oauth_url;
                        req.flags |= 4;
                        ConnectionsManager.getInstance(intentAccount[0]).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                            final BaseFragment fragment = getSafeLastFragment();
                            if (response != null) {
                                if (response instanceof TLGen_UrlAuthResult_urlAuthResultRequest) {
                                    OAuthSheet.handle(false, currentAccount, req, (TLGen_UrlAuthResult_urlAuthResultRequest) response);
                                } else if (response instanceof TLGen_UrlAuthResult_urlAuthResultAccepted) {
                                    OAuthSheet.handle(false, currentAccount, req, (TLGen_UrlAuthResult_urlAuthResultAccepted) response);
                                } else if (response instanceof TLGen_UrlAuthResult_urlAuthResultDefault) {
                                    AlertsCreator.showOpenUrlAlert(fragment, oauth_url, false, true);
                                }
                            } else if (error != null) {
                                if ("URL_EXPIRED".equalsIgnoreCase(error.text)) {
                                    OAuthSheet.getBulletinFactory()
                                        .createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.BotAuthLoggedInFailTitle), LocaleController.getString(R.string.BotAuthLoggedInFailNoDomain))
                                        .show();
                                } else {
                                    OAuthSheet.getBulletinFactory().showForError(error);
                                }
                            }
                        }), ConnectionsManager.RequestFlagFailOnServerErrors);
                        pushOpened = true;
                    } else if (widgetId != 0) {
                        open_settings = 6;
                        open_widget_edit = widgetId;
                        open_widget_edit_type = intent.getIntExtra("appWidgetType", 0);
                    } else {
                        if (push_msg_id == 0) {
                            push_msg_id = intent.getIntExtra("message_id", 0);
                        }
                        if (storyId != -1) {
                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                            push_chat_id = chatId;
                            push_user_id = userId;
                            push_story_id = storyId;
                        } else if (storyDialogIds != null) {
                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                            push_story_dids = storyDialogIds;
//                            push_story_id = intent.getIntExtra("storyId", 0);
                            showDialogsList = true;
                        } else if (chatId != 0) {
                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                            push_chat_id = chatId;
                            push_topic_id = topicId;
                        } else if (userId != 0) {
                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                            push_user_id = userId;
                        } else if (encId != 0) {
                            NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                            push_enc_id = encId;
                        } else {
                            showDialogsList = true;
                        }
                    }
                } else if (intent.getAction().startsWith(OpenAttachedMenuBotReceiver.ACTION)) {
                    botId = intent.getLongExtra("botId", 0);
                    if (botId != 0) {
                        openBot = true;
                    }
                } else if (intent.getAction().equals("com.tmessages.openplayer")) {
                    showPlayer = true;
                } else if (intent.getAction().equals("org.tmessages.openlocations")) {
                    showLocations = true;
                } else if (action.equals("voip_chat")) {
                    showGroupVoip = true;
                }
            }
        }
        if (UserConfig.getInstance(currentAccount).isClientActivated()) {
            if (searchQuery != null) {
                final BaseFragment lastFragment = actionBarLayout.getLastFragmentIncludeMainTabs();
                if (lastFragment instanceof DialogsActivity) {
                    final DialogsActivity dialogsActivity = (DialogsActivity) lastFragment;
                    if (dialogsActivity.isMainDialogList()) {
                        if (dialogsActivity.getFragmentView() != null && isNew) {
                            dialogsActivity.search(searchQuery, true);
                        } else {
                            dialogsActivity.setInitialSearchString(searchQuery);
                        }
                    }
                } else {
                    showDialogsList = true;
                }
            }

            if (push_story_id > 0) {
                NotificationsController.getInstance(intentAccount[0]).processSeenStoryReactions(UserConfig.getInstance(intentAccount[0]).getClientUserId(), push_story_id);
                long storyDialogId = UserConfig.getInstance(currentAccount).getClientUserId();
                if (push_user_id != 0) {
                    storyDialogId = push_user_id;
                } else if (push_chat_id != 0) {
                    storyDialogId = -push_chat_id;
                }
                openStory(storyDialogId, push_story_id, storyDialogId == UserConfig.getInstance(currentAccount).getClientUserId());
            } else if (push_story_dids != null) {
                NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                openStories(push_story_dids, true);
            } else if (push_user_id != 0) {
                if (audioCallUser || videoCallUser) {
                    if (needCallAlert) {
                        final BaseFragment lastFragment = actionBarLayout.getLastFragment();
                        if (lastFragment != null) {
                            AlertsCreator.createCallDialogAlert(lastFragment, lastFragment.getMessagesController().getUser(push_user_id), videoCallUser);
                        }
                    } else {
                        VoIPPendingCall.startOrSchedule(this, push_user_id, videoCallUser, AccountInstance.getInstance(intentAccount[0]));
                    }
                } else {
                    Bundle args = new Bundle();
                    args.putLong("user_id", push_user_id);
                    if (push_msg_id != 0) {
                        args.putInt("message_id", push_msg_id);
                    }
                    if (mainFragmentsStack.isEmpty() || MessagesController.getInstance(intentAccount[0]).checkCanOpenChat(args, mainFragmentsStack.get(mainFragmentsStack.size() - 1))) {
                        ChatActivity fragment = new ChatActivity(args);
                        if (getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true))) {
                            pushOpened = true;
                            LaunchActivity.dismissAllWeb();
                        }
                    }
                }
            } else if (push_chat_id != 0) {
                Bundle args = new Bundle();
                args.putLong("chat_id", push_chat_id);
                if (push_msg_id != 0) {
                    args.putInt("message_id", push_msg_id);
                }
                if (mainFragmentsStack.isEmpty() || MessagesController.getInstance(intentAccount[0]).checkCanOpenChat(args, mainFragmentsStack.get(mainFragmentsStack.size() - 1))) {
                    ChatActivity fragment = new ChatActivity(args);

                    if (push_topic_id > 0) {
                        TLRPC.TL_forumTopic topic = MessagesController.getInstance(currentAccount).getTopicsController().findTopic(push_chat_id, push_topic_id);
                        FileLog.d("LaunchActivity openForum " + push_chat_id + " " + push_topic_id + " TL_forumTopic " + topic);
                        if (topic != null) {
                            ForumUtilities.applyTopic(fragment, MessagesStorage.TopicKey.of(-push_chat_id, push_topic_id));
                        } else {
                            boolean finalIsNew = isNew;
                            long finalPush_chat_id = push_chat_id;
                            long finalPush_topic_id = push_topic_id;
                            MessagesController.getInstance(currentAccount).getTopicsController().loadTopic(push_chat_id, push_topic_id,
                                    () -> opex_lambda$handleIntent$15(finalPush_chat_id, finalPush_topic_id, fragment));
                            return true;
                        }
                    }
                    if (getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true))) {
                        pushOpened = true;
                        LaunchActivity.dismissAllWeb();
                    }
                }
            } else if (push_enc_id != 0) {
                Bundle args = new Bundle();
                args.putInt("enc_id", push_enc_id);
                ChatActivity fragment = new ChatActivity(args);
                if (getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true))) {
                    pushOpened = true;
                    LaunchActivity.dismissAllWeb();
                }
            } else if (showDialogsList) {
                if (!AndroidUtilities.isTablet()) {
                    actionBarLayout.removeAllFragments();
                } else {
                    if (layersActionBarLayout != null && !layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(false);
                    }
                }
                pushOpened = false;
                isNew = false;
            } else if (showPlayer) {
                if (!actionBarLayout.getFragmentStack().isEmpty()) {
                    BaseFragment fragment = actionBarLayout.getFragmentStack().get(0);
                    fragment.showDialog(new AudioPlayerAlert(this, null));
                }
                pushOpened = false;
            } else if (showLocations) {
                if (!actionBarLayout.getFragmentStack().isEmpty()) {
                    BaseFragment fragment = actionBarLayout.getFragmentStack().get(0);
                    fragment.showDialog(new SharingLocationsAlert(this, info -> {
                        intentAccount[0] = info.messageObject.currentAccount;
                        switchToAccount(intentAccount[0], true);

                        LocationActivity locationActivity = new LocationActivity(2);
                        locationActivity.setMessageObject(info.messageObject);
                        final long dialog_id = info.messageObject.getDialogId();
                        locationActivity.setDelegate((location, live, notify, scheduleDate, payStars) -> SendMessagesHelper.getInstance(intentAccount[0]).sendMessage(SendMessagesHelper.SendMessageParams.of(location, dialog_id, null, null, null, null, notify, scheduleDate, 0)));
                        presentFragment(locationActivity);
                    }, null));
                }
                pushOpened = false;
            } else if (exportingChatUri != null) {
                runImportRequest(exportingChatUri, documentsUrisArray);
            } else if (importingStickers != null) {
                AndroidUtilities.runOnUIThread(() -> {
                    if (!actionBarLayout.getFragmentStack().isEmpty()) {
                        BaseFragment fragment = actionBarLayout.getFragmentStack().get(0);
                        fragment.showDialog(new StickersAlert(this, importingStickersSoftware, importingStickers, importingStickersEmoji, null));
                    }
                });
                pushOpened = false;
            } else if (videoPath != null || voicePath != null || photoPathsArray != null || sendingText != null || documentsPathsArray != null || contactsToSend != null || documentsUrisArray != null) {
                if (!AndroidUtilities.isTablet()) {
                    NotificationCenter.getInstance(intentAccount[0]).postNotificationName(NotificationCenter.closeChats);
                }
                if (dialogId == 0) {
                    openDialogsToSend(false);
                    pushOpened = true;
                } else {
                    ArrayList<MessagesStorage.TopicKey> dids = new ArrayList<>();
                    dids.add(MessagesStorage.TopicKey.of(dialogId, 0));
                    didSelectDialogs(null, dids, null, false, true, 0, 0, null);
                }
            } else if (open_settings == 7 || open_settings == 8 || open_settings == 9) {
                CharSequence bulletinText = null;
                boolean can = BuildVars.DEBUG_PRIVATE_VERSION; // TODO: check source
                if (!can) {
                    bulletinText = "Locked in release.";
                } else if (open_settings == 7) {
                    bulletinText = "Logs enabled.";
                    ApplicationLoader.applicationContext.getSharedPreferences("systemConfig", Context.MODE_PRIVATE).edit().putBoolean("logsEnabled", BuildVars.LOGS_ENABLED = true).commit();
                } else if (open_settings == 8) {
                    ProfileActivity.sendLogs(LaunchActivity.this, false);
                } else if (open_settings == 9) {
                    bulletinText = "Logs disabled.";
                    ApplicationLoader.applicationContext.getSharedPreferences("systemConfig", Context.MODE_PRIVATE).edit().putBoolean("logsEnabled", BuildVars.LOGS_ENABLED = false).commit();
                }

                if (bulletinText != null) {
                    BaseFragment fragment = actionBarLayout.getLastFragment();
                    if (fragment != null) {
                        BulletinFactory.of(fragment).createSimpleBulletin(R.raw.info, bulletinText).show();
                    }
                }
            } else if (open_settings != 0) {
                BaseFragment fragment;
                boolean closePrevious = false;
                if (open_settings == 1) {
                    fragment = new SettingsActivity();
                } else if (open_settings == 2) {
                    fragment = new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC);
                } else if (open_settings == 3) {
                    fragment = new SessionsActivity(0);
                } else if (open_settings == 4) {
                    fragment = new FiltersSetupActivity();
                } else if (open_settings == 5) {
                    fragment = new ActionIntroActivity(ActionIntroActivity.ACTION_TYPE_CHANGE_PHONE_NUMBER);
                    closePrevious = true;
                } else if (open_settings == 6) {
                    fragment = new EditWidgetActivity(open_widget_edit_type, open_widget_edit);
                } else if (open_settings == 10) {
                    fragment = new LanguageSelectActivity();
                } else if (open_settings == 11) {
                    fragment = new AutoDeleteMessagesActivity();
                } else if (open_settings == 12) {
                    fragment = new PrivacySettingsActivity();
                } else if (open_settings == 14) {
                    fragment = new PrivacyControlActivity(ContactsController.PRIVACY_RULES_TYPE_PHONE);
                } else if (open_settings == 15) {

                    ConnectionsManager.getInstance(currentAccount).sendRequest(new TLMethod_account_getPassword(), (response, error) -> {
                        if (response != null) {
                            TLGen_account_Password password = (TLGen_account_Password) response;
                            AndroidUtilities.runOnUIThread(() -> {
                                openEmailSettings(password);
                            });
                        }
                    }, ConnectionsManager.RequestFlagFailOnServerErrors | ConnectionsManager.RequestFlagWithoutLogin);

                    fragment = null;
                } else if (ApplicationLoader.applicationLoaderInstance != null) {
                    fragment = ApplicationLoader.applicationLoaderInstance.openSettings(open_settings);
                } else {
                    fragment = null;
                }
                boolean closePreviousFinal = closePrevious;
                if (open_settings == 6) {
                    getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true));
                } else {
                    AndroidUtilities.runOnUIThread(() -> presentFragment(fragment, closePreviousFinal, false));
                }
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (open_new_dialog != 0) {
                Bundle args = new Bundle();
                args.putBoolean("destroyAfterSelect", true);
                getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(new ContactsActivity(args)).setNoAnimation(true));
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (callSearchQuery != null) {
                final Bundle args = new Bundle();
                args.putBoolean("destroyAfterSelect", true);
                args.putBoolean("returnAsResult", true);
                args.putBoolean("onlyUsers", true);
                args.putBoolean("allowSelf", false);
                final ContactsActivity contactsFragment = new ContactsActivity(args);
                contactsFragment.setInitialSearchString(callSearchQuery);
                final boolean videoCall = videoCallUser;
                contactsFragment.setDelegate((user, param, activity) -> opex_lambda$handleIntent$22(videoCall, intentAccount, user, param, activity));
                getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(contactsFragment).setRemoveLast(actionBarLayout.getLastFragment() instanceof ContactsActivity));
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (scanQr) {
                ActionIntroActivity fragment = new ActionIntroActivity(ActionIntroActivity.ACTION_TYPE_QR_LOGIN);
                fragment.setQrLoginDelegate(code -> {
                    AlertDialog progressDialog = new AlertDialog(LaunchActivity.this, AlertDialog.ALERT_TYPE_SPINNER);
                    progressDialog.setCanCancel(false);
                    progressDialog.show();
                    byte[] token = Base64.decode(code.substring("tg://login?token=".length()), Base64.URL_SAFE);
                    TLMethod_auth_acceptLoginToken req = new TLMethod_auth_acceptLoginToken();
                    req.token = token;
                    ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                        try {
                            progressDialog.dismiss();
                        } catch (Exception ignore) {
                        }
                        if (!(response instanceof TLGen_Authorization)) {
                            AndroidUtilities.runOnUIThread(() -> AlertsCreator.showSimpleAlert(fragment, LocaleController.getString(R.string.AuthAnotherClient), LocaleController.getString(R.string.ErrorOccurred) + "\n" + error.text));
                        }
                    }));
                });
                getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true));
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (!TextUtils.isEmpty(conferenceSlug)) {
                GroupCallSheet.show(this, currentAccount, 0, conferenceSlug, progress);
            } else if (newContact) {
                final NewContactBottomSheet fragment = new NewContactBottomSheet(actionBarLayout.getLastFragment(), this);
                if (newContactName != null) {
                    final String[] names = newContactName.split(" ", 2);
                    fragment.setInitialName(names[0], names.length > 1 ? names[1] : null);
                }
                if (newContactPhone != null) {
                    fragment.setInitialPhoneNumber(PhoneFormat.stripExceptNumbers(newContactPhone, true), false);
                }
                fragment.show();
               // getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(fragment).setNoAnimation(true));
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (showGroupVoip) {
                GroupCallActivity.create(this, AccountInstance.getInstance(currentAccount), null, null, false, null);
                if (GroupCallActivity.groupCallInstance != null) {
                    GroupCallActivity.groupCallUiVisible = true;
                }
            } else if (newContactAlert) {
                final BaseFragment lastFragment = actionBarLayout.getLastFragment();
                if (lastFragment != null && lastFragment.getParentActivity() != null) {
                    final String finalNewContactName = newContactName;
                    final String finalNewContactPhone = NewContactBottomSheet.getPhoneNumber(this, UserConfig.getInstance(currentAccount).getCurrentUser(), newContactPhone, false);
                    final AlertDialog newContactAlertDialog = new AlertDialog.Builder(lastFragment.getParentActivity())
                            .setTitle(LocaleController.getString(R.string.NewContactAlertTitle))
                            .setMessage(AndroidUtilities.replaceTags(LocaleController.formatString("NewContactAlertMessage", R.string.NewContactAlertMessage, PhoneFormat.getInstance().format(finalNewContactPhone))))
                            .setPositiveButton(LocaleController.getString(R.string.NewContactAlertButton), (d, i) ->
                                    opex_lambda$handleIntent$27(lastFragment, finalNewContactPhone, finalNewContactName, d, i))
                            .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                            .create();
                    lastFragment.showDialog(newContactAlertDialog);
                    pushOpened = true;
                }
            } else if (showCallLog) {
                getActionBarLayout().presentFragment(new INavigationLayout.NavigationParams(new CallLogActivity()).setNoAnimation(true));
                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
                pushOpened = true;
            } else if (openBot) {
                processAttachedMenuBotFromShortcut(botId);
                pushOpened = false;
            }
        }
        if (!pushOpened && !isNew) {
            if (AndroidUtilities.isTablet()) {
                if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
                    if (layersActionBarLayout.getFragmentStack().isEmpty()) {
                        layersActionBarLayout.addFragmentToStack(getClientNotActivatedFragment(), INavigationLayout.FORCE_NOT_ATTACH_VIEW);
                    }
                } else {
                    if (actionBarLayout.getFragmentStack().isEmpty()) {
                        MainTabsActivity mainTabsActivity = new MainTabsActivity();
                        DialogsActivity dialogsActivity = mainTabsActivity.prepareDialogsActivity(null);
                        if (searchQuery != null) {
                            dialogsActivity.setInitialSearchString(searchQuery);
                        }
                        actionBarLayout.addFragmentToStack(mainTabsActivity, INavigationLayout.FORCE_NOT_ATTACH_VIEW);
                    }
                }
            } else {
                if (actionBarLayout.getFragmentStack().isEmpty()) {
                    if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
                        actionBarLayout.addFragmentToStack(getClientNotActivatedFragment(), INavigationLayout.FORCE_NOT_ATTACH_VIEW);
                    } else {
                        MainTabsActivity mainTabsActivity = new MainTabsActivity();
                        DialogsActivity dialogsActivity = mainTabsActivity.prepareDialogsActivity(null);
                        if (searchQuery != null) {
                            dialogsActivity.setInitialSearchString(searchQuery);
                        }
                        actionBarLayout.addFragmentToStack(mainTabsActivity, INavigationLayout.FORCE_NOT_ATTACH_VIEW);
                    }
                }
            }
            if (rebuildFragments) {
                actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                if (AndroidUtilities.isTablet()) {
                    layersActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }
            }
        }
        if (isVoipAnswerIntent) {
            if (intent != null && VOIP_ANSWER_TOKEN.equals(intent.getStringExtra(EXTRA_VOIP_ANSWER_TOKEN))) {
                if (intent.hasExtra("group_call_invite_msg_id")) {
                    VoIPGroupNotification.answer(this, intentAccount[0], intent.getIntExtra("group_call_invite_msg_id", 0));
                } else {
                    VoIPPreNotificationService.answer(this);
                }
            }
        } else if (isVoipIntent) {
            VoIPFragment.show(this, intentAccount[0]);
        }
        if (!showGroupVoip && (intent == null || !Intent.ACTION_MAIN.equals(intent.getAction())) && GroupCallActivity.groupCallInstance != null) {
            GroupCallActivity.groupCallInstance.dismiss();
        }
        if (!showGroupVoip && (intent == null || !Intent.ACTION_MAIN.equals(intent.getAction())) && RtmpStreamActivity.instance != null) {
            RtmpStreamActivity.instance.dismiss();
        }

        intent.setAction(null);
        return pushOpened;
    }

    public void openEmailSettings(TLGen_account_Password currentPassword) {
        final LoginActivity loginActivity = new LoginActivity().changeEmail(() -> {
            Bulletin.LottieLayout layout = new Bulletin.LottieLayout(this, null);
            layout.setAnimation(R.raw.email_check_inbox);
            layout.textView.setText(LocaleController.getString(R.string.YourLoginEmailChangedSuccess));
            int duration = Bulletin.DURATION_SHORT;

            BaseFragment fragment = getLastFragment();
            if (fragment != null) {
                Bulletin.make(fragment, layout, duration).show();
                try {
                    fragment.fragmentView.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP, HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING);
                } catch (Exception ignored) {}
            }
        });

        if (currentPassword != null && currentPassword.login_email_pattern != null) {
            SpannableStringBuilder spannable = SpannableStringBuilder.valueOf(currentPassword.login_email_pattern);
            int startIndex = currentPassword.login_email_pattern.indexOf('*');
            int endIndex = currentPassword.login_email_pattern.lastIndexOf('*');
            if (startIndex != endIndex && startIndex != -1 && endIndex != -1) {
                TextStyleSpan.TextStyleRun run = new TextStyleSpan.TextStyleRun();
                run.flags |= TextStyleSpan.FLAG_STYLE_SPOILER;
                run.start = startIndex;
                run.end = endIndex + 1;
                spannable.setSpan(new TextStyleSpan(run), startIndex, endIndex + 1, 0);
            }

            new AlertDialog.Builder(this)
                    .setTitle(spannable)
                    .setMessage(LocaleController.getString(R.string.EmailLoginChangeMessage))
                    .setPositiveButton(LocaleController.getString(R.string.ChangeEmail), (dialog, which) -> presentFragment(loginActivity))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .show();
        } else {
            presentFragment(loginActivity);
        }
    }

    private static Pattern timestampPattern;
    public static int getTimestampFromLink(Uri data) {
        List<String> segments = data.getPathSegments();
        String timestampStr = null;
        if (segments.contains("video")) {
            timestampStr = data.getQuery();
        } else if (data.getQueryParameter("t") != null) {
            timestampStr = data.getQueryParameter("t");
        }
        if (!TextUtils.isEmpty(timestampStr)) {
            if (timestampPattern == null) {
                timestampPattern = Pattern.compile("^\\??(?:(\\d+)[dD])?(?:(\\d+)h)?(?:(\\d+)[mM])?(?:(\\d+)[sS])?$");
            }
            try {
                Matcher match = timestampPattern.matcher(timestampStr);
                if (match.matches()) {
                    final String D = match.group(1);
                    final String H = match.group(2);
                    final String M = match.group(3);
                    final String S = match.group(4);
                    final int d = TextUtils.isEmpty(D) ? 0 : Integer.parseInt(D);
                    final int h = TextUtils.isEmpty(H) ? 0 : Integer.parseInt(H);
                    final int m = TextUtils.isEmpty(M) ? 0 : Integer.parseInt(M);
                    final int s = TextUtils.isEmpty(S) ? 0 : Integer.parseInt(S);
                    return s + 60 * m + 60 * 60 * h + 60 * 60 * 24 * d;
                }
            } catch (Throwable ignore) {}
            try {
                return Integer.parseInt(timestampStr);
            } catch (Throwable ignore) {}
            if (timestampStr.contains(":")) {
                String[] parts = timestampStr.split(":");
                String ss = (parts.length - 1) < 0 ? "0" : parts[parts.length - 1];
                String ms = (parts.length - 2) < 0 ? "0" : parts[parts.length - 2];
                String hs = (parts.length - 3) < 0 ? "0" : parts[parts.length - 3];
                String ds = (parts.length - 4) < 0 ? "0" : parts[parts.length - 4];
                try {
                    int s = Integer.parseInt(ss);
                    int m = Integer.parseInt(ms);
                    int h = Integer.parseInt(hs);
                    int d = Integer.parseInt(ds);
                    return s + 60 * m + 60 * 60 * h + 60 * 60 * 24 * d;
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }
        }
        return -1;
    }

    private void openDialogsToSend(boolean animated) {
        Bundle args = new Bundle();
        args.putBoolean("onlySelect", true);
        args.putBoolean("canSelectTopics", true);
        args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_FORWARD);
        args.putBoolean("allowSwitchAccount", true);
        if (contactsToSend != null) {
            if (contactsToSend.size() != 1) {
                args.putString("selectAlertString", LocaleController.getString(R.string.SendMessagesToText));
                args.putString("selectAlertStringGroup", LocaleController.getString(R.string.SendContactToGroupText));
            }
        } else {
            args.putString("selectAlertString", LocaleController.getString(R.string.SendMessagesToText));
            args.putString("selectAlertStringGroup", LocaleController.getString(R.string.SendMessagesToGroupText));
        }
        DialogsActivity fragment = new DialogsActivity(args);
        fragment.setDelegate(this);
        if (videoPath != null || photoPathsArray != null && !photoPathsArray.isEmpty()) {
            final ArrayList<MediaController.PhotoEntry> shareEntries = new ArrayList<>();
            if (photoPathsArray != null && !photoPathsArray.isEmpty()) {
                shareEntries.addAll(ChatActivity.createEntriesFromMedia(photoPathsArray, false, null));
            }
            if (videoPath != null) {
                shareEntries.add(new MediaController.PhotoEntry(0, 0, 0, videoPath, 0, true, 0, 0, 0));
            }
            if (!shareEntries.isEmpty()) {
                if (!TextUtils.isEmpty(sendingText)) {
                    shareEntries.get(0).caption = sendingText;
                }
                fragment.setSharedMedia(shareEntries, sendingText);
            }
        } else if (!TextUtils.isEmpty(sendingText)) {
            final String url = ShareTopView.extractFirstUrl(sendingText);
            if (url != null) {
                fragment.setSharedLink(url, sendingText);
            } else {
                fragment.setSharedText(sendingText, sendingText);
            }
        }
        final boolean removeLast;
        if (AndroidUtilities.isTablet() && layersActionBarLayout != null) {
            removeLast = !layersActionBarLayout.getFragmentStack().isEmpty() && layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
        } else {
            removeLast = actionBarLayout.getFragmentStack().size() > 1 && actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
        }
        getActionBarLayout().presentFragment(fragment, removeLast, !animated, true, false);
        if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
            SecretMediaViewer.getInstance().closePhoto(false, false);
        } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().closePhoto(false, true);
        } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            ArticleViewer.getInstance().close(false, true);
        }
        StoryRecorder.destroyInstance();
        if (GroupCallActivity.groupCallInstance != null) {
            GroupCallActivity.groupCallInstance.dismiss();
        }
        if (RtmpStreamActivity.instance != null) {
            RtmpStreamActivity.instance.dismiss();
        }

        if (!animated) {
            if (AndroidUtilities.isTablet()) {
                actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
            }
        }
    }

    private int runCommentRequest(int intentAccount, Runnable dismissLoading, Integer messageId, Integer commentId, Long threadId, Integer taskId, TLGen_Chat chat) {
        return runCommentRequest(intentAccount, dismissLoading, messageId, commentId, threadId, taskId, null, chat, null, null, 0, -1);
    }

    private int runCommentRequest(int intentAccount, Runnable dismissLoading, Integer messageId, Integer commentId, Long threadId, Integer taskId, byte[] pollOptionId, TLGen_Chat chat, Runnable onOpened, String quote, int fromMessageId, int quoteOffset) {
        if (chat == null) {
            return 0;
        }
        TLMethod_messages_getDiscussionMessage req = new TLMethod_messages_getDiscussionMessage();
        req.peer = MessagesController.getInputPeer(chat);
        req.msg_id = commentId != null ? messageId : (int) (long) threadId;
        return ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            boolean chatOpened = false;
            if (response instanceof TLGen_messages_DiscussionMessage) {
                TLGen_messages_DiscussionMessage res = (TLGen_messages_DiscussionMessage) response;
                MessagesController.getInstance(intentAccount).putUsers(res.users, false);
                MessagesController.getInstance(intentAccount).putChats(res.chats, false);
                ArrayList<MessageObject> arrayList = new ArrayList<>();
                for (int a = 0, N = res.messages.size(); a < N; a++) {
                    arrayList.add(new MessageObject(UserConfig.selectedAccount, res.messages.get(a), true, true));
                }
                if (!arrayList.isEmpty() || chat.forum && threadId != null && threadId == 1) {
                    if (chat.forum) {
                        openTopicRequest(intentAccount, (int) (long) threadId, chat, commentId != null ? commentId : messageId, null, onOpened, quote, taskId, pollOptionId, fromMessageId, arrayList, quoteOffset);
                        chatOpened = true;
                    } else {
                        Bundle args = new Bundle();
                        args.putLong("chat_id", -arrayList.get(0).getDialogId());
                        args.putInt("message_id", Math.max(1, messageId));
                        ChatActivity chatActivity = new ChatActivity(args);
                        chatActivity.setThreadMessages(arrayList, chat, req.msg_id, res.read_inbox_max_id, res.read_outbox_max_id, null);
                        if (commentId != null) {
                            if (pollOptionId != null) {
                                chatActivity.highlightPollOptionId = pollOptionId;
                                chatActivity.setHighlightMessageId(commentId);
                            } else if (quote != null) {
                                chatActivity.setHighlightQuote(commentId, quote, quoteOffset);
                            } else {
                                chatActivity.highlightTaskId = taskId;
                                chatActivity.setHighlightMessageId(commentId);
                            }
                        } else if (threadId != null) {
                            if (pollOptionId != null) {
                                chatActivity.highlightPollOptionId = pollOptionId;
                                chatActivity.setHighlightMessageId(messageId);
                            } else if (quote != null) {
                                chatActivity.setHighlightQuote(messageId, quote, quoteOffset);
                            } else {
                                chatActivity.highlightTaskId = taskId;
                                chatActivity.setHighlightMessageId(messageId);
                            }
                        }
                        presentFragment(chatActivity);
                        chatOpened = true;
                    }
                }
            }
            if (!chatOpened) {
                try {
                    if (!mainFragmentsStack.isEmpty()) {
                        BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.ChannelPostDeleted)).show();
                    }
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }
            try {
                if (dismissLoading != null) {
                    dismissLoading.run();
                }
                if (onOpened != null) {
                    onOpened.run();
                }
            } catch (Exception e) {
                FileLog.e(e);
            }
        }));
    }

    private void openTopicRequest(int intentAccount, int topicId, TLGen_Chat chat, int messageId, TLRPC.TL_forumTopic forumTopic, Runnable whenDone, String quote, Integer taskId, byte[] pollOptionId, int fromMessageId, ArrayList<MessageObject> arrayList, int quoteOffset) {
        if (forumTopic == null) {
            forumTopic = MessagesController.getInstance(intentAccount).getTopicsController().findTopic(chat.id, topicId);
        }
        if (forumTopic == null) {
            TLMethod_messages_getForumTopicsByID getForumTopicsByID = new TLMethod_messages_getForumTopicsByID();
            getForumTopicsByID.peer = MessagesController.getInstance(currentAccount).getInputPeer(-chat.id);
            getForumTopicsByID.topics.add(topicId);
            ConnectionsManager.getInstance(intentAccount).sendRequest(getForumTopicsByID, (response2, error2) -> AndroidUtilities.runOnUIThread(() -> {
                if (error2 == null) {
                    TLGen_messages_ForumTopics topics = (TLGen_messages_ForumTopics) response2;
                    LongSparseArray<TLRPC.Message> messagesMap = new LongSparseArray<>();
                    for (int i = 0; i < topics.messages.size(); i++) {
                        messagesMap.put(topics.messages.get(i).id, topics.messages.get(i));
                    }
                    MessagesController.getInstance(intentAccount).putUsers(topics.users, false);
                    MessagesController.getInstance(intentAccount).putChats(topics.chats, false);

                    MessagesController.getInstance(intentAccount).getTopicsController().processTopics(chat.id, topics.topics, messagesMap, false, TopicsController.LOAD_TYPE_LOAD_UNKNOWN, -1);

                    TLRPC.TL_forumTopic topic = MessagesController.getInstance(intentAccount).getTopicsController().findTopic(chat.id, topicId);
                    openTopicRequest(intentAccount, topicId, chat, messageId, topic, whenDone, quote, taskId, pollOptionId, fromMessageId, arrayList, quoteOffset);
                };
            }));
            return;
        }
        BaseFragment lastFragment = !mainFragmentsStack.isEmpty() ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null;
        if (lastFragment instanceof ChatActivity && ((ChatActivity) lastFragment).getDialogId() == -chat.id && ((ChatActivity) lastFragment).isTopic && ((ChatActivity) lastFragment).getTopicId() == forumTopic.id) {
            if (quote != null) {
                ((ChatActivity) lastFragment).setHighlightQuote(messageId, quote, quoteOffset);
            }
            ((ChatActivity) lastFragment).highlightTaskId = taskId;
            ((ChatActivity) lastFragment).scrollToMessageId(messageId, fromMessageId, true, 0, true, 0, null, null);
        } else {
            Bundle args = new Bundle();
            args.putLong("chat_id", chat.id);
            if (messageId != forumTopic.id) {
                args.putInt("message_id", Math.max(1, messageId));
            }
            if (taskId != null) {
                args.putInt("task_id", taskId);
            }
            ChatActivity chatActivity = new ChatActivity(args);
            if (arrayList.isEmpty()) {
                TLRPC.Message message = new TLRPC.Message();
                message.id = 1;
                message.action = new TLGen_MessageAction_messageActionChannelMigrateFrom();
                arrayList.add(new MessageObject(intentAccount, message, false, false));
            }
            chatActivity.setThreadMessages(arrayList, chat, messageId, forumTopic.read_inbox_max_id, forumTopic.read_outbox_max_id, forumTopic);
            if (messageId != forumTopic.id) {
                if (quote != null) {
                    chatActivity.setHighlightQuote(messageId, quote, quoteOffset);
                } else {
                    chatActivity.highlightTaskId = taskId;
                    chatActivity.setHighlightMessageId(messageId);
                }
                chatActivity.scrollToMessageId(messageId, fromMessageId, true, 0, true, 0, null, null);
            }
            presentFragment(chatActivity);
        }
        if (whenDone != null) {
            whenDone.run();
        }
    }

    private String readImport(Uri uri) {
        final String filename = FileLoader.fixFileName(MediaController.getFileName(uri));
        if (filename != null && filename.endsWith(".zip")) {
            String content = null;
            try {
                try (ZipInputStream zis = new ZipInputStream(getContentResolver().openInputStream(uri))) {
                    ZipEntry zipEntry = zis.getNextEntry();
                    while (zipEntry != null) {
                        String name = zipEntry.getName();
                        if (name == null) {
                            zipEntry = zis.getNextEntry();
                            continue;
                        }
                        int idx = name.lastIndexOf("/");
                        if (idx >= 0) {
                            name = name.substring(idx + 1);
                        }
                        if (name.endsWith(".txt")) {
                            try {
                                int linesCount = 0;
                                BufferedReader r = new BufferedReader(new InputStreamReader(zis));
                                StringBuilder total = new StringBuilder();
                                for (String line; (line = r.readLine()) != null && linesCount < 100; ) {
                                    total.append(line).append('\n');
                                    linesCount++;
                                }
                                content = total.toString();
                            } catch (Exception e) {
                                FileLog.e(e);
                                return null;
                            }
                            break;
                        }
                        zipEntry = zis.getNextEntry();
                    }
                    zis.closeEntry();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            } catch (Exception e2) {
                FileLog.e(e2);
            }
            return content;
        } else {
            String content;
            InputStream inputStream = null;
            try {
                int linesCount = 0;
                inputStream = getContentResolver().openInputStream(uri);
                BufferedReader r = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder total = new StringBuilder();
                for (String line; (line = r.readLine()) != null && linesCount < 100; ) {
                    total.append(line).append('\n');
                    linesCount++;
                }
                content = total.toString();
            } catch (Exception e) {
                FileLog.e(e);
                return null;
            } finally {
                try {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e2) {
                    FileLog.e(e2);
                }
            }
            return content;
        }
    }

    private void runImportRequest(final Uri importUri,
                                  ArrayList<Uri> documents) {
        final int intentAccount = UserConfig.selectedAccount;
        final AlertDialog progressDialog = new AlertDialog(this, AlertDialog.ALERT_TYPE_SPINNER);
        final int[] requestId = new int[]{0};
        Runnable cancelRunnable = null;

        String content = readImport(importUri);
        if (content == null) return;
        final TLMethod_messages_checkHistoryImport req = new TLMethod_messages_checkHistoryImport();
        req.import_head = content;
        requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(
                () -> opex_lambda$runImportRequest$34(response, importUri, intentAccount, progressDialog), ConnectionsManager.RequestFlagFailOnServerErrors));
        final Runnable cancelRunnableFinal = cancelRunnable;
        progressDialog.setOnCancelListener(dialog -> {
            ConnectionsManager.getInstance(intentAccount).cancelRequest(requestId[0], true);
            if (cancelRunnableFinal != null) {
                cancelRunnableFinal.run();
            }
        });
        try {
            progressDialog.showDelayed(300);
        } catch (Exception ignore) {

        }
    }

    private void openGroupCall(AccountInstance accountInstance, TLGen_Chat chat, String hash) {
        VoIPHelper.startCall(chat, null, hash, false, this, mainFragmentsStack.get(mainFragmentsStack.size() - 1), accountInstance);
    }

    public void openMessage(long dialogId, int messageId, String quote, final Browser.Progress progress, int fromMessageId, final int quoteOffset, Integer task_id, byte[] pollOption) {
        if (dialogId < 0) {
            TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialogId);
            if (chat != null && ChatObject.isForum(chat)) {
                if (progress != null) {
                    progress.init();
                }
                openForumFromLink(dialogId, messageId, quote, task_id, pollOption, () -> {
                    if (progress != null) {
                        progress.end();
                    }
                }, fromMessageId, quoteOffset);
                return;
            }
        }
        if (progress != null) {
            progress.init();
        }
        Bundle args = new Bundle();
        if (dialogId >= 0) {
            args.putLong("user_id", dialogId);
        } else {
            TLGen_Chat chatLocal = MessagesController.getInstance(currentAccount).getChat(-dialogId);
            if (chatLocal != null && chatLocal.forum) {
                openForumFromLink(dialogId, messageId, quote, task_id, pollOption, () -> {
                    if (progress != null) {
                        progress.end();
                    }
                }, fromMessageId, quoteOffset);
                return;
            }
            args.putLong("chat_id", -dialogId);
        }
        args.putInt("message_id", messageId);
        BaseFragment lastFragment = !mainFragmentsStack.isEmpty() ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null;
        if (lastFragment == null || MessagesController.getInstance(currentAccount).checkCanOpenChat(args, lastFragment)) {
            AndroidUtilities.runOnUIThread(() -> {
                ChatActivity chatActivity = new ChatActivity(args);
                if (pollOption != null) {
                    chatActivity.highlightPollOptionId = pollOption;
                    chatActivity.setHighlightMessageId(messageId);
                } else if (task_id != null) {
                    chatActivity.highlightTaskId = task_id;
                    chatActivity.setHighlightMessageId(messageId);
                } else {
                    chatActivity.setHighlightQuote(messageId, quote, quoteOffset);
                }
                if (!(AndroidUtilities.isTablet() ? rightActionBarLayout : getActionBarLayout()).presentFragment(chatActivity) && dialogId < 0) {
                    TLMethod_channels_getChannels req = new TLMethod_channels_getChannels();
                    TLGen_InputChannel_inputChannel inputChannel = new TLGen_InputChannel_inputChannel();
                    inputChannel.channel_id = -dialogId;
                    req.id.add(inputChannel);
                    final int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                        if (progress != null) {
                            progress.end();
                        }
                        boolean notFound = true;
                        if (response instanceof TLGen_messages_Chats_chats) {
                            TLGen_messages_Chats_chats res = (TLGen_messages_Chats_chats) response;
                            if (!res.chats.isEmpty()) {
                                notFound = false;
                                MessagesController.getInstance(currentAccount).putChats(res.chats, false);
                                TLGen_Chat chat = res.chats.get(0);
                                if (chat != null && chat.forum) {
                                    openForumFromLink(-dialogId, messageId, null, task_id, pollOption, null, 0, -1);
                                }
                                if (lastFragment == null || MessagesController.getInstance(currentAccount).checkCanOpenChat(args, lastFragment)) {
                                    ChatActivity chatActivity2 = new ChatActivity(args);
                                    chatActivity.setHighlightQuote(messageId, quote, quoteOffset);
                                    getActionBarLayout().presentFragment(chatActivity2);
                                }
                            }
                        }
                        if (notFound) {
                            showAlertDialog(AlertsCreator.createNoAccessAlert(LaunchActivity.this, LocaleController.getString(R.string.DialogNotAvailable), LocaleController.getString(R.string.LinkNotFound), null));
                        }
                    }));
                    if (progress != null) {
                        progress.onCancel(() -> {
                            ConnectionsManager.getInstance(currentAccount).cancelRequest(reqId, true);
                        });
                    }
                } else {
                    if (progress != null) {
                        progress.end();
                    }
                }
            });
        }
    }

    /** A link from a QR code that removes the message fee: the token is imported, then the chat is opened. */
    private void openNoPaidMessagesLink(final int account, final String username, final String token, final Browser.Progress progress) {
        if (progress != null) {
            progress.init();
        }
        final MessagesController messagesController = MessagesController.getInstance(account);
        messagesController.getUserNameResolver().resolve(username, null, peerId -> {
            final TLGen_User user = peerId != null && peerId > 0 && peerId != Long.MAX_VALUE ? messagesController.getUser(peerId) : null;
            if (user == null || UserObject.isUserSelf(user)) {
                if (progress != null) {
                    progress.end();
                }
                if (user != null) {
                    openNoPaidMessagesChat(account, user.id, null);
                } else {
                    final BaseFragment fragment = getLastFragment();
                    if (fragment != null) {
                        BulletinFactory.of(fragment).createErrorBulletin(LocaleController.getString(R.string.NoUsernameFound)).show();
                    }
                }
                return;
            }
            importNoPaidMessagesToken(account, user, token, progress);
        });
    }

    /** t.me/contact/…?free=… (tg://contact?token=…&free=…): the user of the contact token, then the free token. */
    private void openNoPaidMessagesContactLink(final int account, final String contactToken, final String token, final Browser.Progress progress) {
        if (progress != null) {
            progress.init();
        }
        final MessagesController messagesController = MessagesController.getInstance(account);
        final TLMethod_contacts_importContactToken req = new TLMethod_contacts_importContactToken();
        req.token = contactToken;
        ConnectionsManager.getInstance(account).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            if (!(response instanceof TLGen_User)) {
                if (progress != null) {
                    progress.end();
                }
                FileLog.e("cant import contact token, err=" + (error == null ? null : error.text)); // (no token in the log)
                final BaseFragment fragment = getLastFragment();
                if (fragment != null) {
                    BulletinFactory.of(fragment).createErrorBulletin(LocaleController.getString(R.string.NoUsernameFound)).show();
                }
                return;
            }
            final TLGen_User user = (TLGen_User) response;
            messagesController.putUser(user, false);
            if (UserObject.isUserSelf(user)) {
                if (progress != null) {
                    progress.end();
                }
                openNoPaidMessagesChat(account, user.id, null);
                return;
            }
            importNoPaidMessagesToken(account, user, token, progress);
        }));
    }

    private void importNoPaidMessagesToken(final int account, final TLGen_User user, final String token, final Browser.Progress progress) {
        final MessagesController messagesController = MessagesController.getInstance(account);
        final TLMethod_contacts_importNoPaidMessagesToken req = new TLMethod_contacts_importNoPaidMessagesToken();
        req.user_id = messagesController.getInputUser(user);
        req.token = token;
        ConnectionsManager.getInstance(account).sendRequestTyped(req, AndroidUtilities::runOnUIThread, (res, err) -> {
            if (progress != null) {
                progress.end();
            }
            if (res != null) {
                messagesController.putUser(res, false);
                // the price of messages comes with the full user
                messagesController.loadFullUser(res, 0, true);
            }
            openNoPaidMessagesChat(account, user.id, err);
        });
    }

    private void openNoPaidMessagesChat(int account, long userId, @Nullable TLRPC.TL_error error) {
        final Bundle args = new Bundle();
        args.putLong("user_id", userId);
        final ChatActivity chatActivity = new ChatActivity(args);
        presentFragment(chatActivity);
        final TLGen_User user = MessagesController.getInstance(account).getUser(userId); // the link's account
        AndroidUtilities.runOnUIThread(() -> {
            if (error != null) {
                // e.g. a temporary code that has already expired
                BulletinFactory.of(chatActivity).showForError(error);
            } else if (user != null && !UserObject.isUserSelf(user)) {
                BulletinFactory.of(chatActivity).createSimpleBulletin(R.raw.contact_check, AndroidUtilities.replaceTags(LocaleController.formatString(R.string.NoPaidMessagesTokenImported, UserObject.getFirstName(user)))).show();
            }
        }, 300);
    }

    public static void i0(int intentAccount, int[] requestId, ct2 cancelRunnable) {
        cancelLinkRequest(intentAccount, requestId, cancelRunnable);
    }

    private static void cancelLinkRequest(int intentAccount, int[] requestId, Runnable cancelRunnable) {
        ConnectionsManager.getInstance(intentAccount).cancelRequest(requestId[0], true);
        if (cancelRunnable != null) {
            cancelRunnable.run();
        }
    }


    public static void F2(LaunchActivity owner, TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView resultWebView) {
        MessagesController.getInstance(owner.currentAccount).putUsers(resultWebView.users, false);
        BotGuardHelper.getInstance(owner.currentAccount).openGuardBotWebApp(resultWebView.bot_id,
                resultWebView.bot_id, resultWebView.query_id);
    }

    public static void l0(LaunchActivity owner, TLObject res) {
        owner.onBusinessLinkResolved(res);
    }

    private void onBusinessLinkResolved(TLObject res) {
        if (res instanceof TLGen_account_ResolvedBusinessChatLinks) {
            TLGen_account_ResolvedBusinessChatLinks resolvedLink = (TLGen_account_ResolvedBusinessChatLinks) res;

            MessagesController.getInstance(currentAccount).putUsers(resolvedLink.users, false);
            MessagesController.getInstance(currentAccount).putChats(resolvedLink.chats, false);
            MessagesStorage.getInstance(currentAccount).putUsersAndChats(resolvedLink.users, resolvedLink.chats, true, true);

            Bundle args = new Bundle();
            if (resolvedLink.peer instanceof TLGen_Peer_peerUser) {
                args.putLong("user_id", resolvedLink.peer.user_id);
            } else if (resolvedLink.peer instanceof TLGen_Peer_peerChat || resolvedLink.peer instanceof TLGen_Peer_peerChannel) {
                args.putLong("chat_id", resolvedLink.peer.channel_id);
            }
            ChatActivity chatActivity = new ChatActivity(args);
            chatActivity.setResolvedChatLink(resolvedLink);
            presentFragment(chatActivity, false, true);
        } else {
            showAlertDialog(AlertsCreator.createSimpleAlert(this, LocaleController.getString(R.string.BusinessLink), LocaleController.getString(R.string.BusinessLinkInvalid)));
        }
    }

    private void runLinkRequest(
        final int intentAccount,
        final String username,
        final String group,
        final String sticker,
        final String emoji,
        final String botUser,
        final String botChat,
        final String botChannel,
        final String botChatAdminParams,
        final String message,
        final String contactToken,
        final String folderSlug,
        String text, final boolean hasUrl,
        final Integer messageId,
        final Long channelId,
        final Long threadId,
        final Integer commentId,
        final String game,
        final HashMap<String, String> auth,
        final String lang,
        final String unsupportedUrl,
        final String code,
        final String loginToken,
        final TLGen_WallPaper_wallPaper wallPaper,
        final String inputInvoiceSlug,
        final String uniqueGiftSlug,
        final String theme,
        final String voicechat,
        final boolean videochat,
        final String livestream,
        final int state,
        final int videoTimestamp,
        final String setAsAttachBot,
        final String attachMenuBotToOpen,
        final String attachMenuBotChoose,
        final String botAppMaybe,
        final String botAppStartParam,
        final Browser.Progress progress,
        final boolean forceNotInternalForApps,
        final int storyId,
        final boolean liveStory,
        final int storyAlbumId,
        final int giftCollectionId,
        final String auctionSlug,
        String stargiftPreviewSlug,
        final boolean isBoost,
        final String chatLinkSlug,
        boolean botCompact,
        boolean botFullscreen,
        boolean openedTelegram,
        boolean openProfile,
        boolean forceRequest,
        String referrer,
        Integer taskId,
        boolean openDirect,
        byte[] pollOptionId
    ) {
        if (state == 0 && ChatActivity.SCROLL_DEBUG_DELAY && progress != null) {
            Runnable runnable = () -> runLinkRequest(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, 1, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, auctionSlug, stargiftPreviewSlug, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, taskId, openDirect, pollOptionId);
            progress.init();
            progress.onCancel(() -> AndroidUtilities.cancelRunOnUIThread(runnable));
            AndroidUtilities.runOnUIThread(runnable, 7500);
            return;
        } else if (state == 0 && UserConfig.getActivatedAccountsCount() >= 2 && auth != null) {
            AlertsCreator.createAccountSelectDialog(this, account -> {
                if (account != intentAccount) {
                    switchToAccount(account, true);
                }
                runLinkRequest(account, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, 1, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, auctionSlug, stargiftPreviewSlug, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, taskId, openDirect, pollOptionId);
            }).show();
            return;
        } else if (code != null) {
            if (NotificationCenter.getGlobalInstance().hasObservers(NotificationCenter.didReceiveSmsCode)) {
                NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.didReceiveSmsCode, code);
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(LaunchActivity.this);
                builder.setTitle(LocaleController.getString(R.string.AppName));
                builder.setMessage(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.OtherLoginCode, code)));
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                showAlertDialog(builder);
            }
            return;
        } else if (loginToken != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(LaunchActivity.this);
            builder.setTitle(LocaleController.getString(R.string.AuthAnotherClient));
            builder.setMessage(LocaleController.getString(R.string.AuthAnotherClientUrl));
            builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
            showAlertDialog(builder);
            return;
        }
        final AlertDialog progressDialog = new AlertDialog(this, AlertDialog.ALERT_TYPE_SPINNER);
        final Runnable dismissLoading = () -> {
            if (progress != null) {
                progress.end();
            }
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        };
        final int[] requestId = new int[]{0};
        Runnable cancelRunnable = null;

        if (contactToken != null) {
            TLMethod_contacts_importContactToken req = new TLMethod_contacts_importContactToken();
            req.token = contactToken;
            requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (response instanceof TLGen_User) {
                    TLGen_User user = (TLGen_User) response;
                    MessagesController.getInstance(intentAccount).putUser(user, false);
                    Bundle args = new Bundle();
                    args.putLong("user_id", user.id);
                    presentFragment(new ChatActivity(args));
                } else {
                    FileLog.e("cant import contact token. token=" + contactToken + " err=" + (error == null ? null : error.text));
                    BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.NoUsernameFound)).show();
                }

                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }));
        } else if (folderSlug != null) {
            TLMethod_chatlists_checkChatlistInvite req = new TLMethod_chatlists_checkChatlistInvite();
            req.slug = folderSlug;
            requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(
                    () -> opex_lambda$runLinkRequest$54(response, intentAccount, folderSlug, dismissLoading)));
        } else if (stargiftPreviewSlug != null) {
            requestId[0] = GiftAuctionController.getInstance(currentAccount).requestGiftAuctionBySlug(stargiftPreviewSlug, (res, err) -> {
                if (err != null) {
                    BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1))
                            .createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.GiftAuctionNotFound))
                            .show();
                } else if (res != null) {
                    GiftAuctionController.Auction auction = GiftAuctionController.getInstance(currentAccount).getAuction(res.gift.id);
                    if (auction != null) {
                        new StarGiftPreviewSheet(LaunchActivity.this, null, currentAccount, auction.gift.title, auction.previewAttributes, false).show();
                    }
                }

                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            });
        } else if (auctionSlug != null) {
            requestId[0] = GiftAuctionController.getInstance(currentAccount).requestGiftAuctionBySlug(auctionSlug, (res, err) -> {
                if (err != null) {
                    BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1))
                            .createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.GiftAuctionNotFound))
                            .show();
                } else if (res != null) {
                    AuctionJoinSheet.show(LaunchActivity.this, null, currentAccount, 0, res.gift.id, null);
                }

                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            });
        } else if (uniqueGiftSlug != null) {
            TLMethod_payments_getUniqueStarGift req = new TLMethod_payments_getUniqueStarGift();
            req.slug = uniqueGiftSlug;
            requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (error != null) {
                    final BaseFragment lastFragment = getSafeLastFragment();
                    if (lastFragment == null) return;
                    if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(error.text)) {
                        BulletinFactory.of(lastFragment)
                            .createSimpleBulletin(R.raw.fire_on, LocaleController.getString(R.string.UniqueGiftNotFoundBurned))
                            .show();
                    } else {
                        BulletinFactory.of(lastFragment)
                            .createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.UniqueGiftNotFound))
                            .show();
                    }
                } else if (response instanceof TLGen_payments_UniqueStarGift) {
                    final TLGen_payments_UniqueStarGift r = (TLGen_payments_UniqueStarGift) response;
                    MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                    MessagesController.getInstance(currentAccount).putChats(r.chats, false);
                    BaseFragment lastFragment = getSafeLastFragment();
                    if (r.gift instanceof TL_stars.TL_starGiftUnique) {
                        final TL_stars.TL_starGiftUnique gift = (TL_stars.TL_starGiftUnique) r.gift;
                        final StarGiftSheet sheet = new StarGiftSheet(this, intentAccount, 0, null).set(uniqueGiftSlug, gift, null);
                        if (lastFragment != null) {
                            if (lastFragment.getLastStoryViewer() != null && lastFragment.getLastStoryViewer().isFullyVisible()) {
                                lastFragment.getLastStoryViewer().showDialog(sheet);
                            } else {
                                lastFragment.showDialog(sheet);
                            }
                        } else {
                            sheet.show();
                        }
                    }
                }

                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }));
        } else if (inputInvoiceSlug != null) {
            TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
            TLGen_InputInvoice_inputInvoiceSlug invoiceSlug = new TLGen_InputInvoice_inputInvoiceSlug();
            invoiceSlug.slug = inputInvoiceSlug;
            req.invoice = invoiceSlug;
            requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (error != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(error.text)) {
                        BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.PaymentInvoiceSubscriptionLinkAlreadyPaid)).show();
                    } else {
                        BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.PaymentInvoiceLinkInvalid)).show();
                    }
                } else if (!LaunchActivity.this.isFinishing()) {
                    PaymentFormActivity paymentFormActivity = null;
                    if (response instanceof TLGen_payments_PaymentForm_paymentFormStars) {
                        Runnable callback = navigateToPremiumGiftCallback;
                        navigateToPremiumGiftCallback = null;
                        StarsController.getInstance(currentAccount).openPaymentForm(null, invoiceSlug, (TLGen_payments_PaymentForm_paymentFormStars) response, () -> {
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                        }, status -> {
                            if (callback != null && "paid".equals(status)) {
                                callback.run();
                            }
                        });
                        return;
                    } else if (response instanceof TLGen_payments_PaymentForm) {
                        TLGen_payments_PaymentForm form = (TLGen_payments_PaymentForm) response;
                        MessagesController.getInstance(intentAccount).putUsers(form.users, false);
                        paymentFormActivity = new PaymentFormActivity(form, inputInvoiceSlug, getActionBarLayout().getLastFragment());
                    } else if (response instanceof TLGen_payments_PaymentReceipt) {
                        paymentFormActivity = new PaymentFormActivity((TLGen_payments_PaymentReceipt) response);
                    }

                    if (paymentFormActivity != null) {
                        if (navigateToPremiumGiftCallback != null) {
                            Runnable callback = navigateToPremiumGiftCallback;
                            navigateToPremiumGiftCallback = null;
                            paymentFormActivity.setPaymentFormCallback(status -> {
                                if (status == PaymentFormActivity.InvoiceStatus.PAID) {
                                    callback.run();
                                }
                            });
                        }
                        presentFragment(paymentFormActivity);
                    }
                }

                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }));
        } else if (username != null) {
            if (progress != null) {
                progress.init();
            }
            MessagesController.getInstance(intentAccount).getUserNameResolver().resolve(username, referrer, (peerId) -> {
                if (peerId != null && peerId == Long.MAX_VALUE) {
                    try {
                        dismissLoading.run();
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                    new AlertDialog.Builder(this, null)
                        .setTitle(LocaleController.getString(R.string.AffiliateLinkExpiredTitle))
                        .setMessage(LocaleController.getString(R.string.AffiliateLinkExpiredText))
                        .setNegativeButton(LocaleController.getString(R.string.OK), null)
                        .show();
                    return;
                }
                if (!LaunchActivity.this.isFinishing()) {
                    boolean hideProgressDialog = true;
                    if (liveStory && peerId != null) {
                        hideProgressDialog = false;
                        MessagesController.getInstance(currentAccount).getStoriesController().resolveLiveStoryLink(peerId, storyItem -> {
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                            BaseFragment baseFragment = getLastFragment();
                            if (storyItem == null) {
                                BulletinFactory factory = BulletinFactory.global();
                                if (factory != null) {
                                    factory.createSimpleBulletin(R.raw.story_bomb2, LocaleController.getString(R.string.StoryNotFound)).show();
                                }
                                return;
                            } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                                BulletinFactory factory = BulletinFactory.global();
                                if (factory != null) {
                                    factory.createSimpleBulletin(R.raw.story_bomb1, LocaleController.getString(R.string.StoryNotFound)).show();
                                }
                                return;
                            }
                            if (baseFragment != null) {
                                storyItem.dialogId = peerId;
                                StoryViewer storyViewer = baseFragment.createOverlayStoryViewer();
                                storyViewer.instantClose();
                                storyViewer.open(this, storyItem, null);
                            }
                        });
                    } else if (storyId != 0 && peerId != null) {
                        hideProgressDialog = false;
                        MessagesController.getInstance(currentAccount).getStoriesController().resolveStoryLink(peerId, storyId, storyItem -> {
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                            BaseFragment baseFragment = getLastFragment();
                            if (storyItem == null) {
                                BulletinFactory factory = BulletinFactory.global();
                                if (factory != null) {
                                    factory.createSimpleBulletin(R.raw.story_bomb2, LocaleController.getString(R.string.StoryNotFound)).show();
                                }
                                return;
                            } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                                BulletinFactory factory = BulletinFactory.global();
                                if (factory != null) {
                                    factory.createSimpleBulletin(R.raw.story_bomb1, LocaleController.getString(R.string.StoryNotFound)).show();
                                }
                                return;
                            }
                            if (baseFragment != null) {
                                storyItem.dialogId = peerId;
                                StoryViewer storyViewer = baseFragment.createOverlayStoryViewer();
                                storyViewer.instantClose();
                                storyViewer.open(this, storyItem, null);
                            }
                        });
                    } else if (storyAlbumId != 0 && peerId != null) {
                        hideProgressDialog = false;
                        MessagesController.getInstance(currentAccount).getStoriesController().resolveStoryAlbumLink(peerId, storyAlbumId, storyAlbum -> {
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                            BaseFragment baseFragment = getLastFragment();
                            if (storyAlbum == null) {
                                BulletinFactory factory = BulletinFactory.global();
                                if (factory != null) {
                                    factory.createSimpleBulletin(R.raw.story_bomb2, LocaleController.getString(R.string.StoryAlbumNotFound)).show();
                                }
                                return;
                            }

                            Bundle args = new Bundle();
                            if (peerId > 0) {
                                args.putLong("user_id", peerId);
                                args.putBoolean("my_profile", peerId == UserConfig.getInstance(currentAccount).getClientUserId());
                            } else {
                                args.putLong("chat_id", -peerId);
                            }
                            args.putInt("open_story_album_id", storyAlbumId);

                            ProfileActivity fragment = new ProfileActivity(args);
                            presentFragment(fragment);
                        });
                    } else if (peerId != null && actionBarLayout != null && (game == null && voicechat == null || game != null && peerId > 0 || voicechat != null && peerId > 0 || videochat && peerId < 0 || livestream != null && peerId < 0)) {
                        if (!TextUtils.isEmpty(botAppMaybe)) {
                            final TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            if (user != null && user.bot) {
                                if (user.bot_attach_menu && !MediaDataController.getInstance(intentAccount).botInAttachMenu(user.id)) {
                                    final TLMethod_messages_getAttachMenuBot getAttachMenuBot = new TLMethod_messages_getAttachMenuBot();
                                    getAttachMenuBot.bot = MessagesController.getInstance(intentAccount).getInputUser(peerId);
                                    ConnectionsManager.getInstance(intentAccount).sendRequest(getAttachMenuBot, (response1, error1) -> AndroidUtilities.runOnUIThread(() -> {
                                        if (error1 != null) {
                                            AndroidUtilities.runOnUIThread(() -> runLinkRequest(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, null, null, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, auctionSlug, stargiftPreviewSlug, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, taskId, openDirect, pollOptionId));
                                        } else if (response1 instanceof TLGen_AttachMenuBotsBot) {
                                            TLGen_AttachMenuBotsBot bot = (TLGen_AttachMenuBotsBot) response1;
                                            TLGen_AttachMenuBot_attachMenuBot attachBot = bot.bot;
                                            final boolean botAttachable = attachBot != null && (attachBot.show_in_side_menu || attachBot.show_in_attach_menu);
                                            if ((attachBot.inactive || attachBot.side_menu_disclaimer_needed) && botAttachable) {
                                                WebAppDisclaimerAlert.show(this, (allowSendMessage) -> {
                                                    attachBot.inactive = false;
                                                    attachBot.request_write_access = false;

                                                    TLMethod_messages_toggleBotInAttachMenu botRequest = new TLMethod_messages_toggleBotInAttachMenu();
                                                    botRequest.bot = MessagesController.getInstance(intentAccount).getInputUser(peerId);
                                                    botRequest.enabled = true;
                                                    botRequest.write_allowed = true;

                                                    ConnectionsManager.getInstance(intentAccount).sendRequest(botRequest, (response2, error2) -> AndroidUtilities.runOnUIThread(() -> {
                                                        if (TLGen_Bool.boolTrue.is(response2)) {
                                                            MediaDataController.getInstance(intentAccount).loadAttachMenuBots(false, true, null);
                                                        }
                                                    }), ConnectionsManager.RequestFlagInvokeAfter | ConnectionsManager.RequestFlagFailOnServerErrors);
                                                    processWebAppBot(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, false, storyAlbumId, giftCollectionId, isBoost, chatLinkSlug, user, dismissLoading, botAttachable, true, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, openDirect);
                                                }, null, progress != null ? progress::end : null);
                                            } else if (attachBot.request_write_access || forceNotInternalForApps) {
                                                AtomicBoolean allowWrite = new AtomicBoolean(true);
                                                AlertsCreator.createBotLaunchAlert(getLastFragment(), allowWrite, user, () -> {
                                                    SharedPrefsHelper.setWebViewConfirmShown(currentAccount, peerId, true);

                                                    attachBot.inactive = false;
                                                    attachBot.request_write_access = !allowWrite.get();

                                                    TLMethod_messages_toggleBotInAttachMenu botRequest = new TLMethod_messages_toggleBotInAttachMenu();
                                                    botRequest.bot = MessagesController.getInstance(intentAccount).getInputUser(peerId);
                                                    botRequest.write_allowed = allowWrite.get();

                                                    ConnectionsManager.getInstance(intentAccount).sendRequest(botRequest, (response2, error2) -> AndroidUtilities.runOnUIThread(() -> {
                                                        if (TLGen_Bool.boolTrue.is(response2)) {
                                                            MediaDataController.getInstance(intentAccount).loadAttachMenuBots(false, true, null);
                                                        }
                                                    }), ConnectionsManager.RequestFlagInvokeAfter | ConnectionsManager.RequestFlagFailOnServerErrors);
                                                    processWebAppBot(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, false, storyAlbumId, giftCollectionId, isBoost, chatLinkSlug, user, dismissLoading, false, false, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, openDirect);
                                                });
                                            } else {
                                                processWebAppBot(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, false, storyAlbumId, giftCollectionId, isBoost, chatLinkSlug, user, dismissLoading, false, false, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, openDirect);
                                            }
                                        }
                                    }));
                                } else {
                                    processWebAppBot(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, false, storyAlbumId, giftCollectionId, isBoost, chatLinkSlug, user, dismissLoading, false, false, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, openDirect);
                                }
                                return;
                            }
                        }

                        if (isBoost) {
                            TLGen_Chat chat = MessagesController.getInstance(intentAccount).getChat(-peerId);
                            if (ChatObject.isBoostSupported(chat)) {
                                processBoostDialog(peerId, dismissLoading, progress);
                                return;
                            }
                        }

                        if (botAppStartParam != null) {
                            TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            if (user != null && user.bot) {
                                MessagesController.getInstance(intentAccount).openApp(null, user, botAppStartParam, 0, progress, botCompact, botFullscreen);
                            }
                        } else if (setAsAttachBot != null && attachMenuBotToOpen == null) {
                            TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            if (user != null && user.bot) {
                                if (user.bot_attach_menu) {
                                    processAttachMenuBot(intentAccount, peerId, attachMenuBotChoose, user, setAsAttachBot, botAppStartParam);
                                } else {
                                    BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.BotCantAddToAttachMenu)).show();
                                }
                            } else {
                                BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.BotSetAttachLinkNotBot)).show();
                            }
                        } else if (messageId != null && (commentId != null || threadId != null) && peerId < 0) {
                            TLGen_Chat chat = MessagesController.getInstance(intentAccount).getChat(-peerId);
                            requestId[0] = runCommentRequest(intentAccount, dismissLoading, messageId, commentId, threadId, null, chat);
                            if (requestId[0] != 0) {
                                hideProgressDialog = false;
                            }
                        } else if (game != null) {
                            Bundle args = new Bundle();
                            args.putBoolean("onlySelect", true);
                            args.putBoolean("cantSendToChannels", true);
                            args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_BOT_SHARE);
                            args.putString("selectAlertString", LocaleController.getString(R.string.SendGameToText));
                            args.putString("selectAlertStringGroup", LocaleController.getString(R.string.SendGameToGroupText));
                            DialogsActivity fragment = new DialogsActivity(args);
                            TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            fragment.setDelegate((fragment1, dids, message1, param, notify, scheduleDate, scheduleRepeatPeriod, topicsFragment) -> {
                                long did = dids.get(0).dialogId;
                                TLRPC.TL_inputMediaGame inputMediaGame = new TLRPC.TL_inputMediaGame();
                                inputMediaGame.id = new TLGen_InputGame_inputGameShortName();
                                inputMediaGame.id.short_name = game;
                                inputMediaGame.id.bot_id = MessagesController.getInstance(intentAccount).getInputUser(user);
                                SendMessagesHelper.getInstance(intentAccount).sendGame(MessagesController.getInstance(intentAccount).getInputPeer(did), inputMediaGame, 0, 0);

                                Bundle args1 = new Bundle();
                                args1.putBoolean("scrollToTopOnResume", true);
                                if (DialogObject.isEncryptedDialog(did)) {
                                    args1.putInt("enc_id", DialogObject.getEncryptedChatId(did));
                                } else if (DialogObject.isUserDialog(did)) {
                                    args1.putLong("user_id", did);
                                } else {
                                    args1.putLong("chat_id", -did);
                                }
                                if (MessagesController.getInstance(intentAccount).checkCanOpenChat(args1, fragment1)) {
                                    NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                                    getActionBarLayout().presentFragment(new ChatActivity(args1), true, false, true, false);
                                }
                                return true;
                            });
                            final boolean removeLast;
                            if (AndroidUtilities.isTablet()) {
                                removeLast = !layersActionBarLayout.getFragmentStack().isEmpty() && layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
                            } else {
                                removeLast = actionBarLayout.getFragmentStack().size() > 1 && actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
                            }
                            getActionBarLayout().presentFragment(fragment, removeLast, true, true, false);
                            if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
                                SecretMediaViewer.getInstance().closePhoto(false, false);
                            } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
                                PhotoViewer.getInstance().closePhoto(false, true);
                            } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
                                ArticleViewer.getInstance().close(false, true);
                            }
                            StoryRecorder.destroyInstance();
                            if (GroupCallActivity.groupCallInstance != null) {
                                GroupCallActivity.groupCallInstance.dismiss();
                            }
                            if (RtmpStreamActivity.instance != null) {
                                RtmpStreamActivity.instance.dismiss();
                            }
                            if (AndroidUtilities.isTablet()) {
                                actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                                rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                            }
                        } else if (botChat != null || botChannel != null) {
                            final TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            if (user == null || user.bot && user.bot_nochats) {
                                try {
                                    if (!mainFragmentsStack.isEmpty()) {
                                        BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.BotCantJoinGroups)).show();
                                    }
                                } catch (Exception e) {
                                    FileLog.e(e);
                                }
                                return;
                            }
                            Bundle args = new Bundle();
                            args.putBoolean("onlySelect", true);
                            args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_ADD_USERS_TO);
                            args.putBoolean("resetDelegate", false);
                            args.putBoolean("closeFragment", false);
                            args.putBoolean("allowGroups", botChat != null);
                            args.putBoolean("allowChannels", botChannel != null);
                            final String botHash = TextUtils.isEmpty(botChat) ? (TextUtils.isEmpty(botChannel) ? null : botChannel) : botChat;
//                            args.putString("addToGroupAlertString", LocaleController.formatString("AddToTheGroupAlertText", R.string.AddToTheGroupAlertText, UserObject.getUserName(user), "%1$s"));
                            DialogsActivity fragment = new DialogsActivity(args);
                            fragment.setDelegate((fragment12, dids, message1, param, notify, scheduleDate, scheduleRepeatPeriod, topicsFragment) -> {
                                long did = dids.get(0).dialogId;

                                TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-did);
                                if (chat != null && (chat.creator || chat.admin_rights != null && chat.admin_rights.add_admins)) {
                                    MessagesController.getInstance(intentAccount).checkIsInChat(false, chat, user, (isInChatAlready, currentRights, currentRank) -> AndroidUtilities.runOnUIThread(() -> {
                                        TLRPC.TL_chatAdminRights requestingRights = null;
                                        if (botChatAdminParams != null) {
                                            String[] adminParams = botChatAdminParams.split("\\+| ");
                                            requestingRights = new TLRPC.TL_chatAdminRights();
                                            final int count = adminParams.length;
                                            for (int i = 0; i < count; ++i) {
                                                String adminParam = adminParams[i];
                                                switch (adminParam) {
                                                    case "change_info":
                                                        requestingRights.change_info = true;
                                                        break;
                                                    case "post_messages":
                                                        requestingRights.post_messages = true;
                                                        break;
                                                    case "edit_messages":
                                                        requestingRights.edit_messages = true;
                                                        break;
                                                    case "add_admins":
                                                    case "promote_members":
                                                        requestingRights.add_admins = true;
                                                        break;
                                                    case "delete_messages":
                                                        requestingRights.delete_messages = true;
                                                        break;
                                                    case "ban_users":
                                                    case "restrict_members":
                                                        requestingRights.ban_users = true;
                                                        break;
                                                    case "invite_users":
                                                        requestingRights.invite_users = true;
                                                        break;
                                                    case "pin_messages":
                                                        requestingRights.pin_messages = true;
                                                        break;
                                                    case "manage_video_chats":
                                                    case "manage_call":
                                                        requestingRights.manage_call = true;
                                                        break;
                                                    case "manage_chat":
                                                    case "other":
                                                        requestingRights.other = true;
                                                        break;
                                                    case "anonymous":
                                                        requestingRights.anonymous = true;
                                                        break;
                                                    case "manage_topics":
                                                    case "manage_topic":
                                                        requestingRights.manage_topics = true;
                                                        break;
                                                }
                                            }
                                        }
                                        TLRPC.TL_chatAdminRights editRights = null;
                                        if (requestingRights != null || currentRights != null) {
                                            if (requestingRights == null) {
                                                editRights = currentRights;
                                            } else if (currentRights == null) {
                                                editRights = requestingRights;
                                            } else {
                                                editRights = currentRights;
                                                editRights.change_info = requestingRights.change_info || editRights.change_info;
                                                editRights.post_messages = requestingRights.post_messages || editRights.post_messages;
                                                editRights.edit_messages = requestingRights.edit_messages || editRights.edit_messages;
                                                editRights.add_admins = requestingRights.add_admins || editRights.add_admins;
                                                editRights.delete_messages = requestingRights.delete_messages || editRights.delete_messages;
                                                editRights.ban_users = requestingRights.ban_users || editRights.ban_users;
                                                editRights.invite_users = requestingRights.invite_users || editRights.invite_users;
                                                editRights.pin_messages = requestingRights.pin_messages || editRights.pin_messages;
                                                editRights.manage_call = requestingRights.manage_call || editRights.manage_call;
                                                editRights.anonymous = requestingRights.anonymous || editRights.anonymous;
                                                editRights.other = requestingRights.other || editRights.other;
                                            }
                                        }
                                        if (isInChatAlready && requestingRights == null && !TextUtils.isEmpty(botHash)) {
                                            final Runnable onFinish = () -> {
                                                NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);

                                                Bundle args1 = new Bundle();
                                                args1.putBoolean("scrollToTopOnResume", true);
                                                args1.putLong("chat_id", chat.id);
                                                if (!MessagesController.getInstance(currentAccount).checkCanOpenChat(args1, fragment)) {
                                                    return;
                                                }
                                                ChatActivity chatActivity = new ChatActivity(args1);
                                                presentFragment(chatActivity, true, false);
                                            };
                                            MessagesController.getInstance(currentAccount).addUserToChat(chat.id, user, 0, botHash, fragment, true, onFinish, null);
                                        } else {
                                            ChatRightsEditActivity editRightsActivity = new ChatRightsEditActivity(user.id, -did, editRights, null, null, currentRank, ChatRightsEditActivity.TYPE_ADD_BOT, true, !isInChatAlready, botHash);
                                            editRightsActivity.setDelegate(new ChatRightsEditActivity.ChatRightsEditActivityDelegate() {
                                                @Override
                                                public void didSetRights(int rights, TLRPC.TL_chatAdminRights rightsAdmin, TLRPC.TL_chatBannedRights rightsBanned, String rank) {
                                                    fragment.removeSelfFromStack();
                                                    NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                                                }

                                                @Override
                                                public void didChangeOwner(TLGen_User user) {
                                                }
                                            });
                                            getActionBarLayout().presentFragment(editRightsActivity, false);
                                        }
                                    }));
                                } else {
                                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                                    builder.setTitle(LocaleController.getString(R.string.AddBot));
                                    String chatName = chat == null ? "" : chat.title;
                                    builder.setMessage(AndroidUtilities.replaceTags(LocaleController.formatString("AddMembersAlertNamesText", R.string.AddMembersAlertNamesText, UserObject.getUserName(user), chatName)));
                                    builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
                                    builder.setPositiveButton(LocaleController.getString(R.string.AddBot), (di, i) -> {
                                        Bundle args12 = new Bundle();
                                        args12.putBoolean("scrollToTopOnResume", true);
                                        args12.putLong("chat_id", -did);

                                        ChatActivity chatActivity = new ChatActivity(args12);
                                        NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                                        MessagesController.getInstance(intentAccount).addUserToChat(-did, user, 0, botHash, chatActivity, null);
                                        getActionBarLayout().presentFragment(chatActivity, true, false, true, false);
                                    });
                                    builder.show();
                                }
                                return true;
                            });
                            presentFragment(fragment);
                        } else {
                            long dialog_id;
                            boolean isBot = false;
                            final Bundle args = new Bundle();
                            final TLGen_User user = MessagesController.getInstance(intentAccount).getUser(peerId);
                            if (peerId < 0) {
                                final TLGen_Chat chat = MessagesController.getInstance(intentAccount).getChat(-peerId);
                                if (openDirect && chat.linked_monoforum_id != 0) {
                                    final TLGen_Chat directChat = MessagesController.getInstance(intentAccount).getChat(chat.linked_monoforum_id);
                                    if (directChat == null) {
                                        final TLMethod_channels_getFullChannel req = new TLMethod_channels_getFullChannel();
                                        req.channel = MessagesController.getInputChannel(chat);
                                        ConnectionsManager.getInstance(intentAccount).sendRequest(req, (res3, err) -> AndroidUtilities.runOnUIThread(() -> {
                                            if (res3 instanceof TLGen_messages_ChatFull) {
                                                final TLGen_messages_ChatFull r = (TLGen_messages_ChatFull) res3;
                                                MessagesController.getInstance(intentAccount).putUsers(r.users, false);
                                                MessagesController.getInstance(intentAccount).putChats(r.chats, false);
                                                MessagesStorage.getInstance(intentAccount).putUsersAndChats(r.users, r.chats, false, true);

                                                final TLGen_Chat directChat2 = MessagesController.getInstance(intentAccount).getChat(chat.linked_monoforum_id);
                                                if (directChat2 == null) {
                                                    try {
                                                        dismissLoading.run();
                                                    } catch (Exception e) {
                                                        FileLog.e(e);
                                                    }
                                                    return;
                                                }

                                                runLinkRequest(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, botAppMaybe, botAppStartParam, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, auctionSlug, stargiftPreviewSlug, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, taskId, openDirect, pollOptionId);
                                            } else {
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                            }
                                        }));
                                        return;
                                    }
                                    args.putLong("chat_id", chat.linked_monoforum_id);
                                    dialog_id = -chat.linked_monoforum_id;
                                } else {
                                    args.putLong("chat_id", -peerId);
                                    dialog_id = peerId;
                                }
                            } else {
                                args.putLong("user_id", peerId);
                                dialog_id = peerId;
                                if (text != null) {
                                    String textToSet = text;
                                    if (textToSet.startsWith("@")) {
                                        textToSet = " " + textToSet;
                                    }
                                    args.putString("start_text", textToSet);
                                }
                            }
                            if (botUser != null && user != null && user.bot) {
                                args.putString("botUser", botUser);
                                isBot = true;
                            }
                            if (navigateToPremiumBot) {
                                navigateToPremiumBot = false;
                                args.putBoolean("premium_bot", true);
                            }
                            if (messageId != null) {
                                args.putInt("message_id", messageId);
                                if (taskId != null) {
                                    args.putInt("task_id", taskId);
                                }
                                if (pollOptionId != null) {
                                    args.putByteArray("poll_option_id", pollOptionId);
                                }
                            }
                            if (voicechat != null) {
                                args.putString("voicechat", voicechat);
                            }
                            if (videochat) {
                                args.putBoolean("videochat", true);
                            }
                            if (livestream != null) {
                                args.putString("livestream", livestream);
                            }
                            if (videoTimestamp >= 0) {
                                args.putInt("video_timestamp", videoTimestamp);
                            }
                            if (attachMenuBotToOpen != null) {
                                args.putString("attach_bot", attachMenuBotToOpen);
                            }
                            if (setAsAttachBot != null) {
                                args.putString("attach_bot_start_command", setAsAttachBot);
                            }
                            BaseFragment lastFragment = !mainFragmentsStack.isEmpty() && voicechat == null ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null;
                            if (lastFragment == null || MessagesController.getInstance(intentAccount).checkCanOpenChat(args, lastFragment)) {
                                final boolean sameDialogId = lastFragment instanceof ChatActivity && ((ChatActivity) lastFragment).getDialogId() == dialog_id;
                                if (isBot && sameDialogId) {
                                    minimizeBotWebViews(lastFragment, dialog_id);
                                    ((ChatActivity) lastFragment).setBotUser(botUser);
                                } else if (attachMenuBotToOpen != null && sameDialogId) {
                                    ((ChatActivity) lastFragment).openAttachBotLayout(attachMenuBotToOpen);
                                } else {
                                    TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialog_id);
                                    if (openProfile || giftCollectionId > 0) {
                                        try {
                                            dismissLoading.run();
                                        } catch (Exception e) {
                                            FileLog.e(e);
                                        }
                                        if (LaunchActivity.this.isFinishing()) return;
                                        Bundle profile_args = new Bundle();
                                        if (peerId < 0) {
                                            profile_args.putLong("chat_id", -peerId);
                                        } else {
                                            profile_args.putLong("user_id", peerId);
                                        }
                                        if (giftCollectionId > 0) {
                                            profile_args.putBoolean("open_gifts", true);
                                            profile_args.putInt("open_gifts_collection", giftCollectionId);
                                            if (peerId == UserConfig.getInstance(currentAccount).getClientUserId()) {
                                                profile_args.putBoolean("my_profile", true);
                                            }
                                        }
                                        BotProfileWidgetActivity botPage = giftCollectionId > 0 ? null : BotProfileWidgetActivity.of(currentAccount, peerId);
                                        getActionBarLayout().presentFragment(botPage != null ? botPage : new ProfileActivity(profile_args));
                                    } else if (chat != null && chat.forum) {
                                        Long topicId = threadId;
                                        if (topicId == null && messageId != null) {
                                            topicId = (long) (int) messageId;
                                        }
                                        if (topicId != null && topicId != 0) {
                                            openForumFromLink(dialog_id, messageId, null, taskId, pollOptionId, () -> {
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                            }, 0, -1);
                                        } else {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", -dialog_id);
                                            if (voicechat != null) {
                                                bundle.putString("voicechat", voicechat);
                                            }
                                            if (videochat) {
                                                bundle.putBoolean("videochat", true);
                                            }
                                            presentFragment(TopicsFragment.getTopicsOrChat(this, bundle));
                                            try {
                                                dismissLoading.run();
                                            } catch (Exception e) {
                                                FileLog.e(e);
                                            }
                                        }
                                    } else {
                                        MessagesController.getInstance(intentAccount).ensureMessagesLoaded(dialog_id, messageId == null ? 0 : messageId, new MessagesController.MessagesLoadedCallback() {
                                            @Override
                                            public void onMessagesLoaded(boolean fromCache) {
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                                if (!LaunchActivity.this.isFinishing()) {
                                                    BaseFragment voipLastFragment;
                                                    if (livestream == null || !(lastFragment instanceof ChatActivity) || ((ChatActivity) lastFragment).getDialogId() != dialog_id) {
                                                        if (lastFragment instanceof ChatActivity && ((ChatActivity) lastFragment).getDialogId() == dialog_id && messageId == null) {
                                                            ChatActivity chatActivity = (ChatActivity) lastFragment;
                                                            ViewGroup v = chatActivity.getChatListView();
                                                            AndroidUtilities.shakeViewSpring(v, 5);
                                                            BotWebViewVibrationEffect.APP_ERROR.vibrate();

                                                            v = chatActivity.getChatActivityEnterView();
                                                            for (int i = 0; i < v.getChildCount(); i++) {
                                                                AndroidUtilities.shakeViewSpring(v.getChildAt(i), 5);
                                                            }
                                                            v = chatActivity.getActionBar();
                                                            for (int i = 0; i < v.getChildCount(); i++) {
                                                                AndroidUtilities.shakeViewSpring(v.getChildAt(i), 5);
                                                            }
                                                            voipLastFragment = lastFragment;
                                                        } else {
                                                            ChatActivity fragment = new ChatActivity(args);
                                                            getActionBarLayout().presentFragment(fragment);
                                                            voipLastFragment = fragment;
                                                        }
                                                    } else {
                                                        voipLastFragment = lastFragment;
                                                    }

                                                    AndroidUtilities.runOnUIThread(() -> {
                                                        if (livestream != null) {
                                                            AccountInstance accountInstance = AccountInstance.getInstance(currentAccount);
                                                            ChatObject.Call cachedCall = accountInstance.getMessagesController().getGroupCall(-dialog_id, false);
                                                            if (cachedCall != null) {
                                                                VoIPHelper.startCall(accountInstance.getMessagesController().getChat(-dialog_id), accountInstance.getMessagesController().getInputPeer(dialog_id), null, false, cachedCall == null || !cachedCall.call.rtmp_stream, LaunchActivity.this, voipLastFragment, accountInstance);
                                                            } else {
                                                                TLGen_ChatFull chatFull = accountInstance.getMessagesController().getChatFull(-dialog_id);
                                                                if (chatFull != null) {
                                                                    if (chatFull.call == null) {
                                                                        if (voipLastFragment.getParentActivity() != null) {
                                                                            BulletinFactory.of(voipLastFragment).createSimpleBulletin(R.raw.linkbroken, LocaleController.getString(R.string.InviteExpired)).show();
                                                                        }
                                                                    } else {
                                                                        accountInstance.getMessagesController().getGroupCall(-dialog_id, true, () -> AndroidUtilities.runOnUIThread(() -> {
                                                                            ChatObject.Call call = accountInstance.getMessagesController().getGroupCall(-dialog_id, false);
                                                                            VoIPHelper.startCall(accountInstance.getMessagesController().getChat(-dialog_id), accountInstance.getMessagesController().getInputPeer(dialog_id), null, false, call == null || !call.call.rtmp_stream, LaunchActivity.this, voipLastFragment, accountInstance);
                                                                        }));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }, 150);
                                                }
                                            }

                                            @Override
                                            public void onError() {
                                                if (!LaunchActivity.this.isFinishing()) {
                                                    BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                                                    AlertsCreator.showSimpleAlert(fragment, LocaleController.getString(R.string.JoinToGroupErrorNotExist));
                                                }
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                            }
                                        });
                                    }
                                    hideProgressDialog = false;
                                }
                            }
                        }
                    } else {
                        try {
                            BaseFragment lastFragment = LaunchActivity.getLastFragment();
                            if (lastFragment != null) {
                                if (lastFragment instanceof ChatActivity) {
                                    ((ChatActivity) lastFragment).shakeContent();
                                }
                                if (AndroidUtilities.isNumeric(username)) {
                                    BulletinFactory.of(lastFragment).createErrorBulletin(LocaleController.getString(R.string.NoPhoneFound)).show();
                                } else {
                                    BulletinFactory.of(lastFragment).createErrorBulletin(LocaleController.getString(R.string.NoUsernameFound)).show();
                                }
                            }
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                    }

                    if (hideProgressDialog) {
                        try {
                            dismissLoading.run();
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                    }
                }
            });
        } else if (group != null) {
            if (state == 0) {
                final TLMethod_messages_checkChatInvite req = new TLMethod_messages_checkChatInvite();
                req.hash = group;
                requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                    if (!LaunchActivity.this.isFinishing()) {
                        boolean hideProgressDialog = true;
                        if (error == null && actionBarLayout != null) {
                            TLGen_ChatInvite invite = (TLGen_ChatInvite) response;
                            if (invite.chat != null && (!ChatObject.isLeftFromChat(invite.chat) || !invite.chat.kicked && (ChatObject.isPublic(invite.chat) || invite instanceof TLGen_ChatInvite_chatInvitePeek || invite.chat.has_geo))) {
                                MessagesController.getInstance(intentAccount).putChat(invite.chat, false);
                                ArrayList<TLGen_Chat> chats = new ArrayList<>();
                                chats.add(invite.chat);
                                MessagesStorage.getInstance(intentAccount).putUsersAndChats(null, chats, false, true);
                                Bundle args = new Bundle();
                                args.putLong("chat_id", invite.chat.id);
                                if (mainFragmentsStack.isEmpty() || MessagesController.getInstance(intentAccount).checkCanOpenChat(args, mainFragmentsStack.get(mainFragmentsStack.size() - 1))) {
                                    boolean[] canceled = new boolean[1];
                                    progressDialog.setOnCancelListener(dialog -> canceled[0] = true);
                                    if (invite.chat.forum) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", invite.chat.id);
                                        presentFragment(TopicsFragment.getTopicsOrChat(this, bundle));
                                    } else {
                                        MessagesController.getInstance(intentAccount).ensureMessagesLoaded(-invite.chat.id, 0, new MessagesController.MessagesLoadedCallback() {
                                            @Override
                                            public void onMessagesLoaded(boolean fromCache) {
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                                if (canceled[0]) {
                                                    return;
                                                }
                                                ChatActivity fragment = new ChatActivity(args);
                                                if (invite instanceof TLGen_ChatInvite_chatInvitePeek) {
                                                    fragment.setChatInvite(invite);
                                                }
                                                getActionBarLayout().presentFragment(fragment);
                                            }

                                            @Override
                                            public void onError() {
                                                if (!LaunchActivity.this.isFinishing()) {
                                                    BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                                                    AlertsCreator.showSimpleAlert(fragment, LocaleController.getString(R.string.JoinToGroupErrorNotExist));
                                                }
                                                try {
                                                    dismissLoading.run();
                                                } catch (Exception e) {
                                                    FileLog.e(e);
                                                }
                                            }
                                        });
                                        hideProgressDialog = false;
                                    }

                                }
                            } else if (invite.subscription_pricing != null && !invite.can_refulfill_subscription) {
                                final long stars = invite.subscription_pricing.amount;
                                MessagesController.getInstance(intentAccount).putChat(invite.chat, false);
                                StarsController.getInstance(currentAccount).subscribeTo(group, invite, (status, dialogId) -> {
                                    if ("paid".equals(status) && dialogId != 0) {
                                        AndroidUtilities.runOnUIThread(() -> {
                                            BaseFragment lastFragment = getSafeLastFragment();
                                            if (lastFragment == null) return;
                                            BaseFragment chatActivity = ChatActivity.of(dialogId);
                                            lastFragment.presentFragment(chatActivity);

                                            TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialogId);
                                            if (chat != null) {
                                                AndroidUtilities.runOnUIThread(() -> {
                                                    BulletinFactory.of(chatActivity).createSimpleBulletin(R.raw.stars_send, LocaleController.getString(R.string.StarsSubscriptionCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsSubscriptionCompletedText", (int) stars, chat.title))).show(true);
                                                }, 250);
                                            }
                                        });
                                    }
                                });
                            } else {
                                BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                                fragment.showDialog(new JoinGroupAlert(LaunchActivity.this, invite, group, fragment, (fragment instanceof ChatActivity ? ((ChatActivity) fragment).themeDelegate : null)));
                            }
                        } else if (error != null && error.text.startsWith("INVITE_HASH_EXPIRED") && getSafeLastFragment() != null) {
                            BulletinFactory.of(getSafeLastFragment()).createSimpleBulletin(R.raw.linkbroken, LocaleController.getString(R.string.InviteExpired)).show();
                        } else {
                            AlertDialog.Builder builder = new AlertDialog.Builder(LaunchActivity.this);
                            builder.setTitle(LocaleController.getString(R.string.AppName));
                            if (error.text.startsWith("FLOOD_WAIT")) {
                                builder.setMessage(LocaleController.getString(R.string.FloodWait));
                            } else if (error.text.startsWith("INVITE_HASH_EXPIRED")) {
                                builder.setTitle(LocaleController.getString(R.string.ExpiredLink));
                                builder.setMessage(LocaleController.getString(R.string.InviteExpired));
                            } else {
                                builder.setMessage(LocaleController.getString(R.string.JoinToGroupErrorNotExist));
                            }
                            builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                            showAlertDialog(builder);
                        }

                        try {
                            if (hideProgressDialog) {
                                dismissLoading.run();
                            }
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                    }
                }), ConnectionsManager.RequestFlagFailOnServerErrors);
            } else if (state == 1) {
                TLMethod_messages_importChatInvite req = new TLMethod_messages_importChatInvite();
                req.hash = group;
                ConnectionsManager.getInstance(intentAccount).sendRequestTyped(req, null, (response, error) -> {
                    final TLGen_Updates updates;
                    if (response instanceof TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultOk) {
                        updates = ((TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultOk) response).updates;
                        MessagesController.getInstance(currentAccount).processUpdates(updates, false);
                    } else if (response instanceof TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView) {
                        TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView resultWebView = (TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView) response;
                        AndroidUtilities.runOnUIThread(() -> F2(LaunchActivity.this, resultWebView));

                        updates = null;
                    } else {
                        updates = null;
                    }
                    AndroidUtilities.runOnUIThread(() -> opex_lambda$runLinkRequest$94(dismissLoading, error, updates, intentAccount));
                }, ConnectionsManager.RequestFlagFailOnServerErrors);
            }
        } else if (sticker != null) {
            if (!mainFragmentsStack.isEmpty()) {
                TLGen_InputStickerSet_inputStickerSetShortName stickerset = new TLGen_InputStickerSet_inputStickerSetShortName();
                stickerset.short_name = sticker != null ? sticker : emoji;
                BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                StickersAlert alert;
                if (fragment instanceof ChatActivity) {
                    ChatActivity chatActivity = (ChatActivity) fragment;
                    alert = new StickersAlert(LaunchActivity.this, fragment, stickerset, null, chatActivity.getChatActivityEnterViewForStickers(), chatActivity.getResourceProvider(), false);
                    alert.setCalcMandatoryInsets(chatActivity.isKeyboardVisible());
                } else {
                    alert = new StickersAlert(LaunchActivity.this, fragment, stickerset, null, null, false);
                }
                alert.probablyEmojis = emoji != null;
                fragment.showDialog(alert);
            }
            return;
        } else if (emoji != null) {
            if (!mainFragmentsStack.isEmpty()) {
                TLGen_InputStickerSet_inputStickerSetShortName stickerset = new TLGen_InputStickerSet_inputStickerSetShortName();
                stickerset.short_name = sticker != null ? sticker : emoji;
                ArrayList<TLGen_InputStickerSet> sets = new ArrayList<>(1);
                sets.add(stickerset);
                BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                EmojiPacksAlert alert;
                if (fragment instanceof ChatActivity) {
                    ChatActivity chatActivity = (ChatActivity) fragment;
                    alert = new EmojiPacksAlert(fragment, LaunchActivity.this, chatActivity.getResourceProvider(), sets);
                    alert.setCalcMandatoryInsets(chatActivity.isKeyboardVisible());
                } else {
                    alert = new EmojiPacksAlert(fragment, LaunchActivity.this, null, sets);
                }
                fragment.showDialog(alert);
            }
            return;
        } else if (message != null) {
            Bundle args = new Bundle();
            args.putBoolean("onlySelect", true);
            args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_FORWARD);
            DialogsActivity fragment = new DialogsActivity(args);
            fragment.setDelegate((fragment13, dids, m, param, notify, scheduleDate, scheduleRepeatPeriod, topicsFragment) -> {
                long did = dids.get(0).dialogId;
                Bundle args13 = new Bundle();
                args13.putBoolean("scrollToTopOnResume", true);
                args13.putBoolean("hasUrl", hasUrl);
                if (DialogObject.isEncryptedDialog(did)) {
                    args13.putInt("enc_id", DialogObject.getEncryptedChatId(did));
                } else if (DialogObject.isUserDialog(did)) {
                    args13.putLong("user_id", did);
                } else {
                    args13.putLong("chat_id", -did);
                }
                if (MessagesController.getInstance(intentAccount).checkCanOpenChat(args13, fragment13)) {
                    NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                    MediaDataController.getInstance(intentAccount).saveDraft(did, 0, message, null, null, false, 0);
                    getActionBarLayout().presentFragment(new ChatActivity(args13), true, false, true, false);
                }
                return true;
            });
            presentFragment(fragment, false, true);
        } else if (auth != null) {
            final long bot_id = Utilities.parseLong(auth.get("bot_id"));
            if (bot_id == 0) {
                return;
            }
            final String payload = auth.get("payload");
            final String nonce = auth.get("nonce");
            final String callbackUrl = auth.get("callback_url");
            final TLMethod_account_getAuthorizationForm req = new TLMethod_account_getAuthorizationForm();
            req.bot_id = bot_id;
            req.scope = auth.get("scope");
            req.public_key = auth.get("public_key");
            requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req, (response, error) -> {
                final TLGen_account_AuthorizationForm authorizationForm = (TLGen_account_AuthorizationForm) response;
                if (authorizationForm != null) {
                    TLMethod_account_getPassword req2 = new TLMethod_account_getPassword();
                    requestId[0] = ConnectionsManager.getInstance(intentAccount).sendRequest(req2, (response1, error1) -> AndroidUtilities.runOnUIThread(() -> {
                        try {
                            dismissLoading.run();
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                        if (response1 != null) {
                            TLGen_account_Password accountPassword = (TLGen_account_Password) response1;
                            MessagesController.getInstance(intentAccount).putUsers(authorizationForm.users, false);
                            presentFragment(new PassportActivity(PassportActivity.TYPE_PASSWORD, req.bot_id, req.scope, req.public_key, payload, nonce, callbackUrl, authorizationForm, accountPassword));
                        }
                    }));
                } else {
                    AndroidUtilities.runOnUIThread(() -> {
                        try {
                            dismissLoading.run();
                            if ("APP_VERSION_OUTDATED".equals(error.text)) {
                                AlertsCreator.showUpdateAppAlert(LaunchActivity.this, LocaleController.getString(R.string.UpdateAppAlert), true);
                            } else {
                                showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.ErrorOccurred) + "\n" + error.text));
                            }
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                    });
                }
            });
        } else if (unsupportedUrl != null) {
            TLMethod_help_getDeepLinkInfo req = new TLMethod_help_getDeepLinkInfo();
            req.path = unsupportedUrl;
            requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }

                if (response instanceof TLGen_help_DeepLinkInfo_deepLinkInfo) {
                    TLGen_help_DeepLinkInfo_deepLinkInfo res = (TLGen_help_DeepLinkInfo_deepLinkInfo) response;
                    AlertsCreator.showUpdateAppAlert(LaunchActivity.this, res.message, res.update_app);
                }
            }));
        } else if (lang != null) {
            TLMethod_langpack_getLanguage req = new TLMethod_langpack_getLanguage();
            req.lang_code = lang;
            req.lang_pack = "android";
            requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                try {
                    dismissLoading.run();
                } catch (Exception e) {
                    FileLog.e(e);
                }
                if (response instanceof TLGen_LangPackLanguage) {
                    TLGen_LangPackLanguage res = (TLGen_LangPackLanguage) response;
                    showAlertDialog(AlertsCreator.createLanguageAlert(LaunchActivity.this, res));
                } else if (error != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(error.text)) {
                        showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.LanguageUnsupportedError)));
                    } else {
                        showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.ErrorOccurred) + "\n" + error.text));
                    }
                }
            }));
        } else if (wallPaper != null) {
            boolean ok = false;
            if (TextUtils.isEmpty(wallPaper.slug)) {
                try {
                    WallpapersListActivity.ColorWallpaper colorWallpaper;
                    if (wallPaper.settings.third_background_color != 0) {
                        colorWallpaper = new WallpapersListActivity.ColorWallpaper(Theme.COLOR_BACKGROUND_SLUG, wallPaper.settings.background_color, wallPaper.settings.second_background_color, wallPaper.settings.third_background_color, wallPaper.settings.fourth_background_color);
                    } else {
                        colorWallpaper = new WallpapersListActivity.ColorWallpaper(Theme.COLOR_BACKGROUND_SLUG, wallPaper.settings.background_color, wallPaper.settings.second_background_color, AndroidUtilities.getWallpaperRotation(wallPaper.settings.rotation, false));
                    }
                    ThemePreviewActivity wallpaperActivity = new ThemePreviewActivity(colorWallpaper, null, true, false);
                    AndroidUtilities.runOnUIThread(() -> presentFragment(wallpaperActivity));
                    ok = true;
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }
            if (!ok) {
                TLMethod_account_getWallPaper req = new TLMethod_account_getWallPaper();
                TLGen_InputWallPaper_inputWallPaperSlug inputWallPaperSlug = new TLGen_InputWallPaper_inputWallPaperSlug();
                inputWallPaperSlug.slug = wallPaper.slug;
                req.wallpaper = inputWallPaperSlug;
                requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                    try {
                        dismissLoading.run();
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                    if (response instanceof TLGen_WallPaper_wallPaper) {
                        TLGen_WallPaper_wallPaper res = (TLGen_WallPaper_wallPaper) response;
                        Object object;
                        if (res.pattern) {
                            WallpapersListActivity.ColorWallpaper colorWallpaper = new WallpapersListActivity.ColorWallpaper(res.slug, wallPaper.settings.background_color, wallPaper.settings.second_background_color, wallPaper.settings.third_background_color, wallPaper.settings.fourth_background_color, AndroidUtilities.getWallpaperRotation(wallPaper.settings.rotation, false), wallPaper.settings.intensity / 100.0f, wallPaper.settings.motion, null);
                            colorWallpaper.pattern = res;
                            object = colorWallpaper;
                        } else {
                            object = res;
                        }
                        ThemePreviewActivity wallpaperActivity = new ThemePreviewActivity(object, null, true, false);
                        wallpaperActivity.setInitialModes(wallPaper.settings.blur, wallPaper.settings.motion, wallPaper.settings.intensity);
                        presentFragment(wallpaperActivity);
                    } else {
                        showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.ErrorOccurred) + "\n" + error.text));
                    }
                }));
            }
        } else if (theme != null) {
            cancelRunnable = () -> {
                loadingThemeFileName = null;
                loadingThemeWallpaperName = null;
                loadingThemeWallpaper = null;
                loadingThemeInfo = null;
                loadingThemeProgressDialog = null;
                loadingTheme = null;

                if (progress != null) {
                    progress.end();
                }
            };
            TLMethod_account_getTheme req = new TLMethod_account_getTheme();
            req.format = "android";
            TLGen_InputTheme_inputThemeSlug inputThemeSlug = new TLGen_InputTheme_inputThemeSlug();
            inputThemeSlug.slug = theme;
            req.theme = inputThemeSlug;
            requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                int notFound = 2;
                if (response instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme t = (TLRPC.TL_theme) response;
                    TLGen_ThemeSettings settings = null;
                    if (t.settings.size() > 0) {
                        settings = t.settings.get(0);
                    }
                    if (settings != null) {
                        String key = Theme.getBaseThemeKey(settings);
                        Theme.ThemeInfo info = Theme.getTheme(key);
                        if (info != null) {
                            TLGen_WallPaper_wallPaper object;
                            if (settings.wallpaper instanceof TLGen_WallPaper_wallPaper) {
                                object = (TLGen_WallPaper_wallPaper) settings.wallpaper;
                                File path = FileLoader.getInstance(currentAccount).getPathToAttach(object.document, true);
                                if (!path.exists()) {
                                    loadingThemeProgressDialog = progressDialog;
                                    loadingThemeAccent = true;
                                    loadingThemeInfo = info;
                                    loadingTheme = t;
                                    loadingThemeWallpaper = object;
                                    loadingThemeWallpaperName = FileLoader.getAttachFileName(object.document);
                                    FileLoader.getInstance(currentAccount).loadFile(object.document, object, FileLoader.PRIORITY_NORMAL, 1);
                                    return;
                                }
                            } else {
                                object = null;
                            }
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                            notFound = 0;
                            openThemeAccentPreview(t, object, info);
                        } else {
                            notFound = 1;
                        }
                    } else if (t.document != null) {
                        loadingThemeAccent = false;
                        loadingTheme = t;
                        loadingThemeFileName = FileLoader.getAttachFileName(loadingTheme.document);
                        loadingThemeProgressDialog = progressDialog;
                        FileLoader.getInstance(currentAccount).loadFile(loadingTheme.document, t, FileLoader.PRIORITY_NORMAL, 1);
                        notFound = 0;
                    } else {
                        notFound = 1;
                    }
                } else if (error != null && "THEME_FORMAT_INVALID".equals(error.text)) {
                    notFound = 1;
                }
                if (notFound != 0) {
                    try {
                        dismissLoading.run();
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                    if (notFound == 1) {
                        showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.Theme), LocaleController.getString(R.string.ThemeNotSupported)));
                    } else {
                        showAlertDialog(AlertsCreator.createSimpleAlert(LaunchActivity.this, LocaleController.getString(R.string.Theme), LocaleController.getString(R.string.ThemeNotFound)));
                    }
                }
            }));
        } else if (channelId != null && (messageId != null || isBoost)) {
            if (threadId != null) {
                TLGen_Chat chat = MessagesController.getInstance(intentAccount).getChat(channelId);
                if (chat != null) {
                    requestId[0] = runCommentRequest(intentAccount, dismissLoading, messageId, commentId, threadId, taskId, chat);
                } else {
                    TLMethod_channels_getChannels req = new TLMethod_channels_getChannels();
                    TLGen_InputChannel_inputChannel inputChannel = new TLGen_InputChannel_inputChannel();
                    inputChannel.channel_id = channelId;
                    req.id.add(inputChannel);
                    requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                        boolean notFound = true;
                        if (response instanceof TLGen_messages_Chats_chats) {
                            TLGen_messages_Chats_chats res = (TLGen_messages_Chats_chats) response;
                            if (!res.chats.isEmpty()) {
                                notFound = false;
                                MessagesController.getInstance(currentAccount).putChats(res.chats, false);
                                requestId[0] = runCommentRequest(intentAccount, dismissLoading, messageId, commentId, threadId, taskId, res.chats.get(0));
                            }
                        }
                        if (notFound) {
                            try {
                                dismissLoading.run();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                            showAlertDialog(AlertsCreator.createNoAccessAlert(LaunchActivity.this, LocaleController.getString(R.string.DialogNotAvailable), LocaleController.getString(R.string.LinkNotFound), null));
                        }
                    }));
                }
            } else {
                Bundle args = new Bundle();
                args.putLong("chat_id", channelId);
                if (messageId != null) {
                    args.putInt("message_id", messageId);
                }
                if (taskId != null) {
                    args.putInt("task_id", taskId);
                }
                if (pollOptionId != null) {
                    args.putByteArray("poll_option_id", pollOptionId);
                }
                TLGen_Chat chatLocal = MessagesController.getInstance(currentAccount).getChat(channelId);
                if (chatLocal != null && ChatObject.isBoostSupported(chatLocal) && isBoost) {
                    processBoostDialog(-channelId, dismissLoading, progress);
                } else if (chatLocal != null && chatLocal.forum) {
                    openForumFromLink(-channelId, messageId, null, taskId, pollOptionId, () -> {
                        try {
                            dismissLoading.run();
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                    }, 0, -1);
                } else {
                    BaseFragment lastFragment = !mainFragmentsStack.isEmpty() ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null;
                    if (lastFragment == null || MessagesController.getInstance(intentAccount).checkCanOpenChat(args, lastFragment)) {
                        AndroidUtilities.runOnUIThread(() -> {
                            if (!getActionBarLayout().presentFragment(new ChatActivity(args))) {
                                TLMethod_channels_getChannels req = new TLMethod_channels_getChannels();
                                TLGen_InputChannel_inputChannel inputChannel = new TLGen_InputChannel_inputChannel();
                                inputChannel.channel_id = channelId;
                                req.id.add(inputChannel);
                                requestId[0] = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                                    try {
                                        dismissLoading.run();
                                    } catch (Exception e) {
                                        FileLog.e(e);
                                    }
                                    boolean notFound = true;
                                    if (response instanceof TLGen_messages_Chats_chats) {
                                        TLGen_messages_Chats_chats res = (TLGen_messages_Chats_chats) response;
                                        if (!res.chats.isEmpty()) {
                                            notFound = false;
                                            MessagesController.getInstance(currentAccount).putChats(res.chats, false);
                                            TLGen_Chat chat = res.chats.get(0);
                                            if (chat != null && isBoost && ChatObject.isBoostSupported(chat)) {
                                                processBoostDialog(-channelId, null, progress);
                                            } else if (chat != null && chat.forum) {
                                                if (threadId != null) {
                                                    openForumFromLink(-channelId, messageId, null, taskId, pollOptionId, null, 0, -1);
                                                } else {
                                                    openForumFromLink(-channelId, null, null, taskId, pollOptionId, null, 0, -1);
                                                }
                                            }
                                            if (lastFragment == null || MessagesController.getInstance(intentAccount).checkCanOpenChat(args, lastFragment)) {
                                                getActionBarLayout().presentFragment(new ChatActivity(args));
                                            }
                                        }
                                    }
                                    if (notFound) {
                                        showAlertDialog(AlertsCreator.createNoAccessAlert(LaunchActivity.this, LocaleController.getString(R.string.DialogNotAvailable), LocaleController.getString(R.string.LinkNotFound), null));
                                    }
                                }));
                            }
                        });
                    }
                }
            }
        } else if (chatLinkSlug != null) {
            TLMethod_account_resolveBusinessChatLink req = new TLMethod_account_resolveBusinessChatLink();
            req.slug = chatLinkSlug;

            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) ->
                    AndroidUtilities.runOnUIThread(() -> onBusinessLinkResolved(res)));
        }

        if (requestId[0] != 0) {
            final Runnable cancelRunnableFinal = cancelRunnable;
            progressDialog.setOnCancelListener(dialog -> cancelLinkRequest(intentAccount, requestId, cancelRunnableFinal));
            if (progress != null) {
                progress.onCancel(() -> cancelLinkRequest(intentAccount, requestId, cancelRunnableFinal));
            }
            try {
                if (progress != null) {
                    progress.init();
                } else {
                    progressDialog.showDelayed(300);
                }
            } catch (Exception ignore) {}
        }
    }

    private void processWebAppBot(
        final int intentAccount,
        final String username,
        final String group,
        final String sticker,
        final String emoji,
        final String botUser,
        final String botChat,
        final String botChannel,
        final String botChatAdminParams,
        final String message,
        final String contactToken,
        final String folderSlug,
        final String text,
        final boolean hasUrl,
        final Integer messageId,
        final Long channelId,
        final Long threadId,
        final Integer commentId,
        final String game,
        final HashMap<String, String> auth,
        final String lang,
        final String unsupportedUrl,
        final String code,
        final String loginToken,
        final TLGen_WallPaper_wallPaper wallPaper,
        final String inputInvoiceSlug,
        final String uniqueGiftSlug,
        final String theme,
        final String voicechat,
        final boolean videochat,
        final String livestream,
        final int state,
        final int videoTimestamp,
        final String setAsAttachBot,
        final String attachMenuBotToOpen,
        final String attachMenuBotChoose,
        final String botAppMaybe,
        final String botAppStartParam,
        final Browser.Progress progress,
        final boolean forceNotInternalForApps,
        final int storyId,
        boolean liveStory,
        final int storyAlbumId,
        final int giftCollectionId,
        final boolean isBoost,
        final String chatLinkSlug,
        TLGen_User user,
        Runnable dismissLoading,
        boolean botAttachable,
        boolean ignoreInactive,
        boolean botCompact,
        boolean botFullscreen,
        boolean openedTelegram,
        boolean openProfile,
        boolean forceRequest,
        String referrer,
        boolean openDirect
    ) {
        final TLMethod_messages_getBotApp getBotApp = new TLMethod_messages_getBotApp();
        final TLGen_InputBotApp_inputBotAppShortName app = new TLGen_InputBotApp_inputBotAppShortName();
        app.bot_id = MessagesController.getInstance(intentAccount).getInputUser(user);
        app.short_name = botAppMaybe;
        getBotApp.app = app;
        ConnectionsManager.getInstance(intentAccount).sendRequest(getBotApp, (response1, error1) -> {
            if (progress != null) {
                progress.end();
            }
            if (error1 != null) {
                AndroidUtilities.runOnUIThread(() -> runLinkRequest(intentAccount, username, group, sticker, emoji, botUser, botChat, botChannel, botChatAdminParams, message, contactToken, folderSlug, text, hasUrl, messageId, channelId, threadId, commentId, game, auth, lang, unsupportedUrl, code, loginToken, wallPaper, inputInvoiceSlug, uniqueGiftSlug, theme, voicechat, videochat, livestream, state, videoTimestamp, setAsAttachBot, attachMenuBotToOpen, attachMenuBotChoose, null, null, progress, forceNotInternalForApps, storyId, liveStory, storyAlbumId, giftCollectionId, null, null, isBoost, chatLinkSlug, botCompact, botFullscreen, openedTelegram, openProfile, forceRequest, referrer, null, openDirect, null));
            } else {
                TLGen_messages_BotApp botApp = (TLGen_messages_BotApp) response1;
                AndroidUtilities.runOnUIThread(() -> {
                    dismissLoading.run();

                    AtomicBoolean allowWrite = new AtomicBoolean();
                    BaseFragment lastFragment = mainFragmentsStack == null || mainFragmentsStack.isEmpty() ? null : mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                    Runnable loadBotSheet = () -> {
                        if (lastFragment == null || !isActive || isFinishing() || isDestroyed()) return;
                        WebViewRequestProps props = WebViewRequestProps.of(intentAccount, user.id, user.id, null, null, BotWebViewAttachedSheet.TYPE_WEB_VIEW_BOT_APP, 0, 0L, false, botApp.app, allowWrite.get(), botAppStartParam, user, 0, botCompact, botFullscreen);
                        if (getBottomSheetTabs() != null && getBottomSheetTabs().tryReopenTab(props) != null) {
                            return;
                        }
                        SharedPrefsHelper.setWebViewConfirmShown(currentAccount, user.id, true);
//                        if (AndroidUtilities.isTablet() || true) {
                            BotWebViewSheet sheet = new BotWebViewSheet(LaunchActivity.this, lastFragment != null ? lastFragment.getResourceProvider() : null);
                            sheet.setWasOpenedByLinkIntent(openedTelegram);
                            sheet.setDefaultFullsize(!botCompact);
                            if (botFullscreen) {
                                sheet.setFullscreen(true, false);
                            }
                            sheet.setNeedsContext(false);
                            sheet.setParentActivity(LaunchActivity.this);
                            sheet.requestWebView(lastFragment, props);
                            sheet.show();
                            if (botApp.inactive || forceNotInternalForApps) {
                                sheet.showJustAddedBulletin();
                            }
//                        } else {
//                            BaseFragment fragment = lastFragment;
//                            if (fragment.getParentLayout() instanceof ActionBarLayout) {
//                                fragment = ((ActionBarLayout) fragment.getParentLayout()).getSheetFragment();
//                            }
//                            BotWebViewAttachedSheet sheet = fragment.createBotViewer();
//                            sheet.setWasOpenedByLinkIntent(openedTelegram);
//                            sheet.setDefaultFullsize(!botCompact);
//                            sheet.setNeedsContext(false);
//                            sheet.setParentActivity(LaunchActivity.this);
//                            sheet.requestWebView(fragment, props);
//                            sheet.show();
//                            if (botApp.inactive || forceNotInternalForApps) {
//                                sheet.showJustAddedBulletin();
//                            }
//                        }
                    };

                    if (ignoreInactive) {
                        loadBotSheet.run();
                    } else if (botApp.inactive && botAttachable) {
                        WebAppDisclaimerAlert.show(this, (allowSendMessage) -> {
                            loadBotSheet.run();
                        }, null, progress != null ? progress::end : null);
                    } else if (botApp.request_write_access || forceNotInternalForApps) {
                        AlertsCreator.createBotLaunchAlert(lastFragment, allowWrite, user, loadBotSheet);
                    } else {
                        loadBotSheet.run();
                    }
                });
            }
        });

    }

    private void processAttachedMenuBotFromShortcut(long botId) {
        for (int i = 0; i < visibleDialogs.size(); i++) {
            if (visibleDialogs.get(i) instanceof BotWebViewSheet) {
                BotWebViewSheet addedDialog = (BotWebViewSheet) visibleDialogs.get(i);
                if (addedDialog.isShowing() && addedDialog.getBotId() == botId) {
                    return;
                }
            }
        }
        BaseFragment fragment = getSafeLastFragment();
        if (fragment != null && fragment.sheetsStack != null) {
            for (int i = 0; i < fragment.sheetsStack.size(); ++i) {
                if (fragment.sheetsStack.get(i).isShown() && fragment.sheetsStack.get(i) instanceof BotWebViewAttachedSheet && ((BotWebViewAttachedSheet) fragment.sheetsStack.get(i)).getBotId() == botId) {
                    return;
                }
            }
        }
        fragment = actionBarLayout.getSheetFragment(false);
        if (fragment != null && fragment.sheetsStack != null) {
            for (int i = 0; i < fragment.sheetsStack.size(); ++i) {
                if (fragment.sheetsStack.get(i).isShown() && fragment.sheetsStack.get(i) instanceof BotWebViewAttachedSheet && ((BotWebViewAttachedSheet) fragment.sheetsStack.get(i)).getBotId() == botId) {
                    return;
                }
            }
        }
        Utilities.Callback<TLGen_User> open = this::opex_lambda$processAttachedMenuBotFromShortcut$126;
        TLGen_User bot = MessagesController.getInstance(currentAccount).getUser(botId);
        if (bot != null) {
            open.run(bot);
            return;
        }
        MessagesStorage.getInstance(currentAccount).getStorageQueue().postRunnable(() -> {
            TLGen_User user = MessagesStorage.getInstance(currentAccount).getUser(botId);
            AndroidUtilities.runOnUIThread(() -> {
                MessagesController.getInstance(currentAccount).putUser(user, true);
                open.run(user);
            });
        });
    }

    private void processBoostDialog(Long peerId, Runnable dismissLoading, Browser.Progress progress) {
        processBoostDialog(peerId, dismissLoading, progress, null);
    }

    private void processBoostDialog(Long peerId, Runnable dismissLoading, Browser.Progress progress, ChatMessageCell chatMessageCell) {
        ChannelBoostsController boostsController = MessagesController.getInstance(currentAccount).getBoostsController();
        if (progress != null) {
            progress.init();
        }
        boostsController.getBoostsStats(peerId, boostsStatus -> {
            if (boostsStatus == null) {
                if (progress != null) {
                    progress.end();
                }
                if (dismissLoading != null) {
                    dismissLoading.run();
                }
                return;
            }
            boostsController.userCanBoostChannel(peerId, boostsStatus, canApplyBoost -> {
                if (progress != null) {
                    progress.end();
                }
                final BaseFragment lastFragment = getLastFragmentIncludeMainTabs();
                if (lastFragment == null) {
                    return;
                }
                Theme.ResourcesProvider resourcesProvider = lastFragment.getResourceProvider();
                if (lastFragment.getLastStoryViewer() != null && lastFragment.getLastStoryViewer().isFullyVisible()) {
                    resourcesProvider = lastFragment.getLastStoryViewer().getResourceProvider();
                }
                LimitReachedBottomSheet limitReachedBottomSheet = new LimitReachedBottomSheet(lastFragment, this, TYPE_BOOSTS_FOR_USERS, currentAccount, resourcesProvider);
                limitReachedBottomSheet.setCanApplyBoost(canApplyBoost);

                boolean isCurrentChat = false;
                if (lastFragment instanceof ChatActivity) {
                    isCurrentChat = ((ChatActivity) lastFragment).getDialogId() == peerId;
                } else if (lastFragment instanceof DialogsActivity) {
                    DialogsActivity dialogsActivity = ((DialogsActivity) lastFragment);
                    isCurrentChat = dialogsActivity.rightSlidingDialogContainer != null && dialogsActivity.rightSlidingDialogContainer.getCurrentFragmetDialogId() == peerId;
                }
                limitReachedBottomSheet.setBoostsStats(boostsStatus, isCurrentChat);
                limitReachedBottomSheet.setDialogId(peerId);
                limitReachedBottomSheet.setChatMessageCell(chatMessageCell);

                lastFragment.showDialog(limitReachedBottomSheet);
                try {
                    if (dismissLoading != null) {
                        dismissLoading.run();
                    }
                } catch (Exception e) {
                    FileLog.e(e);
                }
            });
        });
    }

    private void processAttachMenuBot(int intentAccount, long peerId, String attachMenuBotChoose, TLGen_User user,  String setAsAttachBot, String startAppParam) {
        TLMethod_messages_getAttachMenuBot getAttachMenuBot = new TLMethod_messages_getAttachMenuBot();
        getAttachMenuBot.bot = MessagesController.getInstance(intentAccount).getInputUser(peerId);
        ConnectionsManager.getInstance(intentAccount).sendRequest(getAttachMenuBot, (response1, error1) -> AndroidUtilities.runOnUIThread(
                () -> opex_lambda$processAttachMenuBot$136(response1, intentAccount, startAppParam, attachMenuBotChoose, user, setAsAttachBot, peerId)));
    }

    private void openForumFromLink(long dialogId, Integer messageId, String quote, Integer taskId, byte[] pollOptionId, Runnable onOpened, int fromMessageId, int quoteOffset) {
        if (messageId == null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -dialogId);
            presentFragment(TopicsFragment.getTopicsOrChat(this, bundle));

            if (onOpened != null) {
                onOpened.run();
            }
            return;
        }
        TLMethod_channels_getMessages req = new TLMethod_channels_getMessages();
        req.channel = MessagesController.getInstance(currentAccount).getInputChannel(-dialogId);
        req.id.add(messageId);
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> {
            AndroidUtilities.runOnUIThread(() -> {
                TLRPC.Message message = null;
                if (res instanceof TLGen_messages_Messages) {
                    ArrayList<TLRPC.Message> messages = ((TLGen_messages_Messages) res).messages;
                    for (int i = 0; i < messages.size(); ++i) {
                        if (messages.get(i) != null && messages.get(i).id == messageId) {
                            message = messages.get(i);
                            break;
                        }
                    }
                }

                if (message != null) {
                    runCommentRequest(currentAccount, null, message.id, null, MessageObject.getTopicId(currentAccount, message, MessagesController.getInstance(currentAccount).isForum(message)), taskId, pollOptionId, MessagesController.getInstance(currentAccount).getChat(-dialogId), onOpened, quote, fromMessageId, quoteOffset);
                    return;
                }

                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -dialogId);
                presentFragment(TopicsFragment.getTopicsOrChat(this, bundle));

                if (onOpened != null) {
                    onOpened.run();
                }
            });
        });
    }

    private List<TLGen_Contact> findContacts(String userName, String userPhone, boolean allowSelf) {
        final MessagesController messagesController = MessagesController.getInstance(currentAccount);
        final ContactsController contactsController = ContactsController.getInstance(currentAccount);
        final List<TLGen_Contact> contacts = new ArrayList<>(contactsController.contacts);
        final List<TLGen_Contact> foundContacts = new ArrayList<>();

        if (userPhone != null) {
            userPhone = PhoneFormat.stripExceptNumbers(userPhone);
            TLGen_Contact contact = contactsController.contactsByPhone.get(userPhone);
            if (contact == null) {
                String shortUserPhone = userPhone.substring(Math.max(0, userPhone.length() - 7));
                contact = contactsController.contactsByShortPhone.get(shortUserPhone);
            }
            if (contact != null) {
                final TLGen_User user = messagesController.getUser(contact.user_id);
                if (user != null && (!user.self || allowSelf)) {
                    foundContacts.add(contact);
                } else {
                    // disable search by name
                    userName = null;
                }
            }
        }

        if (foundContacts.isEmpty() && userName != null) {
            final String query1 = userName.trim().toLowerCase();
            if (!TextUtils.isEmpty(query1)) {
                String query2 = LocaleController.getInstance().getTranslitString(query1);
                if (query1.equals(query2) || query2.length() == 0) {
                    query2 = null;
                }
                final String[] queries = new String[]{query1, query2};
                for (int i = 0, size = contacts.size(); i < size; i++) {
                    final TLGen_Contact contact = contacts.get(i);
                    if (contact != null) {
                        final TLGen_User user = messagesController.getUser(contact.user_id);
                        if (user != null) {
                            if (user.self && !allowSelf) {
                                continue;
                            }

                            final String[] names = new String[3];
                            names[0] = ContactsController.formatName(user.first_name, user.last_name).toLowerCase();
                            names[1] = LocaleController.getInstance().getTranslitString(names[0]);
                            if (names[0].equals(names[1])) {
                                names[1] = null;
                            }
                            if (UserObject.isReplyUser(user)) {
                                names[2] = LocaleController.getString(R.string.RepliesTitle).toLowerCase();
                            } else if (user.self) {
                                names[2] = LocaleController.getString(R.string.SavedMessages).toLowerCase();
                            }

                            boolean found = false;
                            for (String q : queries) {
                                if (q == null) {
                                    continue;
                                }
                                for (int j = 0; j < names.length; j++) {
                                    final String name = names[j];
                                    if (name != null && (name.startsWith(q) || name.contains(" " + q))) {
                                        found = true;
                                        break;
                                    }
                                }
                                String username = UserObject.getPublicUsername(user);
                                if (!found && username != null && username.startsWith(q)) {
                                    found = true;
                                }
                                if (found) {
                                    foundContacts.add(contact);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        return foundContacts;
    }

    public static void C(Browser.Progress progress, TLRPC.TL_error error) {
        if (progress != null) {
            progress.end();
            BaseFragment fragment = getLastFragment();
            if (fragment != null) {
                BulletinFactory.of(fragment).showForError(error);
            }
        }
    }

    private boolean firstAppUpdateCheck = true;
    public void checkAppUpdate(boolean force, Browser.Progress progress) {
        if (!ApplicationLoader.isStandaloneBuild() && !ApplicationLoader.isBetaBuild()) {
            return;
        }
        if (!force && !BuildVars.CHECK_UPDATES) {
            return;
        }
        if (ApplicationLoader.applicationLoaderInstance.isCustomUpdate()) {
            final BetaUpdate prevUpdate = ApplicationLoader.applicationLoaderInstance.getUpdate();
            final boolean first = firstAppUpdateCheck;
            firstAppUpdateCheck = false;
            ApplicationLoader.applicationLoaderInstance.checkUpdate(force, () -> {
                final BetaUpdate pendingUpdate = ApplicationLoader.applicationLoaderInstance.getUpdate();
                if (progress != null) {
                    progress.end();
                    if (pendingUpdate == null) {
                        BaseFragment fragment = getLastFragment();
                        if (fragment != null) {
                            BulletinFactory.of(fragment).createSimpleBulletin(R.raw.chats_infotip, LocaleController.getString(R.string.YourVersionIsLatest)).show();
                        }
                    }
                }
                if (pendingUpdate != null && !ApplicationLoader.applicationLoaderInstance.isDownloadingUpdate() && (first || prevUpdate == null || pendingUpdate.higherThan(prevUpdate))) {
                    ApplicationLoader.applicationLoaderInstance.showCustomUpdateAppPopup(LaunchActivity.this, pendingUpdate, currentAccount);
                }
            });
            return;
        }
        if (!force && Math.abs(System.currentTimeMillis() - SharedConfig.lastUpdateCheckTime) < MessagesController.getInstance(0).updateCheckDelay * 1000) {
            return;
        }
        final TLMethod_help_getAppUpdate req = new TLMethod_help_getAppUpdate();
        try {
            req.source = ApplicationLoader.applicationContext.getPackageManager().getInstallerPackageName(ApplicationLoader.applicationContext.getPackageName());
        } catch (Exception ignore) {

        }
        if (req.source == null) {
            req.source = "";
        }
        final int accountNum = currentAccount;
        int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) ->
                opex_lambda$checkAppUpdate$144(accountNum, progress, response, error));
        if (progress != null) {
            progress.init();
            progress.onCancel(() -> ConnectionsManager.getInstance(currentAccount).cancelRequest(reqId, true));
        }
    }

    public Dialog showAlertDialog(AlertDialog.Builder builder) {
        try {
            AlertDialog dialog = builder.show();
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(d -> {
                if (dialog != null) {
                    if (dialog == localeDialog) {
                        BaseFragment fragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                        try {
                            String shorname = LocaleController.getInstance().getCurrentLocaleInfo().shortName;
                            if (fragment != null) {
                                BulletinFactory.of(fragment).createSimpleBulletin(
                                    R.raw.msg_translate,
                                    getStringForLanguageAlert(shorname.equals("en") ? englishLocaleStrings : systemLocaleStrings, "ChangeLanguageLater", R.string.ChangeLanguageLater)
                                ).setDuration(Bulletin.DURATION_PROLONG).show();
                            } else {
                                BulletinFactory.of(Bulletin.BulletinWindow.make(LaunchActivity.this), null).createSimpleBulletin(
                                    R.raw.msg_translate,
                                    getStringForLanguageAlert(shorname.equals("en") ? englishLocaleStrings : systemLocaleStrings, "ChangeLanguageLater", R.string.ChangeLanguageLater)
                                ).setDuration(Bulletin.DURATION_PROLONG).show();
                            }
                        } catch (Exception e) {
                            FileLog.e(e);
                        }
                        localeDialog = null;
                    } else if (dialog == proxyErrorDialog) {
                        SharedPreferences preferences = MessagesController.getGlobalMainSettings();
                        SharedPreferences.Editor editor = MessagesController.getGlobalMainSettings().edit();
                        editor.putBoolean("proxy_enabled", false);
                        editor.commit();
                        ConnectionsManager.setProxySettings(false, null);
                        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.proxySettingsChanged);
                        proxyErrorDialog = null;
                    }
                }
                visibleDialogs.remove(dialog);
            });
            visibleDialogs.add(dialog);
            return dialog;
        } catch (Exception e) {
            FileLog.e(e);
        }
        return null;
    }

    public void showBulletin(Function<BulletinFactory, Bulletin> createBulletin) {
        BaseFragment topFragment = null;
        if (!layerFragmentsStack.isEmpty()) {
            topFragment = layerFragmentsStack.get(layerFragmentsStack.size() - 1);
        } else if (!rightFragmentsStack.isEmpty()) {
            topFragment = rightFragmentsStack.get(rightFragmentsStack.size() - 1);
        } else if (!mainFragmentsStack.isEmpty()) {
            topFragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
        }
        if (BulletinFactory.canShowBulletin(topFragment)) {
            createBulletin.apply(BulletinFactory.of(topFragment)).show();
        }
    }

    public void setNavigateToPremiumBot(boolean val) {
        navigateToPremiumBot = val;
    }

    public void setNavigateToPremiumGiftCallback(Runnable val) {
        navigateToPremiumGiftCallback = val;
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // a fold / unfold in the background may already have switched isTablet() (the application gets the new
        // configuration first) while this activity's layouts are still the old ones: switch them before opening anything
        invalidateTabletMode();
        checkLayout();
        handleIntent(intent, true, false, false, null, true, true);
    }

    public void onNewIntent(Intent intent, Browser.Progress progress) {
        super.onNewIntent(intent);
        invalidateTabletMode();
        checkLayout();
        handleIntent(intent, true, false, false, progress, true, false);
    }

    @Override
    public boolean canSelectStories() {
        return photoPathsArray != null && photoPathsArray.size() == 1 || videoPath != null;
    }

    @Override
    public boolean didSelectStories(DialogsActivity dialogsFragment) {
        StoryEntry entry = null;
        if (photoPathsArray != null && !photoPathsArray.isEmpty()) {
            entry = StoryEntry.fromMedia(photoPathsArray);
        } else if (videoPath != null) {
            MediaController.PhotoEntry pEntry = new MediaController.PhotoEntry(0, 0, 0, videoPath, 0, true, 0, 0, 0);
            try {
                final Bitmap bitmap = SendMessagesHelper.createVideoThumbnail(videoPath, MediaStore.Video.Thumbnails.MINI_KIND);
                final String fileName = Integer.MIN_VALUE + "_" + SharedConfig.getLastLocalId() + ".jpg";
                File cacheFile = new File(FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE), fileName);
                FileOutputStream stream = null;
                try {
                    stream = new FileOutputStream(cacheFile);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 87, stream);
                    pEntry.thumbPath = cacheFile.getAbsolutePath();
                } catch (Throwable e) {
                    cacheFile = null;
                    FileLog.e(e);
                } finally {
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (Throwable ignore) {
                        }
                    }
                }
            } catch (Throwable t) {}
            entry = StoryEntry.fromPhotoEntry(pEntry);
        }

        if (entry == null) {
            return false;
        }

        final StoriesController.StoryLimit storyLimit = MessagesController.getInstance(currentAccount).getStoriesController().checkStoryLimit();
        if (dialogsFragment != null && storyLimit != null && storyLimit.active(currentAccount, 1)) {
            dialogsFragment.showDialog(new LimitReachedBottomSheet(dialogsFragment, this, storyLimit.getLimitReachedType(), currentAccount, null));
            return false;
        }

        entry.isShare = true;
        entry.fileDeletable = false;

        StoryRecorder editor = StoryRecorder.getInstance(this, currentAccount);
        editor.openEdit(null, entry, 0, true);

        if (dialogsFragment != null) {
            dialogsFragment.finishFragment();
        }

        photoPathsArray = null;
        videoPath = null;
        voicePath = null;
        sendingText = null;
        documentsPathsArray = null;
        documentsOriginalPathsArray = null;
        contactsToSend = null;
        contactsToSendUri = null;
        exportingChatUri = null;
        return true;
    }

    @Override
    public boolean didSelectDialogs(DialogsActivity dialogsFragment, ArrayList<MessagesStorage.TopicKey> dids, CharSequence message, boolean param, boolean _notify, int _scheduleDate, int scheduleRepeatPeriod, TopicsFragment topicsFragment) {
        final int account = dialogsFragment != null ? dialogsFragment.getCurrentAccount() : currentAccount;

        if (exportingChatUri != null) {
            Uri uri = exportingChatUri;
            ArrayList<Uri> documentsUris = documentsUrisArray != null ? new ArrayList<>(documentsUrisArray) : null;
            final AlertDialog progressDialog = new AlertDialog(this, AlertDialog.ALERT_TYPE_SPINNER);
            SendMessagesHelper.getInstance(account).prepareImportHistory(dids.get(0).dialogId, exportingChatUri, documentsUrisArray, (result) -> {
                if (result != 0) {
                    Bundle args = new Bundle();
                    args.putBoolean("scrollToTopOnResume", true);
                    if (!AndroidUtilities.isTablet()) {
                        NotificationCenter.getInstance(account).postNotificationName(NotificationCenter.closeChats);
                    }
                    if (DialogObject.isUserDialog(result)) {
                        args.putLong("user_id", result);
                    } else {
                        args.putLong("chat_id", -result);
                    }
                    ChatActivity fragment = new ChatActivity(args);
                    fragment.setOpenImport();
                    getActionBarLayout().presentFragment(fragment, dialogsFragment != null || param, dialogsFragment == null, true, false);
                } else {
                    documentsUrisArray = documentsUris;
                    if (documentsUrisArray == null) {
                        documentsUrisArray = new ArrayList<>();
                    }
                    documentsUrisArray.add(0, uri);
                    openDialogsToSend(true);
                }
                try {
                    progressDialog.dismiss();
                } catch (Exception e) {
                    FileLog.e(e);
                }
            });
            try {
                progressDialog.showDelayed(300);
            } catch (Exception ignore) {

            }
        } else {
            boolean notify = dialogsFragment == null || dialogsFragment.notify || _notify;
            int scheduleDate = _scheduleDate != 0 ? _scheduleDate : dialogsFragment == null ? 0 : dialogsFragment.scheduleDate;
            final boolean forceDocument = dialogsFragment != null && dialogsFragment.forceDocument;
            final ChatActivity fragment;
            if (dids.size() <= 1) {
                final long did = dids.get(0).dialogId;

                Bundle args = new Bundle();
                args.putBoolean("scrollToTopOnResume", true);
                if (!AndroidUtilities.isTablet()) {
                    NotificationCenter.getInstance(account).postNotificationName(NotificationCenter.closeChats);
                }
                if (DialogObject.isEncryptedDialog(did)) {
                    args.putInt("enc_id", DialogObject.getEncryptedChatId(did));
                } else if (DialogObject.isUserDialog(did)) {
                    args.putLong("user_id", did);
                } else {
                    args.putLong("chat_id", -did);
                }
                if (!MessagesController.getInstance(account).checkCanOpenChat(args, dialogsFragment)) {
                    return false;
                }
                fragment = new ChatActivity(args);
                ForumUtilities.applyTopic(fragment, dids.get(0));
            } else {
                fragment = null;
            }

            int attachesCount = 0;
            if (contactsToSend != null) {
                attachesCount += contactsToSend.size();
            }
            if (videoPath != null) {
                attachesCount++;
            }
            if (voicePath != null) {
                attachesCount++;
            }
            if (photoPathsArray != null) {
                attachesCount += photoPathsArray.size();
            }
            if (documentsPathsArray != null) {
                attachesCount += documentsPathsArray.size();
            }
            if (documentsUrisArray != null) {
                attachesCount += documentsUrisArray.size();
            }
            if (videoPath == null && voicePath == null && photoPathsArray == null && documentsPathsArray == null && documentsUrisArray == null && sendingText != null) {
                attachesCount++;
            }

            for (int i = 0; i < dids.size(); i++) {
                final long did = dids.get(i).dialogId;
                if (AlertsCreator.checkSlowMode(this, currentAccount, did, attachesCount > 1)) {
                    return false;
                }
            }

            if (topicsFragment != null) {
                topicsFragment.removeSelfFromStack();
            }
            boolean presentedFragmentWithRemoveLast = false;
            if (contactsToSend != null && contactsToSend.size() == 1 && !mainFragmentsStack.isEmpty()) {
                final CharSequence finalMessage = message;
                presentedFragmentWithRemoveLast = true;
                PhonebookShareAlert alert = new PhonebookShareAlert(mainFragmentsStack.get(mainFragmentsStack.size() - 1), null, null, contactsToSendUri, null, null, null);
                alert.setDelegate((user, notify2, scheduleDate2, effectId, invertMedia, payStars) -> {
                    if (fragment != null) {
                        getActionBarLayout().presentFragment(fragment, true, false, true, false);
                    }
                    AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
                    for (int i = 0; i < dids.size(); i++) {
                        long did = dids.get(i).dialogId;
                        long topicId = dids.get(i).topicId;
                        MessageObject replyToMsg = null;
                        if (topicId != 0) {
                            TLRPC.TL_forumTopic topic = accountInstance.getMessagesController().getTopicsController().findTopic(-did, topicId);
                            if (topic != null && topic.topicStartMessage != null) {
                                replyToMsg = new MessageObject(accountInstance.getCurrentAccount(), topic.topicStartMessage, false, false);
                                replyToMsg.isTopicMainMessage = true;
                            }
                        }

                        SendMessagesHelper.SendMessageParams params = SendMessagesHelper.SendMessageParams.of(user, did, replyToMsg, replyToMsg, null, null, notify2, scheduleDate2 != 0 ? scheduleDate2 : scheduleDate, scheduleRepeatPeriod);
                        if (TextUtils.isEmpty(finalMessage)) {
                            params.effect_id = effectId;
                        }
                        params.invert_media = invertMedia;
                        SendMessagesHelper.getInstance(account).sendMessage(params);
                        if (!TextUtils.isEmpty(finalMessage)) {
                            SendMessagesHelper.prepareSendingText(accountInstance, finalMessage, did, notify, scheduleDate2 != 0 ? scheduleDate2 : scheduleDate, scheduleRepeatPeriod, effectId);
                        }
                    }
                });
                mainFragmentsStack.get(mainFragmentsStack.size() - 1).showDialog(alert);
            } else {
                if (!TextUtils.isEmpty(message)) {
                    sendingText = message;
                    message = null;
                }
                final boolean hasSharedMediaEntries = dialogsFragment != null && dialogsFragment.hasSharedMediaEntries();
                if (hasSharedMediaEntries) {
                    final ArrayList<MediaController.PhotoEntry> sharedEntries = dialogsFragment.getSharedMediaEntries();
                    photoPathsArray = buildSendingInfosFromEntries(sharedEntries);
                    if (!photoPathsArray.isEmpty()) {
                        final CharSequence[] m = new CharSequence[]{ sendingText == null ? "" : sendingText };
                        final ArrayList<TLRPC.MessageEntity> entities = MediaDataController.getInstance(currentAccount).getEntities(m, false);
                        final String capStr = m[0] == null ? null : m[0].toString();
                        for (int i = 0; i < photoPathsArray.size(); i++) {
                            final SendMessagesHelper.SendingMediaInfo info = photoPathsArray.get(i);
                            if (i == 0) {
                                info.caption = capStr;
                                info.entities = entities;
                            } else {
                                info.caption = null;
                                info.entities = null;
                            }
                        }
                    }
                    videoPath = null;
                    sendingText = null;
                }
                CharSequence captionToSend = null;
                for (int i = 0; i < dids.size(); i++) {
                    final long did = dids.get(i).dialogId;
                    final long topicId = dids.get(i).topicId;

                    AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
                    MessageObject replyToMsg = null;
                    if (topicId != 0) {
                        TLRPC.TL_forumTopic topic = accountInstance.getMessagesController().getTopicsController().findTopic(-did, topicId);
                        if (topic != null && topic.topicStartMessage != null) {
                            replyToMsg = new MessageObject(accountInstance.getCurrentAccount(), topic.topicStartMessage, false, false);
                            replyToMsg.isTopicMainMessage = true;
                        }
                    }
                    boolean photosEditorOpened = false, videoEditorOpened = false;
                    if (fragment != null) {
                        boolean withoutAnimation = dialogsFragment == null || videoPath != null || (photoPathsArray != null && photoPathsArray.size() > 0);
                        getActionBarLayout().presentFragment(fragment, dialogsFragment != null, withoutAnimation, true, false);
                        presentedFragmentWithRemoveLast = dialogsFragment != null;
                        if (videoPath != null && topicId == 0 && !hasSharedMediaEntries) {
                            fragment.openVideoEditor(videoPath, sendingText);
                            videoEditorOpened = true;
                            sendingText = null;
                        } else if (photoPathsArray != null && photoPathsArray.size() > 0 && topicId == 0 && !hasSharedMediaEntries) {
                            photosEditorOpened = fragment.openPhotosEditor(photoPathsArray, message == null || message.length() == 0 ? sendingText : message);
                            if (photosEditorOpened) {
                                sendingText = null;
                            }
                        } else if (videoPath != null) {
                            if (sendingText != null && sendingText.length() <= 1024) {
                                captionToSend = sendingText;
                                sendingText = null;
                            }
                            ArrayList<String> arrayList = new ArrayList<>();
                            arrayList.add(videoPath);
                            SendMessagesHelper.prepareSendingDocuments(accountInstance, arrayList, arrayList, null, captionToSend, null, did, replyToMsg, replyToMsg, null, null, null, notify, scheduleDate, null, null, 0, false, 0);
                        } else if (photoPathsArray != null && photoPathsArray.size() > 0 && !photosEditorOpened) {
                            if (sendingText != null && sendingText.length() <= 1024 && photoPathsArray.size() == 1) {
                                CharSequence[] m = new CharSequence[] { sendingText };
                                photoPathsArray.get(0).entities = MediaDataController.getInstance(currentAccount).getEntities(m, false);
                                photoPathsArray.get(0).caption = m[0].toString();
                                sendingText = null;
                            }
                            SendMessagesHelper.prepareSendingMedia(accountInstance, photoPathsArray, did, replyToMsg, replyToMsg, null, null, forceDocument, photoPathsArray.size() > 1, null, notify, scheduleDate, scheduleRepeatPeriod, 0, false, null, null, 0, false, 0, 0, null);
                        }
                    } else {
                        if (videoPath != null) {
                            if (sendingText != null && sendingText.length() <= 1024) {
                                captionToSend = sendingText;
                                sendingText = null;
                            }
                            ArrayList<String> arrayList = new ArrayList<>();
                            arrayList.add(videoPath);
                            SendMessagesHelper.prepareSendingDocuments(accountInstance, arrayList, arrayList, null, captionToSend, null, did, replyToMsg, replyToMsg, null, null, null, notify, scheduleDate, null, null, 0, false, 0);
                        }
                        if (photoPathsArray != null && !photosEditorOpened) {
                            if (sendingText != null && sendingText.length() <= 1024 && photoPathsArray.size() == 1) {
                                CharSequence[] m = new CharSequence[] { sendingText };
                                photoPathsArray.get(0).entities = MediaDataController.getInstance(currentAccount).getEntities(m, false);
                                photoPathsArray.get(0).caption = m[0].toString();
                                sendingText = null;
                            }
                            SendMessagesHelper.prepareSendingMedia(accountInstance, photoPathsArray, did, replyToMsg, replyToMsg, null, null, forceDocument, photoPathsArray.size() > 1, null, notify, scheduleDate, scheduleRepeatPeriod, 0, false, null, null, 0, false, 0, 0, null);
                        }
                    }
                    if (documentsPathsArray != null || documentsUrisArray != null) {
                        if (sendingText != null && sendingText.length() <= 1024 && ((documentsPathsArray != null ? documentsPathsArray.size() : 0) + (documentsUrisArray != null ? documentsUrisArray.size() : 0)) == 1) {
                            captionToSend = sendingText;
                            sendingText = null;
                        }
                        SendMessagesHelper.prepareSendingDocuments(accountInstance, documentsPathsArray, documentsOriginalPathsArray, documentsUrisArray, captionToSend, documentsMimeType, did, replyToMsg, replyToMsg, null, null, null, notify, scheduleDate, null, null, 0, false, 0);
                    }
                    if (voicePath != null) {
                        File file = new File(voicePath);

                        if (file.exists()) {
                            TLRPC.TL_document document = new TLRPC.TL_document();
                            document.file_reference = new byte[0];
                            document.dc_id = Integer.MIN_VALUE;
                            document.id = SharedConfig.getLastLocalId();
                            document.user_id = accountInstance.getUserConfig().getClientUserId();
                            document.mime_type = "audio/ogg";
                            document.date = accountInstance.getConnectionsManager().getCurrentTime();
                            document.size = (int) file.length();
                            TLRPC.TL_documentAttributeAudio attributeAudio = new TLRPC.TL_documentAttributeAudio();
                            attributeAudio.voice = true;
                            attributeAudio.waveform = MediaController.getWaveform(file.getAbsolutePath());
                            if (attributeAudio.waveform != null) {
                                attributeAudio.flags |= 4;
                            }
                            document.attributes.add(attributeAudio);

                            final CharSequence[] cs = new CharSequence[] { sendingText };
                            final ArrayList<TLRPC.MessageEntity> entities = MediaDataController.getInstance(currentAccount).getEntities(cs, false);
                            accountInstance.getSendMessagesHelper().sendMessage(SendMessagesHelper.SendMessageParams.of(document, null, file.getAbsolutePath(), did, replyToMsg, replyToMsg, cs[0] == null ? null : cs[0].toString(), entities, null, null, notify, scheduleDate, scheduleRepeatPeriod, 0, null, null, false));
                            if (sendingText != null) {
                                sendingText = null;
                            }
                        }
                    }
                    if (sendingText != null) {
                        sendShareText(accountInstance, dialogsFragment, sendingText, did, replyToMsg, topicId, notify, scheduleDate, scheduleRepeatPeriod);
                    }
                    if (contactsToSend != null && !contactsToSend.isEmpty()) {
                        for (int a = 0; a < contactsToSend.size(); a++) {
                            TLGen_User user = contactsToSend.get(a);
                            SendMessagesHelper.getInstance(account).sendMessage(SendMessagesHelper.SendMessageParams.of(user, did, replyToMsg, replyToMsg, null, null, notify, scheduleDate, scheduleRepeatPeriod));
                        }
                    }
                    if (!TextUtils.isEmpty(message) && !videoEditorOpened && !photosEditorOpened) {
                        sendShareText(accountInstance, dialogsFragment, message, did, replyToMsg, topicId, notify, scheduleDate, scheduleRepeatPeriod);
                    }
                }
            }
            if (dialogsFragment != null && fragment == null) {
                if (!presentedFragmentWithRemoveLast) {
                    dialogsFragment.finishFragment();
                }
            }
        }

        photoPathsArray = null;
        videoPath = null;
        voicePath = null;
        sendingText = null;
        documentsPathsArray = null;
        documentsOriginalPathsArray = null;
        contactsToSend = null;
        contactsToSendUri = null;
        exportingChatUri = null;
        return true;
    }

    private static void sendShareText(AccountInstance accountInstance, DialogsActivity dialogsFragment, CharSequence text, long dialogId, MessageObject replyToMsg, long topicId, boolean notify, int scheduleDate, int scheduleRepeatPeriod) {
        final boolean previewEnabled = dialogsFragment == null || dialogsFragment.isWebPagePreviewEnabled();
        final TLGen_WebPage webPage = previewEnabled && dialogsFragment != null ? dialogsFragment.getSharedWebPage() : null;
        if (TextUtils.isEmpty(text)) return;
        if (webPage == null && previewEnabled) {
            SendMessagesHelper.prepareSendingText(accountInstance, text, dialogId, topicId, notify, scheduleDate, scheduleRepeatPeriod, 0);
            return;
        }
        final CharSequence trimmed = SendMessagesHelper.getTrimmedString(text);
        if (trimmed == null || trimmed.length() == 0) return;
        final CharSequence[] cs = new CharSequence[]{ trimmed };
        final ArrayList<TLRPC.MessageEntity> entities = accountInstance.getMediaDataController().getEntities(cs, true);
        final SendMessagesHelper.SendMessageParams params = SendMessagesHelper.SendMessageParams.of(cs[0].toString(), dialogId, replyToMsg, replyToMsg, webPage, previewEnabled, entities, null, null, notify, scheduleDate, scheduleRepeatPeriod, null, false);
        accountInstance.getSendMessagesHelper().sendMessage(params);
    }

    private static ArrayList<SendMessagesHelper.SendingMediaInfo> buildSendingInfosFromEntries(ArrayList<MediaController.PhotoEntry> entries) {
        final ArrayList<SendMessagesHelper.SendingMediaInfo> infos = new ArrayList<>();
        if (entries == null) {
            return infos;
        }
        for (MediaController.PhotoEntry entry : entries) {
            final SendMessagesHelper.SendingMediaInfo info = new SendMessagesHelper.SendingMediaInfo();
            if (!entry.isVideo && entry.imagePath != null) {
                info.path = entry.imagePath;
            } else if (entry.path != null) {
                info.path = entry.path;
            }
            info.thumbPath = entry.thumbPath;
            info.coverPath = entry.coverPath;
            info.isVideo = entry.isVideo;
            info.isLivePhoto = entry.isLivePhoto();
            info.discardLivePhoto = entry.isUnalivePhoto();
            info.livePhotoVideoOffset = entry.livePhotoVideoOffset;
            info.livePhotoTimestampUs = entry.livePhotoTimestampUs;
            info.caption = entry.caption != null ? entry.caption.toString() : null;
            info.entities = entry.entities;
            info.masks = entry.stickers;
            info.ttl = entry.ttl;
            info.videoEditedInfo = entry.editedInfo;
            info.canDeleteAfter = entry.canDeleteAfter;
            info.highQuality = entry.isHighQuality();
            infos.add(info);
        }
        return infos;
    }

    private void onFinish() {
        if (lockRunnable != null) {
            AndroidUtilities.cancelRunOnUIThread(lockRunnable);
            lockRunnable = null;
        }
        if (finished) {
            return;
        }
        finished = true;

        if (observersGroup != null) {
            observersGroup.removeAllObservers();
            observersGroup = null;
        }
        if (globalObserversGroup != null) {
            globalObserversGroup.removeAllObservers();
            globalObserversGroup = null;
        }

        if (onPowerSaverCallback != null) {
            LiteMode.removeOnPowerSaverAppliedListener(onPowerSaverCallback);
        }
    }

    private Utilities.Callback<Boolean> onPowerSaverCallback;

    public void onPowerSaver(boolean applied) {
        if (actionBarLayout == null || !applied || LiteMode.getPowerSaverLevel() >= 100) {
            return;
        }
        BaseFragment lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment == null || lastFragment instanceof LiteModeSettingsActivity) {
            return;
        }
        int percent = LiteMode.getBatteryLevel();
        BulletinFactory.of(lastFragment).createSimpleBulletin(
            new BatteryDrawable(percent / 100F, Color.WHITE, lastFragment.getThemedColor(Theme.key_dialogSwipeRemove), 1.3f),
            LocaleController.getString(R.string.LowPowerEnabledTitle),
            LocaleController.formatString("LowPowerEnabledSubtitle", R.string.LowPowerEnabledSubtitle, String.format("%d%%", percent)),
            LocaleController.getString(R.string.Disable),
            () -> presentFragment(new LiteModeSettingsActivity())
        ).setDuration(Bulletin.DURATION_PROLONG).show();
    }

    public void presentFragment(INavigationLayout.NavigationParams params) {
        getActionBarLayout().presentFragment(params);
    }

    public void presentFragment(BaseFragment fragment) {
        getActionBarLayout().presentFragment(fragment);
    }

    public boolean presentFragment(final BaseFragment fragment, final boolean removeLast, boolean forceWithoutAnimation) {
        return getActionBarLayout().presentFragment(fragment, removeLast, forceWithoutAnimation, true, false);
    }

    public INavigationLayout getActionBarLayout() {
        INavigationLayout currentLayout = actionBarLayout;
        if (!sheetFragmentsStack.isEmpty()) {
            currentLayout = sheetFragmentsStack.get(sheetFragmentsStack.size() - 1);
        }
        return currentLayout;
    }

    public INavigationLayout getLayersActionBarLayout() {
        return layersActionBarLayout;
    }

    public INavigationLayout getRightActionBarLayout() {
        return rightActionBarLayout;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (SharedConfig.passcodeHash.length() != 0 && SharedConfig.lastPauseTime != 0) {
            SharedConfig.lastPauseTime = 0;
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("reset lastPauseTime onActivityResult");
            }
            UserConfig.getInstance(currentAccount).saveConfig(false);
        }
        if (requestCode == 105) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (ApplicationLoader.canDrawOverlays = Settings.canDrawOverlays(this)) {
                    if (GroupCallActivity.groupCallInstance != null) {
                        GroupCallActivity.groupCallInstance.dismissInternal();
                    }
                    if (RtmpStreamActivity.instance != null) {
                        RtmpStreamActivity.instance.dismissInternal();
                    }
                    AndroidUtilities.runOnUIThread(() -> {
                        GroupCallPip.clearForce();
                        GroupCallPip.updateVisibility(LaunchActivity.this);
                    }, 200);
                }
            }
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (GramWalletStorageAuth.onActivityResult(this, requestCode, resultCode)) return;
        if (requestCode == SCREEN_CAPTURE_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                VoIPService service = VoIPService.getSharedInstance();
                if (service != null) {
                    VideoCapturerDevice.mediaProjectionPermissionResultData = data;
                    service.createCaptureDevice(true);
                }
            }
        } else if (requestCode == PLAY_SERVICES_REQUEST_CHECK_SETTINGS) {
            LocationController.getInstance(currentAccount).startFusedLocationRequest(resultCode == Activity.RESULT_OK);
        } else if (requestCode == WEBVIEW_SHARE_API_REQUEST_CODE) {
            if (webviewShareAPIDoneListener != null) {
                webviewShareAPIDoneListener.run(resultCode == RESULT_OK);
                webviewShareAPIDoneListener = null;
            }
        } else {
            ThemeEditorView editorView = ThemeEditorView.getInstance();
            if (editorView != null) {
                editorView.onActivityResult(requestCode, resultCode, data);
            }
            if (actionBarLayout != null && actionBarLayout.getFragmentStack().size() != 0) {
                BaseFragment fragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);
                fragment.onActivityResultFragment(requestCode, resultCode, data);
                if (fragment.getLastStoryViewer() != null) {
                    fragment.getLastStoryViewer().onActivityResult(requestCode, resultCode, data);
                }
            }
            if (AndroidUtilities.isTablet()) {
                if (rightActionBarLayout != null && rightActionBarLayout.getFragmentStack().size() != 0) {
                    BaseFragment fragment = rightActionBarLayout.getFragmentStack().get(rightActionBarLayout.getFragmentStack().size() - 1);
                    fragment.onActivityResultFragment(requestCode, resultCode, data);
                }
                if (layersActionBarLayout != null && layersActionBarLayout.getFragmentStack().size() != 0) {
                    BaseFragment fragment = layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1);
                    fragment.onActivityResultFragment(requestCode, resultCode, data);
                }
            }
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.onActivityResultReceived, requestCode, resultCode, data);
        }
    }

    private Utilities.Callback<Boolean> webviewShareAPIDoneListener;
    public void whenWebviewShareAPIDone(Utilities.Callback<Boolean> listener) {
        webviewShareAPIDoneListener = listener;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (!checkPermissionsResult(requestCode, permissions, grantResults)) return;
        if (ApplicationLoader.applicationLoaderInstance != null && ApplicationLoader.applicationLoaderInstance.checkRequestPermissionResult(requestCode, permissions, grantResults)) return;

        if (actionBarLayout.getFragmentStack().size() != 0) {
            BaseFragment fragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);
            fragment.onRequestPermissionsResultFragment(requestCode, permissions, grantResults);
        }
        if (AndroidUtilities.isTablet()) {
            if (rightActionBarLayout.getFragmentStack().size() != 0) {
                BaseFragment fragment = rightActionBarLayout.getFragmentStack().get(rightActionBarLayout.getFragmentStack().size() - 1);
                fragment.onRequestPermissionsResultFragment(requestCode, permissions, grantResults);
            }
            if (layersActionBarLayout.getFragmentStack().size() != 0) {
                BaseFragment fragment = layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1);
                fragment.onRequestPermissionsResultFragment(requestCode, permissions, grantResults);
            }
        }

        VoIPFragment.onRequestPermissionsResult(requestCode, permissions, grantResults);
        StoryRecorder.onRequestPermissionsResult(requestCode, permissions, grantResults);
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.onRequestPermissionResultReceived, requestCode, permissions, grantResults);

        if (requestedPermissions.get(requestCode, -1) >= 0) {
            int type = requestedPermissions.get(requestCode, -1);
            requestedPermissions.delete(requestCode);
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.permissionsGranted, type);
        }

        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.activityPermissionsGranted, requestCode, permissions, grantResults);
    }

    @Override
    public void onUserInteraction() {
        super.onUserInteraction();
        voipLaunchedInBackground = false;
    }

    @Override
    protected void onPause() {
        super.onPause();
        isResumed = false;
        WidgetMedia.onAppPaused(true);
        PipCoordinator.getInstance().onActivityPause(this);
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.stopAllHeavyOperations, 4096);
        ApplicationLoader.mainInterfacePaused = true;
        int account = currentAccount;
        Utilities.stageQueue.postRunnable(() -> {
            ApplicationLoader.mainInterfacePausedStageQueue = true;
            ApplicationLoader.mainInterfacePausedStageQueueTime = 0;
            if (VoIPService.getSharedInstance() == null) {
                MessagesController.getInstance(account).ignoreSetOnline = false;
            }
        });
        onPasscodePause();
        actionBarLayout.onPause();
        if (AndroidUtilities.isTablet()) {
            if (rightActionBarLayout != null) {
                rightActionBarLayout.onPause();
            }
            if (layersActionBarLayout != null) {
                layersActionBarLayout.onPause();
            }
        }
        if (passcodeDialog != null) {
            passcodeDialog.passcodeView.onPause();
        }
        for (PasscodeView overlay : overlayPasscodeViews) {
            overlay.onPause();
        }
        boolean doNotPause = false;
        if (ApplicationLoader.applicationLoaderInstance != null) {
            doNotPause = ApplicationLoader.applicationLoaderInstance.onPause();
        }
        ConnectionsManager.getInstance(currentAccount).setAppPaused(!doNotPause, false);
        if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().onPause();
        }
        StoryRecorder.onPause();

        // the overlay permission may have changed: the call bubble moves to the right kind of window first
        VoIPPiPView.checkWindowType(this);
        if (VoIPFragment.getInstance() != null) {
            VoIPFragment.onPause();
        } else if (VoIPPiPView.getInstance() != null) {
            VoIPPiPView.getInstance().onPause();
        }
        SpoilerEffect2.pause(true);
        //if (refreshRateController != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        //    refreshRateController.stop();
        //}
    }

    private boolean isStarted;

    @Override
    protected void onStart() {
        super.onStart();
        isStarted = true;
        PipCoordinator.getInstance().onActivityStart(this);
        Browser.bindCustomTabsService(this);
        ApplicationLoader.mainInterfaceStopped = false;
        GroupCallPip.updateVisibility(this);
        if (GroupCallActivity.groupCallInstance != null) {
            GroupCallActivity.groupCallInstance.onResume();
        }
        if (RtmpStreamActivity.instance != null) {
            RtmpStreamActivity.instance.onResume();
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        GramWalletStorageAuth.onActivityStopped(this);
        isStarted = false;
        PipCoordinator.getInstance().onActivityStop(this);
        if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().onStop();
        }
        Browser.unbindCustomTabsService(this);
        ApplicationLoader.mainInterfaceStopped = true;
        GroupCallPip.updateVisibility(this);
        if (GroupCallActivity.groupCallInstance != null) {
            GroupCallActivity.groupCallInstance.onPause();
        }
        if (RtmpStreamActivity.instance != null) {
            RtmpStreamActivity.instance.onPause();
        }
    }

    @Override
    public boolean onPictureInPictureRequested() {
        PipCoordinator.getInstance().onPictureInPictureRequested();
        return super.onPictureInPictureRequested();
    }

    @Override
    public void onPictureInPictureUiStateChanged(@NonNull PictureInPictureUiState pipState) {
        super.onPictureInPictureUiStateChanged(pipState);
        PipCoordinator.getInstance().onPictureInPictureUiStateChanged(pipState);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, @NonNull Configuration newConfig) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        PipCoordinator.getInstance().onPictureInPictureModeChanged(isInPictureInPictureMode);

        if (!isInPictureInPictureMode && !isStarted) {

            // closing a PiP window never ends a call: it goes on with its notification

            if (PhotoViewer.getPipInstance() != null) {
                PhotoViewer.getPipInstance().destroyPhotoViewer();
            }
            if (PhotoViewer.hasInstance()) {
                PhotoViewer.getInstance().closePhoto(false, false); //destroyPhotoViewer();
            }
        }
    }

    private final int instanceId = System.identityHashCode(this);

    // debug builds only: adb shell am broadcast -a org.telegram.messenger.DEBUG_THEME -p <package> [--es mode toggle|day|night|keys|rebuild] [--es style reveal|fade|instant]
    // see Tools/theme_toggle.sh
    private void registerDebugThemeReceiver() {
        debugThemeReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                final String mode = intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle";
                final String style = intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal";
                AndroidUtilities.runOnUIThread(() -> debugSetTheme(mode, style));
            }
        };
        final IntentFilter filter = new IntentFilter("org.telegram.messenger.DEBUG_THEME");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(debugThemeReceiver, filter, Context.RECEIVER_EXPORTED);
        } else {
            registerReceiver(debugThemeReceiver, filter);
        }
    }

    /** onThemeColorsChanged() of every fragment in every navigation layout (ThemeBind / Colorable are updated separately) */
    public void notifyThemeColorsChanged() {
        for (INavigationLayout layout : new INavigationLayout[] { actionBarLayout, layersActionBarLayout, rightActionBarLayout }) {
            if (layout instanceof ActionBarLayout) {
                ((ActionBarLayout) layout).notifyFragmentsThemeColorsChanged();
            }
        }
    }

    private void debugSetTheme(String mode, String style) {
        if ("rebuild".equals(mode)) {
            // recreate every fragment view in the current theme: reference for Tools/theme_verify.sh (fresh vs. recolored)
            try {
                rebuildAllFragments(true);
                if (AndroidUtilities.isTablet() && rightActionBarLayout != null) {
                    rightActionBarLayout.rebuildAllFragmentViews(true, true);
                }
                Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
            } catch (Exception e) {
                FileLog.e(e);
            }
            return;
        }
        if ("keys".equals(mode)) {
            final HashSet<Integer> keys = ThemeBind.collectColorKeys();
            final StringBuilder sb = new StringBuilder();
            for (int key : keys) {
                if (sb.length() > 0) sb.append(',');
                sb.append(ThemeColors.getStringName(key));
            }
            Log.i("tmessages", "DEBUG_THEME keys on screen (" + keys.size() + "): " + sb);
            return;
        }
        final SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences("themeconfig", Activity.MODE_PRIVATE);
        String dayThemeName = preferences.getString("lastDayTheme", "Blue");
        if (Theme.getTheme(dayThemeName) == null || Theme.getTheme(dayThemeName).isDark()) {
            dayThemeName = "Blue";
        }
        String nightThemeName = preferences.getString("lastDarkTheme", "Dark Blue");
        if (Theme.getTheme(nightThemeName) == null || !Theme.getTheme(nightThemeName).isDark()) {
            nightThemeName = "Dark Blue";
        }
        final boolean toDark = "night".equals(mode) || !"day".equals(mode) && !Theme.getActiveTheme().isDark();
        final Theme.ThemeInfo themeInfo = Theme.getTheme(toDark ? nightThemeName : dayThemeName);
        Log.i("tmessages", "DEBUG_THEME " + (toDark ? "night" : "day") + " (" + themeInfo.getKey() + "), style " + style);
        if ("instant".equals(style)) {
            // same notification as the in-app toggle (fragments such as ChatActivity react to it), without animation
            debugInstantThemeSwitch = true;
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.needSetDayNightTheme, themeInfo, false, null, -1);
        } else if ("fade".equals(style)) {
            // there is no fade anymore: reveal from the top middle, like automatic night mode
            Theme.switchThemeWithReveal(themeInfo, false, -1, null);
        } else {
            final int[] pos = new int[] { drawerLayoutContainer.getMeasuredWidth() / 2, drawerLayoutContainer.getMeasuredHeight() / 2 };
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.needSetDayNightTheme, themeInfo, false, pos, -1, toDark, null);
        }
    }

    @Override
    protected void onDestroy() {
        GramWalletStorageAuth.onActivityDestroyed(this);
        PipCoordinator.getInstance().onActivityDestroy(this);
        isActive = false;
        activeInstanceCount--;
        if (debugThemeReceiver != null) {
            unregisterReceiver(debugThemeReceiver);
            debugThemeReceiver = null;
        }

        if (activeInstanceCount == 0) {
            onDestroyStaticResources();
        }

        MediaController.getInstance().setBaseActivity(this, false);
        MediaController.getInstance().setFeedbackView(feedbackView, false);

        try {
            for (int i = 0; i < visibleDialogs.size(); ++i) {
                Dialog dialog = visibleDialogs.get(i);
                if (dialog.isShowing()) {
                    visibleDialogs.get(i).dismiss();
                }
            }
            visibleDialogs.clear();
        } catch (Exception e) {
            FileLog.e(e);
        }
        try {
            if (onGlobalLayoutListener != null) {
                final View view = getWindow().getDecorView().getRootView();
                view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (Build.VERSION.SDK_INT >= 34) {
            if (onBackAnimationCallback instanceof OnBackAnimationCallback) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback((OnBackAnimationCallback) onBackAnimationCallback);
            }
        } else if (Build.VERSION.SDK_INT >= 33) {
            if (onBackAnimationCallback instanceof OnBackInvokedCallback) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback((OnBackInvokedCallback) onBackInvokedCallback);
            }
        }
        Bulletin.removeDelegate(frameLayout);
        VideoAds.dropCache();

        clearFragments();
        super.onDestroy();
        onFinish();
        if (flagSecureReason != null) {
            flagSecureReason.detach();
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && frameMetricsOverlayView != null) {
            frameMetricsOverlayView.detach();
        }
    }

    private static void onDestroyStaticResources() {
        if (PhotoViewer.getPipInstance() != null) {
            PhotoViewer.getPipInstance().destroyPhotoViewer();
        }
        if (PhotoViewer.hasInstance()) {
            PhotoViewer.getInstance().destroyPhotoViewer();
        }
        if (SecretMediaViewer.hasInstance()) {
            SecretMediaViewer.getInstance().destroyPhotoViewer();
        }
        if (ArticleViewer.hasInstance()) {
            ArticleViewer.getInstance().destroyArticleViewer();
        }
        if (ContentPreviewViewer.hasInstance()) {
            ContentPreviewViewer.getInstance().destroy();
        }
        if (GroupCallActivity.groupCallInstance != null) {
            GroupCallActivity.groupCallInstance.dismissInternal();
        }
        if (RtmpStreamActivity.instance != null) {
            RtmpStreamActivity.instance.dismissInternal();
        }
        Theme.destroyResources();

        EmbedBottomSheet embedBottomSheet = EmbedBottomSheet.getInstance();
        if (embedBottomSheet != null) {
            embedBottomSheet.destroy();
        }
        ThemeEditorView editorView = ThemeEditorView.getInstance();
        if (editorView != null) {
            editorView.destroy();
        }
        FloatingDebugController.onDestroy();
        AnimatedEmojiDrawable.dropGlobalEmojiCache();
        if (BuildConfig.DEBUG_PRIVATE_VERSION) {
            LeakDetector.getInstance().stop();
        }
    }

    @Override
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        PipCoordinator.getInstance().onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        if (actionBarLayout != null) {
            actionBarLayout.onUserLeaveHint();
        }
    }

    View feedbackView;

    @Override
    protected void onResume() {
        super.onResume();
        WidgetMedia.onAppPaused(false);
        isResumed = true;
        PipCoordinator.getInstance().onActivityResume(this);
        if (onResumeStaticCallback != null) {
            onResumeStaticCallback.run();
            onResumeStaticCallback = null;
        }
        if (Theme.selectedAutoNightType == Theme.AUTO_NIGHT_TYPE_SYSTEM) {
            Theme.checkAutoNightThemeConditions();
        }
        LocationController.onAppResumed();
        checkWasMutedByAdmin(true);
        //FileLog.d("UI resume time = " + (SystemClock.elapsedRealtime() - ApplicationLoader.startTime));
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.startAllHeavyOperations, 4096);
        MediaController.getInstance().setFeedbackView(feedbackView = actionBarLayout.getView(), true);
        ApplicationLoader.mainInterfacePaused = false;
        MessagesController.getInstance(currentAccount).sortDialogs(null);
        showLanguageAlert(false);
        Utilities.stageQueue.postRunnable(() -> {
            ApplicationLoader.mainInterfacePausedStageQueue = false;
            ApplicationLoader.mainInterfacePausedStageQueueTime = System.currentTimeMillis();
        });
        checkFreeDiscSpace(0);
        MediaController.checkGallery();
        onPasscodeResume();
        if (passcodeDialog == null || passcodeDialog.passcodeView.getVisibility() != View.VISIBLE) {
            actionBarLayout.onResume();
            if (AndroidUtilities.isTablet()) {
                if (rightActionBarLayout != null) {
                    rightActionBarLayout.onResume();
                }
                if (layersActionBarLayout != null) {
                    layersActionBarLayout.onResume();
                }
            }
        } else {
            actionBarLayout.dismissDialogs();
            if (AndroidUtilities.isTablet()) {
                if (rightActionBarLayout != null) {
                    rightActionBarLayout.dismissDialogs();
                }
                if (layersActionBarLayout != null) {
                    layersActionBarLayout.dismissDialogs();
                }
            }
            passcodeDialog.passcodeView.onResume();

            for (PasscodeView overlay : overlayPasscodeViews) {
                overlay.onResume();
            }
        }
        ConnectionsManager.getInstance(currentAccount).setAppPaused(false, false);
        updateCurrentConnectionState(currentAccount);
        if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().onResume();
        }
        StoryRecorder.onResume();
        if (UserConfig.getInstance(UserConfig.selectedAccount).unacceptedTermsOfService != null) {
            showTosActivity(UserConfig.selectedAccount, UserConfig.getInstance(UserConfig.selectedAccount).unacceptedTermsOfService);
        } else if (SharedConfig.pendingAppUpdate != null && SharedConfig.pendingAppUpdate.can_not_skip) {
            showUpdateActivity(UserConfig.selectedAccount, SharedConfig.pendingAppUpdate, true);
        }
        checkAppUpdate(false, null);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            ApplicationLoader.canDrawOverlays = Settings.canDrawOverlays(this);
        }
        VoIPPiPView.checkWindowType(this);
        if (VoIPFragment.getInstance() != null) {
            VoIPFragment.onResume();
        } else if (VoIPPiPView.getInstance() != null) {
            VoIPPiPView.getInstance().onResume();
        }
        invalidateTabletMode();
        SpoilerEffect2.pause(false);

        if (ApplicationLoader.applicationLoaderInstance != null) {
            ApplicationLoader.applicationLoaderInstance.onResume();
        }
        if (whenResumed != null) {
            whenResumed.run();
            whenResumed = null;
        }

        if (MessagesController.getInstance(currentAccount).hasSetupEmailSuggestion()) {
            // Re-check if the user updated their email from another client
            MessagesController.getInstance(currentAccount).checkPromoInfo(true);
        }
        //if (refreshRateController != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        //    refreshRateController.start();
        //}
    }

    public static Runnable whenResumed;

    private void invalidateTabletMode() {
        Boolean wasTablet = AndroidUtilities.getWasTablet();
        if (wasTablet == null) {
            return;
        }
        AndroidUtilities.resetWasTabletFlag();
        if (wasTablet != AndroidUtilities.isTablet()) {
            long dialogId = 0;
            long topicId = 0;
            if (wasTablet) {
                mainFragmentsStack.addAll(rightFragmentsStack);
                mainFragmentsStack.addAll(layerFragmentsStack);
                rightFragmentsStack.clear();
                layerFragmentsStack.clear();
            } else {
                List<BaseFragment> fragments = new ArrayList<>(mainFragmentsStack);
                mainFragmentsStack.clear();
                rightFragmentsStack.clear();
                layerFragmentsStack.clear();
                for (BaseFragment fragment : fragments) {
                    if (fragment instanceof MainTabsActivity || fragment instanceof DialogsActivity && ((DialogsActivity) fragment).isMainDialogList() && !((DialogsActivity) fragment).isArchive() && !((DialogsActivity) fragment).isCommunity()) {
                        mainFragmentsStack.add(fragment);
                    } else if (fragment instanceof ChatActivity && !((ChatActivity) fragment).isInScheduleMode()) {
                        rightFragmentsStack.add(fragment);
                        if (dialogId == 0) {
                            dialogId = ((ChatActivity) fragment).getDialogId();
                            topicId = ((ChatActivity) fragment).getTopicId();
                        }
                    } else {
                        layerFragmentsStack.add(fragment);
                    }
                }
            }

            setupActionBarLayout();
            actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
            if (AndroidUtilities.isTablet()) {
                rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                layersActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);

                for (BaseFragment fragment : mainFragmentsStack) {
                    if (fragment instanceof MainTabsActivity) {
                        MainTabsActivity mainTabsActivity = (MainTabsActivity) fragment;
                        fragment = mainTabsActivity.getDialogsActivity();
                    }
                    if (fragment instanceof DialogsActivity && ((DialogsActivity) fragment).isMainDialogList()) {
                        ((DialogsActivity) fragment).setOpenedDialogId(dialogId, topicId);
                    }
                }
            }
        }
    }

    private final OrientationController orientationController = new OrientationController(this);

    /** The orientation is changed only through requests to this controller. */
    public OrientationController getOrientationController() {
        return orientationController;
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        AndroidUtilities.checkDisplaySize(this, newConfig);
        orientationController.update();
        AndroidUtilities.setPreferredMaxRefreshRate(getWindow());
        super.onConfigurationChanged(newConfig);
        PipCoordinator.getInstance().onConfigurationChanged(newConfig);
        AndroidUtilities.resetTabletFlag();
        invalidateTabletMode();
        checkLayout();
        AndroidUtilities.runOnUIThread(() -> AndroidUtilities.applyPendingOrientationUnlock(this));
        EmbedBottomSheet embedBottomSheet = EmbedBottomSheet.getInstance();
        if (embedBottomSheet != null) {
            embedBottomSheet.onConfigurationChanged(newConfig);
        }
        BoostPagerBottomSheet boostPagerBottomSheet = BoostPagerBottomSheet.getInstance();
        if (boostPagerBottomSheet != null) {
            boostPagerBottomSheet.onConfigurationChanged(newConfig);
        }
        PhotoViewer photoViewer = PhotoViewer.getPipInstance();
        if (photoViewer != null) {
            photoViewer.onConfigurationChanged(newConfig);
        }
        ThemeEditorView editorView = ThemeEditorView.getInstance();
        if (editorView != null) {
            editorView.onConfigurationChanged();
        }
        if (Theme.selectedAutoNightType == Theme.AUTO_NIGHT_TYPE_SYSTEM) {
            Theme.checkAutoNightThemeConditions();
        }
    }

    @Override
    public void setRequestedOrientation(int requestedOrientation) {
        AndroidUtilities.clearPendingOrientationUnlock();
        super.setRequestedOrientation(requestedOrientation);
    }

    @Override
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        AndroidUtilities.isInMultiwindow = isInMultiWindowMode;
        orientationController.update();
        checkLayout();
        super.onMultiWindowModeChanged(isInMultiWindowMode);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void didReceivedNotification(int id, final int account, Object... args) {
        if (id == NotificationCenter.appDidLogout) {
            switchToAvailableAccountOrLogout();
        } else if (id == NotificationCenter.openBoostForUsersDialog) {
            long dialogId = (long) args[0];
            ChatMessageCell chatMessageCell = null;
            if (args.length > 1) {
                chatMessageCell = (ChatMessageCell) args[1];
            }
            processBoostDialog(dialogId, null, null, chatMessageCell);
        } else if (id == NotificationCenter.closeOtherAppActivities) {
            if (args[0] != this) {
                onFinish();
                finish();
            }
        } else if (id == NotificationCenter.didUpdateConnectionState) {
            int state = ConnectionsManager.getInstance(account).getConnectionState();
            if (currentConnectionState != state) {
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("switch to state " + state);
                }
                currentConnectionState = state;
                updateCurrentConnectionState(account);
            }
        } else if (id == NotificationCenter.mainUserInfoChanged) {

        } else if (id == NotificationCenter.attachMenuBotsDidLoad) {

        } else if (id == NotificationCenter.needShowAlert) {
            final Integer reason = (Integer) args[0];
            if (reason == 6 || reason == 3 && proxyErrorDialog != null) {
                return;
            } else if (reason == 4) {
                showTosActivity(account, (TLGen_help_TermsOfService) args[1]);
                return;
            }
            BaseFragment fragment = null;
            if (!mainFragmentsStack.isEmpty()) {
                fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
            }

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(LocaleController.getString(R.string.AppName));
            if (fragment != null) {
                Map<String, Integer> colorsReplacement = new HashMap<>();
                colorsReplacement.put("info1", fragment.getThemedColor(Theme.key_dialogTopBackground));
                colorsReplacement.put("info2", fragment.getThemedColor(Theme.key_dialogTopBackground));
                builder.setTopAnimation(R.raw.not_available, AlertsCreator.NEW_DENY_DIALOG_TOP_ICON_SIZE, false, fragment.getThemedColor(Theme.key_dialogTopBackground), colorsReplacement);
                builder.setTopBackgroundColorKey(Theme.key_dialogTopBackground, fragment.getResourceProvider());
                builder.setTopAnimationIsNew(true);
            }
            if (reason != 2 && reason != 3) {
                builder.setNegativeButton(LocaleController.getString(R.string.MoreInfo), (dialogInterface, i) -> {
                    if (!mainFragmentsStack.isEmpty()) {
                        MessagesController.getInstance(account).openByUserName("spambot", mainFragmentsStack.get(mainFragmentsStack.size() - 1), 1);
                    }
                });
            }
            if (reason == 5) {
                builder.setMessage(LocaleController.getString(R.string.NobodyLikesSpam3));
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
            } else if (reason == 0) {
                builder.setMessage(LocaleController.getString(R.string.NobodyLikesSpam1));
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
            } else if (reason == 1) {
                builder.setMessage(LocaleController.getString(R.string.NobodyLikesSpam2));
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
            } else if (reason == 2) {
                SpannableStringBuilder span = SpannableStringBuilder.valueOf((String) args[1]);
                String type = (String) args[2];
                if (type.startsWith("PREMIUM_GIFT_SELF_REQUIRED_")) {
                    String msg = (String) args[1];
                    int start = msg.indexOf('*'), end = msg.indexOf('*', start + 1);
                    if (start != -1 && end != -1 && start != end) {
                        span.replace(start, end + 1, msg.substring(start + 1, end));
                        span.setSpan(new ClickableSpan() {
                            @Override
                            public void onClick(@NonNull View widget) {
                                getActionBarLayout().presentFragment(new PremiumPreviewFragment("gift"));
                            }

                            @Override
                            public void updateDrawState(@NonNull TextPaint ds) {
                                super.updateDrawState(ds);
                                ds.setUnderlineText(false);
                            }
                        }, start, end - 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                    }
                }
                builder.setMessage(span);
                if (type.startsWith("AUTH_KEY_DROP_")) {
                    builder.setPositiveButton(LocaleController.getString(R.string.Cancel), null);
                    builder.setNegativeButton(LocaleController.getString(R.string.LogOut), (dialog, which) -> MessagesController.getInstance(currentAccount).performLogout(2));
                } else if (type.startsWith("PREMIUM_")) {
                    builder.setTitle(LocaleController.getString(R.string.TelegramPremium));
                    builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                } else {
                    builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                }
            } else if (reason == 3) {
                builder.setTitle(LocaleController.getString(R.string.Proxy));
                builder.setMessage(LocaleController.getString(R.string.UseProxyTelegramError));
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                proxyErrorDialog = showAlertDialog(builder);
                return;
            }
            builder.show();
        } else if (id == NotificationCenter.wasUnableToFindCurrentLocation) {
            final HashMap<String, MessageObject> waitingForLocation = (HashMap<String, MessageObject>) args[0];
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(LocaleController.getString(R.string.AppName));
            builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
            builder.setNegativeButton(LocaleController.getString(R.string.ShareYouLocationUnableManually), (dialog, which) ->
                    opex_lambda$didReceivedNotification$157(waitingForLocation, account, dialog, which));
            builder.setMessage(LocaleController.getString(R.string.ShareYouLocationUnable));
            if (!mainFragmentsStack.isEmpty()) {
                mainFragmentsStack.get(mainFragmentsStack.size() - 1).showDialog(builder.create());
            }
        } else if (id == NotificationCenter.didSetNewWallpapper) {
            if (backgroundTablet != null) {
                backgroundTablet.setBackgroundImage(Theme.getCachedWallpaper(), Theme.isWallpaperMotion());
            }
        } else if (id == NotificationCenter.didSetPasscode) {
            flagSecureReason.invalidate();
        } else if (id == NotificationCenter.reloadInterface) {
            boolean last = mainFragmentsStack.size() > 1 && mainFragmentsStack.get(mainFragmentsStack.size() - 1) instanceof ProfileActivity;
            if (last) {
                ProfileActivity profileActivity = (ProfileActivity) mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                if (!profileActivity.isSettings()) {
                    last = false;
                }
            }
            rebuildAllFragments(last);
        } else if (id == NotificationCenter.suggestedLangpack) {
            showLanguageAlert(false);
        } else if (id == NotificationCenter.openArticle) {
            if (mainFragmentsStack.isEmpty()) {
                return;
            }
            if (LaunchActivity.instance != null && LaunchActivity.instance.getBottomSheetTabs() != null && LaunchActivity.instance.getBottomSheetTabs().tryReopenTab((TLGen_WebPage_webPage) args[0]) != null) {
                return;
            }
            BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
            fragment.createArticleViewer(false).open((TLGen_WebPage_webPage) args[0], (String) args[1]);
        } else if (id == NotificationCenter.hasNewContactsToImport) {
            if (actionBarLayout == null || actionBarLayout.getFragmentStack().isEmpty()) {
                return;
            }
            final int type = (Integer) args[0];
            final HashMap<String, ContactsController.Contact> contactHashMap = (HashMap<String, ContactsController.Contact>) args[1];
            final boolean first = (Boolean) args[2];
            final boolean schedule = (Boolean) args[3];
            BaseFragment fragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);

            AlertDialog.Builder builder = new AlertDialog.Builder(LaunchActivity.this);
            builder.setTopAnimation(R.raw.permission_request_contacts, AlertsCreator.PERMISSIONS_REQUEST_TOP_ICON_SIZE, false, Theme.getColor(Theme.key_dialogTopBackground)); builder.setTopBackgroundColorKey(Theme.key_dialogTopBackground, null);
            builder.setTitle(LocaleController.getString(R.string.UpdateContactsTitle));
            builder.setMessage(LocaleController.getString(R.string.UpdateContactsMessage));
            builder.setPositiveButton(LocaleController.getString(R.string.OK), (dialogInterface, i) -> ContactsController.getInstance(account).syncPhoneBookByAlert(contactHashMap, first, schedule, false));
            builder.setNegativeButton(LocaleController.getString(R.string.Cancel), (dialog, which) -> ContactsController.getInstance(account).syncPhoneBookByAlert(contactHashMap, first, schedule, true));
            builder.setOnBackButtonListener((dialogInterface, i) -> ContactsController.getInstance(account).syncPhoneBookByAlert(contactHashMap, first, schedule, true));
            AlertDialog dialog = builder.create();
            fragment.showDialog(dialog);
            dialog.setCanceledOnTouchOutside(false);
        } else if (id == NotificationCenter.didSetNewTheme) {
            ThemeBind.updateAll();
            notifyThemeColorsChanged();
            Boolean nightTheme = (Boolean) args[0];
            if (!nightTheme) {
                try {
                    setTaskDescription(new ActivityManager.TaskDescription(null, null, Theme.getColor(Theme.key_actionBarDefault) | 0xff000000));
                } catch (Exception ignore) {

                }
            }
            boolean checkNavigationBarColor = true;
            if (args.length > 1) {
                checkNavigationBarColor = (boolean) args[1];
            }
            checkSystemBarColors(args.length > 2 && (boolean) args[2], true, checkNavigationBarColor && !isNavigationBarColorFrozen && !actionBarLayout.isTransitionAnimationInProgress());
        } else if (id == NotificationCenter.needSetDayNightTheme) {
            debugInstantThemeSwitch = false;
            // theme colors never fade: a switch either plays the reveal from a point or recolors everything in one frame
            boolean instant = true;
            if (args[2] != null && themeSwitchImageView.getVisibility() != View.VISIBLE) {
                try {
                    int[] pos = (int[]) args[2];
                    boolean toDark = (Boolean) args[4];
                    final RLottieImageView darkThemeView = (RLottieImageView) args[5];
                    final boolean colorNotDark = args.length > 8 ? (boolean) args[8] : false;
                    int w = drawerLayoutContainer.getMeasuredWidth();
                    int h = drawerLayoutContainer.getMeasuredHeight();
                    rippleAbove = null;
                    if (args.length > 6) {
                        rippleAbove = (View) args[6];
                    }

                    isNavigationBarColorFrozen = true;

                    invalidateCachedViews(drawerLayoutContainer);
                    if (rippleAbove != null && rippleAbove.getBackground() != null) {
                        rippleAbove.getBackground().setAlpha(0);
                    }

                    Bitmap bitmap = null;
                    boolean windowBitmap = false;
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        bitmap = AndroidUtilities.getBitmapFromWindow(getWindow());
                        windowBitmap = bitmap != null;
                    }
                    if (bitmap == null) {
                        bitmap = AndroidUtilities.snapshotView(drawerLayoutContainer);
                    }
                    // the icon is drawn animated in both themes during the reveal (live in the new theme, by ThemeRevealView in
                    // its old color on the old-theme layer): its static copy is painted out of the screenshot
                    if (bitmap != null && darkThemeView != null) {
                        ThemeRevealView.eraseFromSnapshot(bitmap, windowBitmap ? null : drawerLayoutContainer, darkThemeView);
                    }
                    if (rippleAbove != null && rippleAbove.getBackground() != null) {
                        rippleAbove.getBackground().setAlpha(255);
                    }
                    frameLayout.removeView(themeSwitchImageView);
                    themeSwitchImageView = new ThemeRevealView(this);
                    final RLottieDrawable drawable = darkThemeView != null ? darkThemeView.getAnimatedDrawable() : null;
                    // the old-theme screenshot always lies above the new theme and is masked with a soft-edged circle
                    frameLayout.addView(themeSwitchImageView, 1, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
                    themeSwitchSunView.setVisibility(View.GONE);
                    if (darkThemeView != null) {
                        themeSwitchImageView.setIcon(darkThemeView, drawable != null ? drawable.getColorFilter() : null);
                    }
                    themeSwitchImageView.setImageBitmap(bitmap);
                    themeSwitchImageView.setVisibility(View.VISIBLE);
                    float finalRadius = (float) Math.max(Math.sqrt((w - pos[0]) * (w - pos[0]) + (h - pos[1]) * (h - pos[1])), Math.sqrt(pos[0] * pos[0] + (h - pos[1]) * (h - pos[1])));
                    float finalRadius2 = (float) Math.max(Math.sqrt((w - pos[0]) * (w - pos[0]) + pos[1] * pos[1]), Math.sqrt(pos[0] * pos[0] + pos[1] * pos[1]));
                    finalRadius = Math.max(finalRadius, finalRadius2);
                    // to dark: the new theme grows from the point (a hole in the screenshot); to light: the old theme shrinks into it
                    themeSwitchImageView.setMask(pos[0], pos[1], toDark);
                    final float softRadius = finalRadius / (1f - ThemeRevealView.SOFT_EDGE);
                    Animator anim = ObjectAnimator.ofFloat(themeSwitchImageView, ThemeRevealView.RADIUS, toDark ? 0 : softRadius, toDark ? softRadius : 0);
                    anim.setDuration(450);
                    anim.setInterpolator(Easings.easeInOutQuad);
                    anim.addListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            rippleAbove = null;
                            drawerLayoutContainer.invalidate();
                            themeSwitchImageView.invalidate();
                            themeSwitchImageView.setImageDrawable(null);
                            themeSwitchImageView.clearMask();
                            themeSwitchImageView.setVisibility(View.GONE);
                            themeSwitchSunView.setVisibility(View.GONE);
                            if (darkThemeView != null) {
                                darkThemeView.setImageDrawable(drawable);
                            }
                            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.themeAccentListUpdated);
                            if (darkThemeView != null) {
                                darkThemeView.setVisibility(View.VISIBLE);
                            }
                            DialogsActivity.switchingTheme = false;
                        }
                    });
                    if (rippleAbove != null) {
                        ValueAnimator invalidateAnimator = ValueAnimator.ofFloat(0, 1);
                        invalidateAnimator.addUpdateListener(a -> frameLayout.invalidate());
                        invalidateAnimator.setDuration(anim.getDuration());
                        invalidateAnimator.start();
                    }
                    AndroidUtilities.runOnUIThread(() -> {
                        if (isNavigationBarColorFrozen) {
                            isNavigationBarColorFrozen = false;
                            checkSystemBarColors(false, true);
                        }
                    }, toDark ? (h - pos[1]) / dp(2.25f) : 50);
                    anim.start();
                } catch (Throwable e) {
                    FileLog.e(e);
                    try {
                        themeSwitchImageView.setImageDrawable(null);
                        frameLayout.removeView(themeSwitchImageView);
                        DialogsActivity.switchingTheme = false;
                    } catch (Exception e2) {
                        FileLog.e(e2);
                    }
                }
            } else if (args[2] == null) {
                DialogsActivity.switchingTheme = false;
            }
            Theme.ThemeInfo theme = (Theme.ThemeInfo) args[0];
            boolean nightTheme = (Boolean) args[1];
            int accentId = (Integer) args[3];
            Runnable calcInBackgroundEnd = args.length > 7 ? (Runnable) args[7] : null;
            if (actionBarLayout == null) {
                return;
            }
            actionBarLayout.animateThemedValues(theme, accentId, nightTheme, instant, calcInBackgroundEnd);
            if (AndroidUtilities.isTablet()) {
                if (layersActionBarLayout != null) {
                    layersActionBarLayout.animateThemedValues(theme, accentId, nightTheme, instant);
                }
                if (rightActionBarLayout != null) {
                    rightActionBarLayout.animateThemedValues(theme, accentId, nightTheme, instant);
                }
            }
        } else if (id == NotificationCenter.needShowPlayServicesAlert) {
            try {
                final Status status = (Status) args[0];
                status.startResolutionForResult(this, PLAY_SERVICES_REQUEST_CHECK_SETTINGS);
            } catch (Throwable ignore) {

            }
        } else if (id == NotificationCenter.fileLoaded) {
            String path = (String) args[0];
            if (loadingThemeFileName != null) {
                if (loadingThemeFileName.equals(path)) {
                    loadingThemeFileName = null;
                    File locFile = new File(ApplicationLoader.getFilesDirFixed(), "remote" + loadingTheme.id + ".attheme");
                    Theme.ThemeInfo themeInfo = Theme.fillThemeValues(locFile, loadingTheme.title, loadingTheme);
                    if (themeInfo != null) {
                        if (themeInfo.pathToWallpaper != null) {
                            File file = new File(themeInfo.pathToWallpaper);
                            if (!file.exists()) {
                                TLMethod_account_getWallPaper req = new TLMethod_account_getWallPaper();
                                TLGen_InputWallPaper_inputWallPaperSlug inputWallPaperSlug = new TLGen_InputWallPaper_inputWallPaperSlug();
                                inputWallPaperSlug.slug = themeInfo.slug;
                                req.wallpaper = inputWallPaperSlug;
                                ConnectionsManager.getInstance(themeInfo.account).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                                    if (response instanceof TLGen_WallPaper_wallPaper) {
                                        TLGen_WallPaper_wallPaper wallPaper = (TLGen_WallPaper_wallPaper) response;
                                        loadingThemeInfo = themeInfo;
                                        loadingThemeWallpaperName = FileLoader.getAttachFileName(wallPaper.document);
                                        loadingThemeWallpaper = wallPaper;
                                        FileLoader.getInstance(themeInfo.account).loadFile(wallPaper.document, wallPaper, FileLoader.PRIORITY_NORMAL, 1);
                                    } else {
                                        onThemeLoadFinish();
                                    }
                                }));
                                return;
                            }
                        }
                        Theme.ThemeInfo finalThemeInfo = Theme.applyThemeFile(locFile, loadingTheme.title, loadingTheme, true);
                        if (finalThemeInfo != null) {
                            presentFragment(new ThemePreviewActivity(finalThemeInfo, true, ThemePreviewActivity.SCREEN_TYPE_PREVIEW, false, false));
                        }
                    }
                    onThemeLoadFinish();
                }
            } else if (loadingThemeWallpaperName != null) {
                if (loadingThemeWallpaperName.equals(path)) {
                    loadingThemeWallpaperName = null;
                    File file = (File) args[1];
                    if (loadingThemeAccent) {
                        openThemeAccentPreview(loadingTheme, loadingThemeWallpaper, loadingThemeInfo);
                        onThemeLoadFinish();
                    } else {
                        Theme.ThemeInfo info = loadingThemeInfo;
                        Utilities.globalQueue.postRunnable(() -> {
                            info.createBackground(file, info.pathToWallpaper);
                            AndroidUtilities.runOnUIThread(() -> {
                                if (loadingTheme == null) {
                                    return;
                                }
                                File locFile = new File(ApplicationLoader.getFilesDirFixed(), "remote" + loadingTheme.id + ".attheme");
                                Theme.ThemeInfo finalThemeInfo = Theme.applyThemeFile(locFile, loadingTheme.title, loadingTheme, true);
                                if (finalThemeInfo != null) {
                                    presentFragment(new ThemePreviewActivity(finalThemeInfo, true, ThemePreviewActivity.SCREEN_TYPE_PREVIEW, false, false));
                                }
                                onThemeLoadFinish();
                            });
                        });
                    }
                }
            }
        } else if (id == NotificationCenter.fileLoadFailed) {
            String path = (String) args[0];
            if (path.equals(loadingThemeFileName) || path.equals(loadingThemeWallpaperName)) {
                onThemeLoadFinish();
            }
        } else if (id == NotificationCenter.screenStateChanged) {
            if (ApplicationLoader.mainInterfacePaused) {
                return;
            }
            if (ApplicationLoader.isScreenOn) {
                onPasscodeResume();
            } else {
                onPasscodePause();
            }
        } else if (id == NotificationCenter.needCheckSystemBarColors) {
            boolean useCurrentFragment = args.length > 0 && (boolean) args[0];
            checkSystemBarColors(useCurrentFragment);
        } else if (id == NotificationCenter.historyImportProgressChanged) {
            if (args.length > 1 && !mainFragmentsStack.isEmpty()) {
                AlertsCreator.processError(currentAccount, (TLRPC.TL_error) args[2], mainFragmentsStack.get(mainFragmentsStack.size() - 1), (TLObject) args[1]);
            }
        } else if (id == NotificationCenter.billingConfirmPurchaseError) {
            AlertsCreator.processError(currentAccount, (TLRPC.TL_error) args[1], mainFragmentsStack.get(mainFragmentsStack.size() - 1), (TLObject) args[0]);
        } else if (id == NotificationCenter.stickersImportComplete) {
            MediaDataController.getInstance(account).toggleStickerSet(this, (TLObject) args[0], 2, !mainFragmentsStack.isEmpty() ? mainFragmentsStack.get(mainFragmentsStack.size() - 1) : null, false, true);
        } else if (id == NotificationCenter.showBulletin) {
            if (!mainFragmentsStack.isEmpty()) {
                int type = (int) args[0];

                FrameLayout container = null;
                BaseFragment fragment = null;
                if (GroupCallActivity.groupCallUiVisible && GroupCallActivity.groupCallInstance != null) {
                    container = GroupCallActivity.groupCallInstance.getContainer();
                }
                if (GroupCallActivity.groupCallUiVisible && RtmpStreamActivity.instance != null) {
                    container = RtmpStreamActivity.instance.getContainer();
                }

                if (container == null) {
                    fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                }

                switch (type) {
                    case Bulletin.TYPE_NAME_CHANGED: {
                        long peerId = (long) args[1];
                        String text = peerId > 0 ? LocaleController.getString(R.string.YourNameChanged) : LocaleController.getString(R.string.ChannelTitleChanged);
                        (container != null ? BulletinFactory.of(container, null) : BulletinFactory.of(fragment)).createErrorBulletin(text).show();
                        break;
                    }
                    case Bulletin.TYPE_BIO_CHANGED: {
                        long peerId = (long) args[1];
                        String text = peerId > 0 ? LocaleController.getString(R.string.YourBioChanged) : LocaleController.getString(R.string.ChannelDescriptionChanged);
                        (container != null ? BulletinFactory.of(container, null) : BulletinFactory.of(fragment)).createErrorBulletin(text).show();
                        break;
                    }
                    case Bulletin.TYPE_STICKER: {
                        TLRPC.Document sticker = (TLRPC.Document) args[1];
                        int bulletinType = (int) args[2];
                        StickerSetBulletinLayout layout = new StickerSetBulletinLayout(this, null, bulletinType, sticker, null);
                        int duration = Bulletin.DURATION_SHORT;
                        if (bulletinType == StickerSetBulletinLayout.TYPE_REPLACED_TO_FAVORITES || bulletinType == StickerSetBulletinLayout.TYPE_REPLACED_TO_FAVORITES_GIFS) {
                            duration = 3500;
                        }
                        if (fragment != null) {
                            Bulletin.make(fragment, layout, duration).show();
                        } else {
                            Bulletin.make(container, layout, duration).show();
                        }
                        break;
                    }
                    case Bulletin.TYPE_ERROR:
                        if (fragment != null) {
                            BulletinFactory.of(fragment).createErrorBulletin((String) args[1]).show();
                        } else {
                            BulletinFactory.of(container, null).createErrorBulletin((String) args[1]).show();
                        }
                        break;
                    case Bulletin.TYPE_SUCCESS:
                        if (fragment != null) {
                            BulletinFactory.of(fragment).createSuccessBulletin((String) args[1]).show();
                        } else {
                            BulletinFactory.of(container, null).createSuccessBulletin((String) args[1]).show();
                        }
                        break;
                    case Bulletin.TYPE_ERROR_SUBTITLE:
                        if (fragment != null) {
                            BulletinFactory.of(fragment).createErrorBulletinSubtitle((String) args[1], (String) args[2], fragment.getResourceProvider()).show();
                        } else {
                            BulletinFactory.of(container, null).createErrorBulletinSubtitle((String) args[1], (String) args[2], null).show();
                        }
                        break;
                    case Bulletin.TYPE_APP_ICON: {
                        LauncherIconController.LauncherIcon icon = (LauncherIconController.LauncherIcon) args[1];
                        AppIconBulletinLayout layout = new AppIconBulletinLayout(this, icon, null);
                        int duration = Bulletin.DURATION_SHORT;
                        if (fragment != null) {
                            Bulletin.make(fragment, layout, duration).show();
                        } else {
                            Bulletin.make(container, layout, duration).show();
                        }
                        break;
                    }
                }
            }
        } else if (id == NotificationCenter.groupCallUpdated) {
            checkWasMutedByAdmin(false);
        } else if (id == NotificationCenter.currentUserShowLimitReachedDialog) {
            if (!mainFragmentsStack.isEmpty()) {
                BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                if (fragment.getParentActivity() != null) {
                    fragment.showDialog(new LimitReachedBottomSheet(fragment, fragment.getParentActivity(), (int) args[0], currentAccount, null));
                }
            }
        } else if (id == NotificationCenter.currentUserPremiumStatusChanged) {
            MessagesController.getMainSettings(currentAccount).edit().remove("transcribeButtonPressed").apply();
        } else if (id == NotificationCenter.requestPermissions) {
            int type = (int) args[0];
            String[] permissions = null;
            if (type == BLUETOOTH_CONNECT_TYPE) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    permissions = new String[]{
                            Manifest.permission.BLUETOOTH_CONNECT
                    };
                }
            }
            if (permissions != null) {
                requsetPermissionsPointer++;
                requestedPermissions.put(requsetPermissionsPointer, type);
                ActivityCompat.requestPermissions(
                        this,
                        permissions,
                        requsetPermissionsPointer
                );
            }
        } else if (id == NotificationCenter.chatSwitchedForum) {
            long chatId = (long) args[0];
            boolean enabled = (boolean) args[1];
            if (enabled) {
                ForumUtilities.switchAllFragmentsInStackToForum(chatId, actionBarLayout);
            }
        } else if (id == NotificationCenter.tlSchemeParseException) {
            if (BuildConfig.DEBUG_PRIVATE_VERSION) {
                return;
            }
            if (tlErrorAlertDialog == null) {
                final TLParseException error = (TLParseException) args[0];

                StringBuilder messageToShow = new StringBuilder();
                messageToShow.append(error.getMessage());
                messageToShow.append('\n');
                messageToShow.append('\n');
                messageToShow.append(AndroidUtilities.getBuildVersionInfo());

                StringBuilder messageToCopy = new StringBuilder();
                StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw);
                error.printStackTrace(pw);
                messageToCopy.append(AndroidUtilities.getBuildVersionInfo());
                messageToCopy.append('\n');
                messageToCopy.append('\n');
                messageToCopy.append(sw);

                AlertDialog.Builder builder = new AlertDialog.Builder(this, null);
                builder.setTitle("TL Error");
                builder.setMessage(messageToShow);
                builder.setNegativeButton(LocaleController.getString(R.string.Copy), (d, i) -> {
                    AndroidUtilities.addToClipboard(messageToCopy);
                });
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                builder.setOnDismissListener(d -> {
                    AndroidUtilities.runOnUIThread(() -> {
                        tlErrorAlertDialog = null;
                    }, 30000);
                });

                tlErrorAlertDialog = builder.show();
                tlErrorAlertDialog.setCanceledOnTouchOutside(true);
            }
        } else if (id == NotificationCenter.memoryLeakFoundException) {
            if (memoryLeakErrorAlertDialog == null) {
                final Class<?> clazz = (Class<?>) args[0];
                final int count = (int) args[1];

                StringBuilder messageToShow = new StringBuilder();
                messageToShow.append(clazz.toString());
                messageToShow.append('\n');
                messageToShow.append(count);
                messageToShow.append('\n');
                messageToShow.append(AndroidUtilities.getBuildVersionInfo());

                AlertDialog.Builder builder = new AlertDialog.Builder(this, null);
                builder.setTitle("Memory Leak Found");
                builder.setMessage(messageToShow);
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                builder.setOnDismissListener(d -> {
                    AndroidUtilities.runOnUIThread(() -> {
                        memoryLeakErrorAlertDialog = null;
                    }, 30000);
                });

                memoryLeakErrorAlertDialog = builder.show();
                memoryLeakErrorAlertDialog.setCanceledOnTouchOutside(true);
            }
        } else if (id == NotificationCenter.guardBotDecisionResult) {
            final BotGuardHelper.GuardBotDecisionResultNotification decision =
                    (BotGuardHelper.GuardBotDecisionResultNotification) args[0];

            final BaseFragment fragment = getLastFragment();
            final BulletinFactory factory;
            if (fragment instanceof ChatActivity) {
                factory = BulletinFactory.of(fragment);
            } else {
                factory = BulletinFactory.global();
            }

            final String chatName = DialogObject.getShortName(currentAccount, decision.dialogId);
            final Bulletin bulletin;
            if (decision.result instanceof TLGen_JoinChatBotResult_joinChatBotResultApproved) {
                bulletin = factory.createSimpleBulletin(R.raw.contact_check, AndroidUtilities.replaceTags(formatString(R.string.GuardBotJoinRequestApproved, chatName)));
            } else if (decision.result instanceof TLGen_JoinChatBotResult_joinChatBotResultDeclined) {
                bulletin = factory.createSimpleBulletin(R.raw.e_hand_2, AndroidUtilities.replaceTags(formatString(R.string.GuardBotJoinRequestDeclined, chatName)));
            } else if (decision.result instanceof TLGen_JoinChatBotResult_joinChatBotResultQueued) {
                bulletin = factory.createSimpleBulletinWithIconSize(R.raw.timer_toast, AndroidUtilities.replaceTags(formatString(R.string.GuardBotJoinRequestQueued, chatName)), 24);
            } else {
                bulletin = null;
            }
            AndroidUtilities.runOnUIThread(() -> {
                if (!finished && isResumed) {
                    bulletin.show();
                }
            }, 400);
        }
    }

    private AlertDialog tlErrorAlertDialog;
    private AlertDialog memoryLeakErrorAlertDialog;

    private void invalidateCachedViews(View parent) {
        int layerType = parent.getLayerType();
        if (layerType != View.LAYER_TYPE_NONE) {
            parent.invalidate();
        }
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                invalidateCachedViews(viewGroup.getChildAt(i));
            }
        }
    }

    private void checkWasMutedByAdmin(boolean checkOnly) {
        VoIPService voIPService = VoIPService.getSharedInstance();
        if (voIPService != null && voIPService.groupCall != null) {
            boolean wasMuted = wasMutedByAdminRaisedHand;
            ChatObject.Call call = voIPService.groupCall;
            TLGen_InputPeer peer = voIPService.getGroupCallPeer();
            long did;
            if (peer != null) {
                if (peer.user_id != 0) {
                    did = peer.user_id;
                } else if (peer.chat_id != 0) {
                    did = -peer.chat_id;
                } else {
                    did = -peer.channel_id;
                }
            } else {
                did = UserConfig.getInstance(currentAccount).clientUserId;
            }
            TLGen_GroupCallParticipant participant = call.participants.get(did);
            boolean mutedByAdmin = participant != null && !participant.can_self_unmute && participant.muted;
            wasMutedByAdminRaisedHand = mutedByAdmin && participant.raise_hand_rating != 0;

            if (!checkOnly && wasMuted && !wasMutedByAdminRaisedHand && !mutedByAdmin && GroupCallActivity.groupCallInstance == null) {
                showVoiceChatTooltip(UndoView.ACTION_VOIP_CAN_NOW_SPEAK);
            }
        } else {
            wasMutedByAdminRaisedHand = false;
        }
    }

    private void showVoiceChatTooltip(int action) {
        VoIPService voIPService = VoIPService.getSharedInstance();
        if (voIPService == null || mainFragmentsStack.isEmpty() || voIPService.groupCall == null) {
            return;
        }
        TLGen_Chat chat = voIPService.getChat();
        BaseFragment fragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);
        if (fragment instanceof MainTabsActivity) {
            MainTabsActivity mainTabsActivity = (MainTabsActivity) fragment;
            fragment = mainTabsActivity.getCurrentVisibleFragment();
        }
        UndoView undoView = null;
        if (fragment instanceof ChatActivity) {
            ChatActivity chatActivity = (ChatActivity) fragment;
            if (chat != null && chatActivity.getDialogId() == -chat.id) {
                chat = null;
            }
            undoView = chatActivity.getUndoView();
        } else if (fragment instanceof DialogsActivity) {
            DialogsActivity dialogsActivity = (DialogsActivity) fragment;
            undoView = dialogsActivity.getUndoView();
        } else if (fragment instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) fragment;
            undoView = profileActivity.getUndoView();
        }
        if (undoView != null) {
            undoView.showWithAction(0, action, chat);
        }

        if (action == UndoView.ACTION_VOIP_CAN_NOW_SPEAK && VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().playAllowTalkSound();
        }
    }

    private String getStringForLanguageAlert(HashMap<String, String> map, String key, int intKey) {
        String value = map.get(key);
        if (value == null) {
            return LocaleController.getString(key, intKey);
        }
        return value;
    }

    private void openThemeAccentPreview(TLRPC.TL_theme t, TLGen_WallPaper_wallPaper wallPaper, Theme.ThemeInfo info) {
        int lastId = info.lastAccentId;
        Theme.ThemeAccent accent = info.createNewAccent(t, currentAccount);
        info.prevAccentId = info.currentAccentId;
        info.setCurrentAccentId(accent.id);
        accent.pattern = wallPaper;
        presentFragment(new ThemePreviewActivity(info, lastId != info.lastAccentId, ThemePreviewActivity.SCREEN_TYPE_PREVIEW, false, false));
    }

    private void onThemeLoadFinish() {
        if (loadingThemeProgressDialog != null) {
            try {
                loadingThemeProgressDialog.dismiss();
            } finally {
                loadingThemeProgressDialog = null;
            }
        }
        loadingThemeWallpaperName = null;
        loadingThemeWallpaper = null;
        loadingThemeInfo = null;
        loadingThemeFileName = null;
        loadingTheme = null;
    }

    private boolean checkFreeDiscSpaceShown;
    private long alreadyShownFreeDiscSpaceAlertForced;
    private long lastSpaceAlert;
    private static LaunchActivity staticInstanceForAlerts;
    private void checkFreeDiscSpace(final int force) {
        staticInstanceForAlerts = this;
        AutoDeleteMediaTask.run();
        SharedConfig.checkLogsToDelete();
        if (Build.VERSION.SDK_INT >= 26 && force == 0 || checkFreeDiscSpaceShown) {
            return;
        }
        Utilities.globalQueue.postRunnable(() -> {
            if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
                return;
            }
            try {
                SharedPreferences preferences = MessagesController.getGlobalMainSettings();
                if ((force == 2 || force == 1) && Math.abs(alreadyShownFreeDiscSpaceAlertForced - System.currentTimeMillis()) > 1000 * 60 * 4 || Math.abs(preferences.getLong("last_space_check", 0) - System.currentTimeMillis()) >= 3 * 24 * 3600 * 1000) {
                    File path = FileLoader.getDirectory(FileLoader.MEDIA_DIR_CACHE);
                    if (path == null) {
                        return;
                    }
                    long freeSpace;
                    StatFs statFs = new StatFs(path.getAbsolutePath());
                    freeSpace = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                    if (force > 0 || freeSpace < 1024 * 1024 * 50) {
                        if (force > 0) {
                            alreadyShownFreeDiscSpaceAlertForced = System.currentTimeMillis();
                        }
                        preferences.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                        AndroidUtilities.runOnUIThread(() -> {
                            if (checkFreeDiscSpaceShown) {
                                return;
                            }
                            try {
                                Dialog dialog = AlertsCreator.createFreeSpaceDialog(LaunchActivity.this);
                                dialog.setOnDismissListener(di -> {
                                    checkFreeDiscSpaceShown = false;
                                });
                                checkFreeDiscSpaceShown = true;
                                dialog.show();
                            } catch (Throwable ignore) {

                            }
                        });
                    }
                }
            } catch (Throwable ignore) {

            }
        }, 2000);
    }
    public static void checkFreeDiscSpaceStatic(final int force) {
        if (staticInstanceForAlerts != null) {
            staticInstanceForAlerts.checkFreeDiscSpace(force);
        }
    }

    private void showLanguageAlertInternal(LocaleController.LocaleInfo systemInfo, LocaleController.LocaleInfo englishInfo, String systemLang) {
        try {
            loadingLocaleDialog = false;
            boolean firstSystem = systemInfo.builtIn || LocaleController.getInstance().isCurrentLocalLocale();
            AlertDialog.Builder builder = new AlertDialog.Builder(LaunchActivity.this);
            builder.setTitle(getStringForLanguageAlert(systemLocaleStrings, "ChooseYourLanguage", R.string.ChooseYourLanguage));
            builder.setSubtitle(getStringForLanguageAlert(englishLocaleStrings, "ChooseYourLanguage", R.string.ChooseYourLanguage));
            LinearLayout linearLayout = new LinearLayout(LaunchActivity.this);
            linearLayout.setOrientation(LinearLayout.VERTICAL);
            final LanguageCell[] cells = new LanguageCell[2];
            final LocaleController.LocaleInfo[] selectedLanguage = new LocaleController.LocaleInfo[1];
            final LocaleController.LocaleInfo[] locales = new LocaleController.LocaleInfo[2];
            final String englishName = getStringForLanguageAlert(systemLocaleStrings, "English", R.string.English);
            locales[0] = firstSystem ? systemInfo : englishInfo;
            locales[1] = firstSystem ? englishInfo : systemInfo;
            selectedLanguage[0] = firstSystem ? systemInfo : englishInfo;

            for (int a = 0; a < 2; a++) {
                cells[a] = new LanguageCell(LaunchActivity.this);
                cells[a].setLanguage(locales[a], locales[a] == englishInfo ? englishName : null, true);
                cells[a].setTag(a);
                ThemeBind.selectorBackground(cells[a], Theme.createSelectorDrawable(Theme.getColor(Theme.key_dialogButtonSelector), 2), null, ThemeBind.of(Theme.key_dialogButtonSelector));
                cells[a].setLanguageSelected(a == 0, false);
                linearLayout.addView(cells[a], LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 50));
                cells[a].setOnClickListener(v -> {
                    Integer tag = (Integer) v.getTag();
                    selectedLanguage[0] = ((LanguageCell) v).getCurrentLocale();
                    for (int a1 = 0; a1 < cells.length; a1++) {
                        cells[a1].setLanguageSelected(a1 == tag, true);
                    }
                });
            }
            LanguageCell cell = new LanguageCell(LaunchActivity.this);
            cell.setValue(getStringForLanguageAlert(systemLocaleStrings, "ChooseYourLanguageOther", R.string.ChooseYourLanguageOther), getStringForLanguageAlert(englishLocaleStrings, "ChooseYourLanguageOther", R.string.ChooseYourLanguageOther));
            ThemeBind.selectorBackground(cell, Theme.createSelectorDrawable(Theme.getColor(Theme.key_dialogButtonSelector), 2), null, ThemeBind.of(Theme.key_dialogButtonSelector));
            cell.setOnClickListener(v -> {
                localeDialog = null;
                presentFragment(new LanguageSelectActivity());
                for (int i = 0; i < visibleDialogs.size(); ++i) {
                    Dialog dialog = visibleDialogs.get(i);
                    if (dialog.isShowing()) {
                        visibleDialogs.get(i).dismiss();
                    }
                }
                visibleDialogs.clear();
            });
            linearLayout.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 50));
            builder.setView(linearLayout);
            builder.setNegativeButton(LocaleController.getString(R.string.OK), (dialog, which) -> {
                LocaleController.getInstance().applyLanguage(selectedLanguage[0], true, false, currentAccount);
                rebuildAllFragments(true);
            });
            localeDialog = showAlertDialog(builder);
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            preferences.edit().putString("language_showed2", systemLang).commit();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private int[] tempLocation;
    private void drawRippleAbove(Canvas canvas, View parent) {
        if (parent == null || rippleAbove == null || rippleAbove.getBackground() == null) {
            return;
        }
        if (tempLocation == null) {
            tempLocation = new int[2];
        }
        rippleAbove.getLocationInWindow(tempLocation);
        int x = tempLocation[0], y = tempLocation[1];
        parent.getLocationInWindow(tempLocation);
        x -= tempLocation[0];
        y -= tempLocation[1];
        canvas.save();
        canvas.translate(x, y);
        rippleAbove.getBackground().draw(canvas);
        canvas.restore();
    }

    private void showLanguageAlert(boolean force) {
        if (!UserConfig.getInstance(currentAccount).isClientActivated()) {
            return;
        }
        try {
            if (loadingLocaleDialog || ApplicationLoader.mainInterfacePaused) {
                return;
            }
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            String showedLang = preferences.getString("language_showed2", "");
            final String systemLang = MessagesController.getInstance(currentAccount).suggestedLangCode;
            if (!force && showedLang.equals(systemLang)) {
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("alert already showed for " + showedLang);
                }
                return;
            }

            final LocaleController.LocaleInfo[] infos = new LocaleController.LocaleInfo[2];
            String arg = systemLang.contains("-") ? systemLang.split("-")[0] : systemLang;
            String alias;
            if ("in".equals(arg)) {
                alias = "id";
            } else if ("iw".equals(arg)) {
                alias = "he";
            } else if ("jw".equals(arg)) {
                alias = "jv";
            } else {
                alias = null;
            }
            for (int a = 0; a < LocaleController.getInstance().languages.size(); a++) {
                LocaleController.LocaleInfo info = LocaleController.getInstance().languages.get(a);
                if (info.shortName.equals("en")) {
                    infos[0] = info;
                }
                if (info.shortName.replace("_", "-").equals(systemLang) || info.shortName.equals(arg) || info.shortName.equals(alias)) {
                    infos[1] = info;
                }
                if (infos[0] != null && infos[1] != null) {
                    break;
                }
            }
            if (infos[0] == null || infos[1] == null || infos[0] == infos[1]) {
                return;
            }
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("show lang alert for " + infos[0].getKey() + " and " + infos[1].getKey());
            }

            systemLocaleStrings = null;
            englishLocaleStrings = null;
            loadingLocaleDialog = true;

            TLMethod_langpack_getStrings req = new TLMethod_langpack_getStrings();
            req.lang_code = infos[1].getLangCode();
            req.keys.add("English");
            req.keys.add("ChooseYourLanguage");
            req.keys.add("ChooseYourLanguageOther");
            req.keys.add("ChangeLanguageLater");
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> {
                final HashMap<String, String> keys = new HashMap<>();
                if (response instanceof Vector) {
                    Vector vector = (Vector) response;
                    for (int a = 0; a < vector.objects.size(); a++) {
                        final TLGen_LangPackString string = (TLGen_LangPackString) vector.objects.get(a);
                        keys.put(string.key, string.value);
                    }
                }
                AndroidUtilities.runOnUIThread(() -> {
                    systemLocaleStrings = keys;
                    if (englishLocaleStrings != null && systemLocaleStrings != null) {
                        showLanguageAlertInternal(infos[1], infos[0], systemLang);
                    }
                });
            }, ConnectionsManager.RequestFlagWithoutLogin);

            req = new TLMethod_langpack_getStrings();
            req.lang_code = infos[0].getLangCode();
            req.keys.add("English");
            req.keys.add("ChooseYourLanguage");
            req.keys.add("ChooseYourLanguageOther");
            req.keys.add("ChangeLanguageLater");
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> {
                final HashMap<String, String> keys = new HashMap<>();
                if (response instanceof Vector) {
                    final Vector vector = (Vector) response;
                    for (int a = 0; a < vector.objects.size(); a++) {
                        final TLGen_LangPackString string = (TLGen_LangPackString) vector.objects.get(a);
                        keys.put(string.key, string.value);
                    }
                }
                AndroidUtilities.runOnUIThread(() -> {
                    englishLocaleStrings = keys;
                    if (englishLocaleStrings != null && systemLocaleStrings != null) {
                        showLanguageAlertInternal(infos[1], infos[0], systemLang);
                    }
                });
            }, ConnectionsManager.RequestFlagWithoutLogin);
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private void onPasscodePause() {
        if (lockRunnable != null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("cancel lockRunnable onPasscodePause");
            }
            AndroidUtilities.cancelRunOnUIThread(lockRunnable);
            lockRunnable = null;
        }
        if (SharedConfig.passcodeHash.length() != 0) {
            SharedConfig.lastPauseTime = (int) (SystemClock.elapsedRealtime() / 1000);
            lockRunnable = new Runnable() {
                @Override
                public void run() {
                    if (lockRunnable == this) {
                        if (AndroidUtilities.needShowPasscode(true)) {
                            if (BuildVars.LOGS_ENABLED) {
                                FileLog.d("lock app");
                            }
                            showPasscodeActivity(true, false, -1, -1, null, null);
                            try {
                                NotificationsController.getInstance(UserConfig.selectedAccount).showNotifications();
                            } catch (Exception e) {
                                FileLog.e(e);
                            }
                        } else {
                            if (BuildVars.LOGS_ENABLED) {
                                FileLog.d("didn't pass lock check");
                            }
                        }
                        lockRunnable = null;
                    }
                }
            };
            if (SharedConfig.appLocked) {
                AndroidUtilities.runOnUIThread(lockRunnable, 1000);
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("schedule app lock in " + 1000);
                }
            } else if (SharedConfig.autoLockIn != 0) {
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("schedule app lock in " + (((long) SharedConfig.autoLockIn) * 1000 + 1000));
                }
                AndroidUtilities.runOnUIThread(lockRunnable, ((long) SharedConfig.autoLockIn) * 1000 + 1000);
            }
        } else {
            SharedConfig.lastPauseTime = 0;
        }
        SharedConfig.saveConfig();
    }

    public void addOverlayPasscodeView(PasscodeView overlay) {
        overlayPasscodeViews.add(overlay);
    }

    public void removeOverlayPasscodeView(PasscodeView overlay) {
        overlayPasscodeViews.remove(overlay);
    }

    private void onPasscodeResume() {
        if (lockRunnable != null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("cancel lockRunnable onPasscodeResume");
            }
            AndroidUtilities.cancelRunOnUIThread(lockRunnable);
            lockRunnable = null;
        }
        if (AndroidUtilities.needShowPasscode(true)) {
            showPasscodeActivity(true, false, -1, -1, null, null);
        }
        if (SharedConfig.lastPauseTime != 0) {
            SharedConfig.lastPauseTime = 0;
            SharedConfig.saveConfig();
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("reset lastPauseTime onPasscodeResume");
            }
        }
    }

    private void updateCurrentConnectionState(int account) {
        if (actionBarLayout == null) {
            return;
        }
        String title = null;
        int titleId = 0;
        Runnable action = null;
        currentConnectionState = ConnectionsManager.getInstance(currentAccount).getConnectionState();
        if (currentConnectionState == ConnectionsManager.ConnectionStateWaitingForNetwork) {
            title = "WaitingForNetwork";
            titleId = R.string.WaitingForNetwork;
        } else if (currentConnectionState == ConnectionsManager.ConnectionStateUpdating) {
            title = "Updating";
            titleId = R.string.Updating;
        } else if (currentConnectionState == ConnectionsManager.ConnectionStateConnectingToProxy) {
            title = "ConnectingToProxyWithDots";
            titleId = R.string.ConnectingToProxyWithDots;
        } else if (currentConnectionState == ConnectionsManager.ConnectionStateConnecting) {
            title = "Connecting";
            titleId = R.string.Connecting;
        }
        if (currentConnectionState == ConnectionsManager.ConnectionStateConnecting || currentConnectionState == ConnectionsManager.ConnectionStateConnectingToProxy) {
            action = () -> {
                BaseFragment lastFragment = null;
                if (AndroidUtilities.isTablet()) {
                    if (!layerFragmentsStack.isEmpty()) {
                        lastFragment = layerFragmentsStack.get(layerFragmentsStack.size() - 1);
                    }
                } else {
                    if (!mainFragmentsStack.isEmpty()) {
                        lastFragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                    }
                }
                if (lastFragment instanceof ProxyListActivity || lastFragment instanceof ProxySettingsActivity) {
                    return;
                }
                presentFragment(new ProxyListActivity());
            };
        }
        actionBarLayout.setTitleOverlayText(title, titleId, action);
    }

    public void hideVisibleActionMode() {
        if (visibleActionMode == null) {
            return;
        }
        visibleActionMode.finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        try {
            super.onSaveInstanceState(outState);
            BaseFragment lastFragment = null;
            if (AndroidUtilities.isTablet()) {
                if (layersActionBarLayout != null && !layersActionBarLayout.getFragmentStack().isEmpty()) {
                    lastFragment = layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1);
                } else if (rightActionBarLayout != null && !rightActionBarLayout.getFragmentStack().isEmpty()) {
                    lastFragment = rightActionBarLayout.getFragmentStack().get(rightActionBarLayout.getFragmentStack().size() - 1);
                } else if (!actionBarLayout.getFragmentStack().isEmpty()) {
                    lastFragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);
                }
            } else {
                if (!actionBarLayout.getFragmentStack().isEmpty()) {
                    lastFragment = actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1);
                }
            }

            if (lastFragment != null) {
                Bundle args = lastFragment.getArguments();
                if (lastFragment instanceof ChatActivity && args != null) {
                    outState.putBundle("args", args);
                    outState.putString("fragment", "chat");
                    ChatActivity chatActivity = (ChatActivity) lastFragment;
                    if (chatActivity.isTopic && chatActivity.getChatMode() == 0) {
                        outState.putLong("topic_id", chatActivity.getTopicId());
                    }
                } else if (lastFragment instanceof GroupCreateFinalActivity && args != null) {
                    outState.putBundle("args", args);
                    outState.putString("fragment", "group");
                } else if (lastFragment instanceof WallpapersListActivity) {
                    outState.putString("fragment", "wallpapers");
                } else if (lastFragment instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) lastFragment;
                    if (profileActivity.isSettings()) {
                        outState.putString("fragment", "settings");
                    } else if (profileActivity.isChat() && args != null) {
                        outState.putBundle("args", args);
                        outState.putString("fragment", "chat_profile");
                    }
                } else if (lastFragment instanceof ChannelCreateActivity && args != null && args.getInt("step") == 0) {
                    outState.putBundle("args", args);
                    outState.putString("fragment", "channel");
                } else if (lastFragment instanceof SettingsActivity) {
                    outState.putString("fragment", "settings2");
                }
                lastFragment.saveSelfArgs(outState);
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    @Override
    public void onBackPressed() {
        if (!onBackPressed(true)) {
            return;
        }
        if (AndroidUtilities.isTablet()) {
            if (layersActionBarLayout != null && layersActionBarLayout.getView().getVisibility() == View.VISIBLE) {
                layersActionBarLayout.onBackPressed();
            } else {
                if (rightActionBarLayout != null && rightActionBarLayout.getView().getVisibility() == View.VISIBLE && !rightActionBarLayout.getFragmentStack().isEmpty()) {
                    BaseFragment lastFragment = rightActionBarLayout.getFragmentStack().get(rightActionBarLayout.getFragmentStack().size() - 1);
                    if (lastFragment.onBackPressed(true)) {
                        lastFragment.finishFragment();
                    }
                } else {
                    actionBarLayout.onBackPressed();
                }
            }
        } else {
            actionBarLayout.onBackPressed();
        }
    }

    public boolean onBackPressed(boolean invoked) {
        if (FloatingDebugController.onBackPressed(invoked)) {
            return false;
        }
        if (passcodeDialog != null && passcodeDialog.passcodeView.getVisibility() == View.VISIBLE) {
            if (invoked) finish();
            return false;
        }
        if (bottomSheetTabsOverlay != null && bottomSheetTabsOverlay.isOpen) {
            if (invoked) bottomSheetTabsOverlay.onBackPressed();
            return false;
        }
        if (!SearchTagsList.onBackPressedRenameTagAlert(invoked)) {
            return false;
        } else if (ContentPreviewViewer.hasInstance() && ContentPreviewViewer.getInstance().isVisible()) {
            if (invoked) ContentPreviewViewer.getInstance().closeWithMenu();
            return false;
        } else if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
            if (invoked) SecretMediaViewer.getInstance().closePhoto(true, false);
            return false;
        } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            if (invoked) PhotoViewer.getInstance().closePhoto(true, false);
            return false;
        } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            if (invoked) ArticleViewer.getInstance().close(true, false);
            return false;
        }
        return true;
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        if (actionBarLayout != null) {
            actionBarLayout.onLowMemory();
            if (AndroidUtilities.isTablet()) {
                if (rightActionBarLayout != null) {
                    rightActionBarLayout.onLowMemory();
                }
                if (layersActionBarLayout != null) {
                    layersActionBarLayout.onLowMemory();
                }
            }
        }
    }

    @Override
    public void onActionModeStarted(ActionMode mode) {
        super.onActionModeStarted(mode);
        visibleActionMode = mode;
        try {
            Menu menu = mode.getMenu();
            if (menu != null) {
                boolean extended = actionBarLayout.extendActionMode(menu);
                if (!extended && AndroidUtilities.isTablet()) {
                    extended = rightActionBarLayout.extendActionMode(menu);
                    if (!extended) {
                        layersActionBarLayout.extendActionMode(menu);
                    }
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (Build.VERSION.SDK_INT >= 23 && mode.getType() == ActionMode.TYPE_FLOATING) {
            return;
        }
        actionBarLayout.onActionModeStarted(mode);
        if (AndroidUtilities.isTablet()) {
            rightActionBarLayout.onActionModeStarted(mode);
            layersActionBarLayout.onActionModeStarted(mode);
        }
    }

    @Override
    public void onActionModeFinished(ActionMode mode) {
        super.onActionModeFinished(mode);
        if (visibleActionMode == mode) {
            visibleActionMode = null;
        }
        if (Build.VERSION.SDK_INT >= 23 && mode.getType() == ActionMode.TYPE_FLOATING) {
            return;
        }
        actionBarLayout.onActionModeFinished(mode);
        if (AndroidUtilities.isTablet()) {
            rightActionBarLayout.onActionModeFinished(mode);
            layersActionBarLayout.onActionModeFinished(mode);
        }
    }

    @Override
    public boolean onPreIme() {
        if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
            SecretMediaViewer.getInstance().closePhoto(true, false);
            return true;
        } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
            PhotoViewer.getInstance().closePhoto(true, false);
            return true;
        } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            ArticleViewer.getInstance().close(true, false);
            return true;
        }
        return false;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_UP || event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_DOWN) {
            BaseFragment baseFragment = getLastFragment();
            if (baseFragment != null && baseFragment.getLastStoryViewer() != null) {
                baseFragment.getLastStoryViewer().dispatchKeyEvent(event);
                return true;
            }
        }
        if (event.getAction() == KeyEvent.ACTION_DOWN && (event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_UP || event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_DOWN)) {
            if (VoIPService.getSharedInstance() != null) {
                if (Build.VERSION.SDK_INT >= 32) {
                    boolean oldValue = CallAudioDevice.isSpeakerMuted();
                    AudioManager am = (AudioManager) getSystemService(AUDIO_SERVICE);
                    int minVolume = am.getStreamMinVolume(AudioManager.STREAM_VOICE_CALL);
                    boolean mute = am.getStreamVolume(AudioManager.STREAM_VOICE_CALL) == minVolume && event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_DOWN;
                    CallAudioDevice.setSpeakerMute(mute);
                    if (oldValue != CallAudioDevice.isSpeakerMuted()) {
                        showVoiceChatTooltip(mute ? UndoView.ACTION_VOIP_SOUND_MUTED : UndoView.ACTION_VOIP_SOUND_UNMUTED);
                    }
                }
            } else if (!mainFragmentsStack.isEmpty() && (!PhotoViewer.hasInstance() || !PhotoViewer.getInstance().isVisible()) && event.getRepeatCount() == 0) {
                BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
                if (fragment instanceof ChatActivity && !BaseFragment.hasSheets(fragment)) {
                    if (((ChatActivity) fragment).maybePlayVisibleVideo()) {
                        return true;
                    }
                }
                if (AndroidUtilities.isTablet() && !rightFragmentsStack.isEmpty()) {
                    fragment = rightFragmentsStack.get(rightFragmentsStack.size() - 1);
                    if (fragment instanceof ChatActivity && !BaseFragment.hasSheets(fragment)) {
                        if (((ChatActivity) fragment).maybePlayVisibleVideo()) {
                            return true;
                        }
                    }
                }
            }
        }
        try {
            return super.dispatchKeyEvent(event);
        } catch (Exception e) {
            FileLog.e(e);
        }
        return false;
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_MENU && !SharedConfig.isWaitingForPasscodeEnter) {
            if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
                return super.onKeyUp(keyCode, event);
            } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
                return super.onKeyUp(keyCode, event);
            }
            if (AndroidUtilities.isTablet()) {
                if (layersActionBarLayout.getView().getVisibility() == View.VISIBLE && !layersActionBarLayout.getFragmentStack().isEmpty()) {
                    layersActionBarLayout.getView().onKeyUp(keyCode, event);
                } else if (rightActionBarLayout.getView().getVisibility() == View.VISIBLE && !rightActionBarLayout.getFragmentStack().isEmpty()) {
                    rightActionBarLayout.getView().onKeyUp(keyCode, event);
                } else {
                    actionBarLayout.getView().onKeyUp(keyCode, event);
                }
            } else {
                actionBarLayout.getView().onKeyUp(keyCode, event);
            }
        }
        return super.onKeyUp(keyCode, event);
    }

    @Override
    public boolean needPresentFragment(INavigationLayout layout, INavigationLayout.NavigationParams params) {
        BaseFragment fragment = params.fragment;
        boolean removeLast = params.removeLast;
        boolean forceWithoutAnimation = params.noAnimation;

        if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
            ArticleViewer.getInstance().close(false, true);
        }
        if (AndroidUtilities.isTablet()) {
            if (fragment instanceof MainTabsActivity) {
                if (layout != actionBarLayout) {
                    actionBarLayout.removeAllFragments();
                    getActionBarLayout().presentFragment(params.setRemoveLast(removeLast).setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                    layersActionBarLayout.removeAllFragments();
                    layersActionBarLayout.getView().setVisibility(View.GONE);
                    if (!tabletFullSize) {
                        if (rightActionBarLayout.getFragmentStack().isEmpty()) {
                            backgroundTablet.setVisibility(View.VISIBLE);
                        }
                    }
                    return false;
                }
            } else if (fragment instanceof DialogsActivity) {
                DialogsActivity dialogsActivity = (DialogsActivity) fragment;
                if (dialogsActivity.isMainDialogList() && layout != actionBarLayout) {
                    actionBarLayout.removeAllFragments();
                    getActionBarLayout().presentFragment(params.setRemoveLast(removeLast).setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                    layersActionBarLayout.removeAllFragments();
                    layersActionBarLayout.getView().setVisibility(View.GONE);
                    if (!tabletFullSize) {
                        if (rightActionBarLayout.getFragmentStack().isEmpty()) {
                            backgroundTablet.setVisibility(View.VISIBLE);
                        }
                    }
                    return false;
                }
                if (layout == actionBarLayout && dialogsActivity.getArguments() != null && (dialogsActivity.getArguments().getInt("folderId", 0) == 1 || dialogsActivity.getArguments().getLong("community_id", 0) != 0)) {
                    return true;
                }
            }
            if (
                fragment instanceof ChatActivity && !((ChatActivity) fragment).isInScheduleMode() || params.forceRightLayout ||
                layout == rightActionBarLayout && (rightActionBarLayout.getFragmentStack().size() > 1 || !(rightActionBarLayout.getLastFragment() instanceof ChatActivity))
            ) {
                if (!tabletFullSize && layout == rightActionBarLayout || tabletFullSize && layout == actionBarLayout) {
                    if (layout == rightActionBarLayout) {
                        if (rightActionBarLayout.getView() != null) {
                            rightActionBarLayout.getView().setVisibility(View.VISIBLE);
                        }
                        backgroundTablet.setVisibility(View.GONE);
                    }
                    boolean result = !(tabletFullSize && layout == actionBarLayout && actionBarLayout.getFragmentStack().size() == 1);
                    if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(!forceWithoutAnimation);
                    }
                    if (!result) {
                        getActionBarLayout().presentFragment(params.setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                    }
                    return result;
                } else if (!tabletFullSize && layout != rightActionBarLayout && rightActionBarLayout != null) {
                    if (rightActionBarLayout.getView() != null) {
                        rightActionBarLayout.getView().setVisibility(View.VISIBLE);
                    }
                    backgroundTablet.setVisibility(View.GONE);
                    rightActionBarLayout.removeAllFragments();
                    rightActionBarLayout.presentFragment(params.setNoAnimation(true).setRemoveLast(removeLast).setCheckPresentFromDelegate(false));
                    if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(!forceWithoutAnimation);
                    }
                    return false;
                } else if (tabletFullSize && layout != actionBarLayout) {
                    getActionBarLayout().presentFragment(params.setRemoveLast(actionBarLayout.getFragmentStack().size() > 1).setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                    if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(!forceWithoutAnimation);
                    }
                    return false;
                } else {
                    if (layersActionBarLayout != null && layersActionBarLayout.getFragmentStack() != null && !layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(!forceWithoutAnimation);
                    }
                    getActionBarLayout().presentFragment(params.setRemoveLast(actionBarLayout.getFragmentStack().size() > 1).setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                    return false;
                }
            } else if (layersActionBarLayout != null && layout != layersActionBarLayout) {
                layersActionBarLayout.getView().setVisibility(View.VISIBLE);

                int account = -1;
                for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
                    if (UserConfig.getInstance(a).isClientActivated()) {
                        account = a;
                        break;
                    }
                }

                if (fragment instanceof LoginActivity && account == -1) {
                    backgroundTablet.setVisibility(View.VISIBLE);
                    shadowTablet.setBackgroundColor(0x00000000);
                } else {
                    shadowTablet.setBackgroundColor(0x7f000000);
                }
                layersActionBarLayout.presentFragment(params.setRemoveLast(removeLast).setNoAnimation(forceWithoutAnimation).setCheckPresentFromDelegate(false));
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean needAddFragmentToStack(BaseFragment fragment, INavigationLayout layout) {
        if (AndroidUtilities.isTablet()) {
            if (fragment instanceof DialogsActivity || fragment instanceof MainTabsActivity) {
                boolean needReplace = layout != actionBarLayout;
                if (needReplace && fragment instanceof DialogsActivity) {
                    DialogsActivity dialogsActivity = (DialogsActivity) fragment;
                    if (!dialogsActivity.isMainDialogList()) {
                        needReplace = false;
                    }
                }

                if (needReplace) {
                    actionBarLayout.removeAllFragments();
                    actionBarLayout.addFragmentToStack(fragment);
                    layersActionBarLayout.removeAllFragments();
                    layersActionBarLayout.getView().setVisibility(View.GONE);
                    if (!tabletFullSize) {
                        if (rightActionBarLayout.getFragmentStack().isEmpty()) {
                            backgroundTablet.setVisibility(View.VISIBLE);
                        }
                    }
                    return false;
                }
            } else if (fragment instanceof ChatActivity && !((ChatActivity) fragment).isInScheduleMode()) {
                if (!tabletFullSize && layout != rightActionBarLayout) {
                    rightActionBarLayout.getView().setVisibility(View.VISIBLE);
                    backgroundTablet.setVisibility(View.GONE);
                    rightActionBarLayout.removeAllFragments();
                    rightActionBarLayout.addFragmentToStack(fragment);
                    if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(true);
                    }
                    return false;
                } else if (tabletFullSize && layout != actionBarLayout) {
                    actionBarLayout.addFragmentToStack(fragment);
                    if (!layersActionBarLayout.getFragmentStack().isEmpty()) {
                        for (int a = 0; a < layersActionBarLayout.getFragmentStack().size() - 1; a++) {
                            layersActionBarLayout.removeFragmentFromStack(layersActionBarLayout.getFragmentStack().get(0));
                            a--;
                        }
                        layersActionBarLayout.closeLastFragment(true);
                    }
                    return false;
                }
            } else if (layout != layersActionBarLayout) {
                layersActionBarLayout.getView().setVisibility(View.VISIBLE);

                int account = -1;
                for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
                    if (UserConfig.getInstance(a).isClientActivated()) {
                        account = a;
                        break;
                    }
                }

                if (fragment instanceof LoginActivity && account == -1) {
                    backgroundTablet.setVisibility(View.VISIBLE);
                    shadowTablet.setBackgroundColor(0x00000000);
                } else {
                    shadowTablet.setBackgroundColor(0x7f000000);
                }
                layersActionBarLayout.addFragmentToStack(fragment);
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean needCloseLastFragment(INavigationLayout layout) {
        if (AndroidUtilities.isTablet()) {
            if (layout == actionBarLayout && layout.getFragmentStack().size() <= 1 && !switchingAccount) {
                onFinish();
                finish();
                return false;
            } else if (layout == rightActionBarLayout) {
                if (!tabletFullSize) {
                    backgroundTablet.setVisibility(View.VISIBLE);
                }
            } else if (layout == layersActionBarLayout && actionBarLayout.getFragmentStack().isEmpty() && layersActionBarLayout.getFragmentStack().size() == 1) {
                onFinish();
                finish();
                return false;
            }
        } else {
            if (layout.getFragmentStack().size() <= 1) {
                onFinish();
                finish();
                return false;
            }
        }
        return true;
    }

    public void rebuildAllFragments(boolean last) {
        if (layersActionBarLayout != null) {
            layersActionBarLayout.rebuildAllFragmentViews(last, last);
        } else {
            actionBarLayout.rebuildAllFragmentViews(last, last);
        }
    }

    @Override
    public void onRebuildAllFragments(INavigationLayout layout, boolean last) {
        if (AndroidUtilities.isTablet()) {
            if (layout == layersActionBarLayout) {
                rightActionBarLayout.rebuildAllFragmentViews(last, last);
                actionBarLayout.rebuildAllFragmentViews(last, last);
            }
        }
    }

    public static BaseFragment getLastFragmentIncludeMainTabs() {
        BaseFragment lastFragment = getLastFragment();
        if (lastFragment instanceof MainTabsActivity) {
            return ((MainTabsActivity) lastFragment).getCurrentVisibleFragment();
        }
        return lastFragment;
    }

    public static BaseFragment getLastFragment() {
        if (BubbleActivity.instance != null && BubbleActivity.instance.actionBarLayout != null) {
            return BubbleActivity.instance.actionBarLayout.getLastFragment();
        }
        if (instance != null && !instance.sheetFragmentsStack.isEmpty()) {
            return instance.sheetFragmentsStack.get(instance.sheetFragmentsStack.size() - 1).getLastFragment();
        }
        if (instance != null && instance.getActionBarLayout() != null) {
            return instance.getActionBarLayout().getLastFragment();
        }
        return null;
    }

    // last fragment that is not finishing itself
    public static <T extends BaseFragment> T findFragment(Class<T> clazz) {
        if (BubbleActivity.instance != null && BubbleActivity.instance.actionBarLayout != null) {
            return BubbleActivity.instance.actionBarLayout.findFragment(clazz);
        }
        if (instance != null && !instance.sheetFragmentsStack.isEmpty()) {
            return instance.sheetFragmentsStack.get(instance.sheetFragmentsStack.size() - 1).findFragment(clazz);
        }
        if (instance != null && instance.getActionBarLayout() != null) {
            return instance.getActionBarLayout().findFragment(clazz);
        }
        return null;
    }

    // last fragment that is not finishing itself
    public static BaseFragment getSafeLastFragment() {
        if (BubbleActivity.instance != null && BubbleActivity.instance.actionBarLayout != null) {
            return BubbleActivity.instance.actionBarLayout.getSafeLastFragment();
        }
        if (instance != null && !instance.sheetFragmentsStack.isEmpty()) {
            return instance.sheetFragmentsStack.get(instance.sheetFragmentsStack.size() - 1).getSafeLastFragment();
        }
        if (instance != null && instance.getActionBarLayout() != null) {
            return instance.getActionBarLayout().getSafeLastFragment();
        }
        return null;
    }

    public int getNavigationBarColor() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            final Window window = getWindow();
            return window.getNavigationBarColor();
        }
        return 0;
    }

    public void setNavigationBarColor(int color) {
        drawerLayoutContainer.setInternalNavigationBarColor(color);

        BottomSheetTabs bottomSheetTabs = getBottomSheetTabs();
        if (bottomSheetTabs != null) {
            bottomSheetTabs.setNavigationBarColor(color);
        }
    }

    private static void minimizeBotWebViews(BaseFragment fragment, long botId) {
        final ArrayList<BaseFragment.AttachedSheet> sheets = new ArrayList<>();
        if (fragment.sheetsStack != null) {
            sheets.addAll(fragment.sheetsStack);
        }
        if (fragment.getParentLayout() instanceof ActionBarLayout) {
            final BaseFragment sheetFragment = ((ActionBarLayout) fragment.getParentLayout()).getSheetFragment(false);
            if (sheetFragment != null && sheetFragment != fragment && sheetFragment.sheetsStack != null) {
                sheets.addAll(sheetFragment.sheetsStack);
            }
        }
        for (BaseFragment.AttachedSheet sheet : sheets) {
            if (sheet instanceof BotWebViewAttachedSheet && sheet.isShown() && ((BotWebViewAttachedSheet) sheet).getBotId() == botId) {
                ((BotWebViewAttachedSheet) sheet).dismiss(true, null);
            }
        }
        for (BotWebViewSheet sheet : new ArrayList<>(BotWebViewSheet.activeSheets)) {
            if (sheet.getBotId() == botId) {
                sheet.dismiss(true, null);
            }
        }
    }

    public BottomSheetTabs getBottomSheetTabs() {
        if (rightActionBarLayout != null && rightActionBarLayout.getBottomSheetTabs() != null) {
            return rightActionBarLayout.getBottomSheetTabs();
        }
        if (actionBarLayout != null && actionBarLayout.getBottomSheetTabs() != null) {
            return actionBarLayout.getBottomSheetTabs();
        }
        return null;
    }

    private ValueAnimator navBarAnimator;

    @Deprecated
    public void animateNavigationBarColor(int toColor) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return;
        }
        if (navBarAnimator != null) {
            navBarAnimator.cancel();
            navBarAnimator = null;
        }
        navBarAnimator = ValueAnimator.ofArgb(getNavigationBarColor(), toColor);
        navBarAnimator.addUpdateListener(anm -> setNavigationBarColor((int) anm.getAnimatedValue()));
        navBarAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                setNavigationBarColor(toColor);
            }
        });
        navBarAnimator.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
        navBarAnimator.setDuration(320);
        navBarAnimator.start();
    }

    public boolean isLightNavigationBar() {
        return AndroidUtilities.getLightNavigationBar(getWindow());
    }

    private void openStory(long dialogId, final int storyId, boolean openViews) {
        StoriesController storiesController = MessagesController.getInstance(currentAccount).getStoriesController();
        TLGen_PeerStories peerStories = storiesController.getStories(dialogId);
        TL_stories.StoryItem storyItem = null;
        if (peerStories != null) {
            for (int i = 0; i < peerStories.stories.size(); ++i) {
                if (peerStories.stories.get(i).id == storyId) {
                    storyItem = peerStories.stories.get(i);
                    break;
                }
            }
            if (storyItem != null) {
                storyItem.dialogId = dialogId;
                BaseFragment lastFragment = getLastFragment(); //IncludeMainTabs();
                if (lastFragment == null) {
                    return;
                }
                StoryViewer.PlaceProvider placeProvider = null;
                if (lastFragment instanceof DialogsActivity) {
                    try {
                        placeProvider = StoriesListPlaceProvider.of(((DialogsActivity) lastFragment).dialogStoriesCell.recyclerListView);
                    } catch (Exception ignore) {}
                }
                lastFragment.getOrCreateStoryViewer().instantClose();
                ArrayList<Long> dialogIds = new ArrayList<>();
                dialogIds.add(storyItem.dialogId);
                if (openViews) {
                    lastFragment.getOrCreateStoryViewer().showViewsAfterOpening();
                }
                lastFragment.getOrCreateStoryViewer().open(this, storyItem, dialogIds, 0, null, peerStories, placeProvider, false);
                return;
            }
        }
        if (storyItem == null) {
            StoriesController.StoriesList list = null;
            StoriesController.StoriesList profileList = storiesController.getStoriesList(dialogId, StoriesController.StoriesList.TYPE_PINNED);
            if (profileList != null) {
                MessageObject msg = profileList.findMessageObject(storyId);
                if (msg != null) {
                    storyItem = msg.storyItem;
                    list = profileList;
                }
            }
            if (storyItem == null) {
                StoriesController.StoriesList archiveList = storiesController.getStoriesList(dialogId, StoriesController.StoriesList.TYPE_ARCHIVE);
                if (archiveList != null) {
                    MessageObject msg = archiveList.findMessageObject(storyId);
                    if (msg != null) {
                        storyItem = msg.storyItem;
                        list = archiveList;
                    }
                }
            }
            if (storyItem != null && list != null) {
                storyItem.dialogId = dialogId;
                BaseFragment lastFragment = getLastFragment(); //IncludeMainTabs();
                if (lastFragment == null) {
                    return;
                }
                StoryViewer.PlaceProvider placeProvider = null;
                if (lastFragment instanceof DialogsActivity) {
                    try {
                        placeProvider = StoriesListPlaceProvider.of(((DialogsActivity) lastFragment).dialogStoriesCell.recyclerListView);
                    } catch (Exception ignore) {}
                }
                lastFragment.getOrCreateStoryViewer().instantClose();
                ArrayList<Long> dialogIds = new ArrayList<>();
                dialogIds.add(storyItem.dialogId);
                if (openViews) {
                    lastFragment.getOrCreateStoryViewer().showViewsAfterOpening();
                }
                lastFragment.getOrCreateStoryViewer().open(this, storyItem, dialogIds, 0, list, null, placeProvider, false);
                return;
            }
        }
        TLMethod_stories_getStoriesByID req = new TLMethod_stories_getStoriesByID();
        req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
        req.id.add(storyId);
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(
                () -> opex_lambda$openStory$185(res, storyId, dialogId, openViews)));
    }

    private void openStories(long[] dialogIds, boolean requestWhenNeeded) {
        boolean onlyArchived = true;
        for (int i = 0; i < dialogIds.length; ++i) {
            TLGen_User user = MessagesController.getInstance(currentAccount).getUser(dialogIds[i]);
            if (user != null && !user.stories_hidden) {
                onlyArchived = false;
                break;
            }
        }
//        NotificationsController.getInstance(currentAccount).processIgnoreStories();
//        List<BaseFragment> fragments = actionBarLayout.getFragmentStack();
//        DialogsActivity dialogsActivity = null;
//        for (int i = fragments.size() - 1; i >= 0; --i) {
//            BaseFragment fragment = fragments.get(i);
//            if (fragment instanceof DialogsActivity && (!((DialogsActivity) fragment).isArchive() || onlyArchived) && ((DialogsActivity) fragment).getType() == DialogsActivity.DIALOGS_TYPE_DEFAULT) {
//                dialogsActivity = (DialogsActivity) fragment;
//                break;
//            } else {
//                fragment.removeSelfFromStack(true);
//            }
//        }
//        if (dialogsActivity != null) {
//            if (drawerLayoutContainer != null) {
//                drawerLayoutContainer.closeDrawer(true);
//            }
//            if (onlyArchived) {
//                MessagesController.getInstance(dialogsActivity.getCurrentAccount()).getStoriesController().loadHiddenStories();
//            } else {
//                MessagesController.getInstance(dialogsActivity.getCurrentAccount()).getStoriesController().loadStories();
//            }
//            if (dialogsActivity.rightSlidingDialogContainer.hasFragment()) {
//                dialogsActivity.rightSlidingDialogContainer.finishPreview();
//            }
//            if (onlyArchived && !dialogsActivity.isArchive()) {
//                Bundle args = new Bundle();
//                args.putInt("folderId", 1);
//                presentFragment(dialogsActivity = new DialogsActivity(args));
//            }
//            final DialogsActivity dialogsActivity1 = dialogsActivity;
//            dialogsActivity1.scrollToTop(false, false);
//            AndroidUtilities.runOnUIThread(() -> {
//                dialogsActivity1.scrollToTop(true, true);
//            }, 500);
//            return;
//        }

        BaseFragment lastFragment = getLastFragment(); //IncludeMainTabs();
        if (lastFragment == null) {
            return;
        }
        StoriesController storiesController = MessagesController.getInstance(currentAccount).getStoriesController();
        ArrayList<TLGen_PeerStories> stories = new ArrayList<>(onlyArchived ? storiesController.getHiddenList() : storiesController.getDialogListStories());
        ArrayList<Long> peerIds = new ArrayList<>();
        ArrayList<Long> toLoadPeerIds = new ArrayList<>();
        final long[] finalDialogIds;
        if (!onlyArchived) {
            ArrayList<Long> dids = new ArrayList<>();
            for (int i = 0; i < dialogIds.length; ++i) {
                TLGen_User user = MessagesController.getInstance(currentAccount).getUser(dialogIds[i]);
                if (user == null || !user.stories_hidden) {
                    dids.add(dialogIds[i]);
                }
            }
            finalDialogIds = Longs.toArray(dids);
        } else {
            finalDialogIds = dialogIds;
        }
        if (requestWhenNeeded) {
            for (int i = 0; i < finalDialogIds.length; ++i) {
                toLoadPeerIds.add(finalDialogIds[i]);
            }
        } else {
            for (int i = 0; i < finalDialogIds.length; ++i) {
                peerIds.add(finalDialogIds[i]);
            }
        }
        if (!toLoadPeerIds.isEmpty() && requestWhenNeeded) {
            final MessagesController messagesController = MessagesController.getInstance(currentAccount);
            final int[] loaded = new int[] { toLoadPeerIds.size() };
            final Runnable whenDone = () -> {
                loaded[0]--;
                if (loaded[0] == 0) {
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.storiesUpdated);
                    openStories(finalDialogIds, false);
                }
            };
            for (int i = 0; i < toLoadPeerIds.size(); ++i) {
                long did = toLoadPeerIds.get(i);
                TLMethod_stories_getPeerStories req = new TLMethod_stories_getPeerStories();
                req.peer = messagesController.getInputPeer(did);
                if (req.peer instanceof TLGen_InputPeer_inputPeerEmpty) {
                    loaded[0]--;
                    continue;
                }
                if (req.peer == null) {
                    loaded[0]--;
                    continue;
                }
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                    if (res instanceof TLGen_stories_PeerStories) {
                        TLGen_stories_PeerStories r = (TLGen_stories_PeerStories) res;
                        messagesController.putUsers(r.users, false);
                        messagesController.getStoriesController().putStories(did, r.stories);
                        whenDone.run();
                    } else {
                        whenDone.run();
                    }
                }));
            }
        } else {
            long me = UserConfig.getInstance(currentAccount).getClientUserId();
            for (int i = 0; i < stories.size(); ++i) {
                TLGen_PeerStories userStories = stories.get(i);
                long dialogId = DialogObject.getPeerDialogId(userStories.peer);
                if (dialogId != me && !peerIds.contains(dialogId) && storiesController.hasUnreadStories(dialogId)) {
                    peerIds.add(dialogId);
                }
            }
            if (!peerIds.isEmpty()) {
                StoryViewer.PlaceProvider placeProvider = null;
                if (lastFragment instanceof DialogsActivity) {
                    try {
                        placeProvider = StoriesListPlaceProvider.of(((DialogsActivity) lastFragment).dialogStoriesCell.recyclerListView);
                    } catch (Exception ignore) {}
                }
                lastFragment.getOrCreateStoryViewer().instantClose();
                lastFragment.getOrCreateStoryViewer().open(this, null, peerIds, 0, null, null, placeProvider, false);
            }
        }
    }

    public static void dismissAllWeb() {
        BaseFragment lastFragment = getSafeLastFragment();
        if (lastFragment == null) return;

        BaseFragment sheetFragment =
            lastFragment.getParentLayout() instanceof ActionBarLayout ?
                ((ActionBarLayout) lastFragment.getParentLayout()).getSheetFragment(false) :
                null;

        if (sheetFragment != null && sheetFragment.sheetsStack != null) {
            for (int i = sheetFragment.sheetsStack.size() - 1; i >= 0; --i) {
                BaseFragment.AttachedSheet sheet = sheetFragment.sheetsStack.get(i);
                sheet.dismiss(true);
            }
        }
        if (lastFragment != null && lastFragment.sheetsStack != null) {
            for (int i = lastFragment.sheetsStack.size() - 1; i >= 0; --i) {
                BaseFragment.AttachedSheet sheet = lastFragment.sheetsStack.get(i);
                sheet.dismiss(true);
            }
        }

        final ArrayList<BotWebViewSheet> botSheets = new ArrayList<>();
        for (BotWebViewSheet sheet : BotWebViewSheet.activeSheets)
            botSheets.add(sheet);
        for (BotWebViewSheet sheet : botSheets)
            sheet.dismiss(true);
    }

    public static void makeRipple(float x, float y, float intensity) {
        if (instance == null) return;
        instance.makeRippleInternal(x, y, intensity);
    }

    private ISuperRipple currentRipple;
    private void makeRippleInternal(float x, float y, float intensity) {
        View parent = getWindow().getDecorView();
        if (parent == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (currentRipple == null || currentRipple.view != parent) {
                currentRipple = new SuperRipple(parent);
            }
        }/* else if (Build.VERSION.SDK_INT >= 26) {
            if (currentRipple == null || currentRipple.view != parent) {
                currentRipple = new SuperRippleFallback(parent);
            }
        }*/
        if (currentRipple != null) {
            currentRipple.animate(x, y, intensity);
        }
    }

    public int getMainFragmentsStackSize() {
        return mainFragmentsStack.size();
    }

    private int reasonsToHideMainContent = 0;
    private int reasonsToHideDecorView = 0;

    private void updateReasonsToHideMainContent(boolean increment, boolean withDecorView) {
        reasonsToHideMainContent += (increment ? 1 : -1);
        if (withDecorView) {
            reasonsToHideDecorView += (increment ? 1 : -1);
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(reasonsToHideMainContent > 0 ? View.GONE : View.VISIBLE);
        }
        checkDecorViewVisibility();
    }

    private void checkDecorViewVisibility() {
        Window window = getWindow();
        if (window != null) {
            // warn: do not use decorView.setVisibility because it causes bugs on some devices
            // this is likely a problem on Android 13 and earlier, but requires further investigation.
            //View decorView = window.getDecorView();
            //decorView.setVisibility(reasonsToHideDecorView > 0 && !isInPictureInPictureMode ? View.GONE : View.VISIBLE);
        }
    }

    @NonNull
    private ActivityVisibilityController createActivityVisibilityController(boolean withDecorView) {
        return new ActivityVisibilityController(this, withDecorView);
    }

    @Nullable
    public static WindowVisibilityManager.Controller obtainActivityVisibilityController() {
        if (instance != null) {
            return instance.createActivityVisibilityController(true);
        }
        return null;
    }

    public static class ActivityVisibilityController implements WindowVisibilityManager.Controller {
        private final WeakReference<LaunchActivity> activity;
        private final boolean withDecorView;
        private boolean hidden;
        private boolean destroyed;

        private ActivityVisibilityController(LaunchActivity activity, boolean withDecorView) {
            this.activity = new WeakReference<>(activity);
            this.withDecorView = withDecorView;
        }

        @Override
        public void setHidden(boolean hidden) {
            if (this.hidden != hidden && !destroyed) {
                this.hidden = hidden;
                LaunchActivity activity = this.activity.get();
                if (activity != null) {
                    activity.updateReasonsToHideMainContent(hidden, withDecorView);
                }
            }
        }

        @Override
        public void destroy() {
            setHidden(false);
            destroyed = true;
        }

        public void show() {
            setHidden(false);
        }

        public void hide() {
            setHidden(true);
        }
    }

    private class ActivityContentLayout extends FrameLayout {
        public ActivityContentLayout(@NonNull Context context) {
            super(context);
        }

        @Override
        protected void dispatchDraw(@NonNull Canvas canvas) {
            super.dispatchDraw(canvas);
            drawRippleAbove(canvas, this);
        }

        @Override
        public WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
            return AndroidUtilities.fixedDispatchApplyWindowInsets(insets, this);
        }
    }

    public static void m1(LaunchActivity owner, long chatId, long topicId, ChatActivity fragment) {
        owner.opex_lambda$handleIntent$15(chatId, topicId, fragment);
    }

    private void opex_lambda$handleIntent$15(long chatId, long topicId, ChatActivity fragment) {
        TLRPC.TL_forumTopic loadedTopic = MessagesController.getInstance(currentAccount).getTopicsController().findTopic(chatId, topicId);
        FileLog.d("LaunchActivity openForum after load " + chatId + " " + topicId + " TL_forumTopic " + loadedTopic);
        if (actionBarLayout != null) {
            ForumUtilities.applyTopic(fragment, MessagesStorage.TopicKey.of(-chatId, topicId));
            getActionBarLayout().presentFragment(fragment);
        }
    }

    public static void I1(LaunchActivity owner, boolean videoCall, int[] intentAccount, TLGen_User user, String param, ContactsActivity activity) {
        owner.opex_lambda$handleIntent$22(videoCall, intentAccount, user, param, activity);
    }

    private void opex_lambda$handleIntent$22(boolean videoCall, int[] intentAccount, TLGen_User user, String param, ContactsActivity activity) {
        final TLGen_UserFull userFull = MessagesController.getInstance(currentAccount).getUserFull(user.id);
        VoIPHelper.startCall(user, videoCall, userFull != null && userFull.video_calls_available, this, userFull, AccountInstance.getInstance(intentAccount[0]));
    }

    public static void W0(LaunchActivity owner, BaseFragment lastFragment, String phone, String name, AlertDialog dialog, int which) {
        owner.opex_lambda$handleIntent$27(lastFragment, phone, name, dialog, which);
    }

    private void opex_lambda$handleIntent$27(BaseFragment lastFragment, String phone, String name, AlertDialog dialog, int which) {
        final NewContactBottomSheet fragment = new NewContactBottomSheet(lastFragment, this);
        fragment.setInitialPhoneNumber(phone, false);
        if (name != null) {
            final String[] names = name.split(" ", 2);
            fragment.setInitialName(names[0], names.length > 1 ? names[1] : null);
        }
        fragment.show();
    }

    public static void P1(LaunchActivity owner, TLObject response, Uri importUri, int intentAccount, AlertDialog progressDialog) {
        owner.opex_lambda$runImportRequest$34(response, importUri, intentAccount, progressDialog);
    }

    private void opex_lambda$runImportRequest$34(TLObject response, Uri importUri, int intentAccount, AlertDialog progressDialog) {
        if (!isFinishing()) {
            if (response != null && actionBarLayout != null) {
                final TLGen_messages_HistoryImportParsed res = (TLGen_messages_HistoryImportParsed) response;
                Bundle args = new Bundle();
                args.putBoolean("onlySelect", true);
                args.putString("importTitle", res.title);

                args.putBoolean("allowSwitchAccount", true);
                if (res.pm) {
                    args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_IMPORT_HISTORY_USERS);
                } else if (res.group) {
                    args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_IMPORT_HISTORY_GROUPS);
                } else {
                    String uri = importUri.toString();
                    Set<String> uris = MessagesController.getInstance(intentAccount).config.exportPrivateUri.get();
                    boolean ok = false;
                    for (String u : uris) {
                        if (uri.contains(u)) {
                            args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_IMPORT_HISTORY_USERS);
                            ok = true;
                            break;
                        }
                    }
                    if (!ok) {
                        uris = MessagesController.getInstance(intentAccount).config.exportGroupUri.get();
                        for (String u : uris) {
                            if (uri.contains(u)) {
                                args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_IMPORT_HISTORY_GROUPS);
                                ok = true;
                                break;
                            }
                        }
                        if (!ok) {
                            args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_IMPORT_HISTORY);
                        }
                    }
                }

                if (SecretMediaViewer.hasInstance() && SecretMediaViewer.getInstance().isVisible()) {
                    SecretMediaViewer.getInstance().closePhoto(false, false);
                } else if (PhotoViewer.hasInstance() && PhotoViewer.getInstance().isVisible()) {
                    PhotoViewer.getInstance().closePhoto(false, true);
                } else if (ArticleViewer.hasInstance() && ArticleViewer.getInstance().isVisible()) {
                    ArticleViewer.getInstance().close(false, true);
                }
                StoryRecorder.destroyInstance();
                if (GroupCallActivity.groupCallInstance != null) {
                    GroupCallActivity.groupCallInstance.dismiss();
                }
                if (RtmpStreamActivity.instance != null) {
                    RtmpStreamActivity.instance.dismiss();
                }

                if (AndroidUtilities.isTablet()) {
                    actionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                    rightActionBarLayout.rebuildFragments(INavigationLayout.REBUILD_FLAG_REBUILD_LAST);
                }

                DialogsActivity fragment = new DialogsActivity(args);
                fragment.setDelegate(this);
                final boolean removeLast;
                if (AndroidUtilities.isTablet()) {
                    removeLast = !layersActionBarLayout.getFragmentStack().isEmpty() && layersActionBarLayout.getFragmentStack().get(layersActionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
                } else {
                    removeLast = actionBarLayout.getFragmentStack().size() > 1 && actionBarLayout.getFragmentStack().get(actionBarLayout.getFragmentStack().size() - 1) instanceof MainTabsActivity;
                }
                getActionBarLayout().presentFragment(fragment, removeLast, false, true, false);
            } else {
                if (documentsUrisArray == null) {
                    documentsUrisArray = new ArrayList<>();
                }
                documentsUrisArray.add(0, exportingChatUri);
                exportingChatUri = null;
                openDialogsToSend(true);
            }
            try {
                progressDialog.dismiss();
            } catch (Exception e) {
                FileLog.e(e);
            }
        }
    }

    public static void w(LaunchActivity owner, TLObject response, int intentAccount, String folderSlug, Runnable dismissLoading) {
        owner.opex_lambda$runLinkRequest$54(response, intentAccount, folderSlug, dismissLoading);
    }

    private void opex_lambda$runLinkRequest$54(TLObject response, int intentAccount, String folderSlug, Runnable dismissLoading) {
        BaseFragment fragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
        if (response instanceof TLGen_chatlists_ChatlistInvite) {
            TLGen_chatlists_ChatlistInvite inv = (TLGen_chatlists_ChatlistInvite) response;
            ArrayList<TLGen_Chat> chats = null;
            ArrayList<TLGen_User> users = null;
            if (inv instanceof TLGen_chatlists_ChatlistInvite_chatlistInvite) {
                chats = ((TLGen_chatlists_ChatlistInvite_chatlistInvite) inv).chats;
                users = ((TLGen_chatlists_ChatlistInvite_chatlistInvite) inv).users;
            } else if (inv instanceof TLGen_chatlists_ChatlistInvite_chatlistInviteAlready) {
                chats = ((TLGen_chatlists_ChatlistInvite_chatlistInviteAlready) inv).chats;
                users = ((TLGen_chatlists_ChatlistInvite_chatlistInviteAlready) inv).users;
            }
            MessagesController.getInstance(intentAccount).putChats(chats, false);
            MessagesController.getInstance(intentAccount).putUsers(users, false);
            if (!(inv instanceof TLGen_chatlists_ChatlistInvite_chatlistInvite && ((TLGen_chatlists_ChatlistInvite_chatlistInvite) inv).peers.isEmpty())) {
                final FolderBottomSheet sheet = new FolderBottomSheet(fragment, folderSlug, inv);
                if (fragment != null) {
                    fragment.showDialog(sheet);
                } else {
                    sheet.show();
                }
            } else {
                BulletinFactory.of(fragment).createErrorBulletin(LocaleController.getString(R.string.NoFolderFound)).show();
            }
        } else {
            BulletinFactory.of(fragment).createErrorBulletin(LocaleController.getString(R.string.NoFolderFound)).show();
        }

        try {
            dismissLoading.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public static void w1(LaunchActivity owner, Runnable dismissLoading, TLRPC.TL_error error, TLGen_Updates updates, int intentAccount) {
        owner.opex_lambda$runLinkRequest$94(dismissLoading, error, updates, intentAccount);
    }

    private void opex_lambda$runLinkRequest$94(Runnable dismissLoading, TLRPC.TL_error error, TLGen_Updates updates, int intentAccount) {
        if (!this.isFinishing()) {
            try {
                dismissLoading.run();
            } catch (Exception e) {
                FileLog.e(e);
            }
            if (error == null) {
                if (actionBarLayout != null) {
                    if (updates != null && !updates.chats.isEmpty()) {
                        TLGen_Chat chat = updates.chats.get(0);
                        chat.left = false;
                        chat.kicked = false;
                        MessagesController.getInstance(intentAccount).putUsers(updates.users, false);
                        MessagesController.getInstance(intentAccount).putChats(updates.chats, false);
                        Bundle args = new Bundle();
                        args.putLong("chat_id", chat.id);
                        if (mainFragmentsStack.isEmpty() || MessagesController.getInstance(intentAccount).checkCanOpenChat(args, mainFragmentsStack.get(mainFragmentsStack.size() - 1))) {
                            ChatActivity fragment = new ChatActivity(args);
                            NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                            getActionBarLayout().presentFragment(fragment, false, true, true, false);
                        }
                    }
                }
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle(LocaleController.getString(R.string.AppName));
                if (error.text.startsWith("FLOOD_WAIT")) {
                    builder.setMessage(LocaleController.getString(R.string.FloodWait));
                } else if (error.text.equals("USERS_TOO_MUCH")) {
                    builder.setMessage(LocaleController.getString(R.string.JoinToGroupErrorFull));
                } else {
                    builder.setMessage(LocaleController.getString(R.string.JoinToGroupErrorNotExist));
                }
                builder.setPositiveButton(LocaleController.getString(R.string.OK), null);
                showAlertDialog(builder);
            }
        }
    }

    public void opex_lambda$processAttachedMenuBotFromShortcut$126(TLGen_User user) {
        MessagesController.getInstance(currentAccount).openApp(user, 0);
    }

    public void opex_lambda$processAttachMenuBot$136(TLObject response1, int intentAccount, String startAppParam, String attachMenuBotChoose, TLGen_User user, String setAsAttachBot, long peerId) {
        if (response1 instanceof TLGen_AttachMenuBotsBot) {
            TLGen_AttachMenuBotsBot attachMenuBotsBot = (TLGen_AttachMenuBotsBot) response1;
            MessagesController.getInstance(intentAccount).putUsers(attachMenuBotsBot.users, false);
            TLGen_AttachMenuBot_attachMenuBot attachMenuBot = attachMenuBotsBot.bot;
            if (startAppParam != null) {
                showAttachMenuBot(this, currentAccount, attachMenuBot, startAppParam, false);
                return;
            }
            BaseFragment lastFragment_ = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
            if (AndroidUtilities.isTablet() && !(lastFragment_ instanceof ChatActivity) && !rightFragmentsStack.isEmpty()) {
                lastFragment_ = rightFragmentsStack.get(rightFragmentsStack.size() - 1);
            }
            final BaseFragment lastFragment = lastFragment_;

            List<String> chooserTargets = new ArrayList<>();
            if (!TextUtils.isEmpty(attachMenuBotChoose)) {
                for (String target : attachMenuBotChoose.split(" ")) {
                    if (MediaDataController.canShowAttachMenuBotForTarget(attachMenuBot, target)) {
                        chooserTargets.add(target);
                    }
                }
            }
            DialogsActivity dialogsActivity;

            if (!chooserTargets.isEmpty()) {
                Bundle args = new Bundle();
                args.putInt("dialogsType", DialogsActivity.DIALOGS_TYPE_START_ATTACH_BOT);
                args.putBoolean("onlySelect", true);

                args.putBoolean("allowGroups", chooserTargets.contains("groups"));
                args.putBoolean("allowMegagroups", chooserTargets.contains("groups"));
                args.putBoolean("allowLegacyGroups", chooserTargets.contains("groups"));
                args.putBoolean("allowUsers", chooserTargets.contains("users"));
                args.putBoolean("allowChannels", chooserTargets.contains("channels"));
                args.putBoolean("allowBots", chooserTargets.contains("bots"));

                dialogsActivity = new DialogsActivity(args);
                dialogsActivity.setDelegate((fragment, dids, message1, param, notify, scheduleDate, scheduleRepeatPeriod, topicsFragment) -> {
                    long did = dids.get(0).dialogId;

                    Bundle args1 = new Bundle();
                    args1.putBoolean("scrollToTopOnResume", true);
                    if (DialogObject.isEncryptedDialog(did)) {
                        args1.putInt("enc_id", DialogObject.getEncryptedChatId(did));
                    } else if (DialogObject.isUserDialog(did)) {
                        args1.putLong("user_id", did);
                    } else {
                        args1.putLong("chat_id", -did);
                    }
                    args1.putString("attach_bot", UserObject.getPublicUsername(user));
                    if (setAsAttachBot != null) {
                        args1.putString("attach_bot_start_command", setAsAttachBot);
                    }
                    if (MessagesController.getInstance(intentAccount).checkCanOpenChat(args1, fragment)) {
                        NotificationCenter.getInstance(intentAccount).postNotificationName(NotificationCenter.closeChats);
                        getActionBarLayout().presentFragment(new ChatActivity(args1), true, false, true, false);
                    }
                    return true;
                });
            } else {
                dialogsActivity = null;
            }

            if (!attachMenuBot.inactive) {
                if (dialogsActivity != null) {
                    if (lastFragment != null) {
                        lastFragment.dismissCurrentDialog();
                    }
                    for (int i = 0; i < visibleDialogs.size(); ++i) {
                        Dialog dialog = visibleDialogs.get(i);
                        if (dialog.isShowing()) {
                            visibleDialogs.get(i).dismiss();
                        }
                    }
                    visibleDialogs.clear();
                    presentFragment(dialogsActivity);
                } else if (lastFragment instanceof ChatActivity) {
                    ChatActivity chatActivity = (ChatActivity) lastFragment;
                    if (!MediaDataController.canShowAttachMenuBot(attachMenuBot, chatActivity.getCurrentUser() != null ? chatActivity.getCurrentUser() : chatActivity.getCurrentChat())) {
                        BulletinFactory.of(lastFragment).createErrorBulletin(LocaleController.getString(R.string.BotAlreadyAddedToAttachMenu)).show();
                        return;
                    }
                    chatActivity.openAttachBotLayout(user.id, setAsAttachBot, false);
                } else {
                    BulletinFactory.of(lastFragment).createErrorBulletin(LocaleController.getString(R.string.BotAlreadyAddedToAttachMenu)).show();
                }
            } else {
                AttachBotIntroTopView introTopView = new AttachBotIntroTopView(LaunchActivity.this);
                introTopView.setColor(Theme.getColor(Theme.key_chat_attachIcon));
                ThemeBind.backgroundColor(introTopView, Theme.key_dialogTopBackground);
                introTopView.setAttachBot(attachMenuBot);

                WebAppDisclaimerAlert.show(this, (allowSendMessage) -> {
                    TLMethod_messages_toggleBotInAttachMenu botRequest = new TLMethod_messages_toggleBotInAttachMenu();
                    botRequest.bot = MessagesController.getInstance(intentAccount).getInputUser(peerId);
                    botRequest.enabled = true;
                    botRequest.write_allowed = true;

                    ConnectionsManager.getInstance(intentAccount).sendRequest(botRequest, (response2, error2) -> AndroidUtilities.runOnUIThread(() -> {
                        if (TLGen_Bool.boolTrue.is(response2)) {
                            MediaDataController.getInstance(intentAccount).loadAttachMenuBots(false, true, () -> {
                                if (dialogsActivity != null) {
                                    if (lastFragment != null) {
                                        lastFragment.dismissCurrentDialog();
                                    }
                                    for (int i = 0; i < visibleDialogs.size(); ++i) {
                                        Dialog dialog = visibleDialogs.get(i);
                                        if (dialog.isShowing()) {
                                            visibleDialogs.get(i).dismiss();
                                        }
                                    }
                                    visibleDialogs.clear();
                                    presentFragment(dialogsActivity);
                                } else if (lastFragment instanceof ChatActivity) {
                                    ((ChatActivity) lastFragment).openAttachBotLayout(user.id, setAsAttachBot, true);
                                }
                            });
                        }
                    }), ConnectionsManager.RequestFlagInvokeAfter | ConnectionsManager.RequestFlagFailOnServerErrors);
                }, attachMenuBot.request_write_access ? user : null, null);
            }
        } else {
            BulletinFactory.of(mainFragmentsStack.get(mainFragmentsStack.size() - 1)).createErrorBulletin(LocaleController.getString(R.string.BotCantAddToAttachMenu)).show();
        }
    }

    public static void O1(LaunchActivity owner, int accountNum, Browser.Progress progress, TLObject response, TLRPC.TL_error error) {
        owner.opex_lambda$checkAppUpdate$144(accountNum, progress, response, error);
    }

    private void opex_lambda$checkAppUpdate$144(int accountNum, Browser.Progress progress, TLObject response, TLRPC.TL_error error) {
        SharedConfig.lastUpdateCheckTime = System.currentTimeMillis();
        SharedConfig.saveConfig();
        if (response instanceof TLGen_help_AppUpdate_appUpdate) {
            final TLGen_help_AppUpdate_appUpdate res = (TLGen_help_AppUpdate_appUpdate) response;
            AndroidUtilities.runOnUIThread(() -> opex_lambda$checkAppUpdate$141(res, accountNum, progress));
        } else if (response instanceof TLGen_help_AppUpdate_noAppUpdate) {
            AndroidUtilities.runOnUIThread(() -> {
                if (progress != null) {
                    progress.end();
                    BaseFragment fragment = getLastFragment();
                    if (fragment != null) {
                        BulletinFactory.of(fragment).createSimpleBulletin(R.raw.chats_infotip, LocaleController.getString(R.string.YourVersionIsLatest)).show();
                    }
                }
            });
        } else if (error != null) {
            AndroidUtilities.runOnUIThread(() -> C(progress, error));
        }
    }

    public static void U0(LaunchActivity owner, HashMap<String, MessageObject> waitingForLocation, int account, AlertDialog dialog, int which) {
        owner.opex_lambda$didReceivedNotification$157(waitingForLocation, account, dialog, which);
    }

    private void opex_lambda$didReceivedNotification$157(HashMap<String, MessageObject> waitingForLocation, int account, AlertDialog dialog, int which) {
        if (mainFragmentsStack.isEmpty()) {
            return;
        }
        BaseFragment lastFragment = mainFragmentsStack.get(mainFragmentsStack.size() - 1);
        if (!AndroidUtilities.isMapsInstalled(lastFragment)) {
            return;
        }
        LocationActivity fragment = new LocationActivity(0);
        fragment.setDelegate((location, live, notify, scheduleDate, payStars) ->
                opex_lambda$didReceivedNotification$156(waitingForLocation, account, location, live, notify, scheduleDate, payStars));
        presentFragment(fragment);
    }

    public void opex_lambda$openStory$185(TLObject res, int storyId, long dialogId, boolean openViews) {
        if (res instanceof TLGen_stories_Stories) {
            TLGen_stories_Stories response = (TLGen_stories_Stories) res;
            TL_stories.StoryItem storyItem1 = null;
            for (int i = 0; i < response.stories.size(); ++i) {
                if (response.stories.get(i).id == storyId) {
                    storyItem1 = response.stories.get(i);
                    break;
                }
            }
            if (storyItem1 != null) {
                storyItem1.dialogId = dialogId;
                BaseFragment lastFragment = getLastFragment(); //IncludeMainTabs();
                if (lastFragment == null) {
                    return;
                }
                StoryViewer.PlaceProvider placeProvider = null;
                if (lastFragment instanceof DialogsActivity) {
                    try {
                        placeProvider = StoriesListPlaceProvider.of(((DialogsActivity) lastFragment).dialogStoriesCell.recyclerListView);
                    } catch (Exception ignore) {}
                }
                lastFragment.getOrCreateStoryViewer().instantClose();
                ArrayList<Long> dialogIds = new ArrayList<>();
                dialogIds.add(dialogId);
                if (openViews) {
                    lastFragment.getOrCreateStoryViewer().showViewsAfterOpening();
                }
                lastFragment.getOrCreateStoryViewer().open(this, storyItem1, dialogIds, 0, null, null, placeProvider, false);
                return;
            }
        }
        BulletinFactory.global().createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.StoryNotFound)).show(false);
    }
public static void d2() {
        org.telegram.ui.LaunchActivity.opex_lambda$onResume$152();
    }

public static void p2(org.telegram.ui.LaunchActivity p0, org.telegram.ui.ActionBar.Theme.ThemeInfo p1, org.telegram.tgnet.TLObject p2, org.telegram.tgnet.TLRPC.TL_error p3) {
        p0.opex_lambda$didReceivedNotification$164(p1, p2, p3);
    }

public static void T0(int p0) {
        org.telegram.ui.LaunchActivity.opex_lambda$onPause$151(p0);
    }

    public static void K(LaunchActivity launchActivity, ActionIntroActivity fragment, String code) {
        AlertDialog progressDialog = new AlertDialog(launchActivity, AlertDialog.ALERT_TYPE_SPINNER);
        progressDialog.setCanCancel(false);
        progressDialog.show();
        byte[] token = Base64.decode(code.substring("tg://login?token=".length()), Base64.URL_SAFE);
        TLMethod_auth_acceptLoginToken request = new TLMethod_auth_acceptLoginToken();
        request.token = token;
        ConnectionsManager.getInstance(launchActivity.currentAccount).sendRequest(request, new a02(progressDialog, fragment, (byte) 4));
    }

    public static void Z(LaunchActivity launchActivity, Intent intent, boolean contactsLoaded) {
        launchActivity.handleIntent(intent, true, false, false);
    }

public static void l2(org.telegram.ui.ActionBar.AlertDialog p0, org.telegram.tgnet.TLObject p1, org.telegram.ui.ActionIntroActivity p2, org.telegram.tgnet.TLRPC.TL_error p3) {
        org.telegram.ui.LaunchActivity.opex_lambda$handleIntent$25(p0, p2, p1, p3);
    }

    public static /* synthetic */ void opex_lambda$onResume$152() {
        ApplicationLoader.mainInterfacePausedStageQueue = false;
        ApplicationLoader.mainInterfacePausedStageQueueTime = System.currentTimeMillis();
    }

    public /* synthetic */ void opex_lambda$didReceivedNotification$164(Theme.ThemeInfo themeInfo, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new wr2(this, tLObject, themeInfo, false, (byte) 1));
    }

    public static /* synthetic */ void opex_lambda$onPause$151(int i) {
        ApplicationLoader.mainInterfacePausedStageQueue = true;
        ApplicationLoader.mainInterfacePausedStageQueueTime = 0L;
        if (VoIPService.getSharedInstance() == null) {
            MessagesController.getInstance(i).ignoreSetOnline = false;
        }
    }

    public static /* synthetic */ void opex_lambda$handleIntent$25(AlertDialog alertDialog, ActionIntroActivity actionIntroActivity, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new ui1((Object) alertDialog, (Object) tLObject, (Object) actionIntroActivity, (Object) tL_error, (byte) 20));
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$106(Runnable runnable, TLObject tLObject, TLGen_WallPaper_wallPaper tL_wallPaper, TLRPC.TL_error tL_error) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (!(tLObject instanceof TLGen_WallPaper_wallPaper)) {
            StringBuilder sb = new StringBuilder();
            w80.o(R.string.ErrorOccurred, "\n", sb);
            sb.append(tL_error.text);
            showAlertDialog(AlertsCreator.createSimpleAlert(this, sb.toString()));
            return;
        }
        TLGen_WallPaper_wallPaper tL_wallPaper2 = (TLGen_WallPaper_wallPaper) tLObject;
        Object object;
        if (tL_wallPaper2.pattern) {
            String str = tL_wallPaper2.slug;
            TLGen_WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            WallpapersListActivity.ColorWallpaper colorWallpaper = new WallpapersListActivity.ColorWallpaper(str, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, AndroidUtilities.getWallpaperRotation(wallPaperSettings.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion, null);
            colorWallpaper.pattern = tL_wallPaper2;
            object = colorWallpaper;
        } else {
            object = tL_wallPaper2;
        }
        ThemePreviewActivity themePreviewActivity = new ThemePreviewActivity(object, null, true, false);
        TLGen_WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
        themePreviewActivity.setInitialModes(wallPaperSettings2.blur, wallPaperSettings2.motion, wallPaperSettings2.intensity);
        opex_lambda$runLinkRequest$105(themePreviewActivity);
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$78(int i, TLGen_Chat chat, DialogsActivity dialogsActivity) {
        NotificationCenter.getInstance(i).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.closeChats, new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putLong("chat_id", chat.id);
        if (MessagesController.getInstance(this.currentAccount).checkCanOpenChat(bundle, dialogsActivity)) {
            presentFragment(new ChatActivity(bundle), true, false);
        }
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$103(Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (tLObject instanceof TLGen_LangPackLanguage) {
            showAlertDialog(AlertsCreator.createLanguageAlert(this, (TLGen_LangPackLanguage) tLObject));
            return;
        }
        if (tL_error != null) {
            if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error.text)) {
                showAlertDialog(AlertsCreator.createSimpleAlert(this, LocaleController.getString(R.string.LanguageUnsupportedError)));
                return;
            }
            StringBuilder sb = new StringBuilder();
            w80.o(R.string.ErrorOccurred, "\n", sb);
            sb.append(tL_error.text);
            showAlertDialog(AlertsCreator.createSimpleAlert(this, sb.toString()));
        }
    }

        public /* synthetic */ void opex_lambda$processAttachMenuBot$133(TLObject tLObject, int i, DialogsActivity dialogsActivity, BaseFragment baseFragment, TLGen_User user, String str) {
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            MediaDataController.getInstance(i).loadAttachMenuBots(false, true, new o20((Object) this, (Object) dialogsActivity, (Object) baseFragment, (Object) user, str, (byte) 25));
        }
    }

        public /* synthetic */ void opex_lambda$showPasscodeActivity$6(Runnable runnable) {
        this.actionBarLayout.getView().setVisibility(4);
        if (AndroidUtilities.isTablet()) {
            ActionBarLayout actionBarLayout = this.layersActionBarLayout;
            if (actionBarLayout != null && actionBarLayout.getView() != null && this.layersActionBarLayout.getView().getVisibility() == 0) {
                this.layersActionBarLayout.getView().setVisibility(4);
            }
            ActionBarLayout actionBarLayout2 = this.rightActionBarLayout;
            if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                this.rightActionBarLayout.getView().setVisibility(4);
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

        public /* synthetic */ void opex_lambda$processAttachMenuBot$132(DialogsActivity dialogsActivity, BaseFragment baseFragment, TLGen_User user, String str) {
        if (dialogsActivity == null) {
            if (baseFragment instanceof ChatActivity) {
                ((ChatActivity) baseFragment).openAttachBotLayout(user.id, str, true);
                return;
            }
            return;
        }
        if (baseFragment != null) {
            baseFragment.dismissCurrentDialog();
        }
        int i = 0;
        while (true) {
            int size = this.visibleDialogs.size();
            ArrayList<Dialog> arrayList = this.visibleDialogs;
            if (i >= size) {
                arrayList.clear();
                opex_lambda$runLinkRequest$105(dialogsActivity);
                return;
            } else {
                if (arrayList.get(i).isShowing()) {
                    this.visibleDialogs.get(i).dismiss();
                }
                i++;
            }
        }
    }

        public /* synthetic */ void opex_lambda$handleIntent$10(Browser.Progress progress, int[] iArr, Long l) {
        if (progress != null) {
            progress.end();
        }
        if ((l == null ? null : MessagesController.getInstance(this.currentAccount).getUserOrChat(l.longValue())) != null) {
            new GiftSheet(this, iArr[0], l.longValue(), null).show();
            return;
        }
        BaseFragment lastFragment = getLastFragment();
        if (lastFragment == null || !(lastFragment instanceof ChatActivity)) {
            return;
        }
        ((ChatActivity) lastFragment).shakeContent();
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$108(Browser.Progress progress) {
        this.loadingThemeFileName = null;
        this.loadingThemeWallpaperName = null;
        this.loadingThemeWallpaper = null;
        this.loadingThemeInfo = null;
        this.loadingThemeProgressDialog = null;
        this.loadingTheme = null;
        if (progress != null) {
            progress.end();
        }
    }

        public /* synthetic */ void opex_lambda$openNoPaidMessagesContactLink$44(TLObject tLObject, Browser.Progress progress, TLRPC.TL_error tL_error, MessagesController messagesController, int i, String str) {
        if (tLObject instanceof TLGen_User) {
            TLGen_User user = (TLGen_User) tLObject;
            messagesController.putUser(user, false);
            if (!UserObject.isUserSelf(user)) {
                importNoPaidMessagesToken(i, user, str, progress);
                return;
            }
            if (progress != null) {
                progress.end();
            }
            openNoPaidMessagesChat(i, user.id, null);
            return;
        }
        if (progress != null) {
            progress.end();
        }
        StringBuilder sb = new StringBuilder("cant import contact token, err=");
        sb.append(tL_error != null ? tL_error.text : null);
        FileLog.e(sb.toString());
        BaseFragment lastFragment = getLastFragment();
        if (lastFragment != null) {
            w80.w(BulletinFactory.of(lastFragment), R.string.NoUsernameFound);
        }
    }

        public static /* synthetic */ void opex_lambda$runLinkRequest$51(Browser.Progress progress, AlertDialog alertDialog) {
        if (progress != null) {
            progress.end();
        }
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$63(TLRPC.TL_error tL_error, TLObject tLObject, TLGen_InputInvoice_inputInvoiceSlug tL_inputInvoiceSlug, Runnable runnable, int i, String str) {
        PaymentFormActivity paymentFormActivity;
        if (tL_error != null) {
            boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error.text);
            ArrayList<BaseFragment> arrayList = this.mainFragmentsStack;
            if (equalsIgnoreCase) {
                w80.w(BulletinFactory.of((BaseFragment) w80.i(1, arrayList)), R.string.PaymentInvoiceSubscriptionLinkAlreadyPaid);
            } else {
                w80.w(BulletinFactory.of((BaseFragment) w80.i(1, arrayList)), R.string.PaymentInvoiceLinkInvalid);
            }
        } else if (!isFinishing()) {
            if (tLObject instanceof TLGen_payments_PaymentForm_paymentFormStars) {
                Runnable runnable2 = this.navigateToPremiumGiftCallback;
                this.navigateToPremiumGiftCallback = null;
                StarsController.getInstance(this.currentAccount).openPaymentForm(null, tL_inputInvoiceSlug, (TLGen_payments_PaymentForm_paymentFormStars) tLObject, new a01(runnable, (byte) 4), new ln1(runnable2, (byte) 2));
                return;
            }
            if (tLObject instanceof TLGen_payments_PaymentForm) {
                TLGen_payments_PaymentForm paymentForm = (TLGen_payments_PaymentForm) tLObject;
                MessagesController.getInstance(i).putUsers(paymentForm.users, false);
                paymentFormActivity = new PaymentFormActivity(paymentForm, str, getActionBarLayout().getLastFragment());
            } else {
                paymentFormActivity = tLObject instanceof TLGen_payments_PaymentReceipt ? new PaymentFormActivity((TLGen_payments_PaymentReceipt) tLObject) : null;
            }
            if (paymentFormActivity != null) {
                Runnable runnable3 = this.navigateToPremiumGiftCallback;
                if (runnable3 != null) {
                    this.navigateToPremiumGiftCallback = null;
                    paymentFormActivity.setPaymentFormCallback(new p8(runnable3, (byte) 27));
                }
                opex_lambda$runLinkRequest$105(paymentFormActivity);
            }
        }
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

        public /* synthetic */ void opex_lambda$handleIntent$13(TLObject tLObject, TLMethod_messages_requestUrlAuth tL_messages_requestUrlAuth, String str, TLRPC.TL_error tL_error) {
        BaseFragment safeLastFragment = getSafeLastFragment();
        if (tLObject == null) {
            if (tL_error != null) {
                if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    OAuthSheet.getBulletinFactory().createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.BotAuthLoggedInFailTitle), LocaleController.getString(R.string.BotAuthLoggedInFailNoDomain)).show();
                    return;
                } else {
                    OAuthSheet.getBulletinFactory().showForError(tL_error);
                    return;
                }
            }
            return;
        }
        if (tLObject instanceof TLGen_UrlAuthResult_urlAuthResultRequest) {
            OAuthSheet.handle(false, this.currentAccount, tL_messages_requestUrlAuth, (TLGen_UrlAuthResult_urlAuthResultRequest) tLObject);
        } else if (tLObject instanceof TLGen_UrlAuthResult_urlAuthResultAccepted) {
            OAuthSheet.handle(false, this.currentAccount, tL_messages_requestUrlAuth, (TLGen_UrlAuthResult_urlAuthResultAccepted) tLObject);
        } else if (tLObject instanceof TLGen_UrlAuthResult_urlAuthResultDefault) {
            AlertsCreator.showOpenUrlAlert(safeLastFragment, str, false, true);
        }
    }

        public static /* synthetic */ void opex_lambda$openNoPaidMessagesChat$47(TLRPC.TL_error tL_error, ChatActivity chatActivity, TLGen_User user) {
        if (tL_error != null) {
            BulletinFactory.of(chatActivity).showForError(tL_error);
        } else {
            if (user == null || UserObject.isUserSelf(user)) {
                return;
            }
            BulletinFactory.of(chatActivity).createSimpleBulletin(R.raw.contact_check, AndroidUtilities.replaceTags(LocaleController.formatString(R.string.NoPaidMessagesTokenImported, UserObject.getFirstName(user)))).show();
        }
    }

        public void opex_lambda$runLinkRequest$105(BaseFragment baseFragment) {
        getActionBarLayout().presentFragment(baseFragment);
    }

        public /* synthetic */ void opex_lambda$processBoostDialog$130(Browser.Progress progress, Runnable runnable, ChannelBoostsController channelBoostsController, Long l, ChatMessageCell chatMessageCell, TLGen_premium_BoostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            channelBoostsController.userCanBoostChannel(l.longValue(), tL_premium_boostsStatus, new jb2(this, progress, l, tL_premium_boostsStatus, chatMessageCell, runnable, (byte) 3));
            return;
        }
        if (progress != null) {
            progress.end();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$91(org.telegram.tgnet.TLRPC.TL_error r7, org.telegram.tgnet.TLObject r8, int r9, org.telegram.ui.ActionBar.AlertDialog r10, final java.lang.Runnable r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.lambda$runLinkRequest$91(org.telegram.tgnet.TLRPC$TL_error, org.telegram.tgnet.TLObject, int, org.telegram.ui.ActionBar.AlertDialog, java.lang.Runnable, java.lang.String):void");
    }

        public static /* synthetic */ void opex_lambda$handleIntent$24(AlertDialog alertDialog, TLObject tLObject, ActionIntroActivity actionIntroActivity, TLRPC.TL_error tL_error) {
        try {
            alertDialog.dismiss();
        } catch (Exception unused) {
        }
        if (tLObject instanceof TLGen_Authorization) {
            return;
        }
        AndroidUtilities.runOnUIThread(new ct2(actionIntroActivity, tL_error, (byte) 0));
    }

        public static /* synthetic */ void opex_lambda$showLanguageAlertInternal$176(LocaleController.LocaleInfo[] localeInfoArr, LanguageCell[] languageCellArr, View view) {
        Integer num = (Integer) view.getTag();
        localeInfoArr[0] = ((LanguageCell) view).getCurrentLocale();
        int i = 0;
        while (i < languageCellArr.length) {
            languageCellArr[i].setLanguageSelected(i == num.intValue(), true);
            i++;
        }
    }

        public static /* synthetic */ void opex_lambda$handleIntent$23(ActionIntroActivity actionIntroActivity, TLRPC.TL_error tL_error) {
        String string = LocaleController.getString(R.string.AuthAnotherClient);
        StringBuilder sb = new StringBuilder();
        w80.o(R.string.ErrorOccurred, "\n", sb);
        sb.append(tL_error.text);
        AlertsCreator.showSimpleAlert(actionIntroActivity, string, sb.toString());
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$109(TLObject tLObject, AlertDialog alertDialog, Runnable runnable, TLRPC.TL_error tL_error) {
        char c;
        if (tLObject instanceof TLRPC.TL_theme) {
            TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject;
            TLGen_WallPaper_wallPaper tL_wallPaper = null;
            c = 0;
            TLGen_ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
            if (themeSettings != null) {
                Theme.ThemeInfo theme = Theme.getTheme(Theme.getBaseThemeKey(themeSettings));
                if (theme != null) {
                    TLGen_WallPaper wallPaper = themeSettings.wallpaper;
                    if (wallPaper instanceof TLGen_WallPaper_wallPaper) {
                        tL_wallPaper = (TLGen_WallPaper_wallPaper) wallPaper;
                        if (!FileLoader.getInstance(this.currentAccount).getPathToAttach(tL_wallPaper.document, true).exists()) {
                            this.loadingThemeProgressDialog = alertDialog;
                            this.loadingThemeAccent = true;
                            this.loadingThemeInfo = theme;
                            this.loadingTheme = tL_theme;
                            this.loadingThemeWallpaper = tL_wallPaper;
                            this.loadingThemeWallpaperName = FileLoader.getAttachFileName(tL_wallPaper.document);
                            FileLoader.getInstance(this.currentAccount).loadFile(tL_wallPaper.document, tL_wallPaper, 1, 1);
                            return;
                        }
                    }
                    try {
                        runnable.run();
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                    openThemeAccentPreview(tL_theme, tL_wallPaper, theme);
                }
                c = 1;
            } else {
                TLRPC.Document document = tL_theme.document;
                if (document != null) {
                    this.loadingThemeAccent = false;
                    this.loadingTheme = tL_theme;
                    this.loadingThemeFileName = FileLoader.getAttachFileName(document);
                    this.loadingThemeProgressDialog = alertDialog;
                    FileLoader.getInstance(this.currentAccount).loadFile(this.loadingTheme.document, tL_theme, 1, 1);
                }
                c = 1;
            }
        } else {
            if (tL_error == null || !"THEME_FORMAT_INVALID".equals(tL_error.text)) {
                c = 2;
            }
            c = 1;
        }
        if (c != 0) {
            try {
                runnable.run();
            } catch (Exception e2) {
                FileLog.e(e2);
            }
            int i = R.string.Theme;
            if (c == 1) {
                showAlertDialog(AlertsCreator.createSimpleAlert(this, LocaleController.getString(i), LocaleController.getString(R.string.ThemeNotSupported)));
            } else {
                showAlertDialog(AlertsCreator.createSimpleAlert(this, LocaleController.getString(i), LocaleController.getString(R.string.ThemeNotFound)));
            }
        }
    }

        public /* synthetic */ void opex_lambda$handleIntent$8(String str) {
        if (this.actionBarLayout.getFragmentStack().isEmpty()) {
            return;
        }
        this.actionBarLayout.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(Uri.parse(str).getQueryParameter("ref")));
    }

        public /* synthetic */ void opex_lambda$checkAppUpdate$141(TLGen_help_AppUpdate_appUpdate tL_help_appUpdate, int i, Browser.Progress progress) {
        BaseFragment lastFragment;
        TLGen_help_AppUpdate_appUpdate tL_help_appUpdate2 = SharedConfig.pendingAppUpdate;
        if (tL_help_appUpdate2 == null || !tL_help_appUpdate2.version.equals(tL_help_appUpdate.version)) {
            boolean newAppVersionAvailable = SharedConfig.setNewAppVersionAvailable(tL_help_appUpdate);
            if (newAppVersionAvailable) {
                if (tL_help_appUpdate.can_not_skip) {
                    showUpdateActivity(i, tL_help_appUpdate, false);
                } else if (ApplicationLoader.isStandaloneBuild() || BuildVars.DEBUG_VERSION) {
                    ApplicationLoader.applicationLoaderInstance.showUpdateAppPopup(this, tL_help_appUpdate, i);
                }
                NotificationCenter.getGlobalInstance().opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.appUpdateAvailable, new Object[0]);
            }
            if (progress != null) {
                progress.end();
                if (newAppVersionAvailable || (lastFragment = getLastFragment()) == null) {
                    return;
                }
                x93.t(R.string.YourVersionIsLatest, BulletinFactory.of(lastFragment), R.raw.chats_infotip);
            }
        }
    }

        public void opex_lambda$handleIntent$19(TLGen_account_Password password) {
        String str;
        LoginActivity changeEmail = new LoginActivity().changeEmail(new vy1(this, (byte) 2));
        if (password == null || (str = password.login_email_pattern) == null) {
            opex_lambda$runLinkRequest$105(changeEmail);
            return;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        int indexOf = password.login_email_pattern.indexOf(42);
        int lastIndexOf = password.login_email_pattern.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            TextStyleSpan.TextStyleRun textStyleRun = new TextStyleSpan.TextStyleRun();
            textStyleRun.flags |= 256;
            textStyleRun.start = indexOf;
            int i = lastIndexOf + 1;
            textStyleRun.end = i;
            valueOf.setSpan(new TextStyleSpan(textStyleRun), indexOf, i, 0);
        }
        of4.r(R.string.Cancel, new AlertDialog.Builder(this).setTitle(valueOf).setMessage(LocaleController.getString(R.string.EmailLoginChangeMessage)).setPositiveButton(LocaleController.getString(R.string.ChangeEmail), new x01(this, changeEmail, (byte) 28)), null);
    }

        public /* synthetic */ void opex_lambda$processBoostDialog$129(org.telegram.messenger.browser.Browser.Progress r7, java.lang.Long r8, TLGen_premium_BoostsStatus r9, org.telegram.ui.Cells.ChatMessageCell r10, java.lang.Runnable r11, org.telegram.messenger.ChannelBoostsController.CanApplyBoost r12) {
        /*
            r6 = this;
            if (r7 == 0) goto L5
            r7.end()
        L5:
            org.telegram.ui.ActionBar.BaseFragment r1 = getLastFragmentIncludeMainTabs()
            if (r1 == 0) goto L7f
            org.telegram.ui.ActionBar.Theme$ResourcesProvider r7 = r1.getResourceProvider()
            org.telegram.ui.Stories.StoryViewer r0 = r1.getLastStoryViewer()
            if (r0 == 0) goto L27
            org.telegram.ui.Stories.StoryViewer r0 = r1.getLastStoryViewer()
            boolean r0 = r0.isFullyVisible()
            if (r0 == 0) goto L27
            org.telegram.ui.Stories.StoryViewer r7 = r1.getLastStoryViewer()
            org.telegram.ui.ActionBar.Theme$ResourcesProvider r7 = r7.getResourceProvider()
        L27:
            r5 = r7
            org.telegram.ui.Components.Premium.LimitReachedBottomSheet r0 = new org.telegram.ui.Components.Premium.LimitReachedBottomSheet
            r3 = 19
            int r4 = r6.currentAccount
            r2 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r0.setCanApplyBoost(r12)
            boolean r6 = r1 instanceof org.telegram.ui.ChatActivity
            r7 = 1
            r12 = 0
            if (r6 == 0) goto L4b
            r6 = r1
            org.telegram.ui.ChatActivity r6 = (org.telegram.ui.ChatActivity) r6
            long r2 = r6.getDialogId()
            long r4 = r8.longValue()
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L62
            goto L63
        L4b:
            boolean r6 = r1 instanceof org.telegram.ui.DialogsActivity
            if (r6 == 0) goto L64
            r6 = r1
            org.telegram.ui.DialogsActivity r6 = (org.telegram.ui.DialogsActivity) r6
            org.telegram.ui.RightSlidingDialogContainer r6 = r6.rightSlidingDialogContainer
            if (r6 == 0) goto L62
            long r2 = r6.getCurrentFragmetDialogId()
            long r4 = r8.longValue()
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L63
        L62:
            r7 = r12
        L63:
            r12 = r7
        L64:
            r0.setBoostsStats(r9, r12)
            long r6 = r8.longValue()
            r0.setDialogId(r6)
            r0.setChatMessageCell(r10)
            r1.showDialog(r0)
            if (r11 == 0) goto L7f
            r11.run()     // Catch: java.lang.Exception -> L7a
            return
        L7a:
            r0 = move-exception
            r6 = r0
            org.telegram.messenger.FileLog.e(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.LaunchActivity.lambda$processBoostDialog$129(org.telegram.messenger.browser.Browser$Progress, java.lang.Long, org.telegram.tgnet.tl.TL_stories$TL_premium_boostsStatus, org.telegram.ui.Cells.ChatMessageCell, java.lang.Runnable, org.telegram.messenger.ChannelBoostsController$CanApplyBoost):void");
    }

        public /* synthetic */ void opex_lambda$didReceivedNotification$172(Bulletin bulletin) {
        if (this.finished || !isResumed) {
            return;
        }
        bulletin.show();
    }

        public /* synthetic */ void opex_lambda$processAttachedMenuBotFromShortcut$127(TLGen_User user, Utilities.Callback callback) {
        MessagesController.getInstance(this.currentAccount).putUser(user, true);
        callback.run(user);
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$99(Runnable runnable, TLRPC.TL_error tL_error) {
        try {
            runnable.run();
            if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                AlertsCreator.showUpdateAppAlert(this, LocaleController.getString(R.string.UpdateAppAlert), true);
                return;
            }
            showAlertDialog(AlertsCreator.createSimpleAlert(this, LocaleController.getString(R.string.ErrorOccurred) + "\n" + tL_error.text));
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

        public /* synthetic */ void opex_lambda$didReceivedNotification$166(Theme.ThemeInfo themeInfo, File file) {
        themeInfo.createBackground(file, themeInfo.pathToWallpaper);
        AndroidUtilities.runOnUIThread(new vy1(this, (byte) 12));
    }

        public /* synthetic */ void opex_lambda$didReceivedNotification$163(TLObject tLObject, Theme.ThemeInfo themeInfo) {
        if (!(tLObject instanceof TLGen_WallPaper_wallPaper)) {
            onThemeLoadFinish();
            return;
        }
        TLGen_WallPaper_wallPaper tL_wallPaper = (TLGen_WallPaper_wallPaper) tLObject;
        this.loadingThemeInfo = themeInfo;
        this.loadingThemeWallpaperName = FileLoader.getAttachFileName(tL_wallPaper.document);
        this.loadingThemeWallpaper = tL_wallPaper;
        FileLoader.getInstance(themeInfo.account).loadFile(tL_wallPaper.document, tL_wallPaper, 1, 1);
    }

        public /* synthetic */ void opex_lambda$runLinkRequest$101(Runnable runnable, TLObject tLObject) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (tLObject instanceof TLGen_help_DeepLinkInfo_deepLinkInfo) {
            TLGen_help_DeepLinkInfo_deepLinkInfo tL_help_deepLinkInfo = (TLGen_help_DeepLinkInfo_deepLinkInfo) tLObject;
            AlertsCreator.showUpdateAppAlert(this, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
        }
    }

        public /* synthetic */ void opex_lambda$openStories$187(int[] iArr, long[] jArr) {
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0) {
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.storiesUpdated, new Object[0]);
            openStories(jArr, false);
        }
    }


public static void M(java.lang.Runnable p0) {
        org.telegram.ui.LaunchActivity.opex_lambda$runLinkRequest$85(p0);
    }


public static void W(android.view.View p0) {
        org.telegram.ui.LaunchActivity.opex_lambda$onCreate$2(p0);
    }


public static void L0(org.telegram.ui.LaunchActivity p0, int p1, org.telegram.ui.ActionBar.AlertDialog p2, int p3) {
        p0.opex_lambda$didReceivedNotification$154(p1, p2, p3);
    }


    public void removeOnUserLeaveHintListener(Runnable runnable) {
        this.onUserLeaveHintListeners.remove(runnable);
    }


public static void v1(org.telegram.ui.LaunchActivity p0, org.telegram.ui.LoginActivity p1, org.telegram.ui.ActionBar.AlertDialog p2, int p3) {
        p0.opex_lambda$openEmailSettings$29(p1, p2, p3);
    }


public static void D(java.lang.Runnable p0) {
        org.telegram.ui.LaunchActivity.opex_lambda$runLinkRequest$60(p0);
    }


    public void addOnUserLeaveHintListener(Runnable runnable) {
        this.onUserLeaveHintListeners.add(runnable);
    }


    public /* synthetic */ void opex_lambda$runLinkRequest$107(Runnable runnable, TLGen_WallPaper_wallPaper tL_wallPaper, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new o20((Object) this, (Object) runnable, tLObject, (TLObject) tL_wallPaper, tL_error, (byte) 24));
    }


public static void P0(org.telegram.ui.LaunchActivity p0, org.telegram.ui.ActionBar.BaseFragment p1, int p2, TLGen_User p3, TLGen_messages_BotApp p4, java.util.concurrent.atomic.AtomicBoolean p5, java.lang.String p6, boolean p7, boolean p8, boolean p9, boolean p10) {
        p0.opex_lambda$processWebAppBot$122(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$154(int i, AlertDialog alertDialog, int i2) {
        if (this.mainFragmentsStack.isEmpty()) {
            return;
        }
        MessagesController.getInstance(i).openByUserName("spambot", (BaseFragment) w80.i(1, this.mainFragmentsStack), 1);
    }


    public /* synthetic */ void opex_lambda$handleIntent$14(TLMethod_messages_requestUrlAuth tL_messages_requestUrlAuth, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new o20(str, tLObject, tL_error, tL_messages_requestUrlAuth, this));
    }


    public /* synthetic */ void opex_lambda$openEmailSettings$29(LoginActivity loginActivity, AlertDialog alertDialog, int i) {
        opex_lambda$runLinkRequest$105(loginActivity);
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$60(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }


    public /* synthetic */ void opex_lambda$runLinkRequest$110(AlertDialog alertDialog, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new o20((NotificationCenter.NotificationCenterDelegate) this, tLObject, (Object) alertDialog, (Object) runnable, tL_error, (byte) 27));
    }


    public static /* synthetic */ void opex_lambda$onCreate$2(View view) {
        int measuredHeight = view.getMeasuredHeight();
        w80.p(AndroidUtilities.displaySize.y, rq5.r(measuredHeight, "height = ", " displayHeight = "));
        int i = (measuredHeight - AndroidUtilities.navigationBarHeight) - AndroidUtilities.statusBarHeight;
        if (i <= AndroidUtilities.dp(100.0f) || i >= AndroidUtilities.displaySize.y) {
            return;
        }
        int dp = AndroidUtilities.dp(100.0f) + i;
        Point point = AndroidUtilities.displaySize;
        if (dp > point.y) {
            point.y = i;
            if (BuildVars.LOGS_ENABLED) {
                w80.p(AndroidUtilities.displaySize.y, new StringBuilder("fix display size y to "));
            }
        }
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$85(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }


    public /* synthetic */ void opex_lambda$processWebAppBot$122(BaseFragment baseFragment, int i, TLGen_User user, TLGen_messages_BotApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (baseFragment == null || !isActive || isFinishing() || isDestroyed()) {
            return;
        }
        long j = user.id;
        WebViewRequestProps of = WebViewRequestProps.of(i, j, j, null, null, 3, 0, 0L, false, tL_messages_botApp.app, atomicBoolean.get(), str, user, 0, z, z2);
        if (getBottomSheetTabs() == null || getBottomSheetTabs().tryReopenTab(of) == null) {
            SharedPrefsHelper.setWebViewConfirmShown(this.currentAccount, user.id, true);
            BotWebViewSheet botWebViewSheet = new BotWebViewSheet(this, baseFragment.getResourceProvider());
            botWebViewSheet.setWasOpenedByLinkIntent(z3);
            botWebViewSheet.setDefaultFullsize(!z);
            if (z2) {
                botWebViewSheet.setFullscreen(true, false);
            }
            botWebViewSheet.setNeedsContext(false);
            botWebViewSheet.setParentActivity(this);
            botWebViewSheet.requestWebView(baseFragment, of);
            botWebViewSheet.show();
            if (tL_messages_botApp.inactive || z4) {
                botWebViewSheet.showJustAddedBulletin();
            }
        }
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$165() {
        if (this.loadingTheme == null) {
            return;
        }
        File file = new File(ApplicationLoader.getFilesDirFixed(), x93.i(this.loadingTheme.id, ".attheme", new StringBuilder("remote")));
        TLRPC.TL_theme tL_theme = this.loadingTheme;
        Theme.ThemeInfo applyThemeFile = Theme.applyThemeFile(file, tL_theme.title, tL_theme, true);
        if (applyThemeFile != null) {
            opex_lambda$runLinkRequest$105(new ThemePreviewActivity(applyThemeFile, true, 0, false, false));
        }
        onThemeLoadFinish();
    }


    public /* synthetic */ void opex_lambda$onConfigurationChanged$153() {
        AndroidUtilities.applyPendingOrientationUnlock(this);
    }


    public /* synthetic */ void opex_lambda$openEmailSettings$28() {
        Bulletin.LottieLayout lottieLayout = new Bulletin.LottieLayout(this, null);
        lottieLayout.setAnimation(R.raw.email_check_inbox, new String[0]);
        lottieLayout.textView.setText(LocaleController.getString(R.string.YourLoginEmailChangedSuccess));
        BaseFragment lastFragment = getLastFragment();
        if (lastFragment != null) {
            Bulletin.make(lastFragment, lottieLayout, 1500).show();
            try {
                lastFragment.fragmentView.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }


    public /* synthetic */ void opex_lambda$handleIntent$18() {
        if (this.actionBarLayout.getFragmentStack().isEmpty()) {
            return;
        }
        this.actionBarLayout.getFragmentStack().get(0).showDialog(new StickersAlert(this, this.importingStickersSoftware, this.importingStickers, this.importingStickersEmoji, null));
    }


    public /* synthetic */ void opex_lambda$processAttachedMenuBotFromShortcut$128(long j, Utilities.Callback callback) {
        AndroidUtilities.runOnUIThread(new wr2(this, MessagesStorage.getInstance(this.currentAccount).getUser(j), callback, (byte) 5));
    }


    public /* synthetic */ void opex_lambda$onActivityResult$150() {
        GroupCallPip.clearForce();
        GroupCallPip.updateVisibility(this);
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$162() {
        if (this.isNavigationBarColorFrozen) {
            this.isNavigationBarColorFrozen = false;
            checkSystemBarColors(false, true);
        }
    }


    public /* synthetic */ void opex_lambda$processAttachMenuBot$137(int i, String str, String str2, TLGen_User user, String str3, long j, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new j10(this, tLObject, i, str, str2, user, str3, j));
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$168() {
        this.tlErrorAlertDialog = null;
    }


    public /* synthetic */ void opex_lambda$updateCurrentConnectionState$183() {
        BaseFragment baseFragment;
        if (AndroidUtilities.isTablet()) {
            if (!this.layerFragmentsStack.isEmpty()) {
                baseFragment = (BaseFragment) w80.i(1, this.layerFragmentsStack);
            }
            baseFragment = null;
        } else {
            if (!this.mainFragmentsStack.isEmpty()) {
                baseFragment = (BaseFragment) w80.i(1, this.mainFragmentsStack);
            }
            baseFragment = null;
        }
        if ((baseFragment instanceof ProxyListActivity) || (baseFragment instanceof ProxySettingsActivity)) {
            return;
        }
        opex_lambda$runLinkRequest$105(new ProxyListActivity());
    }


    public /* synthetic */ void opex_lambda$checkFreeDiscSpace$174() {
        if (this.checkFreeDiscSpaceShown) {
            return;
        }
        try {
            Dialog createFreeSpaceDialog = AlertsCreator.createFreeSpaceDialog(this);
            createFreeSpaceDialog.setOnDismissListener(new ns2(this, (byte) 0));
            this.checkFreeDiscSpaceShown = true;
            createFreeSpaceDialog.show();
        } catch (Throwable unused) {
        }
    }


    public /* synthetic */ void opex_lambda$onCreate$1() {
        checkSystemBarColors(true, false);
        if (getLastFragment() == null || getLastFragment().getLastStoryViewer() == null) {
            return;
        }
        getLastFragment().getLastStoryViewer().updatePlayingMode();
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$170() {
        this.memoryLeakErrorAlertDialog = null;
    }


    public /* synthetic */ void opex_lambda$onPowerSaver$149() {
        opex_lambda$runLinkRequest$105(new LiteModeSettingsActivity());
    }


    public /* synthetic */ void opex_lambda$runLinkRequest$89(Long l, long j) {
        BaseFragment safeLastFragment = getSafeLastFragment();
        if (safeLastFragment != null) {
            ChatActivity of = ChatActivity.of(l.longValue());
            safeLastFragment.presentFragment(of);
            TLGen_Chat chat = MessagesController.getInstance(this.currentAccount).getChat(Long.valueOf(-l.longValue()));
            if (chat != null) {
                AndroidUtilities.runOnUIThread(new ys2(of, j, chat, (byte) 0), 250L);
            }
        }
    }


public static void r(org.telegram.ui.LaunchActivity p0, org.telegram.ui.ActionBar.AlertDialog p1, android.content.DialogInterface p2) {
        p0.opex_lambda$showAlertDialog$146(p1, p2);
    }


    public /* synthetic */ void opex_lambda$showAlertDialog$146(AlertDialog alertDialog, DialogInterface dialogInterface) {
        if (alertDialog != null) {
            if (alertDialog == this.localeDialog) {
                ActionBarLayout actionBarLayout = this.actionBarLayout;
                BaseFragment lastFragment = actionBarLayout == null ? null : actionBarLayout.getLastFragment();
                try {
                    String str = LocaleController.getInstance().getCurrentLocaleInfo().shortName;
                    if (lastFragment != null) {
                        BulletinFactory.of(lastFragment).createSimpleBulletin(R.raw.msg_translate, getStringForLanguageAlert(str.equals("en") ? this.englishLocaleStrings : this.systemLocaleStrings, "ChangeLanguageLater", R.string.ChangeLanguageLater)).setDuration(5000).show();
                    } else {
                        BulletinFactory.of(Bulletin.BulletinWindow.make(this), null).createSimpleBulletin(R.raw.msg_translate, getStringForLanguageAlert(str.equals("en") ? this.englishLocaleStrings : this.systemLocaleStrings, "ChangeLanguageLater", R.string.ChangeLanguageLater)).setDuration(5000).show();
                    }
                } catch (Exception e) {
                    FileLog.e(e);
                }
                this.localeDialog = null;
            } else if (alertDialog == this.proxyErrorDialog) {
                MessagesController.getGlobalMainSettings();
                SharedPreferences.Editor edit = MessagesController.getGlobalMainSettings().edit();
                edit.putBoolean("proxy_enabled", false);
                edit.commit();
                ConnectionsManager.setProxySettings(false, null);
                NotificationCenter.getGlobalInstance().opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.proxySettingsChanged, new Object[0]);
                this.proxyErrorDialog = null;
            }
        }
        this.visibleDialogs.remove(alertDialog);
    }


public static void s(org.telegram.ui.LaunchActivity p0, android.view.View p1) {
        p0.opex_lambda$showLanguageAlertInternal$177(p1);
    }


public static void k2(org.telegram.ui.LaunchActivity p0, org.telegram.ui.ActionBar.BaseFragment p1, boolean p2) {
        p0.opex_lambda$handleIntent$21(p1, p2);
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$70(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new dt2((byte) 1, i, tLObject));
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$119(int i, int[] iArr, Runnable runnable, DialogInterface dialogInterface) {
        ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
        if (runnable != null) {
            runnable.run();
        }
    }


public static void A(android.view.View p0) {
        org.telegram.ui.LaunchActivity.opex_lambda$setupActionBarLayout$4(p0);
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$73(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new dt2((byte) 0, i, tLObject));
    }


    public /* synthetic */ void opex_lambda$showLanguageAlertInternal$177(View view) {
        this.localeDialog = null;
        opex_lambda$runLinkRequest$105(new LanguageSelectActivity());
        int i = 0;
        while (true) {
            int size = this.visibleDialogs.size();
            ArrayList<Dialog> arrayList = this.visibleDialogs;
            if (i >= size) {
                arrayList.clear();
                return;
            } else {
                if (arrayList.get(i).isShowing()) {
                    this.visibleDialogs.get(i).dismiss();
                }
                i++;
            }
        }
    }


    public /* synthetic */ void opex_lambda$handleIntent$21(BaseFragment baseFragment, boolean z) {
        presentFragment(baseFragment, z, false);
    }


    public static /* synthetic */ void opex_lambda$setupActionBarLayout$4(View view) {
    }


public static void v2(java.util.HashMap p0, int p1, org.telegram.tgnet.TLRPC.MessageMedia p2, int p3, boolean p4, int p5, long p6) {
        org.telegram.ui.LaunchActivity.opex_lambda$didReceivedNotification$156(p0, p1, p2, p3, p4, p5, p6);
    }


public static void n(int[] p0, long p1, org.telegram.tgnet.TLRPC.MessageMedia p2, int p3, boolean p4, int p5, long p6) {
        org.telegram.ui.LaunchActivity.opex_lambda$handleIntent$16(p0, p1, p2, p3, p4, p5, p6);
    }


    public static /* synthetic */ void opex_lambda$didReceivedNotification$156(HashMap hashMap, int i, TLRPC.MessageMedia messageMedia, int i2, boolean z, int i3, long j) {
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            MessageObject messageObject = (MessageObject) ((Map.Entry) it.next()).getValue();
            SendMessagesHelper.getInstance(i).sendMessage(SendMessagesHelper.SendMessageParams.of(messageMedia, messageObject.getDialogId(), messageObject, (MessageObject) null, (TLRPC.ReplyMarkup) null, (HashMap<String, String>) null, z, i3, 0));
        }
    }


    public static /* synthetic */ void opex_lambda$handleIntent$16(int[] iArr, long j, TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j2) {
        SendMessagesHelper.getInstance(iArr[0]).sendMessage(SendMessagesHelper.SendMessageParams.of(messageMedia, j, (MessageObject) null, (MessageObject) null, (TLRPC.ReplyMarkup) null, (HashMap<String, String>) null, z, i2, 0));
    }


public static void g0(org.telegram.ui.LaunchActivity p0, org.telegram.messenger.browser.Browser.Progress p1, boolean p2, org.telegram.messenger.BetaUpdate p3) {
        p0.opex_lambda$checkAppUpdate$140(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$checkAppUpdate$140(Browser.Progress progress, boolean z, BetaUpdate betaUpdate) {
        BaseFragment lastFragment;
        BetaUpdate update = ApplicationLoader.applicationLoaderInstance.getUpdate();
        if (progress != null) {
            progress.end();
            if (update == null && (lastFragment = getLastFragment()) != null) {
                x93.t(R.string.YourVersionIsLatest, BulletinFactory.of(lastFragment), R.raw.chats_infotip);
            }
        }
        if (update == null || ApplicationLoader.applicationLoaderInstance.isDownloadingUpdate()) {
            return;
        }
        if (z || betaUpdate == null || update.higherThan(betaUpdate)) {
            ApplicationLoader.applicationLoaderInstance.showCustomUpdateAppPopup(this, update, this.currentAccount);
        }
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$72(TLObject tLObject, int i) {
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            MediaDataController.getInstance(i).loadAttachMenuBots(false, true, null);
        }
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$169(DialogInterface dialogInterface) {
        AndroidUtilities.runOnUIThread(new vy1(this, (byte) 11), 30000L);
    }


    public /* synthetic */ void opex_lambda$didReceivedNotification$171(DialogInterface dialogInterface) {
        AndroidUtilities.runOnUIThread(new vy1(this, (byte) 1), 30000L);
    }


    public static /* synthetic */ void opex_lambda$runLinkRequest$69(TLObject tLObject, int i) {
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            MediaDataController.getInstance(i).loadAttachMenuBots(false, true, null);
        }
    }


    public /* synthetic */ void opex_lambda$handleIntent$12(AlertDialog alertDialog, String str, Bundle bundle, TLMethod_account_sendConfirmPhoneCode sendconfirmphonecode, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new p20(bundle, str, tLObject, tL_error, sendconfirmphonecode, alertDialog, this));
    }


public static void B(android.os.Bundle p0, java.lang.String p1, org.telegram.tgnet.TLObject p2, org.telegram.tgnet.TLRPC.TL_error p3, TLMethod_account_sendConfirmPhoneCode p4, org.telegram.ui.ActionBar.AlertDialog p5, org.telegram.ui.LaunchActivity p6) {
        p6.opex_lambda$handleIntent$11(p5, p3, p1, p0, p2, p4);
    }


    public /* synthetic */ void opex_lambda$checkFreeDiscSpace$173(DialogInterface dialogInterface) {
        this.checkFreeDiscSpaceShown = false;
    }


    public /* synthetic */ void opex_lambda$handleIntent$11(AlertDialog alertDialog, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode sendconfirmphonecode) {
        alertDialog.dismiss();
        if (tL_error == null) {
            opex_lambda$runLinkRequest$105(new LoginActivity().cancelAccountDeletion(str, bundle, (TLGen_auth_SentCode_sentCode) tLObject));
        } else {
            AlertsCreator.processError(this.currentAccount, tL_error, getActionBarLayout().getLastFragment(), sendconfirmphonecode, new Object[0]);
        }
    }

    public /* synthetic */ void opex_lambda$handleIntent$17(int[] intentAccount, LocationController.SharingLocationInfo info) {
        MessageObject messageObject = info.messageObject;
        intentAccount[0] = messageObject.currentAccount;
        switchToAccount(intentAccount[0], true);

        LocationActivity locationActivity = new LocationActivity(2);
        locationActivity.setMessageObject(messageObject);
        final long dialogId = messageObject.getDialogId();
        locationActivity.setDelegate((location, live, notify, scheduleDate, payStars) ->
                SendMessagesHelper.getInstance(intentAccount[0]).sendMessage(
                        SendMessagesHelper.SendMessageParams.of(location, dialogId, null, null, null, null, notify, scheduleDate, 0)));
        presentFragment(locationActivity);
    }

    public static /* synthetic */ void opex_lambda$runLinkRequest$62(Runnable callback, PaymentFormActivity.InvoiceStatus status) {
        if (status == PaymentFormActivity.InvoiceStatus.PAID) {
            callback.run();
        }
    }

    public /* synthetic */ void opex_lambda$showLanguageAlertInternal$178(LocaleController.LocaleInfo[] selectedLanguage, AlertDialog dialog, int which) {
        LocaleController.getInstance().applyLanguage(selectedLanguage[0], true, false, currentAccount);
        rebuildAllFragments(true);
    }

    public static void Y(java.lang.Runnable p0, org.telegram.ui.PaymentFormActivity.InvoiceStatus p1) {
        org.telegram.ui.LaunchActivity.opex_lambda$runLinkRequest$62(p0, p1);
    }

    public static void c0(org.telegram.ui.LaunchActivity p0, int[] p1, org.telegram.messenger.LocationController.SharingLocationInfo p2) {
        p0.opex_lambda$handleIntent$17(p1, p2);
    }

    public static void N1(org.telegram.ui.LaunchActivity p0, org.telegram.messenger.LocaleController.LocaleInfo[] p1, org.telegram.ui.ActionBar.AlertDialog p2, int p3) {
        p0.opex_lambda$showLanguageAlertInternal$178(p1, p2, p3);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$runLinkRequest$88(BaseFragment baseFragment, long j, TLGen_Chat chat) {
        BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.stars_send, LocaleController.getString(R.string.StarsSubscriptionCompleted), AndroidUtilities.replaceTags(LocaleController.formatPluralString("StarsSubscriptionCompletedText", (int) j, new Object[]{chat.title}))).show(true);
    }


public static void y2(java.lang.Runnable p0, java.lang.String p1) {
        org.telegram.ui.LaunchActivity.opex_lambda$runLinkRequest$61(p0, p1);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$runLinkRequest$61(Runnable runnable, String str) {
        if (runnable == null || !"paid".equals(str)) {
            return;
        }
        runnable.run();
    }




    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void opex_lambda$runLinkRequest$97(Runnable runnable, TLObject tLObject, int i, TLGen_account_AuthorizationForm authorizationform, TLMethod_account_getAuthorizationForm getauthorizationform, String str, String str2, String str3) {
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (tLObject != null) {
            MessagesController.getInstance(i).putUsers(authorizationform.users, false);
            opex_lambda$runLinkRequest$105(new PassportActivity(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str, str2, str3, authorizationform, (TLGen_account_Password) tLObject));
        }
    }




    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void opex_lambda$runLinkRequest$111(TLObject tLObject, int[] iArr, int i, Runnable runnable, Integer num, Integer num2, Long l, Integer num3) {
        if (tLObject instanceof TLGen_messages_Chats_chats) {
            TLGen_messages_Chats_chats tL_messages_chats = (TLGen_messages_Chats_chats) tLObject;
            if (!((TLGen_messages_Chats) tL_messages_chats).chats.isEmpty()) {
                MessagesController.getInstance(this.currentAccount).putChats(((TLGen_messages_Chats) tL_messages_chats).chats, false);
                iArr[0] = runCommentRequest(i, runnable, num, num2, l, num3, (TLGen_Chat) ((TLGen_messages_Chats) tL_messages_chats).chats.get(0));
                return;
            }
        }
        try {
            runnable.run();
        } catch (Exception e) {
            FileLog.e(e);
        }
        showAlertDialog(AlertsCreator.createNoAccessAlert(this, LocaleController.getString(R.string.DialogNotAvailable), LocaleController.getString(R.string.LinkNotFound), (Theme.ResourcesProvider) null));
    }
}

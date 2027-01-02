package org.telegram.ui.Opexgram;
import org.telegram.messenger.NotificationCenter;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter.NotificationCenterDelegate;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.CalendarActivity;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Components.SenderSelectPopup;
import org.telegram.ui.Components.SimpleAvatarView;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.BotInvite;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.utils.proxy.ProxySettings;

public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l(TL_payments.connectedBotStarRef connectedbotstarref, BottomSheet bottomSheet, Theme.ResourcesProvider resourcesProvider, TLRPC.User user) {
        this.a = (byte) 13;
        this.b = connectedbotstarref;
        this.c = bottomSheet;
        this.e = resourcesProvider;
        this.d = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AIEditorAlert) this.b).opex_lambda$new$3((TL_aicompose.TL_aiComposeTone) this.c, (Context) this.d, (Theme.ResourcesProvider) this.e);
                break;
            case 1:
                AlertsCreator.opex_lambda$createScheduleDatePickerDialog$130((int[]) this.b, (int[]) this.c, (String[]) this.d, (TextView) this.e);
                break;
            case 2:
                AlertsCreator.opex_lambda$showAddBrowserException$24((AlertsCreator.ThemedCursorEditText) this.b, (Utilities.Callback) this.c, (AlertDialog[]) this.d, (View) this.e);
                break;
            case 3:
                AndroidUtilities.g((boolean[]) this.b, (ButtonSpan.TextViewButtons[]) this.c, (ProxySettings) this.d, (Activity) this.e);
                break;
            case 4:
                BoostRepository.opex_lambda$getGiveawayInfo$46((TLRPC.TL_error) this.b, (Utilities.Callback) this.c, (TLObject) this.d, (Utilities.Callback) this.e);
                break;
            case 5:
                BotInvite.b((ArrayList) this.c, (String) this.d, (TLObject) this.b, (TLRPC.TL_error) this.e);
                break;
            case 6:
                BotVerifySheet.b((ButtonWithCounterView) this.b, (TLObject) this.c, (BottomSheet) this.d, (Utilities.Callback) this.e);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                BusinessLinksController.m((BusinessLinksController) this.b, (TLObject) this.c, (TL_account.TL_businessChatLink) this.d, (Runnable) this.e);
                break;
            case 8:
                CalendarActivity calendarActivity = (CalendarActivity) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                CalendarActivity.i((Calendar) this.e, (TLObject) this.d, tL_error, calendarActivity);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                CameraController.opex_lambda$openRound$9((CameraSession) this.b, (Runnable) this.c, (SurfaceTexture) this.d, (Runnable) this.e);
                break;
            case 10:
                CameraController.opex_lambda$close$5((Runnable) this.b, (CameraSession) this.c, (CountDownLatch) this.d, (Runnable) this.e);
                break;
            case 11:
                ChangeUsernameActivity.n((ChangeUsernameActivity) this.b, (AlertDialog) this.c, (TLRPC.TL_error) this.d, (TL_account.updateUsername) this.e);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChannelAffiliateProgramsFragment.H((ChannelAffiliateProgramsFragment) this.b, (Context) this.d, (TLRPC.User) this.c, (TL_payments.connectedBotStarRef) this.e);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ChannelAffiliateProgramsFragment.M((TL_payments.connectedBotStarRef) this.b, (BottomSheet) this.c, (Theme.ResourcesProvider) this.e, (TLRPC.User) this.d);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ChatActivity.V1((ChatActivity) this.b, (BaseFragment) this.c, (MessageObject) this.d, (INavigationLayout) this.e);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ChatActivity.P7((ChatActivity) this.b, (Browser.Progress) this.c, (TLObject) this.d, (Utilities.Callback) this.e);
                break;
            case 16:
                ChatActivity.g4((ChatActivity) this.b, (MessageObject) this.c, (AlertDialog) this.d, (boolean[]) this.e);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ChatActivity chatActivity = (ChatActivity) this.b;
                ChatActivity.J3((MessagesStorage) this.e, (TLObject) this.c, (TLRPC.TL_error) this.d, chatActivity);
                break;
            case 18:
                ChatActivity.K1((long[]) this.b, (boolean[]) this.c, (ImageView) this.d, (ImageView) this.e);
                break;
            case 19:
                ChatActivity.Y6((ChatActivity) this.b, (TLRPC.TL_messageMediaWebPage) this.c, (TLRPC.TL_webPageAttributeStory) this.d, (Utilities.Callback2) this.e);
                break;
            case 20:
                ((ChatActivityEnterView) this.b).opex_lambda$createSenderSelectView$34((SimpleAvatarView) this.c, (int[]) this.d, (SenderSelectPopup.SenderView) this.e);
                break;
            case 21:
                ((ChatActivityEnterView) this.b).opex_lambda$voiceLiveSendPreview$81((Boolean) this.c, (Integer) this.d, (Integer) this.e);
                break;
            case 22:
                ((ChatAttachAlertPollLayout) this.b).opex_lambda$new$3((Context) this.d, (View) this.c, (Theme.ResourcesProvider) this.e);
                break;
            case 23:
                ChatAttachAlertRichLayout.y((ChatAttachAlertRichLayout) this.b, (BlockRow) this.c, (TL_iv.PageBlock) this.d, (ItemOptions) this.e);
                break;
            case 24:
                fo0 fo0Var = (fo0) this.b;
                eo0 eo0Var = (eo0) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (!fo0Var.f) {
                    eo0Var.a(tLObject, tL_error2);
                    break;
                }
                break;
            case 25:
                ChatLinkActivity.s((ChatLinkActivity) this.b, (AlertDialog[]) this.c, (TLRPC.Chat) this.d, (BaseFragment) this.e);
                break;
            case 26:
                ChatRightsEditActivity chatRightsEditActivity = (ChatRightsEditActivity) this.b;
                ChatRightsEditActivity.D((TLObject) this.d, (TLRPC.TL_error) this.c, chatRightsEditActivity, (TwoStepVerificationActivity) this.e);
                break;
            case 27:
                ChatUsersActivity.x((ChatUsersActivity) this.b, (TLObject) this.c, (TLRPC.User) this.d, (hs0) this.e);
                break;
            case 28:
                DialogsAdapter.g((DialogsAdapter) this.b, (oj1) this.c, (Runnable) this.d, (ArrayList) this.e);
                break;
            default:
                DialogsAdapter.b((DialogsAdapter) this.b, (Runnable) this.c, (ArrayList) this.d, (pj1) this.e);
                break;
        }
    }

    public /* synthetic */ l(NotificationCenter.NotificationCenterDelegate notificationCenter$NotificationCenterDelegate, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = notificationCenter$NotificationCenterDelegate;
        this.d = context;
        this.c = obj;
        this.e = obj2;
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}

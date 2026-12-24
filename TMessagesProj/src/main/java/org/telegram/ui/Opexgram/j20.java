package org.telegram.ui.Opexgram;

import android.os.Bundle;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.ui.web.BotWebViewContainer;

/* loaded from: classes3.dex */
public final /* synthetic */ class j20 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j20(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                BotVerifySheet.lambda$openSheet$4((ButtonWithCounterView) obj3, (BottomSheet) obj2, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 1:
                ((BotWebViewContainer) obj3).lambda$onEventReceived$14((String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, tL_error);
                break;
            case 2:
                ((BotWebViewContainer) obj3).lambda$onEventReceived$16((String[]) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case 3:
                ((BusinessLinksController) obj3).lambda$editLink$12((TL_account.TL_businessChatLink) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 4:
                ((ChangeUsernameActivity) obj3).lambda$checkUserName$4((String) obj2, (TL_account.checkUsername) obj, tLObject, tL_error);
                break;
            case 5:
                ((ChangeUsernameActivity) obj3).lambda$saveName$10((AlertDialog) obj2, (TL_account.updateUsername) obj, tLObject, tL_error);
                break;
            case 6:
                ((ChannelCreateActivity) obj3).lambda$checkUserName$23((String) obj2, (TLRPC.TL_channels_checkUsername) obj, tLObject, tL_error);
                break;
            case 7:
                ((ChatActivity) obj3).lambda$didPressPhoneNumber$512((Browser.Progress) obj2, (q20) obj, tLObject, tL_error);
                break;
            case 8:
                ((ChatActivity) obj3).lambda$processSelectedOption$389((AlertDialog[]) obj2, (TLRPC.TL_messages_editMessage) obj, tLObject, tL_error);
                break;
            case 9:
                ((ChatActivity) obj3).lambda$createMenu$312((l) obj2, (long[]) obj, tLObject, tL_error);
                break;
            case 10:
                ((ChatEditTypeActivity) obj3).lambda$checkUserName$23((String) obj2, (TLRPC.TL_channels_checkUsername) obj, tLObject, tL_error);
                break;
            case 11:
                ((ChatbotSheet) obj3).lambda$new$6((TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, tLObject, tL_error);
                break;
            case 12:
                ((ContentPreviewViewer) obj3).lambda$getMyStickersRemote$17((List) obj2, (TLRPC.TL_messages_getMyStickers) obj, tLObject, tL_error);
                break;
            case 13:
                ((DialogsActivity) obj3).lambda$updateDialogsHint$51((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tLObject, tL_error);
                break;
            case 14:
                ((DialogsActivity) obj3).lambda$showItemOptions$182((TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, tLObject, tL_error);
                break;
            case 15:
                ((FolderBottomSheet) obj3).lambda$onJoinButtonClicked$7((BaseFragment) obj2, (ArrayList) obj, tLObject, tL_error);
                break;
            case 16:
                ((GiftRecipientSheet) obj3).lambda$openBirthdaySetup$13((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tLObject, tL_error);
                break;
            case 17:
                ((GroupCallActivity) obj3).lambda$new$45((TLRPC.Chat) obj2, (TLRPC.InputPeer) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((GroupCallActivity) obj3).lambda$openShareConferenceLink$81((AlertDialog) obj2, (TL_phone.exportGroupCallInvite) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                GroupCallActivity.lambda$new$20((ArrayList) obj3, (ArrayList) obj2, (o20) obj, tLObject, tL_error);
                break;
            case 20:
                ((LaunchActivity) obj3).lambda$handleIntent$14((TLRPC.TL_messages_requestUrlAuth) obj2, (String) obj, tLObject, tL_error);
                break;
            case 21:
                ((LaunchActivity) obj3).lambda$runLinkRequest$107((ct2) obj2, (TLRPC.TL_wallPaper) obj, tLObject, tL_error);
                break;
            case 22:
                ((LaunchActivity) obj3).lambda$runLinkRequest$110((AlertDialog) obj2, (ct2) obj, tLObject, tL_error);
                break;
            case 23:
                ((LinkManager) obj3).lambda$handleInvoiceSlug$17((TLRPC.TL_inputInvoiceSlug) obj2, (String) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((LocationActivity) obj3).lambda$createView$11((AlertDialog[]) obj2, (TLRPC.TL_messageMediaVenue) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((LoginActivity.LoginActivityEmailCodeView) obj3).lambda$new$10((Bundle) obj2, (TLRPC.TL_auth_resendCode) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((LoginActivity.LoginActivitySetupEmail) obj3).lambda$onNextPressed$6((Bundle) obj2, (TL_account.verifyEmail) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((LoginActivity.LoginActivitySetupEmail) obj3).lambda$onNextPressed$8((Bundle) obj2, (TL_account.sendVerifyEmailCode) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((LoginActivity.LoginPayView) obj3).lambda$setParams$11((TLRPC.TL_inputInvoicePremiumAuthCode) obj2, (TLRPC.TL_inputStorePaymentAuthCode) obj, tLObject, tL_error);
                break;
            default:
                ((MediaDataController) obj3).lambda$addRecentSticker$21(obj2, (TLRPC.TL_messages_faveSticker) obj, tLObject, tL_error);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.util.Pair;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_saveGif;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionIntroActivity;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.GroupVoipInviteAlert;
import org.telegram.ui.Components.LinkActionView;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PostSuggestionsEditActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

public final /* synthetic */ class a02 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a02(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                FolderBottomSheet.o0((FolderBottomSheet) obj2, (Pair) obj, tLObject, tL_error);
                break;
            case 1:
                GiftRecipientSheet.o0((GiftRecipientSheet) obj2, (String) obj, tLObject, tL_error);
                break;
            case 2:
                GroupVoipInviteAlert.o0(tLObject, (TLRPC.TL_channels_getParticipants) obj, tL_error, (GroupVoipInviteAlert) obj2);
                break;
            case 3:
                IntroActivity.g((IntroActivity) obj2, (String) obj, tLObject, tL_error);
                break;
            case 4:
                LaunchActivity.l2((AlertDialog) obj2, tLObject, (ActionIntroActivity) obj, tL_error);
                break;
            case 5:
                LaunchActivity.p2((LaunchActivity) obj2, (Theme.ThemeInfo) obj, tLObject, tL_error);
                break;
            case 6:
                LinkActionView.l(tLObject, (TLRPC.TL_chatInviteExported) obj, tL_error, (LinkActionView) obj2);
                break;
            case 7:
                LinkManager.C((LinkManager) obj2, (String) obj, tLObject, tL_error);
                break;
            case 8:
                LoginActivity.z((LoginActivity) obj2, (Bundle) obj, tLObject, tL_error);
                break;
            case 9:
                LoginActivity.LoginActivityRecoverView.i((String) obj, tLObject, tL_error, (LoginActivity.LoginActivityRecoverView) obj2);
                break;
            case 10:
                LoginActivity.LoginActivitySmsView.I((LoginActivity.LoginActivitySmsView) obj2, (TL_account.confirmPhone) obj, tLObject, tL_error);
                break;
            case 11:
                LoginActivity.PhoneView.G((String) obj, tLObject, tL_error, (LoginActivity.PhoneView) obj2);
                break;
            case 12:
                ((LoginActivity.PhoneView) obj2).opex_lambda$new$14((HashMap) obj, tLObject, tL_error);
                break;
            case 13:
                MediaDataController.h0((MediaDataController) obj2, (TLRPC.TL_messages_saveGif) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((MediaDataController) obj2).opex_lambda$saveToRingtones$206((TLRPC.Document) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((MediaDataController) obj2).opex_lambda$loadAttachMenuBots$4((Runnable) obj, tLObject, tL_error);
                break;
            case 16:
                MentionsAdapter.c((MentionsAdapter) obj2, (String) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((MessagesController) obj2).opex_lambda$requestIsUserContactBlocked$519((ArrayList) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) obj2).opex_lambda$changeChatTitle$334((Runnable) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                NewContactBottomSheet.p0((NewContactBottomSheet) obj2, (k72) obj, tLObject, tL_error);
                break;
            case 20:
                NewsActivity.R((NewsActivity) obj2, (TL_feed.TL_feed_setInterestCategories) obj, tLObject, tL_error);
                break;
            case 21:
                AndroidUtilities.runOnUIThread(new b04(obj2, (Object) tL_error, obj, (byte) 18));
                break;
            case 22:
                AndroidUtilities.runOnUIThread(new oh4((om4) obj2, (String) obj, tLObject, tL_error, (byte) 2));
                break;
            case 23:
                PassportActivity.PhoneConfirmationView.h((PassportActivity.PhoneConfirmationView) obj2, (TL_account.verifyPhone) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PaymentFormActivity.j0((PaymentFormActivity) obj2, (TLObject) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PaymentFormActivity.B0((PaymentFormActivity) obj2, (TLRPC.TL_payments_sendPaymentForm) obj, tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                PaymentFormActivity.w0(tLObject, tL_error, (TL_account.getTmpPassword) obj, (PaymentFormActivity) obj2);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PostSuggestionsEditActivity.k(tLObject, tL_error, (TL_stars.updatePaidMessagesPrice) obj, (PostSuggestionsEditActivity) obj2);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PrivacyControlActivity.w(tLObject, tL_error, (PrivacyControlActivity) obj2, (boolean[]) obj);
                break;
            default:
                PrivacySettingsActivity.h((PrivacySettingsActivity) obj2, (TextCheckCell) obj, tLObject, tL_error);
                break;
        }
    }
}

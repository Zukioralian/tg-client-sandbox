package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Adapters.LocationActivityAdapter;
import org.telegram.ui.Cells.GroupCallUserCell;
import org.telegram.ui.Cells.InviteUserCell;
import org.telegram.ui.Cells.ManageChatUserCell;
import org.telegram.ui.Components.CheckBox2;
import org.telegram.ui.Components.GigagroupConvertAlert;
import org.telegram.ui.Components.GroupCallPip;
import org.telegram.ui.Components.GroupCallPipAlertView;
import org.telegram.ui.Components.GroupCallRecordAlert;
import org.telegram.ui.Components.GuardBotReplaceSheet;
import org.telegram.ui.Components.HashtagActivity;
import org.telegram.ui.Components.ImportingAlert;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.Components.JoinCallByUrlAlert;
import org.telegram.ui.Components.JoinGroupAlert;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.GroupCallSheet;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.InviteContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkEditActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MessageStatisticActivity;
import org.telegram.ui.NewsSettingsActivity;
import org.telegram.ui.Stars.MessageSuggestionOfferSheet;
import org.telegram.ui.Stories.LiveCommentsView;

public final /* synthetic */ class o72 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((GigagroupConvertAlert) obj).opex_lambda$new$2(view);
                break;
            case 1:
                GroupCallMiniTextureView.b((GroupCallMiniTextureView) obj, view);
                break;
            case 2:
                ((GroupCallPip) obj).opex_lambda$new$1(view);
                break;
            case 3:
                ((GroupCallPipAlertView) obj).opex_lambda$new$0(view);
                break;
            case 4:
                ((GroupCallRecordAlert) obj).opex_lambda$new$0(view);
                break;
            case 5:
                GroupCallSheet.g((CheckBox2) obj, view);
                break;
            case 6:
                GroupCallUserCell.c((GroupCallUserCell) obj, view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                GroupCreateActivity.GroupCreateAdapter.e((GroupCreateActivity.GroupCreateAdapter) obj, view);
                break;
            case 8:
                ((GuardBotReplaceSheet) obj).opex_lambda$new$1(view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((HashtagActivity) obj).opex_lambda$createView$0(view);
                break;
            case 10:
                ((ImportingAlert) obj).opex_lambda$new$1(view);
                break;
            case 11:
                InviteContactsActivity.e((InviteContactsActivity) obj, view);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                InviteUserCell.a((InviteUserCell) obj, view);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((JoinCallAlert) obj).opex_lambda$new$8(view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((JoinCallByUrlAlert) obj).opex_lambda$new$0(view);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((JoinGroupAlert) obj).opex_lambda$new$0(view);
                break;
            case 16:
                LaunchActivity.s((LaunchActivity) obj, view);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                LinkEditActivity.g((LinkEditActivity) obj, view);
                break;
            case 18:
                LiveCommentsView.u((LiveCommentsView) obj, view);
                break;
            case 19:
                LocationActivityAdapter.e((LocationActivityAdapter) obj, view);
                break;
            case 20:
                LoginActivity.LoginActivityRecoverView.a((LoginActivity.LoginActivityRecoverView) obj, view);
                break;
            case 21:
                LoginActivity.LoginActivityResetWaitView.c((LoginActivity.LoginActivityResetWaitView) obj, view);
                break;
            case 22:
                LoginActivity.LoginActivitySetupEmail.f((LoginActivity.LoginActivitySetupEmail) obj, view);
                break;
            case 23:
                ManageChatUserCell.a((ManageChatUserCell) obj, view);
                break;
            case 24:
                ((if3) obj).dismiss();
                break;
            case 25:
                ((in3) obj).c.dismiss();
                break;
            case 26:
                ((MessagePrivateSeenView) obj).opex_lambda$request$0(view);
                break;
            case 27:
                MessageStatisticActivity.l((MessageStatisticActivity) obj, view);
                break;
            case 28:
                MessageSuggestionOfferSheet.n0((MessageSuggestionOfferSheet) obj, view);
                break;
            default:
                NewsSettingsActivity.q((NewsSettingsActivity) obj, view);
                break;
        }
    }
}

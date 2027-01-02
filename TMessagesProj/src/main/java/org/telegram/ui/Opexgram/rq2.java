package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Paint.Views.PaintColorsListView;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.PremiumStickersPreviewRecycler;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.Gifts.SelectGiftsBottomSheet;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.MessageSendPreview;
import org.telegram.ui.MessageStatisticActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacyUsersActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.ReactionsDoubleTapManageActivity;
import org.telegram.ui.RestrictedLanguagesSelectActivity;
import org.telegram.ui.RoundVideoSettingsActivity;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.SelectStoriesBottomSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stories.recorder.PaintView;

public final /* synthetic */ class rq2 implements RecyclerListView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
    public final void onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((LPhotoPaintView) obj).opex_lambda$new$8(view, i);
                break;
            case 1:
                LanguageSelectActivity.k((LanguageSelectActivity) obj, view, i);
                break;
            case 2:
                ((LimitReachedBottomSheet) obj).opex_lambda$onViewCreated$5(view, i);
                break;
            case 3:
                ((MemberRequestsDelegate) obj).onItemClick(view, i);
                break;
            case 4:
                MessageSendPreview.d((MessageSendPreview) obj, view, i);
                break;
            case 5:
                MessageStatisticActivity.i((MessageStatisticActivity) obj, view, i);
                break;
            case 6:
                y84 y84Var = (y84) obj;
                UItem item = y84Var.c.getItem(i - 1);
                if (item != null) {
                    y84Var.o0(item);
                    break;
                }
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((PaintColorsListView) obj).opex_lambda$new$0(view, i);
                break;
            case 8:
                ((PaintView) obj).opex_lambda$new$8(view, i);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                PasscodeActivity.j((PasscodeActivity) obj, view, i);
                break;
            case 10:
                PhotoPickerActivity.j(i, view, (PhotoPickerActivity) obj);
                break;
            case 11:
                PhotoViewer.i2(i, view, (PhotoViewer) obj);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                PollCreateActivity.g((PollCreateActivity) obj, view, i);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                PremiumPreviewFragment.h((PremiumPreviewFragment) obj, view, i);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((PremiumStickersPreviewRecycler) obj).opex_lambda$new$1(view, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                PrivacyControlActivity.r((PrivacyControlActivity) obj, view, i);
                break;
            case 16:
                PrivacyUsersActivity.i((PrivacyUsersActivity) obj, view, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ProfileActivity.q2(i, view, (ProfileActivity) obj);
                break;
            case 18:
                ProxyListActivity.e((ProxyListActivity) obj, view, i);
                break;
            case 19:
                QrEmojiPanel.b((QrEmojiPanel.Delegate) obj, view, i);
                break;
            case 20:
                ((ReactedUsersListView) obj).opex_lambda$new$0(view, i);
                break;
            case 21:
                ReactionsContainerLayout.f((ReactionsContainerLayout) obj, view, i);
                break;
            case 22:
                ReactionsDoubleTapManageActivity.f((ReactionsDoubleTapManageActivity) obj, view, i);
                break;
            case 23:
                RestrictedLanguagesSelectActivity.g((RestrictedLanguagesSelectActivity) obj, view, i);
                break;
            case 24:
                RoundVideoSettingsActivity.g((RoundVideoSettingsActivity) obj, view, i);
                break;
            case 25:
                ((gk5) obj).m0(i, view);
                break;
            case 26:
                SelectChatUserSheet.p0((SelectChatUserSheet) obj, view, i);
                break;
            case 27:
                SelectGiftsBottomSheet.l0((SelectGiftsBottomSheet) obj, view, i);
                break;
            case 28:
                SelectStoriesBottomSheet.l0((SelectStoriesBottomSheet) obj, view, i);
                break;
            default:
                SessionsActivity.v((SessionsActivity) obj, view, i);
                break;
        }
    }
}

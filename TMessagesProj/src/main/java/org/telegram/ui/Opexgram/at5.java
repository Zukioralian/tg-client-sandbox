package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Cells.ThemesHorizontalListCell;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharingLocationsAlert;
import org.telegram.ui.Components.StarAppsSheet;
import org.telegram.ui.Components.StickerCategoriesListView;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.TopicsSidePanel;
import org.telegram.ui.Components.TrendingStickersLayout;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.ui.TooManyCommunitiesActivity;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

public final /* synthetic */ class at5 implements RecyclerListView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
    public final void onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ShareAlert.ShareSearchAdapter) obj).lambda$onCreateViewHolder$5(view, i);
                break;
            case 1:
                ((SharingLocationsAlert) obj).lambda$new$0(view, i);
                break;
            case 2:
                ((StarAppsSheet) obj).lambda$new$0(view, i);
                break;
            case 3:
                StarsIntroActivity.A((StarsIntroActivity) obj, view, i);
                break;
            case 4:
                StarsIntroActivity.GiftStarsSheet.n0((StarsIntroActivity.GiftStarsSheet) obj, view, i);
                break;
            case 5:
                StarsIntroActivity.StarsNeededSheet.m0((StarsIntroActivity.StarsNeededSheet) obj, view, i);
                break;
            case 6:
                StarsIntroActivity.StarsOptionsSheet.n0((StarsIntroActivity.StarsOptionsSheet) obj, view, i);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                StatisticActivity.n(i, view, (StatisticActivity) obj);
                break;
            case 8:
                ((StickerCategoriesListView) obj).lambda$new$1(view, i);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((StickersAlert) obj).lambda$init$11(view, i);
                break;
            case 10:
                ((SuggestEmojiView) obj).lambda$createListView$1(view, i);
                break;
            case 11:
                TONIntroActivity.B((TONIntroActivity) obj, view, i);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                TONIntroActivity.StarsNeededSheet.m0((TONIntroActivity.StarsNeededSheet) obj, view, i);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((ThemeEditorView.EditorAlert) obj).lambda$new$0(view, i);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ThemePreviewActivity.J(i, view, (ThemePreviewActivity) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ThemesHorizontalListCell.k0((ThemesHorizontalListCell) obj, view, i);
                break;
            case 16:
                TooManyCommunitiesActivity.h((TooManyCommunitiesActivity) obj, view, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                TopicsFragment.s((TopicsFragment) obj, view, i);
                break;
            case 18:
                ((TopicsSidePanel) obj).lambda$new$6(view, i);
                break;
            case 19:
                ((TrendingStickersLayout) obj).lambda$new$0(view, i);
                break;
            case 20:
                TwoStepVerificationActivity.x((TwoStepVerificationActivity) obj, view, i);
                break;
            default:
                WallpapersListActivity.j((WallpapersListActivity) obj, view, i);
                break;
        }
    }
}

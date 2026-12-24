package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryLinkSheet;
import org.telegram.ui.TooManyCommunitiesActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.WebviewActivity;
import org.telegram.ui.web.WebInstantView;

/* loaded from: classes2.dex */
public final /* synthetic */ class w66 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w66(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((StickersAlert) obj).lambda$updateFields$29(tLObject, tL_error);
                break;
            case 1:
                ((StoriesController.SearchStoriesList) obj).lambda$load$2(tLObject, tL_error);
                break;
            case 2:
                ((StoriesController.StoriesCollections) obj).lambda$load$3(tLObject, tL_error);
                break;
            case 3:
                ((StoryEntry) obj).lambda$checkStickers$15(tLObject, tL_error);
                break;
            case 4:
                ((StoryLinkSheet) obj).lambda$new$6(tLObject, tL_error);
                break;
            case 5:
                ((TooManyCommunitiesActivity) obj).lambda$loadInactiveChannels$5(tLObject, tL_error);
                break;
            case 6:
                ((TopicsController) obj).lambda$toggleViewForumAsMessages$22(tLObject, tL_error);
                break;
            case 7:
                ((TopicsTabsView) obj).lambda$showTopicOptions$7(tLObject, tL_error);
                break;
            case 8:
                ((TranslateAlert2) obj).lambda$translate$2(tLObject, tL_error);
                break;
            case 9:
                ((UndoView) obj).lambda$showWithAction$5(tLObject, tL_error);
                break;
            case 10:
                ((UserConfig) obj).lambda$loadGlobalTTl$4(tLObject, tL_error);
                break;
            case 11:
                ((UserInfoActivity.AdminedChannelsFetcher) obj).lambda$fetch$1(tLObject, tL_error);
                break;
            case 12:
                ((UserSelectorBottomSheet) obj).lambda$search$1(tLObject, tL_error);
                break;
            case 13:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 14:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 15:
                ((WallpapersListActivity) obj).lambda$createView$1(tLObject, tL_error);
                break;
            case 16:
                ((WebInstantView.Loader) obj).lambda$start$3(tLObject, tL_error);
                break;
            default:
                ((WebviewActivity) obj).lambda$reloadStats$1(tLObject, tL_error);
                break;
        }
    }
}

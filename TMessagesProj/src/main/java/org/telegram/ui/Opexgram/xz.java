package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FeedReports;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.HashtagsSearchAdapter;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsSettingsActivity;

public final /* synthetic */ class xz implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xz(MediaDataController mediaDataController, TLRPC.StickerSet stickerSet, int i) {
        this.a = (byte) 8;
        this.c = mediaDataController;
        this.d = stickerSet;
        this.b = i;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                BoostRepository.p((TLRPC.Chat) obj2, i, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 1:
                DialogsSearchAdapter.i((DialogsSearchAdapter) obj2, i, (String) obj, tLObject, tL_error);
                break;
            case 2:
                FeedReports.lambda$sendAs$5(i, (int[]) obj2, (RequestDelegate) obj, tLObject, tL_error);
                break;
            case 3:
                ((FileLoadOperation) obj2).lambda$startDownloadRequest$29(i, (FileLoadOperation.RequestInfo) obj, tLObject, tL_error);
                break;
            case 4:
                FolderBottomSheet.p0((BaseFragment) obj2, i, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 5:
                HashtagsSearchAdapter.e((HashtagsSearchAdapter) obj2, i, (String) obj, tLObject, tL_error);
                break;
            case 6:
                LaunchActivity.O1((LaunchActivity) obj2, i, (Browser.Progress) obj, tLObject, tL_error);
                break;
            case 7:
                ((MediaDataController) obj2).lambda$loadStickers$97(i, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 8:
                ((MediaDataController) obj2).lambda$toggleStickerSetInternal$117((TLRPC.StickerSet) obj, i, tLObject, tL_error);
                break;
            case 9:
                ((MessagesController) obj2).lambda$registerForPush$342(i, (String) obj, tLObject, tL_error);
                break;
            case 10:
                NewsSettingsActivity.r(i, (TL_feed.TL_feed_setInterestCategories) obj2, (g14) obj, tLObject, tL_error);
                break;
            case 11:
                AndroidUtilities.runOnUIThread(new fy2(obj2, this.b, obj, (Object) tL_error, (byte) 21));
                break;
            case 12:
                ShareTopView.d((ShareTopView) obj2, i, (String) obj, tLObject, tL_error);
                break;
            case 13:
                VoIPService.E0(i, (String) obj, (VoIPService) obj2, tLObject, tL_error);
                break;
            default:
                VoIPService.U((VoIPService) obj2, i, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ xz(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xz(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.messenger.ProxyRotationController;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Cells.PhotoAttachPhotoCell;
import org.telegram.ui.Cells.ProfileSearchCell;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.Components.PhotoFilterView;
import org.telegram.ui.Components.PhotoViewerCoverEditor;
import org.telegram.ui.Components.PlayingGameDrawable;
import org.telegram.ui.Components.Premium.PremiumButtonView;
import org.telegram.ui.Components.Premium.PremiumStickersPreviewRecycler;
import org.telegram.ui.Components.Premium.ProfilePremiumCell;
import org.telegram.ui.Components.poll.PollAddOptionFieldLayout;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PeerColorActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyUsersActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProfileBirthdayEffect;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.utils.pip.PipContent;
import org.telegram.utils.pip.PipCoordinator;
import org.telegram.utils.pip.PipSession;

public final /* synthetic */ class as4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ as4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bs4 bs4Var = (bs4) obj;
                if (bs4Var.a.p == 0) {
                    bs4Var.a();
                    break;
                }
                break;
            case 1:
                ((PasskeysActivity) obj).opex_lambda$fillItems$0();
                break;
            case 2:
                ((PeerColorActivity) obj).opex_lambda$toggleTheme$14();
                break;
            case 3:
                ((PeerColorActivity.Page.EmptyView) obj).opex_lambda$new$1();
                break;
            case 4:
                PermanentLinkBottomSheet.m0((PermanentLinkBottomSheet) obj);
                break;
            case 5:
                ((PhotoAttachPhotoCell) obj).opex_lambda$new$0();
                break;
            case 6:
                PhotoFilterView.EnhanceView.a((PhotoFilterView.EnhanceView) obj);
                break;
            case 7:
                ((PhotoViewer.CaptionTextView) obj).clearLinks();
                break;
            case 8:
                PhotoViewerCoverEditor.b((PhotoViewerCoverEditor) obj);
                break;
            case 9:
                PipCoordinator.a((PipCoordinator) obj);
                break;
            case 10:
                ((PipContent) obj).onDismissed();
                break;
            case 11:
                PipSession.a((PipSession) obj);
                break;
            case 12:
                ((tx4) obj).m--;
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                PlayingGameDrawable.a((PlayingGameDrawable) obj);
                break;
            case 14:
                PollAddOptionFieldLayout.d((PollAddOptionFieldLayout) obj);
                break;
            case 15:
                PremiumButtonView.a((PremiumButtonView) obj);
                break;
            case 16:
                PremiumStickersPreviewRecycler.j0((PremiumStickersPreviewRecycler) obj);
                break;
            case 17:
                ((PrivacyUsersActivity) obj).opex_lambda$createView$1();
                break;
            case 18:
                i15 i15Var = (i15) obj;
                su2 su2Var = i15Var.f;
                if (i15Var.b == 0) {
                    i15Var.c = true;
                    su2Var.e(gu2.ON_PAUSE);
                }
                if (i15Var.a == 0 && i15Var.c) {
                    su2Var.e(gu2.ON_STOP);
                    i15Var.d = true;
                    break;
                }
                break;
            case 19:
                ProfileActivity.opex_lambda$onMemberClick$68((t15) obj);
                break;
            case 20:
                ((ProfileBirthdayEffect) obj).opex_lambda$onDraw$0();
                break;
            case 21:
                ProfileBirthdayEffect.BirthdayEffectFetcher.a((ProfileBirthdayEffect.BirthdayEffectFetcher) obj);
                break;
            case 22:
                ((ProfilePremiumCell) obj).invalidate();
                break;
            case 23:
                ((ProfileSearchCell) obj).opex_lambda$buildLayout$0();
                break;
            case 24:
                ((StoriesController.StoriesCollections) obj).sendOrder();
                break;
            case 25:
                ((ProxyRotationController) obj).opex_lambda$new$2();
                break;
            case 26:
                PushListenerController.GooglePushListenerServiceProvider.b((PushListenerController.GooglePushListenerServiceProvider) obj);
                break;
            case 27:
                QrEmojiPanel.a((QrEmojiPanel) obj);
                break;
            case 28:
                QuickRepliesActivity.opex_lambda$openRenameReplyAlert$4((sc0) obj);
                break;
            default:
                ((QuickRepliesController) obj).opex_lambda$checkLocalMessages$23();
                break;
        }
    }
}

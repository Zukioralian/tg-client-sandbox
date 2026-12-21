package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.Paint.Views.LinkPreview;
import org.telegram.ui.Components.Paint.Views.LinkView;
import org.telegram.ui.Components.voip.PipEglRenderer;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.LinkManager;
import org.telegram.ui.MultiContactsSelectorBottomSheet;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProfileBirthdayEffect;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.LiveStoryPipContent;
import org.telegram.ui.Stories.LiveStreamPipOutput;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.recorder.EmojiBottomSheet;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.Stories.recorder.Weather;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStaking;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class k72 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                GiftSheet.E0((StarsController.GiftsList) obj3, (z10) obj2, (Object[]) obj);
                break;
            case 1:
                GramWallet.H((Utilities.Callback) obj3, (String) obj2, (GramWallet.SecretPhrase) obj);
                break;
            case 2:
                GramWalletStaking.c((GramWalletStaking) obj3, (Utilities.Callback) obj2, (String) obj);
                break;
            case 3:
                GramWalletTonConnect.k((GramWalletTonConnect.ConnectRequest) obj3, (Utilities.Callback) obj2, (String) obj);
                break;
            case 4:
                GramWalletTonConnect.J0((GramWalletTonConnect) obj3, (Utilities.Callback2) obj2, (String) obj);
                break;
            case 5:
                ((LinkManager) obj3).lambda$handleNewBot$19((TLRPC.User[]) obj2, (TLRPC.User) obj);
                break;
            case 6:
                LiveStoryPipContent.a((PipEglRenderer) obj3, (LiveStreamPipOutput) obj2, (SurfaceTexture) obj);
                break;
            case 7:
                ((MentionsAdapter) obj3).lambda$scheduleUsernameResolve$11((String) obj2, (Long) obj);
                break;
            case 8:
                ((MultiContactsSelectorBottomSheet) obj3).lambda$loadData$1((String) obj2, (List) obj);
                break;
            case 9:
                ((MultiContactsSelectorBottomSheet) obj3).lambda$loadData$0((HashSet) obj2, (List) obj);
                break;
            case 10:
                ((NewContactBottomSheet) obj3).lambda$updatedPhone$16((String) obj2, (TLRPC.User) obj);
                break;
            case 11:
                OAuthSheet.lambda$showMatchCodeSheet$26((ArrayList) obj3, (BackupImageView[]) obj2, (TLRPC.TL_messages_stickerSet) obj);
                break;
            case 12:
                OAuthSheet.lambda$handle$12((String[]) obj3, (Runnable) obj2, (String) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                OnchainGiftSale.G((TL_stars.TL_starGiftUnique) obj3, (String) obj2, (Boolean) obj);
                break;
            case 14:
                ((OpeningHoursActivity) obj3).lambda$onClick$3((View) obj2, (String) obj);
                break;
            case 15:
                ((Utilities.Callback) obj2).run((String) obj);
                ((j84) obj3).g();
                break;
            case 16:
                ((Utilities.Callback) obj2).run((String) obj);
                ((v94) obj3).h();
                break;
            case 17:
                ((db4) obj3).f((View) obj, (String) obj2, false);
                break;
            case 18:
                ((Utilities.Callback) obj2).run((Integer) obj);
                ((kj4) obj3).h();
                break;
            case 19:
                PaintView.U((PaintView) obj3, (StoryRecorder.WindowView) obj2, (Integer) obj);
                break;
            case 20:
                PaintView.w0((PaintView) obj3, (EmojiBottomSheet) obj2, (Weather.State) obj);
                break;
            case 21:
                PaintView.u0((PaintView) obj3, (LinkView) obj2, (LinkPreview.WebPagePreview) obj);
                break;
            case 22:
                PeerStoriesView.V((PeerStoriesView) obj3, (TL_stories.TL_premium_boostsStatus) obj2, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 23:
                ((PollItemMenu) obj3).lambda$setCell$1((BaseFragment) obj2, (Long) obj);
                break;
            case 24:
                ((ProfileActivity) obj3).lambda$editRow$155((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj);
                break;
            case 25:
                ((ProfileActivity) obj3).lambda$createView$15((AlertDialog) obj2, (Boolean) obj);
                break;
            case 26:
                ((ProfileBirthdayEffect.BirthdayEffectFetcher) obj3).lambda$new$3((String) obj2, (TLRPC.TL_messages_stickerSet) obj);
                break;
            case 27:
                ProfileGiftsContainer.s((ProfileGiftsContainer) obj3, (TL_stars.TL_starGiftCollection) obj2, (String) obj);
                break;
            case 28:
                i75 i75Var = (i75) obj3;
                Utilities.Callback callback = (Utilities.Callback) obj2;
                File file = (File) obj;
                if (file != null) {
                    callback.run(file);
                    break;
                } else {
                    i75Var.n0();
                    break;
                }
            default:
                ((Utilities.Callback) obj3).run((HashSet) obj2);
                break;
        }
    }
}

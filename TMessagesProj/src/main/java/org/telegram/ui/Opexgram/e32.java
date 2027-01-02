package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Cells.LanguageCell;
import org.telegram.ui.Components.GalleryEmptyView;
import org.telegram.ui.Components.GuardBotReplaceSheet;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.Components.Paint.Views.EntityView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Components.Paint.Views.StickerView;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.boosts.adapters.GiftInfoAdapter;
import org.telegram.ui.Components.Premium.boosts.cells.ActionBtnCell;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.voip.GroupCallRenderersContainer;
import org.telegram.ui.FragmentUsernameBottomSheet;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Gifts.OnchainGiftConfirmSheet;
import org.telegram.ui.Gifts.OnchainSellPriceSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.KeepMediaPopupView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkEditActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.GalleryListView;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NavBottomSheet;
import org.telegram.ui.Wallet.NewBottomSheet;

public final /* synthetic */ class e32 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e32(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                FragmentUsernameBottomSheet.opex_lambda$open$1((Context) obj2, (TL_fragment.TL_collectibleInfo) obj, view);
                break;
            case 1:
                FragmentUsernameBottomSheet.opex_lambda$open$2((n4) obj2, (BottomSheet) obj, view);
                break;
            case 2:
                GalleryEmptyView.b((GalleryEmptyView) obj2, (Utilities.Callback) obj, view);
                break;
            case 3:
                GalleryListView.c((GalleryListView) obj2, (MediaController.AlbumEntry) obj, view);
                break;
            case 4:
                GiftInfoAdapter.e((GiftInfoAdapter) obj2, (ActionBtnCell) obj, view);
                break;
            case 5:
                GiftRecipientSheet.t0((GiftRecipientSheet) obj2, (TLRPC.User) obj, view);
                break;
            case 6:
                GramWalletTonConnect.g((ButtonWithCounterView) obj2, (NewBottomSheet) obj, view);
                break;
            case 7:
                GramWalletTonConnect.u((GramWalletTonConnect.Pending) obj2, (NavBottomSheet) obj, view);
                break;
            case 8:
                GroupCallActivity.CallEncryptionCell.a((GroupCallActivity.CallEncryptionCell) obj, (Context) obj2, view);
                break;
            case 9:
                GroupCallRenderersContainer.e((GroupCallRenderersContainer) obj2, (GroupCallActivity) obj, view);
                break;
            case 10:
                GuardBotReplaceSheet.l0((GuardBotReplaceSheet) obj2, (Runnable) obj, view);
                break;
            case 11:
                ((IntroActivity) obj2).opex_lambda$createView$0((RLottieImageView) obj, view);
                break;
            case 12:
                JoinCallAlert.r0((JoinCallAlert) obj2, (JoinCallAlert.JoinCallAlertDelegate) obj, view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((KeepMediaPopupView) obj2).opex_lambda$new$2((BaseFragment) obj, view);
                break;
            case 14:
                LPhotoPaintView.S((LPhotoPaintView) obj2, (EntityView) obj, view);
                break;
            case 15:
                LPhotoPaintView.O((LPhotoPaintView) obj2, (StickerView) obj, view);
                break;
            case 16:
                LPhotoPaintView.x0((LPhotoPaintView) obj2, (PhotoView) obj, view);
                break;
            case 17:
                LaunchActivity.opex_lambda$showLanguageAlertInternal$176((LocaleController.LocaleInfo[]) obj2, (LanguageCell[]) obj, view);
                break;
            case 18:
                LimitReachedBottomSheet.F0((LimitReachedBottomSheet) obj, (Context) obj2, view);
                break;
            case 19:
                ((LinkEditActivity) obj).opex_lambda$createView$1((Context) obj2, view);
                break;
            case 20:
                ((LinkEditActivity) obj2).opex_lambda$createView$7((Runnable[]) obj, view);
                break;
            case 21:
                ((LocationActivity) obj2).opex_lambda$createView$8((LocationActivity.LiveLocation) obj, view);
                break;
            case 22:
                ((LoginActivity.LoginActivityEmailCodeView) obj).opex_lambda$new$7((Context) obj2, view);
                break;
            case 23:
                ((LoginActivity.LoginActivityPasswordView) obj).opex_lambda$new$6((Context) obj2, view);
                break;
            case 24:
                ((LoginActivity.LoginActivitySmsView) obj).opex_lambda$new$9((Context) obj2, view);
                break;
            case 25:
                ((LoginActivity.PhoneView) obj).opex_lambda$new$1((Context) obj2, view);
                break;
            case 26:
                in3 in3Var = (in3) obj2;
                jn3 jn3Var = (jn3) obj;
                if (!in3Var.d.isTimerActive()) {
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    LaunchActivity.makeRipple((view.getWidth() / 2.0f) + iArr[0], (view.getHeight() / 2.0f) + iArr[1], 1.5f);
                    in3Var.c.dismiss();
                    jn3Var.run();
                    break;
                } else {
                    view.performHapticFeedback(3);
                    AndroidUtilities.shakeViewSpring(view, -6.0f);
                    break;
                }
            case 27:
                ((NewsActivity) obj2).opex_lambda$previewItem$64((Runnable) obj, view);
                break;
            case 28:
                OnchainGiftConfirmSheet.w0((OnchainGiftConfirmSheet) obj2, (Runnable) obj, view);
                break;
            default:
                OnchainSellPriceSheet.k0((OnchainSellPriceSheet) obj2, (Utilities.Callback) obj, view);
                break;
        }
    }

    public /* synthetic */ e32(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

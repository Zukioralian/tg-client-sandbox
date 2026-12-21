package org.telegram.ui.Opexgram;
import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.InviteMembersBottomSheet;
import org.telegram.ui.Components.JoinToSendSettingsView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.Components.voip.GroupCallRenderersContainer;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupStickersActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.FlashViews;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStaking;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class py1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ py1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                FlashViews.a((FlashViews) obj2, (Runnable) obj);
                break;
            case 1:
                FolderBottomSheet.C0((FolderBottomSheet) obj2, (Pair) obj);
                break;
            case 2:
                ((GiftAuctionController) obj2).lambda$sendBid$7((TLRPC.TL_payments_paymentResult) obj);
                break;
            case 3:
                GiftSheet.GiftCell.b((TL_stars.SavedStarGift) obj, (GiftSheet.GiftCell) obj2);
                break;
            case 4:
                GramWallet.e0((GramWallet) obj2, (Utilities.Callback) obj);
                break;
            case 5:
                GramWallet.v0((GramWallet) obj2, (TLRPC.Updates) obj);
                break;
            case 6:
                GramWallet.B0((boolean[]) obj2, (m92) obj);
                break;
            case 7:
                GramWalletStaking.h((GramWalletStaking) obj2, (TL_wallet.walletStakingInfo) obj);
                break;
            case 8:
                GramWalletTonConnect.r0((GramWalletTonConnect) obj2, (TLRPC.Updates) obj);
                break;
            case 9:
                GroupCallActivity.o0((GroupCallActivity) obj2, (ArrayList) obj);
                break;
            case 10:
                GroupCallActivity.w0((GroupCallActivity) obj2, (TLRPC.TL_error) obj);
                break;
            case 11:
                GroupCallMessagesController.e((GroupCallMessagesController) obj2, (String) obj);
                break;
            case 12:
                GroupCallMiniTextureView.e((GroupCallMiniTextureView) obj2, (Bitmap) obj);
                break;
            case 13:
                GroupCallRenderersContainer.h((GroupCallRenderersContainer) obj2, (GroupCallMiniTextureView) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                GroupStickersActivity.f((GroupStickersActivity) obj2, (TLRPC.TL_error) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                hf2 hf2Var = (hf2) obj2;
                wy8.p(hf2Var.k);
                hf2Var.i.remove((String) obj);
                if (hf2Var.m != null) {
                    hf2Var.e(-9223372036854775807L);
                    break;
                }
                break;
            case 16:
                zd7 zd7Var = ((jg2) obj2).c;
                Uri uri = ((if2) obj).t;
                kc1 kc1Var = (kc1) ((jf2) zd7Var.a).b.d.get(uri);
                if (kc1Var != null) {
                    kc1Var.e(uri, true);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((ti2) obj2).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((ImageLoader) obj2).lambda$checkMediaPaths$1((Runnable) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ImageLoader.lambda$checkMediaPaths$0((SparseArray) obj2, (Runnable) obj);
                break;
            case 20:
                InviteLinkBottomSheet.m0((InviteLinkBottomSheet) obj2, (TLObject) obj);
                break;
            case 21:
                InviteMembersBottomSheet.q0((InviteMembersBottomSheet) obj2, (EditTextBoldCursor) obj);
                break;
            case 22:
                int i = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                break;
            case 23:
                JoinToSendSettingsView.e((TLRPC.ChatFull) obj2, (BaseFragment) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                LPhotoPaintView.L((LPhotoPaintView) obj2, (View) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                LanguageSelectActivity.e((LanguageSelectActivity) obj2, (ArrayList) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                LanguageSelectActivity.l((LanguageSelectActivity) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                LaunchActivity.l0((LaunchActivity) obj2, (TLObject) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                LaunchActivity.F2((LaunchActivity) obj2, (TLRPC.TL_chatInviteJoinResultWebView) obj);
                break;
            default:
                LaunchActivity.C((Browser.Progress) obj2, (TLRPC.TL_error) obj);
                break;
        }
    }
}

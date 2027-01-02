package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Components.GroupCallPipAlertView;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.StickerSetBulletinLayout;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.WebAppDisclaimerAlert;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class xb0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ xb0(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = (byte) 6;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                ChannelAffiliateProgramsFragment.opex_lambda$showConnectAffiliateAlert$9(context);
                break;
            case 1:
                DialogsActivity.g1(context);
                break;
            case 2:
                GiftSheet.opex_lambda$new$3(context);
                break;
            case 3:
                GroupCallPipAlertView.e(context);
                break;
            case 4:
                InviteLinkBottomSheet.s0(context);
                break;
            case 5:
                OAuthSheet.c(context);
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? l35.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new xb0(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new xb0(context, (byte) 8));
                break;
            case 8:
                vl7.b(context, new p7((byte) 1), vl7.a, false);
                break;
            case 9:
                ReportBottomSheet.m0(context);
                break;
            case 10:
                ReportBottomSheet.w0(context);
                break;
            case 11:
                ReportBottomSheet.J0(context);
                break;
            case 12:
                ReportBottomSheet.I0(context);
                break;
            case 13:
                ReportBottomSheet.q0(context);
                break;
            case 14:
                ReportBottomSheet.A0(context);
                break;
            case 15:
                StarsIntroActivity.opex_lambda$createView$2(context);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StarsIntroActivity.opex_lambda$showTransactionSheet$66(context);
                break;
            case 17:
                StarsIntroActivity.opex_lambda$showBoostsSheet$89(context);
                break;
            case 18:
                StarsIntroActivity.opex_lambda$showMediaPriceSheet$93(context);
                break;
            case 19:
                StarsIntroActivity.opex_lambda$showSubscriptionSheet$69(context);
                break;
            case 20:
                StarsIntroActivity.opex_lambda$openStarsChannelInviteSheet$25(context);
                break;
            case 21:
                StarsIntroActivity.opex_lambda$openConfirmPurchaseSheet$19(context);
                break;
            case 22:
                StarsReactionsSheet.opex_lambda$new$10(context);
                break;
            case 23:
                StickerSetBulletinLayout.g(context);
                break;
            case 24:
                StickerSetBulletinLayout.f(context);
                break;
            case 25:
                TONIntroActivity.opex_lambda$createView$1(context);
                break;
            case 26:
                WalletActivity.opex_lambda$createView$28(context);
                break;
            case 27:
                WalletActivity.opex_lambda$openWalletHowItWorksAlert$54(context);
                break;
            default:
                WebAppDisclaimerAlert.e(context);
                break;
        }
    }

    public /* synthetic */ xb0(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}

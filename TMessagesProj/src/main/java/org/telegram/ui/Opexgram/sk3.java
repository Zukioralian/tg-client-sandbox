package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.webrtc.JniCommon;

public final /* synthetic */ class sk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ sk3(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        switch (b) {
            case 0:
                JniCommon.nativeReleaseRef(j);
                break;
            case 1:
                BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
                Context context = safeLastFragment != null ? safeLastFragment.getContext() : LaunchActivity.instance;
                if (context != null) {
                    eb4.b(context, safeLastFragment != null ? safeLastFragment.getResourceProvider() : null, j);
                    break;
                }
                break;
            case 2:
                PaymentFormActivity.q(j);
                break;
            case 3:
                PaymentFormActivity.P(j);
                break;
            case 4:
                StarGiftSheet.lambda$depositWalletGift$188(j);
                break;
            default:
                StarsIntroActivity.GiftStarsSheet.lambda$onItemClick$3(j);
                break;
        }
    }
}

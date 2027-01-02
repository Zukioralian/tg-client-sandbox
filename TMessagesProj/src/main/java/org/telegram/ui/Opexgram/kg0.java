package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Premium.GLIcon.GLIconTextureView;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.WalletActionLayout;

public final /* synthetic */ class kg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kg0(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((ChatActivity) this.c).opex_lambda$dimBehindView$129(this.b, valueAnimator);
                break;
            case 1:
                ChatActivityEnterView.R((ChatActivityEnterView) this.c, this.b, valueAnimator);
                break;
            case 2:
                gk4 gk4Var = (gk4) this.c;
                float f = this.b;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f2 = 1.0f - floatValue;
                ((GLIconTextureView) gk4Var).mRenderer.angleX3 = f * 9.0f * ((float) Math.sin(floatValue * 3.141592653589793d * 3.0d)) * f2 * f2;
                break;
            case 3:
                ((yk4) this.c).a((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * this.b);
                break;
            case 4:
                wo4 wo4Var = (wo4) this.c;
                float floatValue2 = (1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * this.b;
                wo4Var.d = floatValue2;
                wo4Var.a.setPeek(floatValue2);
                break;
            case 5:
                ((ProxyListActivity.TextDetailProxyCell) this.c).opex_lambda$setSelectionEnabled$1(0.0f, this.b, valueAnimator);
                break;
            default:
                WalletActionLayout.g((WalletActionLayout) this.c, this.b, valueAnimator);
                break;
        }
    }
}

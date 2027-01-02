package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.Paint.Views.EntityView;

/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EntityView b;

    public /* synthetic */ sp1(EntityView entityView, byte b) {
        this.a = b;
        this.b = entityView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        EntityView entityView = this.b;
        switch (b) {
            case 0:
                entityView.opex_lambda$rotate$5(valueAnimator);
                break;
            case 1:
                entityView.opex_lambda$updateTrash$7(valueAnimator);
                break;
            case 2:
                entityView.opex_lambda$updateSelect$6(valueAnimator);
                break;
            case 3:
                entityView.opex_lambda$runStickyXAnimator$1(valueAnimator);
                break;
            case 4:
                entityView.opex_lambda$runStickyYAnimator$2(valueAnimator);
                break;
            default:
                entityView.opex_lambda$rotate$3(valueAnimator);
                break;
        }
    }
}

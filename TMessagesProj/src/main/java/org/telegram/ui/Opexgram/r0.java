package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.Cells.AboutLinkCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ReactionTabHolderView;

public final /* synthetic */ class r0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r0(HorizontalScrollView horizontalScrollView, float f, float f2, ReactionTabHolderView reactionTabHolderView, ReactionTabHolderView reactionTabHolderView2) {
        this.d = horizontalScrollView;
        this.b = f;
        this.c = f2;
        this.e = reactionTabHolderView;
        this.f = reactionTabHolderView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                ((AboutLinkCell) frameLayout).opex_lambda$updateCollapse$1((AtomicReference) obj2, this.b, this.c, (AboutLinkCell.SpringInterpolator) obj, valueAnimator);
                break;
            default:
                ChatActivity.opex_lambda$createMenu$294((HorizontalScrollView) frameLayout, this.b, this.c, (ReactionTabHolderView) obj2, (ReactionTabHolderView) obj, valueAnimator);
                break;
        }
    }

    public /* synthetic */ r0(AboutLinkCell aboutLinkCell, AtomicReference atomicReference, float f, float f2, AboutLinkCell.SpringInterpolator springInterpolator) {
        this.d = aboutLinkCell;
        this.e = atomicReference;
        this.b = f;
        this.c = f2;
        this.f = springInterpolator;
    }
}

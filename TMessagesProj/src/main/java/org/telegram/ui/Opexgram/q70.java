package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Wallet.WalletActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class q70 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q70(View view, AtomicBoolean atomicBoolean, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = view;
        this.b = atomicBoolean;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        AtomicBoolean atomicBoolean = this.b;
        View view = this.c;
        switch (b) {
            case 0:
                CallLogActivity.opex_lambda$showCallLinkSheet$20((FrameLayout) view, atomicBoolean, (LinkSpanDrawable.LinksTextView) obj2, (String) obj, valueAnimator);
                break;
            default:
                WalletActivity.opex_lambda$createTransactionSheetContent$66((ImageView) view, atomicBoolean, (boolean[]) obj2, (Theme.ResourcesProvider) obj, valueAnimator);
                break;
        }
    }
}

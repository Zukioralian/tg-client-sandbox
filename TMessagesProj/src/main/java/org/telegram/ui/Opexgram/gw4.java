package org.telegram.ui.Opexgram;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.ui.PhotoViewer;

public final class gw4 implements Runnable {
    public final PhotoViewer a;
    public final View b;
    public final ViewOutlineProvider c;
    public final float d;
    public final float e;
    public final AnimatorSet f;

    public gw4(PhotoViewer photoViewer, View view, ViewOutlineProvider viewOutlineProvider, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = viewOutlineProvider;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer.e(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;

public final class ty4 extends Drawable {
    public final View a;
    public final BlurredBackgroundDrawable b;
    public final uy4 c;
    public final int[] d = new int[2];
    public int e;
    public boolean f;

    public ty4(View view, BlurredBackgroundDrawable blurredBackgroundDrawable, uy4 uy4Var) {
        this.a = view;
        this.b = blurredBackgroundDrawable;
        this.c = uy4Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        View view = this.a;
        int[] iArr = this.d;
        view.getLocationOnScreen(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        BlurredBackgroundDrawable blurredBackgroundDrawable = this.b;
        blurredBackgroundDrawable.setSourceOffset(f, f2);
        int i = this.c.get();
        if (!this.f || this.e != i) {
            this.e = i;
            this.f = true;
            blurredBackgroundDrawable.updateColors();
        }
        blurredBackgroundDrawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.b.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.b.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

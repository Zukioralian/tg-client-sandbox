package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

public final class og extends ni3 {
    public final ng p;
    public Drawable r;
    public ColorStateList s;
    public PorterDuff.Mode t;
    public boolean v;
    public boolean w;

    public og(ng ngVar) {
        super((Object) ngVar, (byte) 1);
        this.s = null;
        this.t = null;
        this.v = false;
        this.w = false;
        this.p = ngVar;
    }

    public final void O() {
        Drawable drawable = this.r;
        if (drawable != null) {
            if (this.v || this.w) {
                Drawable mutate = drawable.mutate();
                this.r = mutate;
                if (this.v) {
                    mutate.setTintList(this.s);
                }
                if (this.w) {
                    this.r.setTintMode(this.t);
                }
                if (this.r.isStateful()) {
                    this.r.setState(this.p.getDrawableState());
                }
            }
        }
    }

    public final void P(Canvas canvas) {
        if (this.r != null) {
            int max = this.p.getMax();
            if (max > 1) {
                int intrinsicWidth = this.r.getIntrinsicWidth();
                int intrinsicHeight = this.r.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.r.setBounds(-i, -i2, i, i2);
                ng ngVar = this.p;
                float width = (float) ((ngVar.getWidth() - ngVar.getPaddingLeft()) - ngVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(ngVar.getPaddingLeft(), ngVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.r.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // ni3
    public final void v(AttributeSet attributeSet, int i) {
        super.v(attributeSet, 2130968924);
        ng ngVar = this.p;
        Context context = ngVar.getContext();
        int[] iArr = w75.g;
        pw3 o = pw3.o(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) o.c;
        mw6.k(ngVar, ngVar.getContext(), iArr, attributeSet, (TypedArray) o.c, 2130968924);
        Drawable i2 = o.i(0);
        if (i2 != null) {
            ngVar.setThumb(i2);
        }
        Drawable h = o.h(1);
        Drawable drawable = this.r;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.r = h;
        if (h != null) {
            h.setCallback(ngVar);
            h.setLayoutDirection(ngVar.getLayoutDirection());
            if (h.isStateful()) {
                h.setState(ngVar.getDrawableState());
            }
            O();
        }
        ngVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.t = zk1.b(typedArray.getInt(3, -1), this.t);
            this.w = true;
        }
        if (typedArray.hasValue(2)) {
            this.s = o.g(2);
            this.v = true;
        }
        o.t();
        O();
    }
}

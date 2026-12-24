package org.telegram.ui.Opexgram;
import android.content.res.ColorStateList;
import android.graphics.Paint;

public final class tt6 extends wt6 {
    public gg d;
    public float e;
    public gg f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public Paint.Cap l;
    public Paint.Join m;
    public float n;

    @Override // vt6
    public final boolean a() {
        return this.f.j() || this.d.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // vt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int[] iArr) {
        boolean z;
        gg ggVar;
        gg ggVar2 = this.f;
        boolean z2 = true;
        if (ggVar2.j()) {
            ColorStateList colorStateList = (ColorStateList) ggVar2.d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != ggVar2.b) {
                ggVar2.b = colorForState;
                z = true;
                ggVar = this.d;
                if (ggVar.j()) {
                    ColorStateList colorStateList2 = (ColorStateList) ggVar.d;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != ggVar.b) {
                        ggVar.b = colorForState2;
                        return z | z2;
                    }
                }
                z2 = false;
                return z | z2;
            }
        }
        z = false;
        ggVar = this.d;
        if (ggVar.j()) {
        }
        z2 = false;
        return z | z2;
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f.b;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.d.b;
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.i;
    }

    public void setFillAlpha(float f) {
        this.h = f;
    }

    public void setFillColor(int i) {
        this.f.b = i;
    }

    public void setStrokeAlpha(float f) {
        this.g = f;
    }

    public void setStrokeColor(int i) {
        this.d.b = i;
    }

    public void setStrokeWidth(float f) {
        this.e = f;
    }

    public void setTrimPathEnd(float f) {
        this.j = f;
    }

    public void setTrimPathOffset(float f) {
        this.k = f;
    }

    public void setTrimPathStart(float f) {
        this.i = f;
    }
    public tt6(wt6 wt6Var) {
        super(wt6Var);
    }


    public tt6() {
        super();
    }

    public tt6(wt6 wt6Var) {
        super(wt6Var);
    }

}

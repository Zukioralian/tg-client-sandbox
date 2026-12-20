package org.telegram.ui.Opexgram;

public final class kt6 {
    public float a;
    public float b;
    public float c;

    public kt6(float f) {
        d(f);
    }

    public final boolean a(float f) {
        float f2 = this.b;
        float y = nv1.y(this.c, f2, f, f2);
        if (this.a == y) {
            return false;
        }
        this.a = y;
        return true;
    }

    public final boolean b(float f) {
        return this.c != f;
    }

    public final void c(boolean z) {
        if (!z) {
            this.b = this.a;
            return;
        }
        float f = this.c;
        this.a = f;
        this.b = f;
    }

    public final void d(float f) {
        this.b = f;
        this.c = f;
        this.a = f;
    }
}

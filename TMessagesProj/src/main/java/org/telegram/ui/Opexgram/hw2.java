package org.telegram.ui.Opexgram;
import android.graphics.RectF;

public final class hw2 implements Comparable {
    public final Object a;
    public int b;
    public final kt6 c;
    public final kt6 d;
    public final lt6 e;
    public final kt6 f;
    public boolean h = false;

    public hw2(Object obj, boolean z, int i) {
        this.a = obj;
        this.b = i;
        this.d = new kt6(z ? 1.0f : 0.0f);
        this.c = new kt6(i);
        this.e = new lt6();
        this.f = new kt6(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof lt6) {
            ((lt6) obj).c(z);
        }
    }

    public final RectF b() {
        lt6 lt6Var = this.e;
        RectF rectF = lt6Var.e;
        rectF.set(lt6Var.a.a, lt6Var.b.a, lt6Var.c.a, lt6Var.d.a);
        return rectF;
    }

    public final float c() {
        return fv8.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((hw2) obj).b);
    }
}

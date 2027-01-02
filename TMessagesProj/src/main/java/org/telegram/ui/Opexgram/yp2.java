package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.ArrayList;

public final class yp2 extends cq2 {
    public final ArrayList w;
    public String x;
    public qp2 y;
    public static final xp2 z = new xp2();
    public static final up2 E = new up2("closed");

    public yp2() {
        super(z);
        this.w = new ArrayList();
        this.y = sp2.a;
    }

    @Override // cq2
    public final void b() {
        lp2 lp2Var = new lp2();
        w(lp2Var);
        this.w.add(lp2Var);
    }

    @Override // cq2
    public final void c() {
        tp2 tp2Var = new tp2();
        w(tp2Var);
        this.w.add(tp2Var);
    }

    @Override // cq2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
        ArrayList arrayList = this.w;
        if (arrayList.isEmpty()) {
            arrayList.add(E);
        } else {
            cn1.f("Incomplete document");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // cq2
    public final void e() {
        ArrayList arrayList = this.w;
        if (arrayList.isEmpty() || this.x != null) {
            le6.d();
        } else if (v() instanceof lp2) {
            nv1.s(1, arrayList);
        } else {
            le6.d();
        }
    }

    @Override // cq2
    public final void f() {
        ArrayList arrayList = this.w;
        if (arrayList.isEmpty() || this.x != null) {
            le6.d();
        } else if (v() instanceof tp2) {
            nv1.s(1, arrayList);
        } else {
            le6.d();
        }
    }

    @Override // cq2
    public final void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.w.isEmpty() || this.x != null) {
            le6.f("Did not expect a name");
        } else if (v() instanceof tp2) {
            this.x = str;
        } else {
            le6.f("Please begin an object before writing a name.");
        }
    }

    @Override // cq2
    public final cq2 i() {
        w(sp2.a);
        return this;
    }

    @Override // cq2
    public final void n(double d) {
        if (this.l == 1 || !(Double.isNaN(d) || Double.isInfinite(d))) {
            w(new up2(Double.valueOf(d)));
        } else {
            bq2.k("JSON forbids NaN and infinities: ", d);
        }
    }

    @Override // cq2
    public final void o(long j) {
        w(new up2(Long.valueOf(j)));
    }

    @Override // cq2
    public final void p(Boolean bool) {
        if (bool == null) {
            w(sp2.a);
        } else {
            w(new up2(bool));
        }
    }

    @Override // cq2
    public final void q(Number number) {
        if (number == null) {
            w(sp2.a);
            return;
        }
        if (this.l != 1) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                h12.m(number, "JSON forbids NaN and infinities: ");
                return;
            }
        }
        w(new up2(number));
    }

    @Override // cq2
    public final void r(String str) {
        if (str == null) {
            w(sp2.a);
        } else {
            w(new up2(str));
        }
    }

    @Override // cq2
    public final void s(boolean z2) {
        w(new up2(Boolean.valueOf(z2)));
    }

    public final qp2 u() {
        ArrayList arrayList = this.w;
        if (arrayList.isEmpty()) {
            return this.y;
        }
        h12.g(arrayList, "Expected one JSON element but was ");
        return null;
    }

    public final qp2 v() {
        return (qp2) w80.i(1, this.w);
    }

    public final void w(qp2 qp2Var) {
        if (this.x != null) {
            if (!(qp2Var instanceof sp2) || this.r) {
                ((tp2) v()).g(this.x, qp2Var);
            }
            this.x = null;
            return;
        }
        if (this.w.isEmpty()) {
            this.y = qp2Var;
            return;
        }
        qp2 v = v();
        if (v instanceof lp2) {
            ((lp2) v).a.add(qp2Var);
        } else {
            le6.d();
        }
    }

    @Override // cq2, java.io.Flushable
    public final void flush() {
    }
}

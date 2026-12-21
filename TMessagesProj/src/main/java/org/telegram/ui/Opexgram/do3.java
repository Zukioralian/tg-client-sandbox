package org.telegram.ui.Opexgram;

public final class do3 implements ik5 {
    public final w52 a;
    public final rr6 b;
    public final ts1 c;

    public do3(rr6 rr6Var, ts1 ts1Var, w52 w52Var) {
        this.b = rr6Var;
        ts1Var.getClass();
        this.c = ts1Var;
        this.a = w52Var;
    }

    @Override // ik5
    public final w52 a() {
        w52 w52Var = this.a;
        return yz4.z(w52Var) ? w52Var.i() : ((u52) w52Var.c(5)).b();
    }

    @Override // ik5
    public final void b(Object obj, Object obj2) {
        lk5.k(this.b, obj, obj2);
    }

    @Override // ik5
    public final void c(Object obj) {
        this.b.getClass();
        qr6 qr6Var = ((w52) obj).unknownFields;
        if (qr6Var.e) {
            qr6Var.e = false;
        }
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // ik5
    public final boolean d(Object obj) {
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // ik5
    public final boolean e(w52 w52Var, w52 w52Var2) {
        this.b.getClass();
        return w52Var.unknownFields.equals(w52Var2.unknownFields);
    }

    @Override // ik5
    public final int f(w52 w52Var) {
        this.b.getClass();
        return w52Var.unknownFields.hashCode();
    }

    @Override // ik5
    public final void g(Object obj, zd7 zd7Var) {
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // ik5
    public final int h(w52 w52Var) {
        this.b.getClass();
        qr6 qr6Var = w52Var.unknownFields;
        int i = qr6Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qr6Var.a; i3++) {
            int i4 = qr6Var.b[i3] >>> 3;
            t60 t60Var = (t60) qr6Var.c[i3];
            int h = jv0.h(i4) + jv0.g(2) + (jv0.g(1) << 1);
            int g = jv0.g(3);
            int size = t60Var.size();
            i2 += jv0.h(size) + size + g + h;
        }
        qr6Var.d = i2;
        return i2;
    }

    @Override // ik5
    public final void i(Object obj, fu fuVar, ss1 ss1Var) {
        this.b.getClass();
        rr6.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}

package org.telegram.ui.Opexgram;

public final class uk3 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public uk3(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final uk3 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new uk3(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(uk3 uk3Var) {
        if (uk3Var == null) {
            return false;
        }
        if (this == uk3Var) {
            return true;
        }
        return this.a.equals(uk3Var.a) && this.b == uk3Var.b && this.c == uk3Var.c && this.d == uk3Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk3)) {
            return false;
        }
        uk3 uk3Var = (uk3) obj;
        return b(uk3Var) && this.e == uk3Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public uk3(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public uk3(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public uk3(Object obj) {
        this(-1L, obj);
    }
}

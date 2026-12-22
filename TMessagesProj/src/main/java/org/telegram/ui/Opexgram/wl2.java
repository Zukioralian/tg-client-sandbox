package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class wl2 implements Iterable {
    public static final wl2 d = new wl2(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public wl2(int i, int i2, int i3) {
        if (i3 == 0) {
            bq2.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            bq2.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = bz8.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wl2)) {
            return false;
        }
        if (isEmpty() && ((wl2) obj).isEmpty()) {
            return true;
        }
        wl2 wl2Var = (wl2) obj;
        return this.a == wl2Var.a && this.b == wl2Var.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new vl2(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}

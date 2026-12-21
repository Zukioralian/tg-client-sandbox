package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class q60 implements Iterator {
    public final /* synthetic */ byte a = 3;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public q60(pm7 pm7Var) {
        this.d = pm7Var;
        this.c = pm7Var.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                }
                break;
            case 1:
                if (this.b < this.c) {
                }
                break;
            case 2:
                if (this.b < this.c) {
                }
                break;
            case 3:
                if (this.b < this.c) {
                }
                break;
            case 4:
                if (this.b < this.c) {
                }
                break;
            default:
                if (this.b < this.c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i2 = this.b;
                if (i2 < i) {
                    this.b = i2 + 1;
                    return Byte.valueOf(((t60) obj).m(i2));
                }
                bq2.h();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((pm7) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((s48) obj).i(i4));
                }
                bq2.h();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((jk8) obj).i(i5));
                }
                bq2.h();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((ms8) obj).k(i6));
                }
                bq2.h();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((wn9) obj).i(i7));
                }
                bq2.h();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public q60(s48 s48Var) {
        this.d = s48Var;
        this.c = s48Var.j();
    }

    public q60(jk8 jk8Var) {
        this.d = jk8Var;
        this.c = jk8Var.k();
    }

    public q60(wn9 wn9Var) {
        this.d = wn9Var;
        this.c = wn9Var.j();
    }

    public q60(ms8 ms8Var) {
        this.d = ms8Var;
        this.c = ms8Var.i();
    }

    public q60(t60 t60Var) {
        this.d = t60Var;
        this.c = t60Var.size();
    }
}

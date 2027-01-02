package org.telegram.ui.Opexgram;
import java.util.Arrays;

public abstract class sf6 {
    public static final /* synthetic */ long b;
    static {
        try {
            b = ak.a.objectFieldOffset(sf6.class.getDeclaredField("_size$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ int _size$volatile;
    public gq1[] a;

    public final void a(gq1 gq1Var) {
        gq1Var.d((hq1) this);
        gq1[] gq1VarArr = this.a;
        if (gq1VarArr == null) {
            gq1VarArr = new gq1[4];
            this.a = gq1VarArr;
        } else if (b() >= gq1VarArr.length) {
            gq1VarArr = (gq1[]) Arrays.copyOf(gq1VarArr, b() << 1);
            this.a = gq1VarArr;
        }
        int b2 = b();
        ak.a.putIntVolatile(this, b, b2 + 1);
        gq1VarArr[b2] = gq1Var;
        gq1Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ak.a.getIntVolatile(this, b);
    }

    public final void c(gq1 gq1Var) {
        synchronized (this) {
            if (gq1Var.b() != null) {
                d(gq1Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:

        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gq1 d(int i) {
        gq1[] objArr = this.a;
        objArr.getClass();
        ak.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                gq1 gq1Var = objArr[i];
                gq1Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (gq1Var.compareTo(obj) < 0) {
                    f(i, i2);
                    e(i2);
                }
            }
            while (true) {
                int i3 = i << 1;
                int i4 = i3 + 1;
                if (i4 >= b()) {
                    break;
                }
                gq1[] objArr2 = this.a;
                objArr2.getClass();
                int i5 = i3 + 2;
                if (i5 < b()) {
                    Comparable comparable = objArr2[i5];
                    comparable.getClass();
                    Object obj2 = objArr2[i4];
                    obj2.getClass();
                }
                i5 = i4;
                Comparable comparable2 = objArr2[i];
                comparable2.getClass();
                Comparable comparable3 = objArr2[i5];
                comparable3.getClass();
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                f(i, i5);
                i = i5;
            }
        }
        gq1 gq1Var2 = objArr[b()];
        gq1Var2.getClass();
        gq1Var2.d(null);
        gq1Var2.b = -1;
        objArr[b()] = null;
        return gq1Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            gq1[] gq1VarArr = this.a;
            gq1VarArr.getClass();
            int i2 = (i - 1) / 2;
            gq1 gq1Var = gq1VarArr[i2];
            gq1Var.getClass();
            gq1 gq1Var2 = gq1VarArr[i];
            gq1Var2.getClass();
            if (gq1Var.compareTo(gq1Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        gq1[] gq1VarArr = this.a;
        gq1VarArr.getClass();
        gq1 gq1Var = gq1VarArr[i2];
        gq1Var.getClass();
        gq1 gq1Var2 = gq1VarArr[i];
        gq1Var2.getClass();
        gq1VarArr[i] = gq1Var;
        gq1VarArr[i2] = gq1Var2;
        gq1Var.b = i;
        gq1Var2.b = i2;
    }
}

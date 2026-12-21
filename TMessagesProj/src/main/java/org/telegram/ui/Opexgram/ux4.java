package org.telegram.ui.Opexgram;
import android.util.SparseBooleanArray;

public final class ux4 {
    public static final ny1 b;
    public static final ny1 c;
    public final k50 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            wy8.p(!false);
            sparseBooleanArray.append(i, true);
        }
        wy8.p(!false);
        b = new ny1(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            wy8.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        wy8.p(!false);
        c = new ny1(sparseBooleanArray2);
    }

    public ux4(vx4 vx4Var) {
        k50 k50Var = new k50();
        this.a = k50Var;
        k50Var.c(vx4Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final vx4 b() {
        return new vx4(this.a.g());
    }

    public ux4() {
        this.a = new k50();
    }
}

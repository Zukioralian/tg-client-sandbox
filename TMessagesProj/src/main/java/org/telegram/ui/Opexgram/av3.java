package org.telegram.ui.Opexgram;
import android.util.SparseArray;

public final class av3 {
    public final SparseArray a;
    public ao1 b;

    public av3(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(ao1 ao1Var, int i, int i2) {
        int a = ao1Var.a(i);
        SparseArray sparseArray = this.a;
        av3 av3Var = (av3) sparseArray.get(a);
        if (av3Var == null) {
            av3Var = new av3(1);
            sparseArray.put(ao1Var.a(i), av3Var);
        }
        if (i2 > i) {
            av3Var.a(ao1Var, i + 1, i2);
        } else {
            av3Var.b = ao1Var;
        }
    }
}

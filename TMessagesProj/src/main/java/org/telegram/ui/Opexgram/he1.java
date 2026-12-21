package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

public final class he1 extends jm6 {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public he1(ie1 ie1Var) {
        d(ie1Var);
        this.J = ie1Var.w0;
        this.K = ie1Var.x0;
        this.L = ie1Var.y0;
        this.M = ie1Var.z0;
        this.N = ie1Var.A0;
        this.O = ie1Var.B0;
        this.P = ie1Var.C0;
        SparseArray sparseArray = ie1Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = ie1Var.E0.clone();
    }

    @Override // jm6
    public final void a(hm6 hm6Var) {
        this.H.put(hm6Var.a, hm6Var);
    }

    @Override // jm6
    public final km6 b() {
        return new ie1(this);
    }

    @Override // jm6
    public final jm6 c() {
        super.c();
        return this;
    }

    public he1() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}

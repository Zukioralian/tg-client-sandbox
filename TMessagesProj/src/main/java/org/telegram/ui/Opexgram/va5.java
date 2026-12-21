package org.telegram.ui.Opexgram;
import android.util.SparseArray;

public final class va5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa5 b;

    public /* synthetic */ va5(wa5 wa5Var, byte b) {
        this.a = b;
        this.b = wa5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa5 wa5Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wa5Var.l;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((za5) sparseArray.valueAt(i)).getClass();
                    za5.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                cb5 cb5Var = wa5Var.n;
                if (cb5Var.v == wa5Var) {
                    cb5Var.p();
                    break;
                }
                break;
        }
    }
}

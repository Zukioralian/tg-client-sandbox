package org.telegram.ui.Opexgram;
import android.util.Pair;

public final /* synthetic */ class el3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl3 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ el3(fl3 fl3Var, Pair pair, byte b) {
        this.a = b;
        this.b = fl3Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        fl3 fl3Var = this.b;
        switch (b) {
            case 0:
                fl3Var.b.i.B(((Integer) pair.first).intValue(), (uk3) pair.second);
                break;
            default:
                fl3Var.b.i.v(((Integer) pair.first).intValue(), (uk3) pair.second);
                break;
        }
    }
}

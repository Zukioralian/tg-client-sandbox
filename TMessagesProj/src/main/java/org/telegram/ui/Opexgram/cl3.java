package org.telegram.ui.Opexgram;
import android.util.Pair;

public final /* synthetic */ class cl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl3 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ de3 d;

    public /* synthetic */ cl3(fl3 fl3Var, Pair pair, de3 de3Var, byte b) {
        this.a = b;
        this.b = fl3Var;
        this.c = pair;
        this.d = de3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de3 de3Var = this.d;
        Pair pair = this.c;
        fl3 fl3Var = this.b;
        switch (b) {
            case 0:
                xa1 xa1Var = fl3Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                uk3 uk3Var = (uk3) pair.second;
                uk3Var.getClass();
                xa1Var.i(intValue, uk3Var, de3Var);
                break;
            default:
                fl3Var.b.i.h(((Integer) pair.first).intValue(), (uk3) pair.second, de3Var);
                break;
        }
    }
}

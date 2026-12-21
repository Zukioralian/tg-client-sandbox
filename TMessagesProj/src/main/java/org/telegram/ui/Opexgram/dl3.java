package org.telegram.ui.Opexgram;
import android.util.Pair;

public final /* synthetic */ class dl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl3 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ my2 d;
    public final /* synthetic */ de3 e;

    public /* synthetic */ dl3(fl3 fl3Var, Pair pair, my2 my2Var, de3 de3Var, byte b) {
        this.a = b;
        this.b = fl3Var;
        this.c = pair;
        this.d = my2Var;
        this.e = de3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de3 de3Var = this.e;
        my2 my2Var = this.d;
        Pair pair = this.c;
        fl3 fl3Var = this.b;
        switch (b) {
            case 0:
                fl3Var.b.i.q(((Integer) pair.first).intValue(), (uk3) pair.second, my2Var, de3Var);
                break;
            default:
                fl3Var.b.i.r(((Integer) pair.first).intValue(), (uk3) pair.second, my2Var, de3Var);
                break;
        }
    }
}

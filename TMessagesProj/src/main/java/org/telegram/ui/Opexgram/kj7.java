package org.telegram.ui.Opexgram;
import android.content.Context;

public final /* synthetic */ class kj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk7 b;

    public /* synthetic */ kj7(gk7 gk7Var, byte b) {
        this.a = b;
        this.b = gk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk7 gk7Var = this.b;
        switch (b) {
            case 0:
                by5 by5Var = gk7Var.e;
                eh3 eh3Var = (eh3) by5Var.c;
                if (eh3Var == null) {
                    eh3Var = eh3.d((Context) by5Var.b);
                    by5Var.c = eh3Var;
                }
                eh3Var.h(gk7Var);
                break;
            default:
                gk7Var.n();
                break;
        }
    }
}

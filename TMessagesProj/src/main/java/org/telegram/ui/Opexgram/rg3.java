package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class rg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j53 b;
    public final /* synthetic */ xf3 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ tg3 e;

    public /* synthetic */ rg3(tg3 tg3Var, j53 j53Var, xf3 xf3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = tg3Var;
        this.b = j53Var;
        this.c = xf3Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        xf3 xf3Var = this.c;
        tg3 tg3Var = this.e;
        j53 j53Var = this.b;
        switch (b) {
            case 0:
                j53Var.p(tg3Var, xf3Var, arrayList);
                break;
            default:
                j53Var.p(tg3Var, xf3Var, arrayList);
                break;
        }
    }
}

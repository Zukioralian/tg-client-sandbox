package org.telegram.ui.Opexgram;

public final /* synthetic */ class ht implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ht(gf gfVar, Object obj, byte b) {
        this.a = b;
        this.b = gfVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        gf gfVar = this.b;
        switch (b) {
            case 0:
                if (gfVar.a == 0) {
                    gfVar.n(obj);
                    break;
                }
                break;
            default:
                int i = gfVar.a - 1;
                gfVar.a = i;
                if (i == 0) {
                    gfVar.n(obj);
                    break;
                }
                break;
        }
    }
}

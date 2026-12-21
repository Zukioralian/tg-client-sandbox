package org.telegram.ui.Opexgram;

public final class tw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ dx d;

    public /* synthetic */ tw(dx dxVar, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = dxVar;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        dx dxVar = this.d;
        switch (b) {
            case 0:
                px pxVar = dxVar.b;
                cw7 cw7Var = pxVar.c;
                if (cw7Var == null) {
                    cw7Var = new mx();
                    pxVar.c = cw7Var;
                }
                cw7Var.onAuthenticationError(i, charSequence);
                break;
            default:
                dxVar.m(i, charSequence);
                break;
        }
    }
}

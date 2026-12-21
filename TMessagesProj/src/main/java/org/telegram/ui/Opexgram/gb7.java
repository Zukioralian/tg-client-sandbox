package org.telegram.ui.Opexgram;

public final class gb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gb7(Object obj, int i, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((hb7) obj).b(i);
                break;
            default:
                ((zq9) obj).H.b(i);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class o71 implements Runnable {
    public final byte a;
    public final s71 b;

    public o71(s71 s71Var, byte b) {
        this.a = b;
        this.b = s71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s71 s71Var = this.b;
        switch (b) {
            case 0:
                s71Var.D();
                break;
            default:
                try {
                    s71Var.z(false);
                    break;
                } catch (Exception e) {
                    s71Var.H = new IOException(e);
                }
        }
    }
}

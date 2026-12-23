package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.io.IOException;

public final class yr4 implements qy2 {
    public final long a;
    public final y81 b;
    public final byte c;
    public final y56 d;
    public final xr4 e;
    public volatile Object f;

    public yr4(ir5 ir5Var) {
        this.d = new y56((s81) ir5Var.c);
        this.b = (y81) ir5Var.d;
        this.c = (byte) 4;
        this.e = (xr4) ir5Var.e;
        this.a = my2.h.getAndIncrement();
    }

    @Override // qy2
    public final void load() throws IOException {
        this.d.b = 0L;
        w81 w81Var = new w81(this.d, this.b);
        try {
            w81Var.a.open(w81Var.b);
            w81Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.j(uri, w81Var);
            try {
                w81Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = et6.a;
            try {
                w81Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // qy2
    public final void j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yr4(s81 s81Var, y81 y81Var, int i, xr4 xr4Var) {
        this.d = new y56(s81Var);
        this.b = y81Var;
        this.c = (byte) i;
        this.e = xr4Var;
        this.a = my2.h.getAndIncrement();
    }
}

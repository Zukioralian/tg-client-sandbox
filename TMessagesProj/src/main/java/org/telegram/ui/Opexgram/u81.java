package org.telegram.ui.Opexgram;
import android.content.Context;
import android.net.Uri;

public final class u81 implements xx {
    public static final db6 d = n19.a(new mp((byte) 1));
    public final lw3 a;
    public final ni3 b;
    public final int c;

    public u81(i8 i8Var) {
        this.b = new ni3((Context) i8Var.c, (byte) 22);
        lw3 lw3Var = (lw3) d.get();
        lw3Var.getClass();
        this.a = lw3Var;
        this.c = i8Var.b;
    }

    @Override // xx
    public final hx2 i(he3 he3Var) {
        byte[] bArr = he3Var.k;
        if (bArr != null) {
            return l(bArr);
        }
        Uri uri = he3Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new t81(this, uri, (byte) 1));
    }

    @Override // xx
    public final hx2 l(byte[] bArr) {
        return this.a.a(new t81(this, bArr, (byte) 0));
    }
}

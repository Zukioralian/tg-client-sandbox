package org.telegram.ui.Opexgram;
import android.text.TextUtils;

public final class pa1 {
    public final String a;
    public final t02 b;
    public final t02 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public pa1(String str, t02 t02Var, t02 t02Var2, int i, int i2) {
        wy8.g(i == 0 || i2 == 0);
        wy8.g(!TextUtils.isEmpty(str));
        this.a = str;
        t02Var.getClass();
        this.b = t02Var;
        t02Var2.getClass();
        this.c = t02Var2;
        this.d = (byte) i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pa1.class != obj.getClass()) {
            return false;
        }
        pa1 pa1Var = (pa1) obj;
        return this.d == pa1Var.d && this.e == pa1Var.e && this.a.equals(pa1Var.a) && this.b.equals(pa1Var.b) && this.c.equals(pa1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + xu0.n((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

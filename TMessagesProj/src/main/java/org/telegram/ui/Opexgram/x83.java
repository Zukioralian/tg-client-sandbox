package org.telegram.ui.Opexgram;
import android.text.TextUtils;

public final class x83 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public x83(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == x83.class) {
            x83 x83Var = (x83) obj;
            if (TextUtils.equals(this.a, x83Var.a) && this.b == x83Var.b && this.c == x83Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((xu0.n(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}

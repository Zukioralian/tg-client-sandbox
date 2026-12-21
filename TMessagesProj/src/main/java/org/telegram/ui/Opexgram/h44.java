package org.telegram.ui.Opexgram;

public final class h44 {
    public final Object a;
    public int b;
    public final /* synthetic */ i44 c;

    public h44(i44 i44Var, int i) {
        this.c = i44Var;
        this.a = i44Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        i44 i44Var = this.c;
        if (i == -1 || i >= i44Var.c || !nx8.a(obj, i44Var.a[i])) {
            this.b = i44Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return i44Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h44) {
            h44 h44Var = (h44) obj;
            if (a() == h44Var.a() && nx8.a(this.a, h44Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return (obj == null ? 0 : obj.hashCode()) ^ a();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}

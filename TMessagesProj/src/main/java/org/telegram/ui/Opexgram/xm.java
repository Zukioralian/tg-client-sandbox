package org.telegram.ui.Opexgram;

public final class xm {
    public static final xm d = new wm().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public xm(wm wmVar) {
        this.a = wmVar.a;
        this.b = wmVar.b;
        this.c = wmVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xm.class != obj.getClass()) {
            return false;
        }
        xm xmVar = (xm) obj;
        return this.a == xmVar.a && this.b == xmVar.b && this.c == xmVar.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}

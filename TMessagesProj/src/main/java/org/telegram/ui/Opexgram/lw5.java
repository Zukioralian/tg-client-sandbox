package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class lw5 implements su3 {
    public final ArrayList a;

    public lw5(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((kw5) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((kw5) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((kw5) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        wy8.g(!z);
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lw5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lw5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}

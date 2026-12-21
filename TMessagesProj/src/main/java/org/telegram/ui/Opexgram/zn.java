package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class zn {
    public final gb5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public zn(gb5 gb5Var) {
        this.a = gb5Var;
        ao aoVar = ao.e;
        this.d = false;
    }

    public final int a() {
        return this.c.length - 1;
    }

    public final boolean b() {
        return this.d && ((fo) this.b.get(a())).isEnded() && !this.c[a()].hasRemaining();
    }

    public final boolean c() {
        return !this.b.isEmpty();
    }

    public final void d(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            int i = 0;
            while (i <= a()) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    fo foVar = (fo) arrayList.get(i);
                    if (!foVar.isEnded()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : fo.a;
                        long remaining = byteBuffer2.remaining();
                        foVar.c(byteBuffer2);
                        this.c[i] = foVar.a();
                        z |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < a()) {
                        ((fo) arrayList.get(i + 1)).e();
                    }
                }
                i++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zn) {
            gb5 gb5Var = ((zn) obj).a;
            gb5 gb5Var2 = this.a;
            if (gb5Var2.d == gb5Var.d) {
                for (int i = 0; i < gb5Var2.d; i++) {
                    if (gb5Var2.get(i) == gb5Var.get(i)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

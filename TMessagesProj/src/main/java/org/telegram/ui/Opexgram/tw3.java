package org.telegram.ui.Opexgram;

public final class tw3 implements su3 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public tw3(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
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
        if (obj != null && tw3.class == obj.getClass()) {
            tw3 tw3Var = (tw3) obj;
            if (this.a == tw3Var.a && this.b == tw3Var.b && this.c == tw3Var.c && this.d == tw3Var.d && this.e == tw3Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return au8.b(this.e) + ((au8.b(this.d) + ((au8.b(this.c) + ((au8.b(this.b) + ((au8.b(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}

package org.telegram.ui.Opexgram;

public final class zf6 implements su3 {
    public final long a;

    public zf6(long j) {
        this.a = j;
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
        return obj != null && zf6.class == obj.getClass() && this.a == ((zf6) obj).a;
    }

    public final int hashCode() {
        return au8.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }
}

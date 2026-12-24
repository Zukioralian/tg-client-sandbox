package org.telegram.ui.Opexgram;

public final class pw5 implements su3 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public pw5(float f, int i) {
        this.a = f;
        this.b = (short) (i);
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
        if (obj == null || pw5.class != obj.getClass()) {
            return false;
        }
        pw5 pw5Var = (pw5) obj;
        return this.a == pw5Var.a && this.b == pw5Var.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }
}

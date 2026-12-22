package org.telegram.ui.Opexgram;

public final class bi implements su3 {
    public final int a;
    public final String b;

    public bi(int i, String str) {
        this.a = i;
        this.b = str;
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

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ait(controlCode=");
        sb.append(this.a);
        sb.append(",url=");
        return w80.m(sb, this.b, ")");
    }
}

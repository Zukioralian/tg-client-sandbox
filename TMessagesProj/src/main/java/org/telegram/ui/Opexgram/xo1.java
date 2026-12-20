package org.telegram.ui.Opexgram;

public final class xo1 implements hk2 {
    public final boolean a;

    public xo1(boolean z) {
        this.a = z;
    }

    @Override // hk2
    public final p14 b() {
        return null;
    }

    @Override // hk2
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}

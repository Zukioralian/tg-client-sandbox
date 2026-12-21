package org.telegram.ui.Opexgram;

public final class uo extends Exception {
    public final boolean a;
    public final t02 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uo(int i, int i2, int i3, int i4, t02 t02Var, boolean z, cn cnVar) {
        super(r3.toString(), cnVar);
        StringBuilder s = xu0.s("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        xu0.w(s, i3, ", ", i4, ") ");
        s.append(t02Var);
        s.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = t02Var;
    }
}

package org.telegram.ui.Opexgram;

public final class uo extends Exception {
    public final boolean a;
    public final t02 b;

    public uo(int i, int i2, int i3, int i4, t02 t02Var, boolean z, cn cnVar) {
        super("AudioTrack init failed 0 Config(" + i + ", " + i2 + ", " + i3 + ", " + i4
                + ") " + t02Var + (z ? " (recoverable)" : ""), cnVar);
        this.a = z;
        this.b = t02Var;
    }
}

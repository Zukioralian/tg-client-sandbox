package org.telegram.ui.Opexgram;

public abstract class j83 extends bt0 {
    public final long p;

    public j83(s81 s81Var, y81 y81Var, t02 t02Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(s81Var, y81Var, 1, t02Var, i, obj, j, j2, str);
        t02Var.getClass();
        this.p = j3;
    }

    public long a() {
        long j = this.p;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean b() {
        throw null;
    }
}

package org.telegram.ui.Opexgram;

public final class zd0 extends ge0 {
    public final ge0 a;
    public final ge0 b;

    public zd0(ge0 ge0Var, ge0 ge0Var2) {
        this.a = ge0Var;
        ge0Var2.getClass();
        this.b = ge0Var2;
    }

    @Override // ge0
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}

package org.telegram.ui.Opexgram;

public final class ee0 extends ce0 {
    public final char a;
    public final char b;

    public ee0(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // ge0
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + ge0.d(this.a) + ge0.d(this.b) + "\")";
    }
}

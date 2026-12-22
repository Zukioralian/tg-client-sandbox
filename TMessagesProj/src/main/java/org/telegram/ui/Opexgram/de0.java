package org.telegram.ui.Opexgram;

public final class de0 extends ce0 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ de0(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // ge0
    public final boolean b(char c) {
        switch (this.a) {
            case 0:
                if (c == this.b) {
                }
                break;
            default:
                if (c != this.b) {
                }
                break;
        }
        return false;
    }

    @Override // ce0, ge0
    public final ge0 c() {
        switch (this.a) {
            case 0:
                return new de0(this.b, (byte) 1);
            default:
                return new de0(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ge0.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ge0.d(c) + "')";
        }
    }
}

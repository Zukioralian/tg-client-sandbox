package org.telegram.ui.Opexgram;

public final class ae0 extends ce0 {
    public static final ae0 c = new ae0("CharMatcher.any()", (byte) 0);
    public static final ae0 d = new ae0("CharMatcher.ascii()", (byte) 1);
    public static final ae0 e = new ae0("CharMatcher.javaIsoControl()", (byte) 2);
    public static final ae0 f = new ae0("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public ae0(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // ge0
    public final boolean b(char c2) {
        switch (this.b) {
            case 0:
                return true;
            case 1:
                return c2 <= 127;
            case 2:
                return c2 <= 31 || (c2 >= 127 && c2 <= 159);
            default:
                return false;
        }
    }

    @Override // ce0, ge0
    public final ge0 c() {
        switch (this.b) {
            case 0:
                return f;
            case 3:
                return c;
            default:
                return super.c();
        }
    }

    public final String toString() {
        return this.a;
    }
}

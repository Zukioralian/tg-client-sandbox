package org.telegram.ui.Opexgram;

public abstract class cx3 {
    public final /* synthetic */ byte a;
    public final int b;

    public /* synthetic */ cx3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static void c(StringBuilder sb) {
        sb.delete(0, sb.length());
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return a(this.b);
            default:
                return super.toString();
        }
    }

    public cx3 b() {
        return this;
    }
}

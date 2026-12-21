package org.telegram.ui.Opexgram;

public enum uv3 {
    c("TERMINATOR", new int[]{0, 0, 0}),
    d("NUMERIC", new int[]{10, 12, 14}),
    e("ALPHANUMERIC", new int[]{9, 11, 13}),
    f("STRUCTURED_APPEND", new int[]{0, 0, 0}),
    h("BYTE", new int[]{8, 16, 16}),
    l("ECI", new int[]{0, 0, 0}),
    n("KANJI", new int[]{8, 10, 12}),
    p("FNC1_FIRST_POSITION", new int[]{0, 0, 0}),
    r("FNC1_SECOND_POSITION", new int[]{0, 0, 0}),
    s("HANZI", new int[]{8, 10, 12});

    public final int[] a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    uv3(String str, int[] iArr) {
        this.a = iArr;
        this.b = r2;
    }

    public final int a(gu6 gu6Var) {
        byte b = gu6Var.a;
        return this.a[b <= 9 ? (char) 0 : b <= 26 ? (char) 1 : (char) 2];
    }
}

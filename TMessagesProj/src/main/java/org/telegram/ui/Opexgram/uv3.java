package org.telegram.ui.Opexgram;

public enum uv3 {
    TERMINATOR(0, new int[]{0, 0, 0}),
    NUMERIC(1, new int[]{10, 12, 14}),
    ALPHANUMERIC(2, new int[]{9, 11, 13}),
    STRUCTURED_APPEND(3, new int[]{0, 0, 0}),
    BYTE(4, new int[]{8, 16, 16}),
    ECI(7, new int[]{0, 0, 0}),
    KANJI(8, new int[]{8, 10, 12}),
    FNC1_FIRST_POSITION(5, new int[]{0, 0, 0}),
    FNC1_SECOND_POSITION(9, new int[]{0, 0, 0}),
    HANZI(13, new int[]{8, 10, 12});

    public static final uv3 c = TERMINATOR;
    public static final uv3 d = NUMERIC;
    public static final uv3 e = ALPHANUMERIC;
    public static final uv3 f = STRUCTURED_APPEND;
    public static final uv3 h = BYTE;
    public static final uv3 l = ECI;
    public static final uv3 n = KANJI;
    public static final uv3 p = FNC1_FIRST_POSITION;
    public static final uv3 r = FNC1_SECOND_POSITION;
    public static final uv3 s = HANZI;
    public static final uv3[] t = values();

    public final int[] a;
    public final byte b;

    uv3(int modeBits, int[] characterCountBits) {
        this.a = characterCountBits;
        this.b = (byte) modeBits;
    }

    public final int a(gu6 gu6Var) {
        byte b = gu6Var.a;
        return this.a[b <= 9 ? (char) 0 : b <= 26 ? (char) 1 : (char) 2];
    }
}

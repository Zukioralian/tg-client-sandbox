package org.telegram.ui.Opexgram;

public enum w77 {
    DOUBLE(x77.d, (byte) 1),
    FLOAT(x77.c, (byte) 5),
    INT64(x77.b, (byte) 0),
    UINT64(x77.b, (byte) 0),
    INT32(x77.a, (byte) 0),
    FIXED64(x77.b, (byte) 1),
    FIXED32(x77.a, (byte) 5),
    BOOL(x77.e, (byte) 0),
    STRING(x77.f, (byte) 2),
    GROUP(x77.n, (byte) 3),
    MESSAGE(x77.n, (byte) 2),
    BYTES(x77.h, (byte) 2),
    UINT32(x77.a, (byte) 0),
    ENUM(x77.l, (byte) 0),
    SFIXED32(x77.a, (byte) 5),
    SFIXED64(x77.b, (byte) 1),
    SINT32(x77.a, (byte) 0),
    SINT64(x77.b, (byte) 0);

    public static final w77 c = STRING;
    public static final w77 d = GROUP;
    public static final w77 e = MESSAGE;

    public final x77 a;
    public final byte b;

    w77(x77 x77Var, byte b) {
        this.a = x77Var;
        this.b = b;
    }
}

package org.telegram.ui.Opexgram;

public class w77 {
    public static final w77 DOUBLE = new w77("DOUBLE", 0, x77.d, (byte) 1);
    public static final w77 FLOAT = new w77("FLOAT", 1, x77.c, (byte) 5);
    public static final w77 INT64 = new w77("INT64", 2, x77.b, (byte) 0);
    public static final w77 UINT64 = new w77("UINT64", 3, x77.b, (byte) 0);
    public static final w77 INT32 = new w77("INT32", 4, x77.a, (byte) 0);
    public static final w77 FIXED64 = new w77("FIXED64", 5, x77.b, (byte) 1);
    public static final w77 FIXED32 = new w77("FIXED32", 6, x77.a, (byte) 5);
    public static final w77 BOOL = new w77("BOOL", 7, x77.e, (byte) 0);
    public static final s77 c = new s77("STRING", 8, x77.f, (byte) 2);
    public static final t77 d = new t77("GROUP", 9, x77.n, (byte) 3);
    public static final u77 e = new u77("MESSAGE", 10, x77.n, (byte) 2);
    public static final w77 BYTES = new w77("BYTES", 11, x77.h, (byte) 2);
    public static final w77 UINT32 = new w77("UINT32", 12, x77.a, (byte) 0);
    public static final w77 ENUM = new w77("ENUM", 13, x77.l, (byte) 0);
    public static final w77 SFIXED32 = new w77("SFIXED32", 14, x77.a, (byte) 5);
    public static final w77 SFIXED64 = new w77("SFIXED64", 15, x77.b, (byte) 1);
    public static final w77 SINT32 = new w77("SINT32", 16, x77.a, (byte) 0);
    public static final w77 SINT64 = new w77("SINT64", 17, x77.b, (byte) 0);

    public static final w77[] f = {
        DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL,
        c, d, e, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64
    };

    public final x77 a;
    public final byte b;
    private final String name;
    private final int ordinal;

    w77(String name, int ordinal, x77 type, byte wireType) {
        this.name = name;
        this.ordinal = ordinal;
        this.a = type;
        this.b = wireType;
    }

    public String name() {
        return this.name;
    }

    public int ordinal() {
        return this.ordinal;
    }

    public static w77[] values() {
        return f.clone();
    }
}

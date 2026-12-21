package org.telegram.ui.Opexgram;

public final class zz4 extends w52 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final zz4 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile vr4 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        zz4 zz4Var = new zz4();
        DEFAULT_INSTANCE = zz4Var;
        w52.j(zz4.class, zz4Var);
    }

    public static zz4 n() {
        return DEFAULT_INSTANCE;
    }

    public static xz4 v() {
        return (xz4) ((u52) DEFAULT_INSTANCE.c(5));
    }

    public final void A(int i) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i);
    }

    public final void B(long j) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j);
    }

    public final void C(String str) {
        this.valueCase_ = 5;
        this.value_ = str;
    }

    public final void D(wz4 wz4Var) {
        this.value_ = wz4Var;
        this.valueCase_ = 6;
    }

    @Override // w52
    public final Object c(int i) {
        vr4 vr4Var;
        switch (yz4.E(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new i85(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", wz4.class});
            case 3:
                return new zz4();
            case 4:
                return new xz4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                vr4 vr4Var2 = PARSER;
                if (vr4Var2 != null) {
                    return vr4Var2;
                }
                synchronized (zz4.class) {
                    vr4Var = PARSER;
                    if (vr4Var == null) {
                        vr4Var = new v52();
                        PARSER = vr4Var;
                    }
                }
                return vr4Var;
            default:
                f67.c();
                return null;
        }
    }

    public final boolean l() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final t60 m() {
        return this.valueCase_ == 8 ? (t60) this.value_ : t60.c;
    }

    public final double o() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float p() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int q() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long r() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String s() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final wz4 t() {
        return this.valueCase_ == 6 ? (wz4) this.value_ : wz4.m();
    }

    public final int u() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    public final void w(boolean z) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z);
    }

    public final void x(t60 t60Var) {
        this.valueCase_ = 8;
        this.value_ = t60Var;
    }

    public final void y(double d) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d);
    }

    public final void z(float f) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f);
    }
}

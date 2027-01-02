package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public final class y99 extends es6 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y99(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // es6
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!ca9.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!ca9.g) {
                    break;
                } else {
                    break;
                }
        }
        return ca9.o(j, obj);
    }

    @Override // es6
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ca9.g) {
                    ca9.j(obj, j, b);
                    break;
                } else {
                    ca9.h(j, obj, b);
                    break;
                }
            default:
                if (!ca9.g) {
                    ca9.j(obj, j, b);
                    break;
                } else {
                    ca9.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // es6
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // es6
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // es6
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ca9.g) {
                    ca9.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ca9.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ca9.g) {
                    ca9.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ca9.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // es6
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ca9.g) {
                    if (ca9.n(j, obj) == 0) {
                    }
                } else if (ca9.o(j, obj) == 0) {
                }
                break;
            default:
                if (ca9.g) {
                    if (ca9.n(j, obj) == 0) {
                    }
                } else if (ca9.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // es6
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // es6
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }


    @Override // es6
    public final boolean i() {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final double k(Object obj, long j) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final float p(Object obj, long j) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final void s(Object obj, long j, boolean z) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final void u(Object obj, long j, byte b) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final void v(Object obj, long j, double d) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final void w(Object obj, long j, float f) {
        throw new AbstractMethodError();
    }

    @Override // es6
    public final boolean x(Object obj, long j) {
        throw new AbstractMethodError();
    }
}

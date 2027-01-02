package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public final class cs6 extends es6 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs6(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // es6
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fs6.g) {
                    break;
                } else if (((byte) ((fs6.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
                }
                break;
            default:
                if (fs6.g) {
                    break;
                } else if (((byte) ((fs6.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
                }
                break;
        }
        return fs6.e(j, obj);
    }

    @Override // es6
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // es6
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // es6
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fs6.g) {
                    fs6.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fs6.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fs6.g) {
                    fs6.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fs6.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // es6
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fs6.g) {
                    fs6.l(j, obj, b);
                    break;
                } else {
                    fs6.k(j, obj, b);
                    break;
                }
            default:
                if (!fs6.g) {
                    fs6.l(j, obj, b);
                    break;
                } else {
                    fs6.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // es6
    public final void f(Object obj, long j, double d) {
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
    public final void g(Object obj, long j, float f) {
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
    public final boolean i() {
        byte b = this.b;
        return false;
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

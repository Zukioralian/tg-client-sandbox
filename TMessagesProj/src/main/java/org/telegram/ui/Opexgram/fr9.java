package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public final class fr9 extends es6 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fr9(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // es6
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // es6
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // es6
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gr9.g) {
                    gr9.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gr9.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!gr9.g) {
                    gr9.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gr9.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // es6
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!gr9.g) {
                    gr9.d(obj, j, b);
                    break;
                } else {
                    gr9.c(obj, j, b);
                    break;
                }
            default:
                if (!gr9.g) {
                    gr9.d(obj, j, b);
                    break;
                } else {
                    gr9.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // es6
    public final void v(Object obj, long j, double d) {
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
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // es6
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!gr9.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!gr9.g) {
                    break;
                } else {
                    break;
                }
        }
        return gr9.k(obj, j);
    }


    @Override // es6
    public final boolean i() {
        throw new AbstractMethodError();
    }
}

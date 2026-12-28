package org.telegram.ui.Opexgram;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

public final class ds6 extends es6 {
    public ds6(Unsafe unsafe) {
        super(unsafe);
    }
    @Override // es6
    public final boolean h() {
        if (!super.h()) {
            return false;
        }
        try {
            Class<?> cls = this.a.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            fs6.i(th);
            return false;
        }
    }

    @Override // es6
    public final boolean i() {
        Unsafe unsafe = this.a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (fs6.c() != null) {
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        fs6.i(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                fs6.i(th2);
            }
        }
        return false;
    }

    @Override
    public final double k(Object obj, long j) {
        throw new AbstractMethodError();
    }

    @Override
    public final float p(Object obj, long j) {
        throw new AbstractMethodError();
    }

    @Override
    public final void s(Object obj, long j, boolean z) {
        throw new AbstractMethodError();
    }

    @Override
    public final void u(Object obj, long j, byte b) {
        throw new AbstractMethodError();
    }

    @Override
    public final void v(Object obj, long j, double d) {
        throw new AbstractMethodError();
    }

    @Override
    public final void w(Object obj, long j, float f) {
        throw new AbstractMethodError();
    }

    @Override
    public final boolean x(Object obj, long j) {
        throw new AbstractMethodError();
    }
}

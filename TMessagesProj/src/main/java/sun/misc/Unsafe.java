package sun.misc;

import java.lang.reflect.Field;

/**
 * Compile-time stand-in for the platform's {@code sun.misc.Unsafe}.
 *
 * The decompiled APK references {@code sun.misc.Unsafe} directly (via the
 * obfuscated coroutine internals). The Android runtime provides the real class
 * through the boot class loader, so this source is only needed to satisfy
 * javac; it must never be executed.
 */
public class Unsafe {
    public static final Unsafe theUnsafe = null;

    public static Unsafe getUnsafe() {
        throw new UnsupportedOperationException();
    }

    public long objectFieldOffset(Field field) {
        throw new UnsupportedOperationException();
    }

    public Object getObject(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public Object getObjectVolatile(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putObject(Object o, long offset, Object x) {
        throw new UnsupportedOperationException();
    }

    public void putObjectVolatile(Object o, long offset, Object x) {
        throw new UnsupportedOperationException();
    }

    public int getInt(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public int getIntVolatile(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putInt(Object o, long offset, int x) {
        throw new UnsupportedOperationException();
    }

    public void putIntVolatile(Object o, long offset, int x) {
        throw new UnsupportedOperationException();
    }

    public boolean getBoolean(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putBoolean(Object o, long offset, boolean x) {
        throw new UnsupportedOperationException();
    }

    public byte getByte(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putByte(Object o, long offset, byte x) {
        throw new UnsupportedOperationException();
    }

    public float getFloat(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putFloat(Object o, long offset, float x) {
        throw new UnsupportedOperationException();
    }

    public double getDouble(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putDouble(Object o, long offset, double x) {
        throw new UnsupportedOperationException();
    }

    public long getLong(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public long getLongVolatile(Object o, long offset) {
        throw new UnsupportedOperationException();
    }

    public void putLong(Object o, long offset, long x) {
        throw new UnsupportedOperationException();
    }

    public void putLongVolatile(Object o, long offset, long x) {
        throw new UnsupportedOperationException();
    }

    public boolean compareAndSwapObject(Object o, long offset, Object expected, Object x) {
        throw new UnsupportedOperationException();
    }

    public boolean compareAndSwapInt(Object o, long offset, int expected, int x) {
        throw new UnsupportedOperationException();
    }

    public boolean compareAndSwapLong(Object o, long offset, long expected, long x) {
        throw new UnsupportedOperationException();
    }

    public int arrayBaseOffset(Class<?> arrayClass) {
        throw new UnsupportedOperationException();
    }

    public int arrayIndexScale(Class<?> arrayClass) {
        throw new UnsupportedOperationException();
    }

    public Object allocateInstance(Class<?> cls) {
        throw new UnsupportedOperationException();
    }
}

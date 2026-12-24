package org.telegram.ui.Opexgram;

public enum cb8 implements vx8 {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    cb8(int i) {
        this.a = (byte) i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + cb8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

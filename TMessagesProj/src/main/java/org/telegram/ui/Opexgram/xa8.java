package org.telegram.ui.Opexgram;

public enum xa8 implements vx8 {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    xa8(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + xa8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

package org.telegram.ui.Opexgram;

public enum za8 implements vx8 {
    RESULT_UNKNOWN(0),
    RESULT_SUCCESS(1),
    RESULT_FAIL(2),
    RESULT_SKIPPED(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    za8(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + za8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

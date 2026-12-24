package org.telegram.ui.Opexgram;

public enum db8 implements vx8 {
    LANDMARK_UNKNOWN(0),
    LANDMARK_NONE(1),
    LANDMARK_ALL(2),
    LANDMARK_CONTOUR(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    db8(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + db8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

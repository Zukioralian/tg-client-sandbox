package org.telegram.ui.Opexgram;

public enum km8 implements vx8 {
    UNKNOWN_FORMAT(0),
    CONTACT_INFO(1),
    EMAIL(2),
    ISBN(3),
    PHONE(4),
    PRODUCT(5),
    SMS(6),
    TEXT(7),
    URL(8),
    WIFI(9),
    GEO(10),
    CALENDAR_EVENT(11),
    DRIVER_LICENSE(12),
    BOARDING_PASS(13);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    km8(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + km8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

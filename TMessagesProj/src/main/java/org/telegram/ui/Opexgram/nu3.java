package org.telegram.ui.Opexgram;

public enum nu3 implements r45 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(0),
    DATA_MESSAGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    nu3(int i) {
        this.a = (byte) (i);
    }

    @Override // r45
    public final int a() {
        return this.a;
    }
}

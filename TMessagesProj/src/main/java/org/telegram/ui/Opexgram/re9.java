package org.telegram.ui.Opexgram;

public enum re9 implements hr7 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);

    public static final re9 b = TYPE_THIN;

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    re9(int i) {
        this.a = (byte) i;
    }

    @Override // hr7
    public final int zza() {
        return this.a;
    }
}

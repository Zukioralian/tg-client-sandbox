package org.telegram.ui.Opexgram;

public enum m29 implements mt7 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    m29(int i) {
        this.a = (byte) (i);
    }

    @Override // mt7
    public final int zza() {
        return this.a;
    }
}

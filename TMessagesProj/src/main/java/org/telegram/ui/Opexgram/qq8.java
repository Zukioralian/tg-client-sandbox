package org.telegram.ui.Opexgram;

public enum qq8 implements mh7 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_THIN(1),
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    qq8(int i) {
        this.a = (byte) (i);
    }

    @Override // mh7
    public final int zza() {
        return this.a;
    }
}

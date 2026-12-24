package org.telegram.ui.Opexgram;

public enum tl8 implements vx8 {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    tl8(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + tl8.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

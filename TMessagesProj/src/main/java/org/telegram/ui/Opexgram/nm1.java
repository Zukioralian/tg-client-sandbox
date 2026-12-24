package org.telegram.ui.Opexgram;

public enum nm1 implements qc {
    /* JADX INFO: Fake field, exist only in values array */
    ED256(-260),
    /* JADX INFO: Fake field, exist only in values array */
    ED512(-261),
    /* JADX INFO: Fake field, exist only in values array */
    ED25519(-8),
    /* JADX INFO: Fake field, exist only in values array */
    ES256(-7),
    /* JADX INFO: Fake field, exist only in values array */
    ECDH_HKDF_256(-25),
    /* JADX INFO: Fake field, exist only in values array */
    ES384(-35),
    /* JADX INFO: Fake field, exist only in values array */
    ES512(-36);

    public final short a;

    /* JADX WARN: Multi-variable type inference failed */
    nm1(int i) {
        this.a = (short) (i);
    }

    @Override // qc
    public final int a() {
        return this.a;
    }
}

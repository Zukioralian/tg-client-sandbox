package org.telegram.ui.Opexgram;

public final class tv5 extends jh6 {
    public final short c;
    public final short d;

    public tv5(jh6 jh6Var, int i, int i2) {
        super(jh6Var);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // jh6
    public final void a(qx qxVar, byte[] bArr) {
        qxVar.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}

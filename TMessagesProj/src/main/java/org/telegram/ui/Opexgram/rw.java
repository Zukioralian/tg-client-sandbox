package org.telegram.ui.Opexgram;

public final class rw extends jh6 {
    public final int c;
    public final int d;

    public rw(jh6 jh6Var, int i, int i2) {
        super(jh6Var);
        this.c = i;
        this.d = i2;
    }

    @Override // jh6
    public final void a(qx qxVar, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                qxVar.b(31, 5);
                if (i2 > 62) {
                    qxVar.b(i2 - 31, 16);
                } else if (i == 0) {
                    qxVar.b(Math.min(i2, 31), 5);
                } else {
                    qxVar.b(i2 - 31, 5);
                }
            }
            qxVar.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.c);
        sb.append("::");
        sb.append((this.c + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}

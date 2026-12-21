package org.telegram.ui.Opexgram;

public final class un2 extends v0 {
    public final tn2 a = new tn2();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public un2(int i) {
        this.c = i;
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // v0
    public final void d() {
        this.a.f = this.b.toString();
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        int i;
        int i2 = jk1Var.e;
        String str = jk1Var.a;
        int length = str.length();
        if (jk1Var.g < 4) {
            int i3 = i2;
            while (true) {
                if (i3 >= length) {
                    i = length - i2;
                    break;
                }
                if ('$' != str.charAt(i3)) {
                    i = i3 - i2;
                    break;
                }
                i3++;
            }
            int i4 = this.c;
            if (i == i4 && ly8.b(' ', str, i2 + i4, length) == length) {
                return new cv0(-1, -1, true);
            }
        }
        return cv0.a(jk1Var.b);
    }
}

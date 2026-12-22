package org.telegram.ui.Opexgram;

public final class uk implements mf1 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uk(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // mf1
    public final void a(ce6 ce6Var, ce6 ce6Var2, int i) {
        String.valueOf(this.a);
        n14 wo1Var = i == 1 ? new wo1() : new x96();
        n14 n14Var = ce6Var.e;
        while (n14Var != null && n14Var != ce6Var2) {
            n14 n14Var2 = n14Var.e;
            wo1Var.b(n14Var);
            n14Var = n14Var2;
        }
        wo1Var.e();
        n14 n14Var3 = ce6Var.e;
        wo1Var.e = n14Var3;
        if (n14Var3 != null) {
            n14Var3.d = wo1Var;
        }
        wo1Var.d = ce6Var;
        ce6Var.e = wo1Var;
        n14 n14Var4 = ce6Var.a;
        wo1Var.a = n14Var4;
        if (wo1Var.e == null) {
            n14Var4.c = wo1Var;
        }
    }

    @Override // mf1
    public final char b() {
        return this.a;
    }

    @Override // mf1
    public final int c() {
        return 1;
    }

    @Override // mf1
    public final int d(lf1 lf1Var, lf1 lf1Var2) {
        if (lf1Var.d || lf1Var2.c) {
            int i = lf1Var2.h;
            if (i % 3 != 0 && (lf1Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (lf1Var.g < 2 || lf1Var2.g < 2) ? 1 : 2;
    }

    @Override // mf1
    public final char e() {
        return this.a;
    }

    public uk(char c) {
        this.a = c;
    }
}

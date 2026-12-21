package org.telegram.ui.Opexgram;

public final class i01 implements g44 {
    public final String a;

    public /* synthetic */ i01(String str) {
        this.a = str;
    }

    public static i01 a(sr4 sr4Var) {
        String str;
        sr4Var.O(2);
        int A = sr4Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((sr4Var.A() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        return new i01(xu0.r(A2, A2 < 10 ? ".0" : ".", sb));
    }

    @Override // g44
    public final Object J() {
        throw new rp2(this.a);
    }
}

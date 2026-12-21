package org.telegram.ui.Opexgram;

public final class mv3 {
    public final uv3 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ di e;

    public mv3(di diVar, uv3 uv3Var, int i, int i2, int i3) {
        this.e = diVar;
        this.a = uv3Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        uv3 uv3Var = this.a;
        uv3 uv3Var2 = uv3.h;
        int i = this.d;
        if (uv3Var != uv3Var2) {
            return i;
        }
        ax1 ax1Var = (ax1) this.e.d;
        om1 om1Var = (om1) ax1Var.c;
        String str = (String) ax1Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(om1Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        uv3 uv3Var = this.a;
        sb.append(uv3Var);
        sb.append('(');
        ax1 ax1Var = (ax1) this.e.d;
        if (uv3Var == uv3.l) {
            om1 om1Var = (om1) ax1Var.c;
            sb.append(om1Var.a[this.c].charset().displayName());
        } else {
            String str = (String) ax1Var.b;
            int i = this.d;
            int i2 = this.b;
            String substring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) < ' ' || substring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(substring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}

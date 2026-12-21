package org.telegram.ui.Opexgram;

public final class kv3 {
    public final char a;
    public final int b;
    public final kv3 c;
    public final int d;

    public kv3(char c, om1 om1Var, int i, kv3 kv3Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = kv3Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(om1Var.a[i].charset()).length;
        length = (kv3Var == null ? 0 : kv3Var.b) != i ? length + 3 : length;
        this.d = kv3Var != null ? length + kv3Var.d : length;
    }
}

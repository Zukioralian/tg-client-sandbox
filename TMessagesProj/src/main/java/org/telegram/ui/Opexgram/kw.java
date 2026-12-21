package org.telegram.ui.Opexgram;

public final class kw {
    public int a;
    public int b;
    public String c;

    public static n0 a() {
        n0 n0Var = new n0();
        n0Var.b = 0;
        n0Var.c = "";
        return n0Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = kq7.a;
        es7 es7Var = uk7.c;
        Integer valueOf = Integer.valueOf(i);
        return nv1.m("Response Code: ", (!es7Var.containsKey(valueOf) ? uk7.RESPONSE_CODE_UNSPECIFIED : (uk7) es7Var.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}

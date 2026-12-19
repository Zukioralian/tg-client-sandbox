package org.telegram.ui.Opexgram;
import org.telegram.tgnet.TLObject;

public abstract class cc4 {
    public static TLObject a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? new rb4((byte) 2) : new rb4((byte) 0) : new rb4((byte) 1) : new rb4((byte) 3);
    }

    public static zb4 b(String str, String str2, String str3, String str4) {
        zb4 zb4Var = new zb4();
        zb4Var.b = "";
        if (str == null) {
            str = "";
        }
        zb4Var.b = str;
        if (str2 != null) {
            zb4Var.a |= 8;
            zb4Var.c = str2;
        }
        if (str3 != null) {
            zb4Var.a |= 1;
            zb4Var.d = str3;
        }
        if (str4 != null) {
            zb4Var.a |= 2;
            zb4Var.e = str4;
        }
        return zb4Var;
    }
}

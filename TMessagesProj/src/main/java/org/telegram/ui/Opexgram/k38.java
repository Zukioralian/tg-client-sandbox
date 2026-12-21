package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;

public abstract class k38 {
    public static y81 a(xc5 xc5Var, String str, c85 c85Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = k39.d(str, c85Var.c);
        long j = c85Var.a;
        long j2 = c85Var.b;
        String a = xc5Var.a();
        if (a == null) {
            a = k39.d(((fv) xc5Var.b.get(0)).a, c85Var.c).toString();
        }
        String str2 = a;
        wy8.l(d, "The uri must be set.");
        return new y81(d, 1, null, lb5.h, j, j2, str2, i);
    }
}

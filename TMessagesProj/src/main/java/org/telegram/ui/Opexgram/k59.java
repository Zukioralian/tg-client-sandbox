package org.telegram.ui.Opexgram;

public abstract class k59 {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            f67.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            f67.j(x93.j("null value in entry: ", obj.toString(), "=null"));
        }
    }
}

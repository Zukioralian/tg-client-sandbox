package org.telegram.ui.Opexgram;

public final class ha5 {
    public static String a(t42 t42Var) {
        String obj = t42Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}

package org.telegram.ui.Opexgram;

public final class h96 {
    public static final h96 e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        h96 h96Var = new h96();
        h96Var.a = true;
        h96Var.b = true;
        h96Var.c = false;
        h96Var.d = false;
        e = h96Var;
        h96Var.a = true;
        h96Var.b = true;
        h96Var.c = false;
        h96Var.d = false;
    }

    public static String a(String str, Class cls, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a(componentType.getName(), componentType, z));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        }
        if (!z) {
            return str.replace('$', '.');
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        return str.replace('$', '.');
    }
}

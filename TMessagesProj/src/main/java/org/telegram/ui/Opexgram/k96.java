package org.telegram.ui.Opexgram;

public abstract class k96 {
    public static void a(StringBuilder sb, Object obj, v32 v32Var) {
        if (v32Var != null) {
            sb.append((CharSequence) v32Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }
}

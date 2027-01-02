package org.telegram.ui.Opexgram;

import java.util.Objects;

public abstract class ry8 {
    public static boolean a(xu4 xu4Var, xu4 xu4Var2) {
        if (xu4Var == null) {
            if (xu4Var2 == null) {
                return true;
            }
        } else if (xu4Var2 != null) {
            String str = xu4Var.d;
            String str2 = xu4Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(xu4Var.a), Objects.toString(xu4Var2.a)) && Objects.equals(xu4Var.c, xu4Var2.c) && Boolean.valueOf(xu4Var.e).equals(Boolean.valueOf(xu4Var2.e)) && Boolean.valueOf(xu4Var.f).equals(Boolean.valueOf(xu4Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(xu4 xu4Var) {
        if (xu4Var == null) {
            return 0;
        }
        String str = xu4Var.d;
        return str != null ? str.hashCode() : Objects.hash(new Object[]{xu4Var.a, xu4Var.c, Boolean.valueOf(xu4Var.e), Boolean.valueOf(xu4Var.f)});
    }
}

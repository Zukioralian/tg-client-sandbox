package org.telegram.ui.Opexgram;
import java.util.regex.Pattern;

public final class j57 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final sr4 a = new sr4();
    public final StringBuilder b = new StringBuilder();

    public static String a(sr4 sr4Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = sr4Var.b;
        int i2 = sr4Var.c;
        while (i < i2 && !z) {
            char c2 = (char) sr4Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        sr4Var.O(i - sr4Var.b);
        return sb.toString();
    }

    public static String b(sr4 sr4Var, StringBuilder sb) {
        c(sr4Var);
        if (sr4Var.a() == 0) {
            return null;
        }
        String a = a(sr4Var, sb);
        return !a.isEmpty() ? a : String.valueOf((char) sr4Var.A());
    }

    public static void c(sr4 sr4Var) {
        while (true) {
            for (boolean z = true; sr4Var.a() > 0 && z; z = false) {
                int i = sr4Var.b;
                byte[] bArr = sr4Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    sr4Var.O(1);
                } else {
                    int i2 = sr4Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            sr4Var.O(i2 - sr4Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}

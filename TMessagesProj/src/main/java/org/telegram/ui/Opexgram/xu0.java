package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.utils.server.config.ConfigBoolean;
import org.telegram.utils.server.config.ConfigFloat;
import org.telegram.utils.server.config.ConfigInt;
import org.telegram.utils.server.config.ConfigLong;
import org.telegram.utils.server.config.ConfigLongSet;
import org.telegram.utils.server.config.ConfigString;
import org.telegram.utils.server.config.ConfigStringSet;
import org.telegram.utils.server.config.ConfigTime;

public abstract /* synthetic */ class xu0 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        try {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static void C(dl1 dl1Var, dl1 dl1Var2) {
        if (dl1Var != dl1Var2) {
            if (dl1Var2 != null) {
                dl1Var2.d((gl1) null);
            }
            if (dl1Var != null) {
                dl1Var.c((gl1) null);
            }
        }
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) != 0) {
                }
                break;
            case 2:
                if ((i2 & 1) != 0) {
                }
                break;
            case 3:
                if (i3 % 3 == 0) {
                }
                break;
            case 4:
                if ((i2 + i3) % 3 == 0) {
                }
                break;
            case 5:
                if ((((i3 / 3) + (i2 / 2)) & 1) != 0) {
                }
                break;
            case 6:
                if ((i2 * i3) % 6 == 0) {
                }
                break;
            case 7:
                if ((i2 * i3) % 6 < 3) {
                }
                break;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) != 0) {
                }
                break;
        }
        return true;
    }

    public static String b(char c, String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = str.charAt(i);
            if (!Character.isLetter(charAt)) {
                i++;
            } else if (!Character.isUpperCase(charAt)) {
                char upperCase = Character.toUpperCase(charAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static ConfigBoolean.Builder d() {
        return new ConfigBoolean.Builder(0);
    }

    public static ConfigFloat.Builder e() {
        return new ConfigFloat.Builder(0);
    }

    public static ConfigInt.Builder f() {
        return new ConfigInt.Builder(0);
    }

    public static ConfigLong.Builder g() {
        return new ConfigLong.Builder(0);
    }

    public static ConfigLongSet.Builder h() {
        return new ConfigLongSet.Builder(0);
    }

    public static ConfigString.Builder i() {
        return new ConfigString.Builder(0);
    }

    public static ConfigStringSet.Builder j() {
        return new ConfigStringSet.Builder(0);
    }

    public static ConfigTime.Builder k() {
        return new ConfigTime.Builder(0);
    }

    public static float l(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int m(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int n(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static Bundle o(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static String p(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String q(int i, String str) {
        return i + str;
    }

    public static String r(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static StringBuilder s(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void t(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj == null) {
            return;
        }
        be4.c();
    }

    public static void v(String str, String str2, String str3) {
        ak7.f(str3, str + str2);
    }

    public static void w(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str) {
        try {
        sQLiteDatabase.executeFast(str).stepThis().dispose();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        try {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        try {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}

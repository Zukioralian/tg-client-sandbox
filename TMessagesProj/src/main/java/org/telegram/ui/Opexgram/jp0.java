package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public abstract class jp0 {
    public static final String[] a = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    public static Calendar a(int i) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault(), Locale.US);
        calendar.setTimeInMillis(i * 1000);
        return calendar;
    }

    public static String b(int i) {
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 11:
            case 12:
            case 13:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case 20:
                return "</a>";
            case 7:
                return "</strong>";
            case 8:
                return "</em>";
            case 9:
                return "</code>";
            case 10:
                return "</pre>";
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return "</u>";
            case 16:
                return "</s>";
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return "</blockquote>";
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
            default:
                return "";
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return "</span></span>";
        }
    }

    public static String c(String str, String str2, String str3) {
        boolean z = true;
        boolean z2 = str == null || str.isEmpty();
        if (str2 != null && !str2.isEmpty()) {
            z = false;
        }
        if (z2 && z) {
            return str3;
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            str = "";
        }
        x93.w(-61368513467944L, str, sb);
        if (z) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    public static String d(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return "<a href=\"\" onclick=\"return ShowNotLoadedEmoji();\">";
        }
        if ("unavailable".equals(str)) {
            return "<a href=\"\" onclick=\"return ShowNotAvailableEmoji();\">";
        }
        return "<a href = \"" + str2 + str + "\">";
    }

    public static String e(int i, char c, char c2, char c3) {
        Calendar a2 = a(i);
        return i(2, a2.get(5)) + c + i(2, a2.get(2) + 1) + c + i(4, a2.get(1)) + c3 + i(2, a2.get(11)) + c2 + i(2, a2.get(12)) + c2 + i(2, a2.get(13));
    }

    public static String f(int i) {
        Calendar a2 = a(i);
        int i2 = (a2.get(16) + a2.get(15)) / 60000;
        char c = i2 < 0 ? '-' : '+';
        int abs = Math.abs(i2);
        return e(i, '.', ':', ' ') + " UTC" + c + i(2, abs / 60) + ":" + i(2, abs % 60);
    }

    public static String g(long j) {
        long j2 = j / 3600;
        long j3 = (j % 3600) / 60;
        long j4 = j % 60;
        if (j2 <= 0) {
            return j3 + ":" + i(2, j4);
        }
        return j2 + ":" + i(2, j3) + ":" + i(2, j4);
    }

    public static String h(long j) {
        if (j >= 1024) {
            return j < 1048576 ? String.format(Locale.US, "%.1f KB", Double.valueOf(j / 1024.0d)) : j < 1073741824 ? String.format(Locale.US, "%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format(Locale.US, "%.1f GB", Double.valueOf(j / 1.073741824E9d));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        return x93.l(sb, -61222484579880L);
    }

    public static String i(int i, long j) {
        String valueOf = String.valueOf(j);
        if (valueOf.length() >= i) {
            return valueOf;
        }
        StringBuilder sb = new StringBuilder(i);
        for (int length = valueOf.length(); length < i; length++) {
            sb.append('0');
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static int j(long j) {
        return new int[]{0, 7, 4, 1, 6, 3, 5}[(int) Math.abs(j % 7)];
    }

    public static boolean k(int i, int i2) {
        Calendar a2 = a(i);
        Calendar a3 = a(i2);
        return a2.get(1) == a3.get(1) && a2.get(6) == a3.get(6);
    }

    public static String l(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                sb.append("<br>");
            } else if (charAt == '\"') {
                sb.append("&quot;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else if (charAt == '\'') {
                sb.append("&apos;");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt < ' ') {
                sb.append("&#x");
                sb.append((char) ((charAt >> 4) + 48));
                int i2 = charAt & 15;
                sb.append((char) (i2 >= 10 ? i2 + 55 : i2 + 48));
                sb.append(';');
            } else if (charAt == 8232 || charAt == 8233) {
                sb.append("<br>");
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}

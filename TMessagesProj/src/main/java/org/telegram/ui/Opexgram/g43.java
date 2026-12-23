package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

public abstract class g43 {
    public static final String[] a = {"official", "officia", "video", "audio", "lyrics", "lyric", "visualizer", "hd", "hq", "4k", "mp3", "kbps", "explicit", "clean version", "clip", "\u043c\u0443\u0437\u044b\u043a\u0430", "\u043f\u0440\u0435\u043c\u044c\u0435\u0440\u0430", "\u043a\u043b\u0438\u043f", "\u0442\u0435\u043a\u0441\u0442 \u043f\u0435\u0441\u043d\u0438"};
    public static final String[] b = {" \u2014 ", " \u2013 ", " - ", " _ ", " | ", "_-_"};
    public static final String[] c = {"remaster", "version", "edit", "mix", "live", "mono", "stereo", "radio", "acoustic", "demo", "single", "deluxe", "bonus"};
    public static final String[] d = {" x ", " and ", " \u0438 ", " vs ", " vs. ", " with "};
    public static final String[] e = {".mp3", ".m4a", ".flac", ".ogg", ".opus", ".wav", ".aac", ".wma", ".alac"};

    public static void a(ArrayList arrayList, HashSet hashSet, String str, String str2, int i, boolean z) {
        if (TextUtils.isEmpty(str2) || arrayList.size() >= 5) {
            return;
        }
        if (z || !TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder(li7.a(z ? -203909888087592L : -203922772989480L));
            Locale locale = Locale.ROOT;
            sb.append(str.toLowerCase(locale));
            sb.append('|');
            sb.append(str2.toLowerCase(locale));
            sb.append('|');
            sb.append(i);
            if (hashSet.add(sb.toString())) {
                arrayList.add(new f43(i, str, str2, z));
            }
        }
    }

    public static String[] b(String str) {
        StringBuilder sb = new StringBuilder(" ");
        sb.append(e(str).toLowerCase(Locale.ROOT).replace('&', ','));
        String l = sb.append(li7.a(-203884118283816L)).toString();
        int i = 0;
        while (true) {
            String[] strArr = d;
            if (i >= strArr.length) {
                break;
            }
            l = l.replace(strArr[i], ",");
            i++;
        }
        String[] split = l.split(",");
        for (int i2 = 0; i2 < split.length; i2++) {
            split[i2] = c(split[i2]);
        }
        return split;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(charAt);
                z = false;
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public static String d(String str) {
        String lowerCase = e(str).toLowerCase(Locale.ROOT);
        if (lowerCase.indexOf(40) >= 0) {
            StringBuilder sb = new StringBuilder(lowerCase.length());
            int i = 0;
            while (i < lowerCase.length()) {
                char charAt = lowerCase.charAt(i);
                int indexOf = charAt == '(' ? lowerCase.indexOf(41, i + 1) : -1;
                if (indexOf < 0) {
                    sb.append(charAt);
                    i++;
                } else {
                    sb.append(' ');
                    i = indexOf + 1;
                }
            }
            lowerCase = sb.toString();
        }
        int indexOf2 = lowerCase.indexOf(" - ");
        if (indexOf2 > 0) {
            String substring = lowerCase.substring(indexOf2 + 3);
            int i2 = 0;
            while (true) {
                String[] strArr = c;
                if (i2 >= strArr.length) {
                    break;
                }
                if (substring.contains(strArr[i2])) {
                    lowerCase = lowerCase.substring(0, indexOf2);
                    break;
                }
                i2++;
            }
        }
        return c(lowerCase);
    }

    public static String e(String str) {
        boolean z;
        boolean z2;
        char charAt;
        char charAt2;
        char charAt3;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String g = g(str.trim());
        int i = 0;
        while (i < g.length() && i < 3 && Character.isDigit(g.charAt(i))) {
            i++;
        }
        if (i != 0 && i < g.length()) {
            boolean z3 = false;
            while (i < g.length() && ((charAt3 = g.charAt(i)) == '.' || charAt3 == ')' || charAt3 == '-' || charAt3 == ' ' || charAt3 == '_')) {
                i++;
                z3 = true;
            }
            if (z3 && i < g.length()) {
                g = g.substring(i);
            }
        }
        char c2 = '{';
        if (g.indexOf(40) >= 0 || g.indexOf(91) >= 0 || g.indexOf(123) >= 0) {
            StringBuilder sb = new StringBuilder(g.length());
            int i2 = 0;
            while (i2 < g.length()) {
                char charAt4 = g.charAt(i2);
                int i3 = charAt4 == '(' ? 41 : charAt4 == '[' ? 93 : charAt4 == c2 ? 125 : 0;
                if (i3 == 0) {
                    sb.append(charAt4);
                    i2++;
                } else {
                    int i4 = i2 + 1;
                    int indexOf = g.indexOf(i3, i4);
                    if (indexOf < 0) {
                        sb.append(charAt4);
                        i2 = i4;
                    } else {
                        String lowerCase = g.substring(i4, indexOf).toLowerCase(Locale.ROOT);
                        int i5 = 0;
                        while (true) {
                            String[] strArr = a;
                            if (i5 >= strArr.length) {
                                if (lowerCase.length() <= 6) {
                                    z2 = false;
                                    for (int i6 = 0; i6 < lowerCase.length(); i6++) {
                                        char charAt5 = lowerCase.charAt(i6);
                                        if (Character.isDigit(charAt5)) {
                                            z2 = true;
                                        } else if (charAt5 != ' ' && charAt5 != 'k' && charAt5 != 'b' && charAt5 != 'p' && charAt5 != 's') {
                                        }
                                    }
                                }
                                z2 = false;
                                break;
                            }
                            if (lowerCase.contains(strArr[i5])) {
                                z2 = true;
                                break;
                            }
                            i5++;
                        }
                        int i7 = indexOf + 1;
                        if (!z2) {
                            sb.append((CharSequence) g, i2, i7);
                        }
                        i2 = i7;
                        c2 = '{';
                    }
                }
            }
            z = true;
            g = sb.toString();
        } else {
            z = true;
        }
        String lowerCase2 = g.toLowerCase(Locale.ROOT);
        String[] strArr2 = {"feat.", "feat ", "ft.", "ft ", "featuring "};
        int i8 = -1;
        for (int i9 = 0; i9 < 5; i9++) {
            int indexOf2 = lowerCase2.indexOf(strArr2[i9]);
            if (indexOf2 > 0 && (((charAt2 = g.charAt(indexOf2 - 1)) == ' ' || charAt2 == '(' || charAt2 == '[') && (i8 < 0 || indexOf2 < i8))) {
                i8 = indexOf2;
            }
        }
        if (i8 > 0) {
            while (true) {
                if (i8 <= 0) {
                    break;
                }
                char charAt6 = g.charAt(i8 - 1);
                if (charAt6 != ' ' && charAt6 != '(' && charAt6 != '[' && charAt6 != ',' && charAt6 != '-') {
                    g = g.substring(0, i8);
                    break;
                }
                i8--;
            }
        }
        StringBuilder sb2 = new StringBuilder(g.length());
        for (int i10 = 0; i10 < g.length(); i10++) {
            char charAt7 = g.charAt(i10);
            if (Character.isLetterOrDigit(charAt7) || charAt7 == ' ' || charAt7 == '\'' || charAt7 == '&' || charAt7 == '.' || charAt7 == ',' || charAt7 == '!' || charAt7 == '?' || charAt7 == '-' || charAt7 == '|' || charAt7 == '(' || charAt7 == ')') {
                sb2.append(charAt7);
            } else if (charAt7 == 8211 || charAt7 == 8212 || charAt7 == 8210 || charAt7 == 8213) {
                sb2.append('-');
            } else if (!Character.isHighSurrogate(charAt7) && !Character.isLowSurrogate(charAt7)) {
                sb2.append(' ');
            }
        }
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder(sb3.length());
        boolean z4 = false;
        for (int i11 = 0; i11 < sb3.length(); i11++) {
            char charAt8 = sb3.charAt(i11);
            if (charAt8 == ' ' || charAt8 == '\t' || charAt8 == '\n') {
                z4 = sb4.length() > 0 ? z : false;
            } else {
                if (z4) {
                    sb4.append(' ');
                    z4 = false;
                }
                sb4.append(charAt8);
            }
        }
        while (sb4.length() > 0 && ((charAt = sb4.charAt(sb4.length() - 1)) == '-' || charAt == ' ' || charAt == ',' || charAt == '.')) {
            sb4.setLength(sb4.length() - 1);
        }
        return sb4.toString().trim();
    }

    public static String[] f(String str) {
        int i = 0;
        while (true) {
            String[] strArr = b;
            if (i >= strArr.length) {
                return null;
            }
            int indexOf = str.indexOf(strArr[i]);
            if (indexOf > 0) {
                String trim = str.substring(0, indexOf).trim();
                String trim2 = str.substring(strArr[i].length() + indexOf).trim();
                if (!trim.isEmpty() && !trim2.isEmpty()) {
                    return new String[]{trim, trim2};
                }
            }
            i++;
        }
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int i = 0;
        while (true) {
            String[] strArr = e;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.endsWith(strArr[i])) {
                return str.substring(0, str.length() - strArr[i].length());
            }
            i++;
        }
    }
}

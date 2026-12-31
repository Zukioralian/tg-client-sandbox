package org.telegram.ui.Opexgram;

import android.graphics.Color;
import android.util.SparseIntArray;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* loaded from: classes3.dex */
public abstract class gw3 {
    public static final Pattern a = Pattern.compile("^([^(]+)\\(([^)]+)\\)?$");
    public static final SparseIntArray b = new SparseIntArray();
    public static int c;

    public static int a(int i) {
        int a2 = fk7.a(0, 40);
        SparseIntArray sparseIntArray = b;
        synchronized (sparseIntArray) {
            if (a2 != c) {
                sparseIntArray.clear();
                c = a2;
            }
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
            int d = zd2.d(i, a2);
            sparseIntArray.put(i, d);
            return d;
        }
    }

    public static boolean b(String str) {
        char charAt;
        return !str.isEmpty() && ((charAt = str.charAt(0)) == 'a' || charAt == 'n' || charAt == 'm' || charAt == 'e' || charAt == 's' || str.trim().endsWith(li7.a(-95607992751656L)));
    }

    public static int c(String str, y43 y43Var) {
        int intValue;
        char charAt;
        String trim = str.trim();
        boolean endsWith = trim.endsWith(li7.a(-95616582686248L));
        if (endsWith) {
            trim = xu0.p(1, 0, trim);
        }
        if (trim.startsWith(li7.a(-95625172620840L))) {
            try {
                intValue = Color.parseColor(trim);
            } catch (Exception unused) {
                intValue = Utilities.parseInt(trim).intValue();
            }
        } else {
            intValue = (trim.isEmpty() || !((charAt = trim.charAt(0)) == 'a' || charAt == 'n' || charAt == 'm' || charAt == 'e' || charAt == 's')) ? Utilities.parseInt(trim).intValue() : d(trim, y43Var);
        }
        return endsWith ? y43Var == fk7.a ? a(intValue) : zd2.d(intValue, y43Var.b(0, 40)) : intValue;
    }

    public static int d(String token, y43 palette) {
        if (token == null || token.isEmpty()) {
            return 0;
        }

        int saturation = 100;
        int lightness = 100;
        int alpha = 100;
        Matcher matcher = a.matcher(token);
        if (matcher.find()) {
            token = matcher.group(1).trim();
            for (String modifier : matcher.group(2).split(",")) {
                String[] pair = modifier.split("=");
                if (pair.length != 2) {
                    continue;
                }
                try {
                    int value = Integer.parseInt(pair[1].trim());
                    switch (pair[0].trim()) {
                        case "s": saturation = value; break;
                        case "l": lightness = value; break;
                        case "a": alpha = value; break;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        int color = resolveColor(token, palette);
        if (color == 0) {
            return 0;
        }
        if (saturation != 100) {
            color = cw0.f(saturation / 100.0f, Color.WHITE, color);
        }
        if (lightness != 100) {
            color = cw0.f(lightness / 100.0f, Color.BLACK, color);
        }
        if (alpha != 100) {
            color = cw0.o(color, (int) (alpha * 2.55f));
        }
        if (token.startsWith("mR") || token.startsWith("mG")) {
            return palette == fk7.a ? a(color) : zd2.d(color, palette.b(0, 40));
        }
        return color;
    }

    private static int resolveColor(String token, y43 palette) {
        switch (token) {
            case "mBlack": return Color.BLACK;
            case "mWhite": return Color.WHITE;
            case "mRed200": return 0xffef9a9a;
            case "mRed500": return 0xfff44336;
            case "mRed800": return 0xffc62828;
            case "mGreen200": return 0xffa5d6a7;
            case "mGreen500": return 0xff4caf50;
            case "mGreen800": return 0xff2e7d32;
        }
        if (token.length() < 4 || token.charAt(2) != '_') {
            return 0;
        }
        int family;
        switch (token.substring(0, 2)) {
            case "a1": family = 0; break;
            case "a2": family = 1; break;
            case "a3": family = 2; break;
            case "n1": family = 3; break;
            case "n2": family = 4; break;
            case "e1": family = 5; break;
            case "s1": family = 6; break;
            default: return 0;
        }
        int shade;
        try {
            shade = Integer.parseInt(token.substring(3));
        } catch (NumberFormatException ignored) {
            return 0;
        }
        return shade < 0 || shade > 1000 ? 0 : palette.b(family, 100 - shade / 10);
    }
}

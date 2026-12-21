package org.telegram.ui.Opexgram;
import android.webkit.MimeTypeMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

public final class up0 {
    public static final HashSet c = new HashSet(Arrays.asList(".jpg", ".jpeg", ".png", ".gif", ".webp", ".bmp"));
    public final tp0 a = new tp0();
    public final HashSet b = new HashSet();

    public static String a(int i) {
        return i == 0 ? "" : "@".concat(jp0.e(i, '-', '-', '_'));
    }

    public static String b(String str, String str2) {
        String extensionFromMimeType;
        return (str.isEmpty() || (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str.toLowerCase(Locale.US))) == null || extensionFromMimeType.isEmpty()) ? str2 : ".".concat(extensionFromMimeType);
    }

    public static String c(String str) {
        int indexOf = str.indexOf(46, str.lastIndexOf(47) + 1);
        if (indexOf < 0) {
            return str.concat("_thumb.jpg");
        }
        String substring = str.substring(indexOf);
        StringBuilder sb = new StringBuilder(str.substring(0, indexOf));
        sb.append("_thumb");
        if (!c.contains(substring.toLowerCase(Locale.US))) {
            substring = ".png";
        }
        sb.append(substring);
        return sb.toString();
    }

    public final String d(String str) {
        String substring;
        String substring2;
        HashSet hashSet = this.b;
        if (!hashSet.add(str)) {
            int indexOf = str.indexOf(46, str.lastIndexOf(47) + 1);
            if (indexOf < 0) {
                substring2 = "";
                substring = str;
            } else {
                substring = str.substring(0, indexOf);
                substring2 = str.substring(indexOf);
            }
            for (int i = 1; i < 1000; i++) {
                String str2 = substring + " (" + i + ")" + substring2;
                if (hashSet.add(str2)) {
                    return str2;
                }
            }
        }
        return str;
    }
}

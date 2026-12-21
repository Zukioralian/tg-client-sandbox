package org.telegram.ui.Opexgram;
import java.util.HashSet;

public abstract class ae3 {
    public static final HashSet a = new HashSet();
    public static String b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (ae3.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (ae3.class) {
            str = b;
        }
        return str;
    }
}

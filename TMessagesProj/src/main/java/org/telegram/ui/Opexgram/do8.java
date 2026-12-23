package org.telegram.ui.Opexgram;

public abstract class do8 {
    public static final Class<?> a;
    public static final boolean b;

    static {
        Class<?> memory = null;
        try {
            memory = Class.forName("libcore.io.Memory");
        } catch (Throwable ignored) {
        }
        a = memory;
        Class<?> robolectric = null;
        try {
            robolectric = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable ignored) {
        }
        b = robolectric != null;
    }

    public static boolean a() {
        return a != null && !b;
    }
}

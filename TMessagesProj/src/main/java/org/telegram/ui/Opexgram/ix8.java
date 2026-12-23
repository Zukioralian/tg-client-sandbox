package org.telegram.ui.Opexgram;
import java.lang.reflect.InvocationTargetException;

public abstract class ix8 {
    public static int a(String str) {
        try {
            Class<?> provider = Class.forName("com.google.android.gms.cast.framework.media.internal.ResourceProvider");
            Integer num = (Integer) provider.getMethod("findResourceByName", String.class).invoke(null, str);
            if (num != null) {
                return num.intValue();
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return 0;
    }
}

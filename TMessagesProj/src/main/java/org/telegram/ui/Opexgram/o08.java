package org.telegram.ui.Opexgram;
import android.content.res.Configuration;
import android.os.Build;

public abstract class o08 {
    public static gz2 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new gz2(new jz2(sv.h(configuration))) : gz2.a(configuration.locale);
    }
}

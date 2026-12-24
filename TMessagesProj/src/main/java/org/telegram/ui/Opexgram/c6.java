package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

public abstract class c6 {
    public static final Class a;
    public static final Field b;
    public static final Field c;
    public static final Method d;
    public static final Method e;
    public static final Method f;
    public static final Handler g = new Handler(Looper.getMainLooper());

    static {
        Class<?> activityThread = null;
        try {
            activityThread = Class.forName("android.app.ActivityThread");
        } catch (Throwable th) {
        }
        a = activityThread;
        Field mainThread = null;
        try {
            mainThread = Activity.class.getDeclaredField("mMainThread");
            mainThread.setAccessible(true);
        } catch (Throwable th) {
        }
        b = mainThread;
        Field token = null;
        try {
            token = Activity.class.getDeclaredField("mToken");
            token.setAccessible(true);
        } catch (Throwable th) {
        }
        c = token;
        Method performStop3 = null;
        if (a != null) {
            try {
                performStop3 = a.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                performStop3.setAccessible(true);
            } catch (Throwable th) {
            }
        }
        d = performStop3;
        Method performStop2 = null;
        if (a != null) {
            try {
                performStop2 = a.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                performStop2.setAccessible(true);
            } catch (Throwable th) {
            }
        }
        e = performStop2;
        Method relaunch = null;
        int sdk = Build.VERSION.SDK_INT;
        if ((sdk == 26 || sdk == 27) && a != null) {
            try {
                relaunch = a.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, Boolean.TYPE, Configuration.class, Configuration.class, Boolean.TYPE, Boolean.TYPE);
                relaunch.setAccessible(true);
            } catch (Throwable th) {
            }
        }
        f = relaunch;
    }
}

package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public abstract class l02 {
    public static final y33 a = new y33(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final nv5 d;

    static {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque<>(), new zc5());
        executor.allowCoreThreadTimeOut(true);
        b = executor;
        c = new Object();
        d = new nv5(0);
    }

    private static final class zc5 implements ThreadFactory {
        @Override
        public Thread newThread(Runnable runnable) {
            return new yc5(runnable);
        }
    }

    private static final class yc5 extends Thread {
        public final byte a = 10;

        yc5(Runnable runnable) {
            super(runnable, "fonts-androidx");
        }

        @Override
        public void run() {
            Process.setThreadPriority(a);
            super.run();
        }
    }

    public static String a(int style, List requests) {
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < requests.size(); i++) {
            key.append(((f02) requests.get(i)).e).append('-').append(style);
            if (i < requests.size() - 1) {
                key.append(';');
            }
        }
        return key.toString();
    }

    public static k02 b(String key, Context context, List requests, int style) {
        q29.a("getFontSync");
        try {
            Typeface cached = (Typeface) a.a(key);
            if (cached != null) {
                return new k02(cached);
            }
            try {
                return c(key, context, requests, style);
            } catch (PackageManager.NameNotFoundException e) {
                return new k02(-1);
            }
        } finally {
            Trace.endSection();
        }
    }

    private static k02 c(String key, Context context, List requests, int style) throws PackageManager.NameNotFoundException {
        q02 result = e02.a(context, requests);
        if (result.c) {
            return new k02(-2);
        }
        List fontInfoLists = result.b;
        r02[] fontInfo = (r02[]) fontInfoLists.get(0);
        if (fontInfo == null || fontInfo.length == 0) {
            return new k02(1);
        }
        for (r02 info : fontInfo) {
            if (info.e != 0) {
                return new k02(info.e < 0 ? -3 : info.e);
            }
        }

        boolean withFallback = fontInfoLists.size() > 1 && Build.VERSION.SDK_INT >= 29;
        c39 impl = lq6.a;
        q29.a(withFallback ? "TypefaceCompat.createFromFontInfoWithFallback" : "TypefaceCompat.createFromFontInfo");
        Typeface typeface;
        try {
            typeface = withFallback ? impl.c(context, fontInfoLists, style) : impl.b(context, fontInfo, style);
        } finally {
            Trace.endSection();
        }
        if (typeface == null) {
            return new k02(-3);
        }
        a.b(key, typeface);
        return new k02(typeface);
    }
}

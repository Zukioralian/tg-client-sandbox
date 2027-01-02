package org.telegram.ui.Opexgram;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class ud2 {
    private static volatile Choreographer choreographer;

    static {
        Object me5Var;
        try {
            me5Var = new td2(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            me5Var = new me5(th);
        }
        if (me5Var instanceof me5) {
            me5Var = null;
        }
    }

    public static final Handler a(Looper looper) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                try {
                    return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
                } catch (NoSuchMethodException unused) {
                    return new Handler(looper);
                }
            }
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            invoke.getClass();
            return (Handler) invoke;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

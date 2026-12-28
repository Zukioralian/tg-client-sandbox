package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class mq6 extends c39 {
    public static Class a = null;
    public static Constructor b = null;
    public static Method c = null;
    public static Method d = null;
    public static boolean e = false;

    public static boolean f(Object obj, String str, int i, boolean z) {
        g();
        try {
            return ((Boolean) c.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            le6.i(e2);
            return false;
        }
    }

    public static void g() {
        boolean e = false;
        Method method;
        Class<?> cls;
        Method method2;
        if (e) {
            return;
        }
        e = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        b = constructor;
        a = cls;
        c = method2;
        d = method;
    }

    @Override // c39
    public Typeface a(Context context, n02 n02Var, Resources resources, int i) {
        g();
        try {
            Object newInstance = b.newInstance(null);
            for (o02 o02Var : n02Var.a) {
                File c2 = d39.c(context);
                if (c2 == null) {
                    return null;
                }
                try {
                    if (d39.a(c2, resources, o02Var.f) && f(newInstance, c2.getPath(), o02Var.b, o02Var.c)) {
                        c2.delete();
                    }
                } catch (RuntimeException unused) {
                } catch (Throwable th) {
                    c2.delete();
                    throw th;
                }
                c2.delete();
                return null;
            }
            g();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) a, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) d.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                le6.i(e2);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            le6.i(e3);
            return null;
        }
    }

    @Override
    public Typeface b(Context context, r02[] r02VarArr, int i) {
        if (r02VarArr.length < 1) {
            return null;
        }
        r02 font = c39.e(r02VarArr, i);
        android.content.ContentResolver resolver = context.getContentResolver();
        try (ParcelFileDescriptor descriptor = resolver.openFileDescriptor(font.a, "r", null)) {
            if (descriptor == null) {
                return null;
            }
            File file = null;
            try {
                String path = Os.readlink("/proc/self/fd/" + descriptor.getFd());
                if (OsConstants.S_ISREG(Os.stat(path).st_mode)) {
                    file = new File(path);
                }
            } catch (ErrnoException ignored) {
            }
            if (file != null && file.canRead()) {
                return Typeface.createFromFile(file);
            }
            try (FileInputStream input = new FileInputStream(descriptor.getFileDescriptor())) {
                File copy = d39.c(context);
                if (copy == null) {
                    return null;
                }
                try {
                    return d39.b(input, copy) ? Typeface.createFromFile(copy.getPath()) : null;
                } catch (RuntimeException ignored) {
                    return null;
                } finally {
                    copy.delete();
                }
            }
        } catch (IOException ignored) {
            return null;
        }
    }
}

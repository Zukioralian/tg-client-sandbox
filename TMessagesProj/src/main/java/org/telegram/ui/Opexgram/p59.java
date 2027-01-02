package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

public abstract class p59 {
    public static Context a;
    public static b38 b;

    public static b38 a(Context context) {
        try {
        b38 b38Var;
        vy8.h(context);
        Log.d("p59", "preferredRenderer: null");
        b38 b38Var2 = b;
        if (b38Var2 != null) {
            return b38Var2;
        }
        int i = w82.e;
        int c = w82.c(context, 13400000);
        if (c != 0) {
            throw new v82(c);
        }
        Log.i("p59", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            vy8.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        b38Var = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        b38Var = queryLocalInterface instanceof b38 ? (b38) queryLocalInterface : new b38(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = b38Var;
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        Context b2 = b(context);
                        b2.getClass();
                        p44 p44Var = new p44(b2.getResources());
                        Parcel p = b38Var.p();
                        fq7.c(p, p44Var);
                        p.writeInt(12451000);
                        b38Var.t(p, 6);
                        return b;
                    } catch (RemoteException e) {
                        f67.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            le6.f("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
            return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 != null) {
            return context3;
        }
        context.getApplicationContext();
        try {
            context2 = mm1.c(context, mm1.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("p59", "Failed to load maps module, use pre-Chimera", e);
                    int i = w82.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("p59", "Attempting to load maps_dynamite again.");
                        context2 = mm1.c(context, mm1.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("p59", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = w82.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
        }
        a = context2;
        return context2;
    }
}

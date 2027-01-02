package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

public abstract class uf7 {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final pw3 a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile gf7 e = null;

    public uf7(pw3 pw3Var, String str, Object obj) {
        if (((Uri) pw3Var.c) == null) {
            bq2.j("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = pw3Var;
        String valueOf = String.valueOf((String) pw3Var.b);
        this.c = str.length() != 0 ? valueOf.concat(str) : new String(valueOf);
        String valueOf2 = String.valueOf((String) pw3Var.d);
        this.b = str.length() != 0 ? valueOf2.concat(str) : new String(valueOf2);
        this.d = obj;
    }

    public static void b(Context context) {
        Context applicationContext;
        if (g == null) {
            synchronized (f) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (g != context) {
                    h = null;
                }
                g = context;
            }
        }
    }

    public static Object c(wh7 wh7Var) {
        try {
            return wh7Var.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return wh7Var.zzp();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    public static boolean e() {
        if (h == null) {
            Context context = g;
            if (context == null) {
                return false;
            }
            h = Boolean.valueOf(qy8.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null) == 0);
        }
        return h.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object obj;
        String b;
        Object obj2 = null;
        if (g == null) {
            le6.f("Must call PhenotypeFlag.init() first");
            return null;
        }
        if (e() ? ((Boolean) c(new k01("gms:phenotype:phenotype_flag:debug_bypass_phenotype"))).booleanValue() : false) {
            String str = this.b;
            Log.w("PhenotypeFlag", str.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(str) : new String("Bypass reading Phenotype values for flag: "));
        } else if (((Uri) this.a.c) != null) {
            if (this.e == null) {
                ContentResolver contentResolver = g.getContentResolver();
                Uri uri = (Uri) this.a.c;
                ConcurrentHashMap concurrentHashMap = gf7.h;
                gf7 gf7Var = (gf7) concurrentHashMap.get(uri);
                if (gf7Var == null) {
                    gf7Var = new gf7(contentResolver, uri);
                    gf7 gf7Var2 = (gf7) concurrentHashMap.putIfAbsent(uri, gf7Var);
                    if (gf7Var2 == null) {
                        gf7Var.a.registerContentObserver(gf7Var.b, false, gf7Var.c);
                    } else {
                        gf7Var = gf7Var2;
                    }
                }
                this.e = gf7Var;
            }
            String str2 = (String) c(new by5(this, this.e, (byte) 13));
            if (str2 != null) {
                obj = d(str2);
                if (obj == null) {
                    return obj;
                }
                String str3 = this.c;
                if (e()) {
                    try {
                        b = qr9.b(g.getContentResolver(), str3);
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b = qr9.b(g.getContentResolver(), str3);
                        } finally {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    }
                    if (b != null) {
                        obj2 = d(b);
                    }
                }
                return obj2 != null ? obj2 : this.d;
            }
        }
        obj = null;
        if (obj == null) {
        }

        return null;
}

    public abstract Object d(String str);
}

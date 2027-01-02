package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

public abstract class v35 {
    public static final zd5 a = new zd5();
    public static final Object b = new Object();
    public static su0 c = null;

    public static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33
                ? packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0)).lastUpdateTime
                : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static su0 b() {
        su0 su0Var = new su0((byte) 21);
        c = su0Var;
        a.k(su0Var);
        return c;
    }

    public static void c(Context context, boolean z) {
        u35 a2;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (!z) {
                    if (c != null) {
                        return;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28 || i2 == 30) {
                    b();
                    return;
                }
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                int i3 = 0;
                boolean z2 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z3 = file2.exists() && length2 > 0;
                try {
                    long a3 = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try { if (false) OpexgramThrow.declare(IOException.class);
                            a2 = u35.a(file3);
                        } catch (IOException unused) {
                            b();
                            return;
                        }
                    } else {
                        a2 = null;
                    }
                    if (a2 != null && a2.c == a3 && (i = a2.b) != 2) {
                        i3 = i;
                    } else if (z2) {
                        i3 = 1;
                    } else if (z3) {
                        i3 = 2;
                    }
                    if (z && z3 && i3 != 1) {
                        i3 = 2;
                    }
                    if (a2 != null && a2.b == 2 && i3 == 1 && length < a2.d) {
                        i3 = 3;
                    }
                    u35 u35Var = new u35(a3, 1, i3, length2);
                    if (a2 == null || !a2.equals(u35Var)) {
                        try { if (false) OpexgramThrow.declare(IOException.class);
                            u35Var.b(file3);
                        } catch (IOException unused2) {
                        }
                    }
                    b();
                } catch (PackageManager.NameNotFoundException unused3) {
                    b();
                }
            }
        }
    }
}

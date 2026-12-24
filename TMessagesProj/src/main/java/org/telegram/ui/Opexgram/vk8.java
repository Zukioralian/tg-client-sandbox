package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class vk8 {
    public static id3 a(s81 s81Var, String str, byte[] bArr, Map map) {
        Exception e = null;
        Throwable th;
        Throwable th2;
        Map map2;
        List list;
        byte[] b;
        y81 y81Var;
        y56 y56Var = new y56(s81Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        wy8.l(parse, "The uri must be set.");
        y81 y81Var2 = new y81(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        y81 y81Var3 = y81Var2;
        while (true) {
            try {
                w81 w81Var = new w81(y56Var, y81Var3);
                try {
                    b = p60.b(w81Var);
                    y81Var = y81Var2;
                } catch (dh2 e$1) {{
                    e = e$1;
                }
                try {
                    ly2 ly2Var = new ly2(-1L, y81Var, SystemClock.elapsedRealtime());
                    ly2Var.d = y56Var.c;
                    ly2Var.e = y56Var.d;
                    ly2Var.g = b.length;
                    my2 my2Var = new my2(ly2Var);
                    pr1 pr1Var = new pr1(b);
                    pr1Var.c = my2Var;
                    id3 id3Var = new id3(pr1Var);
                    String str2 = et6.a;
                    try {
                        w81Var.close();
                    } catch (IOException unused) {
                    }
                    return id3Var;
                } catch (dh2 e2) {
                    e = e2;
                    y81Var2 = y81Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 == null) {
                            throw e;
                        }
                        i++;
                        x81 a = y81Var3.a();
                        a.a = Uri.parse(str3);
                        y81Var3 = a.a();
                        String str4 = et6.a;
                        try {
                            w81Var.close();
                        } catch (IOException unused2) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        String str5 = et6.a;
                        try {
                            w81Var.close();
                            throw th2;
                        } catch (IOException unused3) {
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    String str52 = et6.a;
                    w81Var.close();
                    throw th2;
                }
            } catch (Exception e3) {
                throw new jd3(y81Var2, y56Var.c, y56Var.a.getResponseHeaders(), y56Var.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean c(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}

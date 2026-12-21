package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import java.util.Collections;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class lq6 {
    public static final c39 a;
    public static final y33 b;

    static {
        q29.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new qq6();
        } else if (i >= 28) {
            a = new pq6();
        } else if (i >= 26) {
            a = new oq6();
        } else {
            if (i >= 24) {
                if (nq6.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new nq6();
                }
            }
            a = new mq6();
        }
        b = new y33(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:

        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, m02 m02Var, Resources resources, int i, String str, int i2, int i3, eh ehVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        if (m02Var instanceof p02) {
            p02 p02Var = (p02) m02Var;
            String str2 = p02Var.e;
            a2 = null;
            boolean z = false;
            Object[] objArr = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                new Handler(Looper.getMainLooper()).post(new w65(ehVar, typeface, (byte) 11));
                return typeface;
            }
            byte b2 = 1;
            Object[] objArr2 = p02Var.d == 0;
            int i4 = p02Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            j95 j95Var = new j95((byte) 6, z);
            j95Var.b = ehVar;
            f02 f02Var = p02Var.b;
            f02 f02Var2 = p02Var.a;
            if (f02Var != null) {
                Object[] objArr3 = {f02Var2, f02Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {f02Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            bx bxVar = new bx(handler, (byte) 3);
            ni3 ni3Var = new ni3((Object) j95Var, (Object) bxVar, (byte) 12);
            byte b3 = 4;
            if (objArr2 != true) {
                String a3 = l02.a(i3, unmodifiableList);
                Typeface typeface2 = (Typeface) l02.a.a(a3);
                if (typeface2 != null) {
                    bxVar.execute(new z42(j95Var, typeface2, b3));
                    a2 = typeface2;
                } else {
                    j02 j02Var = new j02(ni3Var, objArr == true ? 1 : 0);
                    synchronized (l02.c) {
                        nv5 nv5Var = l02.d;
                        ArrayList arrayList3 = (ArrayList) nv5Var.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(j02Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(j02Var);
                            nv5Var.put(a3, arrayList4);
                            i02 i02Var = new i02(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = l02.b;
                            j02 j02Var2 = new j02(a3, b2);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            ad5 ad5Var = new ad5();
                            ad5Var.b = i02Var;
                            ad5Var.c = j02Var2;
                            ad5Var.d = handler2;
                            threadPoolExecutor.execute(ad5Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    bq2.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                f02 f02Var3 = (f02) unmodifiableList.get(0);
                y33 y33Var = l02.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{f02Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = l02.a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface3 = (Typeface) l02.a.a(a4);
                if (typeface3 != null) {
                    bxVar.execute(new z42(j95Var, typeface3, b3));
                    a2 = typeface3;
                } else if (i4 == -1) {
                    Object[] objArr5 = {f02Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    k02 b4 = l02.b(a4, context, Collections.unmodifiableList(arrayList6), i3);
                    ni3Var.A(b4);
                    a2 = b4.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    k02 k02Var = (k02) l02.b.submit(new i02(a4, context, f02Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    ni3Var.A(k02Var);
                                    a2 = k02Var.a;
                                } catch (ExecutionException e) {
                                    throw new RuntimeException(e);
                                }
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        }
                    } catch (InterruptedException unused2) {
                        ((bx) ni3Var.c).execute(new d80((j95) ni3Var.b, -3));
                    }
                }
            }
        } else {
            a2 = a.a(context, (n02) m02Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new w65(ehVar, a2, (byte) 11));
            } else {
                ehVar.b();
            }
        }
        if (a2 != null) {
            b.b(b(resources, i, str, i2, i3), a2);
        }
        return a2;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}

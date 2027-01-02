package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

public final class yv3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        uh7 uh7Var;
        int i;
        switch (this.a) {
            case 0:
                wk wkVar = (wk) this.b;
                wkVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    wkVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        wkVar.c.set(true);
                        throw th;
                    } finally {
                        wkVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ki) ((OpexgramShortcutInfoCompatSaver) this.b).b.values()).iterator();
                while (true) {
                    ni niVar = (ni) it;
                    if (!niVar.hasNext()) {
                        return arrayList;
                    }
                    qu5 qu5Var = ((wu5) niVar.next()).c;
                    qu5 qu5Var2 = new qu5();
                    qu5Var2.a = qu5Var.a;
                    qu5Var2.b = qu5Var.b;
                    Intent[] intentArr = qu5Var.c;
                    qu5Var2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    qu5Var2.d = qu5Var.d;
                    qu5Var2.e = qu5Var.e;
                    qu5Var2.f = qu5Var.f;
                    qu5Var2.g = qu5Var.g;
                    qu5Var2.h = qu5Var.h;
                    qu5Var2.k = qu5Var.k;
                    qu5Var2.l = qu5Var.l;
                    qu5Var2.m = qu5Var.m;
                    xu4[] xu4VarArr = qu5Var.i;
                    if (xu4VarArr != null) {
                        qu5Var2.i = (xu4[]) Arrays.copyOf(xu4VarArr, xu4VarArr.length);
                    }
                    if (qu5Var.j != null) {
                        qu5Var2.j = new HashSet(qu5Var.j);
                    }
                    PersistableBundle persistableBundle = qu5Var.n;
                    if (persistableBundle != null) {
                        qu5Var2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(qu5Var2.e)) {
                        bq2.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = qu5Var2.c;
                    if (intentArr2 == null || intentArr2.length == 0) {
                        bq2.j("Shortcut must have an intent");
                        return null;
                    }
                    arrayList.add(qu5Var2);
                }
            case 2:
                return BitmapFactory.decodeFile(((wu5) this.b).b);
            case 3:
                hm7 hm7Var = (hm7) this.b;
                yv yvVar = hm7Var.d;
                synchronized (yvVar.a) {
                    if (yvVar.b != 3) {
                        boolean z = yvVar.b == 1;
                        synchronized (yvVar.a) {
                            uh7Var = yvVar.i;
                        }
                        yv yvVar2 = hm7Var.d;
                        if (uh7Var == null) {
                            yvVar2.k(0);
                            kw kwVar = et7.h;
                            yvVar2.j(107, kwVar);
                            hm7Var.c(kwVar);
                        } else {
                            String packageName = yvVar2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        ih7 ih7Var = (ih7) uh7Var;
                                        Parcel v = ih7Var.v();
                                        v.writeInt(i4);
                                        v.writeString(packageName);
                                        v.writeString("subs");
                                        Parcel w = ih7Var.w(v, 1);
                                        int readInt = w.readInt();
                                        w.recycle();
                                        if (readInt == 0) {
                                            kq7.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                            break;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        kq7.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = yz4.c(i5, 42) ? ms7.a(e) : null;
                                        hm7Var.d.k(0);
                                        hm7Var.b(z2 ? et7.h : et7.f, i5, a, z);
                                        hm7Var.c(z2 ? et7.h : et7.f);
                                        break;
                                    }
                                } else {
                                    i4 = 0;
                                    break;
                                }
                            }
                            yvVar2.k = i4 >= 3;
                            if (i4 < 3) {
                                kq7.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    ih7 ih7Var2 = (ih7) uh7Var;
                                    Parcel v2 = ih7Var2.v();
                                    v2.writeInt(i2);
                                    v2.writeString(packageName);
                                    v2.writeString("inapp");
                                    Parcel w2 = ih7Var2.w(v2, 1);
                                    int readInt2 = w2.readInt();
                                    w2.recycle();
                                    if (readInt2 == 0) {
                                        yvVar2.l = i2;
                                        kq7.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                        break;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                } else {
                                    break;
                                }
                            }
                            int i6 = yvVar2.l;
                            yvVar2.l = i6;
                            yvVar2.w = i6 >= 26;
                            yvVar2.v = i6 >= 24;
                            yvVar2.u = i6 >= 21;
                            yvVar2.t = i6 >= 20;
                            yvVar2.s = i6 >= 19;
                            yvVar2.r = i6 >= 17;
                            yvVar2.q = i6 >= 16;
                            yvVar2.p = i6 >= 15;
                            yvVar2.o = i6 >= 14;
                            yvVar2.n = i6 >= 9;
                            yvVar2.m = i6 >= 6;
                            if (i6 < 3) {
                                kq7.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            yv.p(yvVar2, i3);
                            if (i3 != 0) {
                                kw kwVar2 = et7.a;
                                hm7Var.b(kwVar2, i, null, z);
                                hm7Var.c(kwVar2);
                            } else {
                                try {
                                    Long a2 = hm7Var.a(z);
                                    if (z) {
                                        ir8 s = zr8.s();
                                        s.b();
                                        zr8.r((zr8) s.b, 6);
                                        p09 r = x09.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            x09.p((x09) r.b, longValue);
                                        }
                                        yv yvVar3 = hm7Var.d;
                                        s.b();
                                        zr8.q((zr8) s.b, (x09) r.a());
                                        yvVar3.i((zr8) s.a());
                                    } else {
                                        jz8 p = uz8.p();
                                        gs8 s2 = zs8.s();
                                        s2.b();
                                        zs8.r((zs8) s2.b, 0);
                                        p.b();
                                        uz8.n((uz8) p.b, (zs8) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            uz8.o((uz8) p.b, longValue2);
                                        }
                                        hm7Var.d.h.p((uz8) p.a());
                                    }
                                } catch (Throwable th2) {
                                    kq7.i("BillingClient", "Unable to log.", th2);
                                }
                                hm7Var.c(et7.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return du2.c.a(((m79) this.b).g);
            case 6:
                return du2.c.a(((za9) this.b).g);
            case 7:
                return du2.c.a(((vd9) this.b).g);
            case 8:
                return du2.c.a(((gn9) this.b).a);
            default:
                return du2.c.a(((so9) this.b).g);
        }
    }
}

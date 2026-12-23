package org.telegram.ui.Opexgram;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.BillingController;
import org.xmlpull.v1.XmlSerializer;

public final class gv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ gv7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable d;
        xl3 xl3Var;
        FileOutputStream fileOutputStream;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i = 0;
        switch (this.a) {
            case 0:
                kx kxVar = (kx) this.c;
                ow7 ow7Var = (ow7) this.b;
                if ((ow7Var instanceof ot7) && (d = ((ot7) ow7Var).d()) != null) {
                    kxVar.c(d);
                    return;
                }
                try {
                    if (!ow7Var.isDone()) {
                        throw new IllegalStateException(y49.a("Future was expected to be done: %s", ow7Var));
                    }
                    while (true) {
                        try {
                            Object obj = ow7Var.get();
                            if (i != 0) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            zr7 zr7Var = (zr7) kxVar.d;
                            if (intValue <= 0) {
                                ((Runnable) kxVar.b).run();
                                return;
                            }
                            byte b = kxVar.c;
                            kw a = et7.a(num.intValue(), "Billing override value was set by a license tester.");
                            zr7Var.E(93, b, a);
                            ((n01) kxVar.a).accept(a);
                            return;
                        } catch (InterruptedException unused) {
                            i = 1;
                        } catch (Throwable th) {
                            if (i != 0) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    kxVar.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    kxVar.c(th2);
                    return;
                }
                break;
            case 1:
                yc1 yc1Var = (yc1) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    wc1 wc1Var = (wc1) obj2;
                    yc1Var.animateChangeImpl(wc1Var);
                    yc1Var.currentChanges.add(wc1Var);
                }
                arrayList.clear();
                yc1Var.mChangesList.remove(arrayList);
                return;
            case 2:
                ArrayList arrayList2 = (ArrayList) this.b;
                nx5 nx5Var = (nx5) this.c;
                if (arrayList2.contains(nx5Var)) {
                    arrayList2.remove(nx5Var);
                    rq5.h(nx5Var.a, nx5Var.c.mView);
                    return;
                }
                return;
            case 3:
                o5 o5Var = (o5) this.b;
                r5 r5Var = (r5) this.c;
                zl3 zl3Var = r5Var.c;
                if (zl3Var != null && (xl3Var = zl3Var.e) != null) {
                    xl3Var.i(zl3Var);
                }
                View view = (View) r5Var.l;
                if (view != null && view.getWindowToken() != null) {
                    if (!o5Var.b()) {
                        if (o5Var.e != null) {
                            o5Var.d(0, 0, false, false);
                        }
                    }
                    r5Var.E = o5Var;
                }
                r5Var.G = null;
                return;
            case 4:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((b6) this.c);
                return;
            case 5:
                px pxVar = ((dx) this.c).b;
                cw7 cw7Var = pxVar.c;
                if (cw7Var == null) {
                    cw7Var = new mx();
                    pxVar.c = cw7Var;
                }
                cw7Var.onAuthenticationSucceeded((ix) this.b);
                return;
            case 6:
                c32.b((View) this.b, (Rect) this.c);
                return;
            case 7:
                ((c90) this.b).C((td2) this.c);
                return;
            case 8:
                wk wkVar = (wk) this.c;
                Object obj3 = this.b;
                boolean z6 = wkVar.c.get();
                md7 md7Var = wkVar.e;
                if (z6) {
                    if (md7Var.h == wkVar) {
                        SystemClock.uptimeMillis();
                        md7Var.h = null;
                        md7Var.a();
                    }
                } else if (md7Var.g != wkVar) {
                    if (md7Var.h == wkVar) {
                        SystemClock.uptimeMillis();
                        md7Var.h = null;
                        md7Var.a();
                    }
                } else if (!md7Var.c) {
                    SystemClock.uptimeMillis();
                    md7Var.g = null;
                    vy2 vy2Var = md7Var.a;
                    if (vy2Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            vy2Var.h(obj3);
                        } else {
                            vy2Var.i(obj3);
                        }
                    }
                }
                wkVar.b = 3;
                return;
            case 9:
                ((c90) this.c).C((sq1) this.b);
                return;
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList3);
                File file = shortcutInfoCompatSaverImpl.f;
                di diVar = new di(file);
                File file2 = (File) diVar.c;
                try {
                    fileOutputStream = diVar.X();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj4 = arrayList3.get(i2);
                        i2++;
                        u09.e(newSerializer, (wu5) obj4);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.getFD().sync();
                        z = true;
                    } catch (IOException unused2) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    di.T(file2, file);
                    return;
                } catch (Exception e4) {
                    e = e4;
                    Exception exc = e;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused3) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            Log.e("AtomicFile", "Failed to close file output stream", e5);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    fi5.d("Failed to write to file ", file, exc);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                qi qiVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    qiVar.putAll(u09.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(qiVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 12:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (TextUtils.isEmpty(str)) {
                    bq2.j("path is empty");
                    return;
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str));
                    try {
                        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                            fileOutputStream2.close();
                            return;
                        }
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                        throw new RuntimeException("Unable to compress bitmap for saving " + str);
                    } finally {
                    }
                } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                    Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                    le6.g(yz4.j("Unable to write bitmap to file ", str), e7);
                    return;
                }
            case 13:
                xd1 xd1Var = (xd1) this.c;
                ArrayList arrayList4 = xd1Var.b;
                nx5 nx5Var2 = (nx5) this.b;
                arrayList4.remove(nx5Var2);
                xd1Var.c.remove(nx5Var2);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                kx2 kx2Var = (kx2) this.b;
                jx2 jx2Var = (jx2) this.c;
                ix2 ix2Var = kx2Var.b;
                if (ix2Var != null) {
                    jx2Var.b(ix2Var.a);
                    return;
                }
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                yv yvVar = (yv) this.b;
                kw kwVar = (kw) this.c;
                BillingController billingController = (BillingController) yvVar.f.c;
                jw jwVar = yvVar.f;
                if (billingController != null) {
                    ((BillingController) jwVar.c).onPurchasesUpdated(kwVar, null);
                    return;
                } else {
                    kq7.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 16:
                yv yvVar2 = (yv) this.b;
                g0 g0Var = (g0) this.c;
                kw kwVar2 = et7.i;
                yvVar2.x(24, 7, kwVar2);
                eo7 eo7Var = qo7.b;
                br7 br7Var = br7.e;
                BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) g0Var.b, kwVar2, java.util.Collections.emptyList());
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        yw7 yw7Var = (yw7) referenceQueue.remove();
                        if (yw7Var.a.remove(yw7Var)) {
                            yw7Var.clear();
                            yw7Var.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                mo7 mo7Var = ((fo7) this.b).c;
                df7 df7Var = (df7) this.c;
                y03 y03Var = mo7.H;
                gi giVar = df7Var.d;
                qj7 qj7Var = df7Var.f;
                gi giVar2 = mo7Var.u;
                ur9 ur9Var = mo7Var.E;
                if (!ua0.d(giVar, giVar2)) {
                    mo7Var.u = giVar;
                    ur9Var.c();
                }
                double d2 = df7Var.a;
                if (Double.isNaN(d2) || Math.abs(d2 - mo7Var.w) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    mo7Var.w = d2;
                    z2 = true;
                }
                boolean z7 = df7Var.b;
                if (z7 != mo7Var.x) {
                    mo7Var.x = z7;
                    z2 = true;
                }
                y03 y03Var2 = mo7.H;
                y03Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(mo7Var.n));
                if (ur9Var != null && (z2 || mo7Var.n)) {
                    ur9Var.f();
                }
                Double.isNaN(df7Var.h);
                int i3 = df7Var.c;
                if (i3 != mo7Var.y) {
                    mo7Var.y = i3;
                    z3 = true;
                } else {
                    z3 = false;
                }
                y03Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(mo7Var.n));
                if (ur9Var != null && (z3 || mo7Var.n)) {
                    ur9Var.a();
                }
                int i4 = df7Var.e;
                if (i4 != mo7Var.z) {
                    mo7Var.z = i4;
                    z4 = true;
                } else {
                    z4 = false;
                }
                y03Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(mo7Var.n));
                if (ur9Var != null && (z4 || mo7Var.n)) {
                    ur9Var.e();
                }
                if (!ua0.d(mo7Var.A, qj7Var)) {
                    mo7Var.A = qj7Var;
                }
                mo7Var.n = false;
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (pv3 e8) {
                    taskCompletionSource.setException(e8);
                    return;
                } catch (Exception e9) {
                    taskCompletionSource.setException(new pv3("Internal error has occurred when executing ML Kit tasks", e9));
                    return;
                }
            case 20:
                xv3 xv3Var = (xv3) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = xv3Var.b.decrementAndGet();
                vy8.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    xv3Var.c();
                    xv3Var.c.set(false);
                }
                bm9.a.clear();
                ao9.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 21:
                DataHolder dataHolder = (DataHolder) this.b;
                c81 c81Var = new c81(dataHolder);
                try {
                    ((ve7) this.c).c.onDataChanged(c81Var);
                    if (dataHolder != null) {
                        dataHolder.close();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    DataHolder dataHolder2 = c81Var.a;
                    if (dataHolder2 != null) {
                        dataHolder2.close();
                    }
                    throw th3;
                }
            case 22:
                zq9 zq9Var = (zq9) this.b;
                re7 re7Var = (re7) this.c;
                y03 y03Var3 = zq9.X;
                String str2 = re7Var.a;
                if (ua0.d(str2, zq9Var.L)) {
                    z5 = false;
                } else {
                    zq9Var.L = str2;
                    z5 = true;
                }
                zq9.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(zq9Var.N));
                ur9 ur9Var2 = zq9Var.H;
                if (ur9Var2 != null && (z5 || zq9Var.N)) {
                    ur9Var2.d();
                }
                zq9Var.N = false;
                return;
            case 23:
                ((ve7) this.c).c.onCapabilityChanged((fi7) this.b);
                return;
            default:
                ((ve7) this.c).c.onEntityUpdate((nr8) this.b);
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                pw3 pw3Var = new pw3(gv7.class.getSimpleName(), (byte) 16);
                kx kxVar = (kx) this.c;
                by5 by5Var = new by5((byte) 15, false);
                ((by5) pw3Var.d).c = by5Var;
                pw3Var.d = by5Var;
                by5Var.b = kxVar;
                return pw3Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ gv7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ gv7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}

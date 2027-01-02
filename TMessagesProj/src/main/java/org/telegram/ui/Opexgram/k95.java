package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.ConnectionsManager;

public final class k95 implements xv6, ny2, pa6, u5, i57, bb7, lb7, pb5, ui7, e6, ei8, OnCompleteListener, pr5 {
    public final /* synthetic */ byte a;
    public Object b;

    public k95(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.b = new ArrayDeque(16);
                break;
            default:
                this.b = new do9();
                break;
        }
    }

    public final long A() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void B(int i, Object obj, uk8 uk8Var) {
        v58 v58Var = (v58) this.b;
        v58Var.m(i, 3);
        uk8Var.e((k18) obj, v58Var.a);
        v58Var.m(i, 4);
    }

    public final void C(int i, Object obj, uk8 uk8Var) {
        k18 k18Var = (k18) obj;
        v58 v58Var = (v58) this.b;
        v58Var.o((i << 3) | 2);
        v58Var.o(k18Var.b(uk8Var));
        uk8Var.e(k18Var, v58Var.a);
    }

    @Override // bb7
    public final void a() {
        db7 db7Var = (db7) this.b;
        ReentrantLock reentrantLock = db7Var.a;
        reentrantLock.lock();
        try {
            db7Var.m = new va7(db7Var, db7Var.j, db7Var.k, db7Var.d, db7Var.l, reentrantLock, db7Var.c);
            db7Var.m.c();
            db7Var.b.signalAll();
        } finally {
            db7Var.a.unlock();
        }
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        switch (this.a) {
            case 13:
                et4 et4Var = (et4) this.b;
                lf7 lf7Var = (lf7) obj;
                Bundle B = lf7Var.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                cf7 cf7Var = new cf7((TaskCompletionSource) obj2, b);
                try {
                    sm9 sm9Var = (sm9) lf7Var.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = nq7.a;
                    obtain.writeInt(1);
                    et4Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(cf7Var);
                    try {
                        sm9Var.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    cf7Var.p(Status.RESULT_INTERNAL_ERROR, null);
                    return;
                }
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            default:
                pq1 pq1Var = (pq1) this.b;
                mw8 mw8Var = new mw8((TaskCompletionSource) obj2, b);
                j88 j88Var = (j88) ((r99) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = lq7.a;
                obtain2.writeStrongBinder(mw8Var);
                obtain2.writeInt(1);
                pq1Var.writeToParcel(obtain2, 0);
                j88Var.a(obtain2, 2);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                f03 f03Var = (f03) this.b;
                uc9 uc9Var = (uc9) ((gx7) obj).k();
                vt7 vt7Var = new vt7((TaskCompletionSource) obj2, (byte) 1);
                Parcel p = uc9Var.p();
                eq7.c(p, f03Var);
                eq7.d(p, vt7Var);
                p.writeString(null);
                uc9Var.t(p, 63);
                return;
        }
    }

    @Override // bb7
    public final wu b(wu wuVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // bb7
    public final void c() {
        db7 db7Var = (db7) this.b;
        Iterator it = ((ki) db7Var.f.values()).iterator();
        while (it.hasNext()) {
            ((f82) it.next()).c();
        }
        db7Var.o.x = Collections.EMPTY_SET;
    }

    @Override // i57
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) p30.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // lb7
    public final void d(sz0 sz0Var) {
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            bd7Var.l = sz0Var;
            bd7Var.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // e6
    public final void e(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        d6 d6Var = (d6) obj;
        Intent intent = d6Var.b;
        int i = kq7.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver;
        try {
            java.lang.reflect.Field field = proxyBillingActivityV2.getClass().getDeclaredField("zzf");
            field.setAccessible(true);
            resultReceiver = (ResultReceiver) field.get(proxyBillingActivityV2);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = d6Var.a;
        if (i2 != -1 || i != 0) {
            kq7.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        yr4 yr4Var = (yr4) qy2Var;
        e66 e66Var = (e66) this.b;
        if (e66Var.j) {
            my2 a = e66.a(yr4Var, j, j2);
            gg ggVar = e66Var.f;
            ggVar.getClass();
            ggVar.l(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    @Override // xv6
    public final int g(View view) {
        return ((RecyclerView.LayoutManager) this.b).getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((m95) view.getLayoutParams())).topMargin;
    }

    @Override // i57
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) p30.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // ui7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str, long j, int i, wf8 wf8Var, long j2, long j3) {
        int i2;
        Iterator it;
        zm7 zm7Var = (zm7) this.b;
        try {
            i2 = i;
            try {
                zm7Var.setResult((Result) new im7(new Status(i2), (byte) 2));
            } catch (IllegalStateException e) {
                y03 y03Var = sb5.k;
                Log.e(y03Var.a, y03Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = zm7Var.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e) {
            i2 = i;
        }
        it = zm7Var.q.i.iterator();
        while (it.hasNext()) {
            ((rb5) it.next()).zza(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        yr4 yr4Var = (yr4) qy2Var;
        if (((e66) this.b).j) {
            c66 c66Var = (c66) yr4Var.f;
            c66Var.getClass();
            e66 e66Var = (e66) this.b;
            e66Var.g = c66Var;
            e66Var.c.e(new c16(this, c66Var, (byte) 6));
            e66 e66Var2 = (e66) this.b;
            Uri uri = e66Var2.d;
            uri.getClass();
            Uri uri2 = c66Var.c;
            byte b = 0;
            if (uri2 != null) {
                String uri3 = uri2.toString();
                uri = (uri3 == null || k39.a(uri3)[0] == -1) ? k39.d(uri.toString(), uri2.toString()) : uri2;
            }
            e66Var2.d = uri;
            long j3 = c66Var.b;
            if (j3 == -9223372036854775807L) {
                j3 = 300000;
            }
            cc6 cc6Var = ((e66) this.b).h;
            cc6Var.getClass();
            cc6Var.a.postDelayed(new d66((e66) this.b, b), j3);
            my2 a = e66.a(yr4Var, j, j2);
            gg ggVar = ((e66) this.b).f;
            ggVar.getClass();
            ggVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    @Override // xv6
    public final int k() {
        return ((RecyclerView.LayoutManager) this.b).getStartAfterPadding();
    }

    @Override // ui7
    public final void l(String str, long j, long j2, long j3) {
        zm7 zm7Var = (zm7) this.b;
        try {
            zm7Var.setResult((Result) new im7(new Status(2103), (byte) 1));
        } catch (IllegalStateException e) {
            y03 y03Var = sb5.k;
            Log.e(y03Var.a, y03Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = zm7Var.q.i.iterator();
        while (it.hasNext()) {
            ((rb5) it.next()).zza(str, j, 2103, j2, j3);
        }
    }

    @Override // lb7
    public final void m(int i) {
        sz0 sz0Var;
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            if (bd7Var.n || (sz0Var = bd7Var.m) == null || !sz0Var.c()) {
                bd7Var.n = false;
                bd7Var.b.m(i);
                bd7Var.m = null;
                bd7Var.l = null;
            } else {
                bd7Var.n = true;
                bd7Var.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // i57
    public final String[] o() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        m78 m78Var = (m78) this.b;
        if (task.isSuccessful()) {
            ve7.s(m78Var, true, (byte[]) task.getResult());
        } else {
            Log.e("WearableLS", "Failed to resolve future, sending null response", task.getException());
            ve7.s(m78Var, false, null);
        }
    }

    @Override // pr5
    public final void onSessionEnded(jr5 jr5Var, int i) {
        uq7 uq7Var = new uq7(9);
        uq7Var.b = Integer.valueOf(i);
        wv0 wv0Var = (wv0) this.b;
        uq7Var.c = Boolean.valueOf(((dg7) wv0Var.b).c == 2);
        wv0.r(wv0Var, new xr9(uq7Var));
        wv0Var.u();
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionEnding(jr5 jr5Var) {
    }

    @Override // pr5
    public final void onSessionResumeFailed(jr5 jr5Var, int i) {
        uq7 uq7Var = new uq7(8);
        uq7Var.b = Integer.valueOf(i);
        xr9 xr9Var = new xr9(uq7Var);
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        wv0Var.u();
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionResumed(jr5 jr5Var, boolean z) {
        xr9 xr9Var = new xr9(new uq7(4));
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        mr9 mr9Var = (mr9) wv0Var.d;
        vy8.h(mr9Var);
        mr9Var.a((sa0) jr5Var);
    }

    @Override // pr5
    public final void onSessionResuming(jr5 jr5Var, String str) {
        xr9 xr9Var = new xr9(new uq7(7));
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        mr9 mr9Var = (mr9) wv0Var.d;
        vy8.h(mr9Var);
        mr9Var.a((sa0) jr5Var);
        mr9 mr9Var2 = (mr9) wv0Var.d;
        vy8.h(mr9Var2);
        String str2 = mr9Var2.k;
        if (str2 == null) {
            mr9Var2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            mr9Var2.b(4);
        }
    }

    @Override // pr5
    public final void onSessionStartFailed(jr5 jr5Var, int i) {
        uq7 uq7Var = new uq7(5);
        uq7Var.b = Integer.valueOf(i);
        xr9 xr9Var = new xr9(uq7Var);
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        wv0Var.u();
    }

    @Override // pr5
    public final void onSessionStarted(jr5 jr5Var, String str) {
        xr9 xr9Var = new xr9(new uq7(4));
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        mr9 mr9Var = (mr9) wv0Var.d;
        vy8.h(mr9Var);
        mr9Var.a((sa0) jr5Var);
        mr9 mr9Var2 = (mr9) wv0Var.d;
        vy8.h(mr9Var2);
        String str2 = mr9Var2.k;
        if (str2 == null) {
            mr9Var2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            mr9Var2.b(4);
        }
    }

    @Override // pr5
    public final void onSessionStarting(jr5 jr5Var) {
        sa0 sa0Var = (sa0) jr5Var;
        uq7 uq7Var = new uq7(2);
        wv0 wv0Var = (wv0) this.b;
        uq7Var.c = Boolean.valueOf(((dg7) wv0Var.b).c == 2);
        wv0.r(wv0Var, new xr9(uq7Var));
        mr9 mr9Var = (mr9) wv0Var.d;
        vy8.h(mr9Var);
        mr9Var.a(sa0Var);
        sa0Var.l = (j95) wv0Var.e;
    }

    @Override // pr5
    public final void onSessionSuspended(jr5 jr5Var, int i) {
        uq7 uq7Var = new uq7(6);
        uq7Var.b = Integer.valueOf(i);
        xr9 xr9Var = new xr9(uq7Var);
        wv0 wv0Var = (wv0) this.b;
        wv0.r(wv0Var, xr9Var);
        mr9 mr9Var = (mr9) wv0Var.d;
        vy8.h(mr9Var);
        mr9Var.a((sa0) jr5Var);
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        yr4 yr4Var = (yr4) qy2Var;
        e66 e66Var = (e66) this.b;
        if (e66Var.j) {
            my2 a = e66.a(yr4Var, j, j2);
            gg ggVar = e66Var.f;
            ggVar.getClass();
            ggVar.s(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
        }
    }

    @Override // xv6
    public final int q() {
        RecyclerView.LayoutManager kVar = (RecyclerView.LayoutManager) this.b;
        return kVar.getHeight() - kVar.getPaddingBottom();
    }

    @Override // lb7
    public final void r(Bundle bundle) {
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = bd7Var.k;
            if (bundle2 == null) {
                bd7Var.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            bd7Var.l = sz0.f;
            bd7Var.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bb7
    public final boolean s() {
        return true;
    }

    @Override // xv6
    public final View u(int i) {
        return ((RecyclerView.LayoutManager) this.b).getChildAt(i);
    }

    @Override // xv6
    public final int v(View view) {
        return ((RecyclerView.LayoutManager) this.b).getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((m95) view.getLayoutParams())).bottomMargin;
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        long j3;
        yr4 yr4Var = (yr4) qy2Var;
        oy2 oy2Var = di.n;
        e66 e66Var = (e66) this.b;
        if (!e66Var.j) {
            return oy2Var;
        }
        int i2 = iOException instanceof dh2 ? ((dh2) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = false;
        if (i2 == 410) {
            di diVar = e66Var.i;
            diVar.getClass();
            diVar.Q(null);
            cc6 cc6Var = e66Var.h;
            cc6Var.getClass();
            cc6Var.f();
            j3 = -9223372036854775807L;
        } else {
            j3 = 300000;
            if (i2 == 429) {
                List list = (List) yr4Var.d.d.get("Retry-After");
                if (list != null) {
                    try {
                        j3 = 1000 * Long.parseLong((String) list.get(0));
                    } catch (NumberFormatException unused) {
                        ak7.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                    }
                }
            } else {
                c66 c66Var = e66Var.g;
                if (c66Var != null) {
                    long j4 = c66Var.b;
                    if (j4 != -9223372036854775807L) {
                        j3 = j4;
                    }
                }
            }
        }
        byte b = 1;
        if (j3 != -9223372036854775807L) {
            cc6 cc6Var2 = e66Var.h;
            cc6Var2.getClass();
            cc6Var2.a.postDelayed(new d66(e66Var, b), j3);
        } else {
            z = true;
        }
        e66Var.c.e(new h05(this, iOException, z));
        my2 a = e66.a(yr4Var, j, j2);
        gg ggVar = e66Var.f;
        ggVar.getClass();
            ggVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        return oy2Var;
    }

    public final sw6 x(Class cls) {
        String str;
        String a;
        pt0 a2 = ga5.a(cls);
        pw3 pw3Var = (pw3) this.b;
        Map map = pt0.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = jz7.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = jz7.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return pw3Var.l(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        bq2.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public final void y() {
        try {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + A());

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void z(long j) {
        try {
        long A = A();
        if (A != j) {
            if (A != -1) {
                if (A != -2) {
                    return;
                } else {
                    A = -2;
                }
            }
            StringBuilder k = yz4.k(j, "expected non-string scope or scope ", " but found ");
            k.append(A);
            throw new IOException(k.toString());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ei8
    public final ok8 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ei8 ei8Var = ((ei8[]) this.b)[i];
            if (ei8Var.zzc(cls)) {
                return ei8Var.zzb(cls);
            }
        }
        c37.b("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ei8
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((ei8[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ k95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public k95(v58 v58Var) {
        this.a = (byte) 17;
        Charset charset = bd8.a;
        this.b = v58Var;
        v58Var.a = this;
    }

    @Override // bb7
    public final void h(Bundle bundle) {
    }

    @Override // bb7
    public final void n(int i) {
    }

    public k95(View view) {
        this.a = (byte) 3;
        if (Build.VERSION.SDK_INT >= 30) {
            ax5 ax5Var = new ax5(view, (byte) 3);
            ax5Var.c = view;
            this.b = ax5Var;
            return;
        }
        this.b = new j95((Object) view, (byte) 3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k95(vw6 vw6Var, uw6 uw6Var) {
        this(vw6Var, uw6Var, u41.b);
        vw6Var.getClass();
    }

    public k95(vw6 vw6Var, uw6 uw6Var, w41 w41Var) {
        this.a = (byte) 7;
        vw6Var.getClass();
        uw6Var.getClass();
        w41Var.getClass();
        this.b = new pw3(vw6Var, uw6Var, w41Var);
    }

    public /* synthetic */ k95(byte b, boolean z) {
        this.a = b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k95(r12 r12Var) {
        this(r12Var.getViewModelStore(), r12Var.getDefaultViewModelProviderFactory(), r12Var.getDefaultViewModelCreationExtras());
        r12Var.getClass();
    }

    @Override // bb7
    public final void t(sz0 sz0Var, ve veVar, boolean z) {
    }
}

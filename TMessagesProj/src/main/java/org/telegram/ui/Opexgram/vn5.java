package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

public final class vn5 implements un5, ny2, q83, vp2, WebMessageListenerBoundaryInterface, pb5, pr5, oe7 {
    public final /* synthetic */ byte a;
    public final Object b;

    public vn5(go9 go9Var) {
        this.a = (byte) 18;
        Charset charset = ep9.a;
        this.b = go9Var;
        go9Var.a = this;
    }

    @Override // q83
    public final void a(int i, h61 h61Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, h61Var.i, j, i2);
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        try {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                pc7 pc7Var = (pc7) ((zc7) obj).k();
                Parcel c = pc7Var.c();
                rb7.b(c, (xd6) obj3);
                try {
                    pc7Var.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 9:
                gd7 gd7Var = new gd7((TaskCompletionSource) obj2);
                ce7 ce7Var = (ce7) ((id7) obj).k();
                String str = ((hd7) obj3).l;
                Parcel e = ce7Var.e();
                int i = nd7.a;
                e.writeStrongBinder(gd7Var);
                e.writeString(str);
                ce7Var.f(e, 2);
                return;
            case 10:
                qm2 qm2Var = (qm2) obj3;
                lf7 lf7Var = (lf7) obj;
                lf7Var.getClass();
                cf7 cf7Var = new cf7((TaskCompletionSource) obj2, b3);
                try {
                    sm9 sm9Var = (sm9) lf7Var.k();
                    Bundle B = lf7Var.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = nq7.a;
                    obtain.writeInt(1);
                    qm2Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(cf7Var);
                    try {
                        sm9Var.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    d29.a(Status.RESULT_INTERNAL_ERROR, Boolean.FALSE, cf7Var.c);
                    return;
                }
            case 11:
                lr9 lr9Var = (lr9) obj;
                lg7 lg7Var = (lg7) lr9Var.k();
                fo7 fo7Var = ((mo7) obj3).l;
                Parcel p = lg7Var.p();
                wp7.d(p, fo7Var);
                lg7Var.u(p, 18);
                lg7 lg7Var2 = (lg7) lr9Var.k();
                lg7Var2.u(lg7Var2.p(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            case 12:
            default:
                v19 v19Var = new v19((TaskCompletionSource) obj2, b2);
                ch7 ch7Var = (ch7) ((af9) obj).k();
                Parcel p2 = ch7Var.p();
                wp7.d(p2, v19Var);
                p2.writeStringArray((String[]) obj3);
                ch7Var.u(p2, 7);
                return;
            case 13:
                cm2 cm2Var = new cm2((TaskCompletionSource) obj2, (byte) 0);
                jh2 jh2Var = (jh2) ((oi2) obj).k();
                df dfVar = new df(new wx0(-1, -1, 0, true), false);
                dfVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i3 = dq7.a;
                obtain2.writeStrongBinder(cm2Var);
                dq7.b(obtain2, (y31) obj3);
                dq7.b(obtain2, dfVar);
                ((hh2) jh2Var).a(obtain2, 6);
                return;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // q83
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // oe7
    public final void c(Bitmap bitmap) {
        ((lq9) this.b).e(bitmap, 3);
    }

    public final qp2 e(Object obj) {
        fd2 fd2Var = ((sn6) this.b).b;
        fd2Var.getClass();
        if (obj == null) {
            return sp2.a;
        }
        Class<?> cls = obj.getClass();
        yp2 yp2Var = new yp2();
        fd2Var.g(obj, cls, yp2Var);
        return yp2Var.u();
    }

    public final void g(int i, Object obj, q69 q69Var) {
        ft8 ft8Var = (ft8) this.b;
        jn8 jn8Var = (jn8) obj;
        ft8Var.c(i, 2);
        int c = jn8Var.c();
        if (c == -1) {
            c = q69Var.zzb(jn8Var);
            jn8Var.b(c);
        }
        ft8Var.g(c);
        q69Var.d(jn8Var, ft8Var.a);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public final void h(int i, ms8 ms8Var) {
        ft8 ft8Var = (ft8) this.b;
        ft8Var.c(i, 2);
        ft8Var.g(ms8Var.i());
        ft8Var.k(ms8Var.b, ms8Var.m(), ms8Var.i());
    }

    public final void i(int i, Object obj, q69 q69Var) {
        ft8 ft8Var = (ft8) this.b;
        ft8Var.c(i, 3);
        q69Var.d((jn8) obj, ft8Var.a);
        ft8Var.c(i, 4);
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        boolean z;
        p71 p71Var = (p71) this.b;
        synchronized (km7.b) {
            z = km7.c;
        }
        if (z) {
            p71Var.a();
        } else {
            p71Var.a.y(new IOException(new ConcurrentModificationException()));
        }
    }

    public final void k(int i, Object obj, uq9 uq9Var) {
        go9 go9Var = (go9) this.b;
        go9Var.i(i, 3);
        uq9Var.g((in9) obj, go9Var.a);
        go9Var.i(i, 4);
    }

    public final void l(int i, Object obj, uq9 uq9Var) {
        in9 in9Var = (in9) obj;
        go9 go9Var = (go9) this.b;
        go9Var.j((i << 3) | 2);
        go9Var.j(in9Var.a(uq9Var));
        uq9Var.g(in9Var, go9Var.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        j47 j47Var;
        j47 j47Var2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) p30.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        j95[] j95VarArr = new j95[ports.length];
        boolean z2 = false;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            j95 j95Var = new j95((byte) 7, z2);
            j95Var.b = (WebMessagePortBoundaryInterface) p30.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            j95VarArr[i] = j95Var;
        }
        if (androidx.webkit.internal.WebViewFeatureInternal.WEB_MESSAGE_ARRAY_BUFFER.isSupportedByWebView()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) p30.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                j47Var = new j47(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    j47Var2 = null;
                    if (j47Var2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) p30.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((b57) this.b).a(webView, j47Var2, uri, z, (fo2) jsReplyProxyBoundaryInterface.getOrCreatePeer(new kd(jsReplyProxyBoundaryInterface, (byte) 1)));
                        return;
                    }
                    return;
                }
                j47Var = new j47(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            j47Var = new j47(webMessageBoundaryInterface.getData());
        }
        j47Var2 = j47Var;
        if (j47Var2 == null) {
        }
    }

    @Override // pr5
    public final void onSessionEnded(jr5 jr5Var, int i) {
        y03 y03Var = kn7.i;
        y03Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        kn7 kn7Var = (kn7) this.b;
        byte b = kn7Var.e;
        if (b != 0) {
            if (kn7Var.h != null) {
                y03Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), kn7Var.h);
                Iterator it = new HashSet(kn7Var.b).iterator();
                while (it.hasNext()) {
                    sw8 sw8Var = (sw8) it.next();
                    byte b2 = kn7Var.e;
                    switch (sw8Var.a) {
                        case 0:
                            x19.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            x19 x19Var = (x19) sw8Var.b;
                            x19Var.c();
                            sd9 b3 = x19Var.c.b(x19Var.g);
                            gd9 m = hd9.m(b3.d());
                            m.c();
                            hd9.v((hd9) m.b, b2);
                            b3.e((hd9) m.a());
                            x19Var.a.a((ud9) b3.a(), 231);
                            x19Var.i = false;
                            x19Var.g = null;
                            break;
                    }
                }
            } else {
                y03Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            y03Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (kn7Var.e == 2) {
            return;
        }
        kn7Var.c();
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionEnding(jr5 jr5Var) {
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionResumeFailed(jr5 jr5Var, int i) {
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionResumed(jr5 jr5Var, boolean z) {
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionResuming(jr5 jr5Var, String str) {
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionStartFailed(jr5 jr5Var, int i) {
    }

    @Override // pr5
    public final void onSessionStarted(jr5 jr5Var, String str) {
        ee3 ee3Var;
        y03 y03Var = kn7.i;
        kn7 kn7Var = (kn7) this.b;
        byte b = 1;
        y03Var.b("onSessionStarted with transferType = %d", Integer.valueOf(kn7Var.e));
        if (kn7Var.a.v && kn7Var.e == 2) {
            if (kn7Var.h == null) {
                y03Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                sb5 a = kn7Var.a();
                if (a == null) {
                    y03Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    y03Var.b("resume SessionState to current session", new Object[0]);
                    sr5 sr5Var = kn7Var.h;
                    if (sr5Var != null && (ee3Var = sr5Var.a) != null) {
                        sb5.k.b("resume SessionState", new Object[0]);
                        vy8.e("Must be called from the main thread.");
                        if (a.w()) {
                            sb5.x(new dj7(a, ee3Var, b));
                        } else {
                            sb5.t();
                        }
                    }
                }
            }
        }
        kn7Var.c();
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionStarting(jr5 jr5Var) {
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionSuspended(jr5 jr5Var, int i) {
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
    }

    @Override // q83
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        ((p71) this.b).a.y(iOException);
        return di.n;
    }

    public /* synthetic */ vn5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vn5(wt1 wt1Var, String[] strArr) {
        this.a = (byte) 14;
        this.b = strArr;
    }

    public vn5(ft8 ft8Var) {
        this.a = (byte) 15;
        Charset charset = ay8.a;
        this.b = ft8Var;
        ft8Var.a = this;
    }

    public vn5(ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = Collections.unmodifiableList(arrayList);
    }

    @Override // q83
    public final void d() {
    }

    @Override // q83
    public final void flush() {
    }

    @Override // q83
    public final void shutdown() {
    }

    @Override // q83
    public final void start() {
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
    }
}

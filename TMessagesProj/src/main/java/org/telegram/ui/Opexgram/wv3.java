package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import androidx.core.graphics.Insets;
import org.telegram.ui.Components.inset.WindowInsetsProvider;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.Collections;
import java.util.TreeMap;

public final class wv3 implements qy2, WindowInsetsProvider, jl1, g44, pu0, uw6, zs1, com.google.android.gms.tasks.Continuation, OnFailureListener, wm6 {
    public static final wv3 b = new wv3((byte) 1);
    public static final wv3 c = new wv3((byte) 2);
    public static final wv3 d = new wv3((byte) 3);
    public static final wv3 e = new wv3((byte) 4);
    public static final wv3 f = new wv3((byte) 5);
    public static final wv3 h = new wv3((byte) 6);
    public static final wv3 l = new wv3((byte) 7);
    public static final wv3 n = new wv3((byte) 8);
    public static final wv3 p = new wv3((byte) 9);
    public static final wv3 r = new wv3((byte) 10);
    public static final wv3 s = new wv3((byte) 11);
    public static final wv3 t = new wv3((byte) 12);
    public static final wv3 w = new wv3((byte) 25);

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final void onFailure(Exception exc) {
        d4 d4Var = tv3.e;
        if (Log.isLoggable(d4Var.b, 6)) {
            String str = d4Var.c;
            String msg = str != null ? str.concat("Error preloading model resource") : "Error preloading model resource";
            Log.e("MobileVisionBase", msg, exc);
        }
    }

    @Override
    public Object then(com.google.android.gms.tasks.Task task) throws java.io.IOException {
        if (task.isSuccessful()) {
            return (android.os.Bundle) task.getResult();
        }
        if (android.util.Log.isLoggable("Rpc", 3)) {
            android.util.Log.d("Rpc", "Error making request: " + task.getException());
        }
        throw new java.io.IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }
    public static wv3 v = new wv3((byte) 20);
    public final /* synthetic */ byte a;

    @Override
    public final void j() {
        // The original SNTP load has no cancellation hook.
    }

    @Override
    public final void load() throws java.io.IOException {
        synchronized (km7.a) {
            synchronized (km7.b) {
                if (km7.c) {
                    return;
                }
            }
            long offset = km7.b();
            synchronized (km7.b) {
                android.os.SystemClock.elapsedRealtime();
                km7.d = offset;
                km7.c = true;
            }
        }
    }

    public /* synthetic */ wv3(byte b2) {
        this.a = b2;
    }

    @Override
    public sw6 i(Class cls, w41 creationExtras) {
        creationExtras.getClass();
        return new wy2();
    }

    @Override
    public sw6 l(pt0 modelClass, w41 creationExtras) {
        modelClass.getClass();
        return i(modelClass.a(), creationExtras);
    }

    public final Object n(List list, c91 collector, k21 continuation) {
        g81 state;
        if (continuation instanceof g81) {
            state = (g81) continuation;
            int label = state.e;
            if ((label & Integer.MIN_VALUE) != 0) {
                state.e = label - Integer.MIN_VALUE;
            } else {
                state = new g81(this, continuation);
            }
        } else {
            state = new g81(this, continuation);
        }

        Object result = state.c;
        c31 suspended = c31.a;
        int label = state.e;
        Iterator iterator;
        ca5 failures;
        if (label == 0) {
            a09.b(result);
            ArrayList callbacks = new ArrayList();
            state.a = callbacks;
            state.e = 1;
            Object collectResult = collector.a(new i81(list, callbacks, null), state);
            if (collectResult == suspended) {
                return suspended;
            }
            list = callbacks;
            failures = new ca5();
            iterator = list.iterator();
        } else if (label == 1) {
            list = (List) state.a;
            a09.b(result);
            failures = new ca5();
            iterator = list.iterator();
        } else if (label == 2) {
            iterator = state.b;
            failures = (ca5) state.a;
            a09.b(result);
        } else {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        while (iterator.hasNext()) {
            v32 callback = (v32) iterator.next();
            state.a = failures;
            state.b = iterator;
            state.e = 2;
            try {
                if (callback.invoke(state) == suspended) {
                    return suspended;
                }
            } catch (Throwable failure) {
                if (failures.a == null) {
                    failures.a = failure;
                } else {
                    bn8.a((Throwable) failures.a, failure);
                }
            }
        }

        Throwable failure = (Throwable) failures.a;
        if (failure == null) {
            return kr6.a;
        }
        wv3.<RuntimeException>rethrow(failure);
        return null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void rethrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override
    public Object J() {
        return new java.util.TreeMap();
    }
    @Override
    public void a() {
    }

    @Override
    public dl1 d(gl1 gl1Var, t02 t02Var) {
        if (t02Var.x == null) {
            return null;
        }
        return new zp1(new cl1(0x1771, new Exception()));
    }

    @Override
    public il1 e(gl1 gl1Var, t02 t02Var) {
        return il1.k;
    }

    @Override
    public void g(android.os.Looper looper, ey4 ey4Var) {
    }

    @Override
    public int h(t02 t02Var) {
        return t02Var.x != null ? 1 : 0;
    }

    @Override
    public long f() {
        return 0L;
    }
    @Override
    public void release() {
    }
    @Override
    public float getAnimatedMaxBottomInset() {
        return 0.0f;
    }

    @Override
    public void endTracks() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void seekMap(lm5 lm5Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public fm6 track(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public ls o(android.content.Context context, String module, lm1 policy) {
        int local;
        int remote;
        int selection;
        if (this.a != 27) {
            local = policy.d(context, module);
            remote = policy.c(context, module, true);
            selection = local == 0 && remote == 0 ? 0 : (remote >= local ? 1 : -1);
        } else {
            remote = policy.c(context, module, true);
            if (remote != 0) {
                local = 0;
                selection = 1;
            } else {
                local = policy.d(context, module);
                selection = local == 0 ? 0 : -1;
            }
        }
        ls result = new ls();
        result.a = local;
        result.b = remote;
        result.c = selection;
        return result;
    }

    @Override
    public float getAnimatedImeBottomInset() {
        return 0.0f;
    }

    @Override
    public float getAnimatedKeyboardVisibility() {
        return 0.0f;
    }

    @Override
    public int getCurrentMaxBottomInset() {
        return 0;
    }

    @Override
    public Insets getInsets(int type) {
        return Insets.NONE;
    }

    @Override
    public int getCurrentNavigationBarInset() {
        return 0;
    }

    @Override
    public boolean inAppViewIsVisible() {
        return false;
    }

    @Override
    public int getInAppKeyboardRecommendedViewHeight() {
        return 0;
    }


    public final boolean p(t02 t02Var) {
        String str = t02Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }


    public final v09 m(t02 t02Var) {
        byte b2;
        byte b3;
        String str = t02Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ci(b3);
                case "application/x-icy":
                    return new gi2();
                case "application/id3":
                    return new li2(null);
                case "application/x-emsg":
                    return new ci(b2);
                case "application/x-scte35":
                    return new wx5();
            }
        }
        bq2.j(yz4.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }


    public static boolean q(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                i2 = 0;
                break;
            }
            if (bArr[i3] >= 0) {
                i3++;
                continue;
            }
            while (true) {
                if (i3 >= i) {
                    i2 = 0;
                    break;
                }
                int i4 = i3 + 1;
                int i5 = bArr[i3];
                if (i5 >= 0) {
                    i3 = i4;
                    continue;
                }
                if (i5 >= -32) {
                    if (i4 >= i) {
                        i2 = i5;
                        break;
                    }
                    if (i5 >= -62) {
                        i2 = -1;
                        break;
                    }
                    i3 += 2;
                    if (bArr[i4] > -65) {
                        i2 = -1;
                        break;
                    }
                    continue;
                }
                if (i5 >= -16) {
                    if (i4 >= i - 1) {
                        i2 = ir9.a(bArr, i4, i);
                        break;
                    }
                    int i6 = i3 + 2;
                    int i7 = bArr[i4];
                    if (i7 > -65) {
                        i2 = -1;
                        break;
                    }
                    if (i5 == -32 && i7 < -96) {
                        i2 = -1;
                        break;
                    }
                    if (i5 == -19 && i7 >= -96) {
                        i2 = -1;
                        break;
                    }
                    i3 += 3;
                    if (bArr[i6] > -65) {
                        i2 = -1;
                        break;
                    }
                    continue;
                }
                if (i4 >= i - 2) {
                    i2 = ir9.a(bArr, i4, i);
                    break;
                }
                int i6 = i3 + 2;
                int i7 = bArr[i4];
                if (i7 > -65) {
                    i2 = -1;
                    break;
                }
                if ((((i7 + 112) + (i5 << 28)) >> 30) != 0) {
                    i2 = -1;
                    break;
                }
                int i8 = i3 + 3;
                if (bArr[i6] > -65) {
                    i2 = -1;
                    break;
                }
                i3 += 4;
                if (bArr[i8] > -65) {
                    i2 = -1;
                    break;
                }
                continue;
            }
            break;
        }
        return i2 == 0;
    }




    public final void k(kp1 kp1Var) {
        kp1Var.a(zv8.class, c68.a);
        kp1Var.a(i69.class, lk8.a);
        kp1Var.a(hw8.class, g68.a);
        kp1Var.a(lx8.class, p68.a);
        kp1Var.a(ww8.class, l68.a);
        kp1Var.a(ex8.class, w68.a);
        kp1Var.a(br8.class, a18.a);
        kp1Var.a(xq8.class, u08.a);
        kp1Var.a(au8.class, v48.a);
        kp1Var.a(f59.class, qi8.a);
        kp1Var.a(rq8.class, n08.a);
        kp1Var.a(lq8.class, j08.a);
        kp1Var.a(bz8.class, p98.a);
        kp1Var.a(y89.class, o38.a);
        kp1Var.a(mt8.class, g48.a);
        kp1Var.a(ws8.class, i38.a);
        kp1Var.a(hz8.class, u98.a);
        kp1Var.a(u49.class, bi8.a);
        kp1Var.a(x49.class, hi8.a);
        kp1Var.a(o49.class, wh8.a);
        kp1Var.a(cy8.class, z78.a);
        kp1Var.a(u89.class, gw7.a);
        kp1Var.a(iy8.class, f88.a);
        kp1Var.a(q09.class, nc8.a);
        kp1Var.a(e19.class, ed8.a);
        kp1Var.a(b19.class, yc8.a);
        kp1Var.a(v09.class, rc8.a);
        kp1Var.a(z29.class, ff8.a);
        kp1Var.a(d39.class, kf8.a);
        kp1Var.a(k39.class, kg8.a);
        kp1Var.a(h39.class, dg8.a);
        kp1Var.a(wx8.class, s78.a);
        kp1Var.a(o39.class, qg8.a);
        kp1Var.a(t39.class, wg8.a);
        kp1Var.a(x39.class, ch8.a);
        kp1Var.a(b49.class, hh8.a);
        kp1Var.a(k49.class, oh8.a);
        kp1Var.a(g49.class, sh8.a);
        kp1Var.a(w29.class, he8.a);
        kp1Var.a(fv8.class, s58.a);
        kp1Var.a(p29.class, re8.a);
        kp1Var.a(j29.class, me8.a);
        kp1Var.a(q29.class, xe8.a);
        kp1Var.a(b59.class, li8.a);
        kp1Var.a(c79.class, hm8.a);
        kp1Var.a(lo8.class, cy7.a);
        kp1Var.a(zn8.class, px7.a);
        kp1Var.a(sn8.class, ix7.a);
        kp1Var.a(fo8.class, ux7.a);
        kp1Var.a(uo8.class, ny7.a);
        kp1Var.a(qo8.class, iy7.a);
        kp1Var.a(yo8.class, sy7.a);
        kp1Var.a(ep8.class, vy7.a);
        kp1Var.a(jp8.class, bz7.a);
        kp1Var.a(op8.class, hz7.a);
        kp1Var.a(tp8.class, nz7.a);
        kp1Var.a(xn7.class, kv7.a);
        kp1Var.a(jo7.class, vv7.a);
        kp1Var.a(co7.class, pv7.a);
        kp1Var.a(wu8.class, j58.a);
        kp1Var.a(fr8.class, h18.a);
        kp1Var.a(oi7.class, to7.a);
        kp1Var.a(li7.class, yo7.a);
        kp1Var.a(ns8.class, j28.a);
        kp1Var.a(gj7.class, dp7.a);
        kp1Var.a(wi7.class, ip7.a);
        kp1Var.a(ok7.class, nr7.a);
        kp1Var.a(jk7.class, tr7.a);
        kp1Var.a(uj7.class, mp7.a);
        kp1Var.a(mj7.class, sp7.a);
        kp1Var.a(fm7.class, vs7.a);
        kp1Var.a(zl7.class, dt7.a);
        kp1Var.a(xm7.class, xt7.a);
        kp1Var.a(rm7.class, du7.a);
        kp1Var.a(un7.class, zu7.a);
        kp1Var.a(rn7.class, dv7.a);
        kp1Var.a(fn7.class, gu7.a);
        kp1Var.a(cn7.class, mu7.a);
        kp1Var.a(nn7.class, su7.a);
        kp1Var.a(in7.class, uu7.a);
        kp1Var.a(d89.class, hj8.a);
        kp1Var.a(f79.class, n18.a);
        kp1Var.a(u79.class, p78.a);
        kp1Var.a(q79.class, j78.a);
        kp1Var.a(j79.class, u38.a);
        kp1Var.a(z79.class, bj8.a);
        kp1Var.a(qa8.class, wi8.a);
        kp1Var.a(g89.class, mj8.a);
        kp1Var.a(n79.class, a58.a);
        kp1Var.a(r89.class, um8.a);
        kp1Var.a(p89.class, ym8.a);
        kp1Var.a(j89.class, om8.a);
        kp1Var.a(j59.class, uj8.a);
        kp1Var.a(ru8.class, e58.a);
        kp1Var.a(jv8.class, x58.a);
        kp1Var.a(ln8.class, lw7.a);
        kp1Var.a(qt8.class, k48.a);
        kp1Var.a(bv8.class, n58.a);
        kp1Var.a(rs8.class, q28.a);
        kp1Var.a(wr8.class, v18.a);
        kp1Var.a(ds8.class, z18.a);
        kp1Var.a(tr8.class, s18.a);
        kp1Var.a(js8.class, f28.a);
        kp1Var.a(sx8.class, e78.a);
        kp1Var.a(mx8.class, b78.a);
        kp1Var.a(ii7.class, po7.a);
        kp1Var.a(t69.class, fl8.a);
        kp1Var.a(z69.class, ql8.a);
        kp1Var.a(w69.class, kl8.a);
        kp1Var.a(gn8.class, aw7.a);
        kp1Var.a(iq8.class, c08.a);
        kp1Var.a(dq8.class, zz7.a);
        kp1Var.a(zp8.class, tz7.a);
        kp1Var.a(ly8.class, t88.a);
        kp1Var.a(xy8.class, g98.a);
        kp1Var.a(ry8.class, a98.a);
        kp1Var.a(fk7.class, ar7.a);
        kp1Var.a(ak7.class, gr7.a);
        kp1Var.a(nz8.class, ba8.a);
        kp1Var.a(b09.class, tb8.a);
        kp1Var.a(rz8.class, ha8.a);
        kp1Var.a(wz8.class, ma8.a);
        kp1Var.a(ml7.class, xr7.a);
        kp1Var.a(hl7.class, cs7.a);
        kp1Var.a(t59.class, fk8.a);
        kp1Var.a(o59.class, zj8.a);
        kp1Var.a(o69.class, rk8.a);
        kp1Var.a(r69.class, bl8.a);
        kp1Var.a(h19.class, kd8.a);
        kp1Var.a(e29.class, ce8.a);
        kp1Var.a(n19.class, qd8.a);
        kp1Var.a(a29.class, xd8.a);
        kp1Var.a(mm7.class, lt7.a);
        kp1Var.a(km7.class, rt7.a);
        kp1Var.a(ut8.class, p48.a);
        kp1Var.a(bt8.class, b48.a);
        kp1Var.a(d09.class, yb8.a);
        kp1Var.a(er5.class, jc8.a);
        kp1Var.a(h09.class, cc8.a);
        kp1Var.a(wl7.class, ls7.a);
        kp1Var.a(ql7.class, ps7.a);
    }
}

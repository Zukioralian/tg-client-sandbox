package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ConcurrentHashMap;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TreeMap;

public class ke2 implements s21, v41, pb5, jy0, wm6, k98, g44, xr4, yz1, zs1, rk5, n83, uw6, SuccessContinuation, jr8 {
    public static ke2 w;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ ke2 b = new ke2((byte) 1);
    public static final /* synthetic */ ke2 c = new ke2((byte) 2);
    public static final ke2 d = new ke2((byte) 3);
    public static final /* synthetic */ ke2 e = new ke2((byte) 4);
    public static final ke2 f = new ke2((byte) 5);
    public static final ke2 h = new ke2((byte) 6);
    public static final /* synthetic */ ke2 l = new ke2((byte) 7);
    public static final ke2 n = new ke2((byte) 8);
    public static final ke2 p = new ke2((byte) 9);
    public static final ke2 r = new ke2((byte) 10);
    public static final /* synthetic */ ke2 s = new ke2((byte) 11);
    public static final ke2 t = new ke2((byte) 12);
    public static final /* synthetic */ ke2 v = new ke2((byte) 13);
    public static final /* synthetic */ ke2 x = new ke2((byte) 25);

    public ke2() {
        this.a = (byte) 21;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static MediaCodec f(m83 m83Var) {
        try {
        m83Var.a.getClass();
        String str = m83Var.a.a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // g44
    public final Object J() {
        return new ConcurrentHashMap();
    }

    @Override // n83
    public final o83 a(m83 m83Var) {
        try {
        MediaCodec mediaCodec = null;
        try { if (false) OpexgramThrow.declare(IOException.class);
            mediaCodec = f(m83Var);
            Trace.beginSection("configureCodec");
            Surface surface = m83Var.d;
            mediaCodec.configure(m83Var.b, surface, m83Var.e, (surface == null && m83Var.a.h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new zb6(mediaCodec, m83Var.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        y03 y03Var = mo7.H;
        lg7 lg7Var = (lg7) ((lr9) obj).k();
        lg7Var.u(lg7Var.p(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // wm6
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case 7:
                return new d38((ov3) ir5Var.a(ov3.class));
            default:
                synchronized (yn9.class) {
                    yn9.a(new gm9());
                }
                return new wf8((byte) 0);
        }
    }

    @Override // jr8
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public final void d(kp1 kp1Var) {
        kp1Var.a(bs8.class, f48.a);
        kp1Var.a(u29.class, vg8.a);
        kp1Var.a(cs8.class, j48.a);
        kp1Var.a(us8.class, u48.a);
        kp1Var.a(is8.class, t48.a);
        kp1Var.a(qs8.class, d58.a);
        kp1Var.a(fn8.class, b08.a);
        kp1Var.a(cn8.class, yz7.a);
        kp1Var.a(dp8.class, e28.a);
        kp1Var.a(l19.class, le8.a);
        kp1Var.a(bn8.class, sz7.a);
        kp1Var.a(tm8.class, mz7.a);
        kp1Var.a(mu8.class, a78.a);
        kp1Var.a(s59.class, m18.a);
        kp1Var.a(ko8.class, y18.a);
        kp1Var.a(eo8.class, g18.a);
        kp1Var.a(nu8.class, i78.a);
        kp1Var.a(z09.class, wd8.a);
        kp1Var.a(a19.class, be8.a);
        kp1Var.a(u09.class, pd8.a);
        kp1Var.a(lt8.class, f68.a);
        kp1Var.a(n59.class, jv7.a);
        kp1Var.a(tt8.class, k68.a);
        kp1Var.a(vu8.class, n78.a);
        kp1Var.a(iv8.class, y78.a);
        kp1Var.a(av8.class, w78.a);
        kp1Var.a(l63.class, o78.a);
        kp1Var.a(gy8.class, o98.a);
        kp1Var.a(hy8.class, t98.a);
        kp1Var.a(vy8.class, ga8.a);
        kp1Var.a(qy8.class, aa8.a);
        kp1Var.a(kt8.class, b68.a);
        kp1Var.a(wy8.class, la8.a);
        kp1Var.a(gz8.class, sb8.a);
        kp1Var.a(lz8.class, xb8.a);
        kp1Var.a(mz8.class, hc8.a);
        kp1Var.a(m09.class, dd8.a);
        kp1Var.a(l09.class, jd8.a);
        kp1Var.a(by8.class, e88.a);
        kp1Var.a(hq8.class, t38.a);
        kp1Var.a(bx8.class, z88.a);
        kp1Var.a(yv8.class, s88.a);
        kp1Var.a(rx8.class, f98.a);
        kp1Var.a(k96.class, ge8.a);
        kp1Var.a(g39.class, rh8.a);
        kp1Var.a(tj8.class, kw7.a);
        kp1Var.a(gj8.class, zv7.a);
        kp1Var.a(aj8.class, uv7.a);
        kp1Var.a(lj8.class, fw7.a);
        kp1Var.a(ek8.class, ox7.a);
        kp1Var.a(yj8.class, hx7.a);
        kp1Var.a(kk8.class, tx7.a);
        kp1Var.a(vk8.class, by7.a);
        kp1Var.a(al8.class, hy7.a);
        kp1Var.a(el8.class, my7.a);
        kp1Var.a(ol8.class, ry7.a);
        kp1Var.a(wn7.class, ru7.a);
        kp1Var.a(io7.class, yu7.a);
        kp1Var.a(bo7.class, wu7.a);
        kp1Var.a(np8.class, h38.a);
        kp1Var.a(kn8.class, i08.a);
        kp1Var.a(tj7.class, so7.a);
        kp1Var.a(lj7.class, xo7.a);
        kp1Var.a(rn8.class, t08.a);
        kp1Var.a(ek7.class, cp7.a);
        kp1Var.a(zj7.class, hp7.a);
        kp1Var.a(vl7.class, mr7.a);
        kp1Var.a(pl7.class, sr7.a);
        kp1Var.a(nk7.class, lp7.a);
        kp1Var.a(ik7.class, rp7.a);
        kp1Var.a(em7.class, wr7.a);
        kp1Var.a(yl7.class, bs7.a);
        kp1Var.a(lm7.class, ks7.a);
        kp1Var.a(jm7.class, os7.a);
        kp1Var.a(tn7.class, fu7.a);
        kp1Var.a(qn7.class, lu7.a);
        kp1Var.a(wm7.class, us7.a);
        kp1Var.a(qm7.class, ct7.a);
        kp1Var.a(en7.class, kt7.a);
        kp1Var.a(bn7.class, qt7.a);
        kp1Var.a(s49.class, ef8.a);
        kp1Var.a(bt6.class, m08.a);
        kp1Var.a(e49.class, w58.a);
        kp1Var.a(a49.class, r58.a);
        kp1Var.a(r39.class, r18.a);
        kp1Var.a(n49.class, we8.a);
        kp1Var.a(f49.class, qe8.a);
        kp1Var.a(t49.class, jf8.a);
        kp1Var.a(s39.class, i28.a);
        kp1Var.a(e59.class, ai8.a);
        kp1Var.a(d59.class, gi8.a);
        kp1Var.a(a59.class, zh8.a);
        kp1Var.a(m19.class, cg8.a);
        kp1Var.a(ip8.class, p28.a);
        kp1Var.a(pq8.class, a48.a);
        kp1Var.a(vi8.class, ov7.a);
        kp1Var.a(po8.class, d28.a);
        kp1Var.a(sp8.class, n38.a);
        kp1Var.a(yn8.class, z08.a);
        kp1Var.a(et8.class, m58.a);
        kp1Var.a(vs8.class, i58.a);
        kp1Var.a(fj7.class, oo7.a);
        kp1Var.a(v29.class, bh8.a);
        kp1Var.a(f39.class, nh8.a);
        kp1Var.a(c39.class, gh8.a);
        kp1Var.a(pi8.class, cv7.a);
        kp1Var.a(nm8.class, gz7.a);
        kp1Var.a(gm8.class, az7.a);
        kp1Var.a(pl8.class, zy7.a);
        kp1Var.a(yt8.class, o68.a);
        kp1Var.a(hu8.class, v68.a);
        kp1Var.a(zt8.class, u68.a);
        kp1Var.a(ll7.class, zq7.a);
        kp1Var.a(gl7.class, fr7.a);
        kp1Var.a(vz8.class, ic8.a);
        kp1Var.a(g09.class, xc8.a);
        kp1Var.a(zz8.class, mc8.a);
        kp1Var.a(a09.class, wc8.a);
        kp1Var.a(mn7.class, wt7.a);
        kp1Var.a(hn7.class, cu7.a);
        kp1Var.a(h29.class, pg8.a);
        kp1Var.a(d29.class, jg8.a);
    }

    public sw6 e(Class cls) {
        return rs8.a(cls);
    }

    @Override // uw6
    public sw6 i(Class cls, w41 w41Var) {
        w41Var.getClass();
        return e(cls);
    }

    @Override // xr4
    public final Object j(Uri uri, w81 w81Var) throws java.io.IOException {
        return Long.valueOf(et6.W(new BufferedReader(new InputStreamReader(w81Var)).readLine()));
    }

    @Override // uw6
    public final sw6 l(pt0 pt0Var, w41 w41Var) {
        w41Var.getClass();
        Class a = pt0Var.a();
        a.getClass();
        return i(a, w41Var);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = lh5.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.forResult(bundle) : Tasks.forResult(null);
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        return new wj1();
    }

    @Override // k98
    public final Object zza() {
        y03 y03Var = mr9.n;
        y03 y03Var2 = pa0.l;
        vy8.e("Must be called from the main thread.");
        pa0 pa0Var = pa0.n;
        vy8.h(pa0Var);
        vy8.e("Must be called from the main thread.");
        return pa0Var.e.a;
    }

    public /* synthetic */ ke2(byte b2) {
        this.a = b2;
    }

    @Override // zs1
    public final void endTracks() {
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
    }

    @Override // rk5
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // rk5
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}

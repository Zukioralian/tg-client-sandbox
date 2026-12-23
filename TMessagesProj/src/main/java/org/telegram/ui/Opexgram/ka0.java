package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;

public final class ka0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ka0(vg5 vg5Var, la0 la0Var, em3 em3Var, zl3 zl3Var) {
        this.a = (byte) 0;
        this.e = vg5Var;
        this.b = la0Var;
        this.c = em3Var;
        this.d = zl3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:

        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        sr9 sr9Var;
        m79 m79Var = (m79) this.b;
        zk zkVar = (zk) this.c;
        er8 er8Var = (er8) this.d;
        String str2 = (String) this.e;
        ir5 ir5Var = (ir5) zkVar.c;
        ir5Var.c = er8Var;
        u29 u29Var = (u29) ir5Var.b;
        if (u29Var != null) {
            str = u29Var.d;
            int i = jw8.a;
            if (str != null) {
            }
        }
        str = "NA";
        i29 i29Var = new i29();
        i29Var.a = m79Var.a;
        i29Var.b = m79Var.b;
        synchronized (m79.class) {
            sr9Var = m79.j;
            if (sr9Var == null) {
                gz2 a = o08.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d4 d4Var = kw0.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                om9 om9Var = kp9.f;
                sr9Var = i3 == 0 ? sr9.n : new sr9(i3, objArr);
                m79.j = sr9Var;
            }
        }
        i29Var.k = sr9Var;
        i29Var.g = Boolean.TRUE;
        i29Var.d = str;
        i29Var.c = str2;
        i29Var.e = m79Var.f.isSuccessful() ? (String) m79Var.f.getResult() : m79Var.d.a();
        i29Var.i = 10;
        i29Var.j = Integer.valueOf(m79Var.h);
        zkVar.d = i29Var;
        m79Var.c.a(zkVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:

        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        uo7 uo7Var;
        vd9 vd9Var = (vd9) this.b;
        zk zkVar = (zk) this.c;
        x29 x29Var = (x29) this.d;
        String str2 = (String) this.e;
        ag agVar = (ag) zkVar.c;
        agVar.b = x29Var;
        xa9 xa9Var = (xa9) agVar.a;
        if (xa9Var != null) {
            str = xa9Var.d;
            int i = vk9.a;
            if (str != null) {
            }
        }
        str = "NA";
        i29 i29Var = new i29();
        i29Var.a = vd9Var.a;
        i29Var.b = vd9Var.b;
        synchronized (vd9.class) {
            uo7Var = vd9.k;
            if (uo7Var == null) {
                gz2 a = o08.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d4 d4Var = kw0.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                rl7 rl7Var = am7.f;
                uo7Var = i3 == 0 ? uo7.n : new uo7(i3, objArr);
                vd9.k = uo7Var;
            }
        }
        i29Var.k = uo7Var;
        i29Var.g = Boolean.TRUE;
        i29Var.d = str;
        i29Var.c = str2;
        i29Var.e = vd9Var.f.isSuccessful() ? (String) vd9Var.f.getResult() : vd9Var.d.a();
        i29Var.i = 10;
        i29Var.j = Integer.valueOf(vd9Var.h);
        zkVar.d = i29Var;
        vd9Var.c.a(zkVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:

        if (r7.isEmpty() == false) goto L11;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        Task task;
        String str;
        gn7 gn7Var;
        sr5 sr5Var = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ma0 ma0Var = (ma0) ((vg5) this.e).b;
                em3 em3Var = (em3) this.c;
                la0 la0Var = (la0) this.b;
                if (la0Var != null) {
                    ma0Var.L = true;
                    la0Var.b.c(false);
                    ma0Var.L = false;
                }
                if (em3Var.isEnabled() && em3Var.hasSubMenu()) {
                    ((zl3) this.d).q(em3Var, null, 4);
                    return;
                }
                return;
            case 1:
                s67.h((View) this.b, (w67) this.c, (o67) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                kl7 kl7Var = (kl7) this.b;
                ch3 ch3Var = (ch3) this.c;
                ch3 ch3Var2 = (ch3) this.d;
                a80 a80Var = (a80) this.e;
                kn7 kn7Var = kl7Var.a;
                kn7Var.getClass();
                y03 y03Var = kn7.i;
                Set set = kn7Var.b;
                if (new HashSet(set).isEmpty()) {
                    y03Var.b("No need to prepare transfer without any callback", new Object[0]);
                    a80Var.a();
                    return;
                }
                if (ch3Var.l != 1) {
                    y03Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    a80Var.a();
                    return;
                }
                sb5 a = kn7Var.a();
                if (a == null || !a.h()) {
                    y03Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    a80Var.a();
                    return;
                }
                y03Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (ch3Var2.l == 0) {
                    ef9.a(eb9.CAST_TRANSFER_TO_LOCAL_USED);
                    b = 1;
                } else {
                    b = CastDevice.getFromBundle(ch3Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                kn7Var.e = b;
                kn7Var.g = a80Var;
                y03Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    sw8 sw8Var = (sw8) it.next();
                    byte b2 = kn7Var.e;
                    switch (sw8Var.a) {
                        case 0:
                            x19.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            x19 x19Var = (x19) sw8Var.b;
                            x19Var.i = true;
                            x19Var.c();
                            sd9 b3 = x19Var.c.b(x19Var.g);
                            gd9 m = hd9.m(b3.d());
                            m.c();
                            hd9.v((hd9) m.b, b2);
                            b3.e((hd9) m.a());
                            x19Var.a.a((ud9) b3.a(), 230);
                            break;
                        default:
                            uq7 uq7Var = new uq7(10);
                            wv0 wv0Var = (wv0) sw8Var.b;
                            uq7Var.c = Boolean.valueOf(((dg7) wv0Var.b).c == 2);
                            wv0.r(wv0Var, new xr9(uq7Var));
                            mr9 t = wv0Var.t();
                            ff7 ff7Var = new ff7(new sm(b2));
                            ff7Var.c = t.h;
                            t.c.add(ff7Var);
                            break;
                    }
                }
                kn7Var.h = null;
                vy8.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    sb5.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    jl3 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        xe3 xe3Var = e.H;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            bq2.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        sr5Var = new sr5(new ee3(d, xe3Var, bool, a2, d2, e.r, e.w, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (sr5Var != null) {
                        taskCompletionSource.setResult(sr5Var);
                    } else {
                        taskCompletionSource.setException(new ci7());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new ci7());
                }
                task.addOnSuccessListener(new j95((Object) kn7Var, (byte) 12)).addOnFailureListener(new a76((Object) kn7Var, (byte) 7));
                kn7Var.c.postDelayed(kn7Var.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                so9 so9Var = (so9) this.b;
                zk zkVar = (zk) this.c;
                lf9 lf9Var = (lf9) this.d;
                String str2 = (String) this.e;
                sk6 sk6Var = (sk6) zkVar.c;
                sk6Var.b = lf9Var;
                an9 an9Var = (an9) sk6Var.a;
                if (an9Var != null) {
                    str = an9Var.d;
                    int i2 = yl8.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                i29 i29Var = new i29();
                i29Var.a = so9Var.a;
                i29Var.b = so9Var.b;
                synchronized (so9.class) {
                    gn7Var = so9.k;
                    if (gn7Var == null) {
                        gz2 a3 = o08.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            d4 d4Var = kw0.a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i4 = i3 + 1;
                            int length = objArr.length;
                            if (length < i4) {
                                int i5 = length + (length >> 1) + 1;
                                if (i5 < i4) {
                                    i5 = Integer.highestOneBit(i3) << 1;
                                }
                                if (i5 < 0) {
                                    i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                }
                                objArr = Arrays.copyOf(objArr, i5);
                            }
                            objArr[i3] = languageTag;
                            i++;
                            i3 = i4;
                        }
                        gn7Var = pj7.m(i3, objArr);
                        so9.k = gn7Var;
                    }
                }
                i29Var.k = gn7Var;
                i29Var.g = Boolean.TRUE;
                i29Var.d = str;
                i29Var.c = str2;
                i29Var.e = so9Var.f.isSuccessful() ? (String) so9Var.f.getResult() : so9Var.d.a();
                i29Var.i = 10;
                i29Var.j = Integer.valueOf(so9Var.h);
                zkVar.d = i29Var;
                so9Var.c.a(zkVar);
                return;
        }
    }

    public /* synthetic */ ka0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}

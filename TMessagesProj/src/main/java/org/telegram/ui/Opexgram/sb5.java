package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.ConnectionsManager;

public final class sb5 {
    public static final y03 k = new y03("RemoteMediaClient", null);
    public final ni7 c;
    public final pw3 d;
    public final ve3 e;
    public mo7 f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ya5 b = new ya5(Looper.getMainLooper(), (byte) 3);

    static {
        String str = ni7.v;
    }

    public sb5(ni7 ni7Var) {
        pw3 pw3Var = new pw3(this);
        this.d = pw3Var;
        this.c = ni7Var;
        ni7Var.h = new j95((Object) this, (byte) 13);
        ni7Var.c = pw3Var;
        this.e = new ve3(this);
    }

    public static z56 t() {
        z56 z56Var = new z56(null, (byte) 1);
        z56Var.a(new im7(new Status(17, null, null, null), (byte) 0));
        return z56Var;
    }

    public static final void x(zm7 zm7Var) {
        try {
            zm7Var.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            zm7Var.a(new im7(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            jl3 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final ye3 c() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.J.get(e.s);
        if (num == null) {
            return null;
        }
        return (ye3) e.y.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            jl3 jl3Var = this.c.f;
            mediaInfo = jl3Var == null ? null : jl3Var.a;
        }
        return mediaInfo;
    }

    public final jl3 e() {
        jl3 jl3Var;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            jl3Var = this.c.f;
        }
        return jl3Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            jl3 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            vy8.e("Must be called from the main thread.");
            jl3 jl3Var = this.c.f;
            MediaInfo mediaInfo = jl3Var == null ? null : jl3Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        vy8.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        vy8.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        return (e == null || e.s == 0) ? false : true;
    }

    public final boolean l() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        vy8.e("Must be called from the main thread.");
        jl3 e = e();
        return e != null && e.z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void o(String str) {
        char c;
        int i;
        jl3 jl3Var;
        int[] j;
        ni7 ni7Var = this.c;
        jj7 jj7Var = ni7Var.o;
        jj7 jj7Var2 = ni7Var.n;
        jj7 jj7Var3 = ni7Var.j;
        List list = ni7Var.d;
        y03 y03Var = ni7Var.a;
        y03Var.b("message received: %s", str);
        String str2 = y03Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            jj7Var3.b(optLong, 2101, ni7.c(jSONObject));
                            break;
                        }
                        break;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            ni7Var.s.b(optLong, 0, null);
                            ni7Var.e("QUEUE_ITEMS", jSONObject);
                            if (ni7Var.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                ye3[] ye3VarArr = new ye3[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    ye3VarArr[i2] = new zd7(jSONArray.getJSONObject(i2)).g();
                                }
                                Iterator it = ((sb5) ni7Var.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((rb5) it.next()).zzd(ye3VarArr);
                                }
                                break;
                            }
                        }
                        break;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, y03Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((jj7) it2.next()).b(optLong, 2001, ni7.c(jSONObject));
                            }
                            break;
                        }
                        break;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            jj7Var3.b(optLong, 2100, ni7.c(jSONObject));
                            break;
                        }
                        break;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((jj7) it3.next()).b(optLong, 2100, ni7.c(jSONObject));
                            }
                            if (ni7Var.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((sb5) ni7Var.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((rb5) it4.next()).onMediaError(b);
                                }
                                break;
                            }
                        }
                        break;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            ni7Var.t.b(optLong, 0, null);
                            ni7Var.e("QUEUE_CHANGE", jSONObject);
                            if (ni7Var.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = ni7.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((sb5) ni7Var.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((rb5) it5.next()).zzc(j2, optInt);
                                                }
                                                break;
                                            }
                                            break;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((sb5) ni7Var.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((rb5) it6.next()).zze(j2);
                                                }
                                                break;
                                            }
                                            break;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = ni7.j(jSONObject.getJSONArray("itemIds"));
                                                vy8.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray != null) {
                                                    ArrayList c2 = ua0.c(j3);
                                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                    int[] j4 = ni7.j(optJSONArray);
                                                    vy8.h(j4);
                                                    ArrayList c3 = ua0.c(j4);
                                                    Iterator it7 = ((sb5) ni7Var.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((rb5) it7.next()).zzf(c2, c3, optInt2);
                                                    }
                                                    break;
                                                } else {
                                                    Iterator it8 = ((sb5) ni7Var.h.b).i.iterator();
                                                    while (it8.hasNext()) {
                                                        ((rb5) it8.next()).zzb(j3);
                                                    }
                                                    break;
                                                }
                                            }
                                            break;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((sb5) ni7Var.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((rb5) it9.next()).zzg(j2);
                                                }
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                        break;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, y03Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((jj7) it10.next()).b(optLong, 2100, ni7.c(jSONObject));
                            }
                            break;
                        }
                        break;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = jj7Var3.c(optLong);
                                int i3 = ((!jj7Var2.d() || jj7Var2.c(optLong)) && (!jj7Var.d() || jj7Var.c(optLong))) ? 0 : 1;
                                if (c4 || (jl3Var = ni7Var.f) == null) {
                                    jl3 jl3Var2 = new jl3(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    jl3Var2.b(0, jSONObject2);
                                    ni7Var.f = jl3Var2;
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                    i = 127;
                                } else {
                                    i = jl3Var.b(i3, jSONObject2);
                                }
                                if ((i & 1) != 0) {
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                    ni7Var.i = -1;
                                    ni7Var.i();
                                }
                                if ((i & 2) != 0) {
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                    ni7Var.i();
                                }
                                if ((i & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    ni7Var.f();
                                }
                                if ((i & 8) != 0) {
                                    ni7Var.h();
                                }
                                if ((i & 16) != 0) {
                                    ni7Var.g();
                                }
                                if ((i & 32) != 0) {
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                    j95 j95Var = ni7Var.h;
                                    if (j95Var != null) {
                                        sb5 sb5Var = (sb5) j95Var.b;
                                        Iterator it11 = sb5Var.h.iterator();
                                        if (it11.hasNext()) {
                                            it11.next().getClass();
                                            be4.c();
                                        } else {
                                            Iterator it12 = sb5Var.i.iterator();
                                            while (it12.hasNext()) {
                                                ((rb5) it12.next()).onAdBreakStatusUpdated();
                                            }
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    ni7Var.e = SystemClock.elapsedRealtime();
                                    ni7Var.i();
                                }
                            } else {
                                ni7Var.f = null;
                                ni7Var.i();
                                ni7Var.f();
                                ni7Var.h();
                                ni7Var.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((jj7) it13.next()).b(optLong, 0, null);
                            }
                            break;
                        }
                        break;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            ni7Var.r.b(optLong, 0, null);
                            ni7Var.e("QUEUE_ITEM_IDS", jSONObject);
                            if (ni7Var.h != null && (j = ni7.j(jSONObject.getJSONArray("itemIds"))) != null) {
                                Iterator it14 = ((sb5) ni7Var.h.b).i.iterator();
                                while (it14.hasNext()) {
                                    ((rb5) it14.next()).zzb(j);
                                }
                                break;
                            }
                        }
                        break;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, y03Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(rb5 rb5Var) {
        vy8.e("Must be called from the main thread.");
        if (rb5Var != null) {
            this.i.add(rb5Var);
        }
    }

    public final BasePendingResult q(mh3 mh3Var) {
        vy8.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        dj7 dj7Var = new dj7(this, mh3Var, (byte) 2);
        x(dj7Var);
        return dj7Var;
    }

    public final void r() {
        vy8.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            vy8.e("Must be called from the main thread.");
            if (w()) {
                x(new of7(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        vy8.e("Must be called from the main thread.");
        if (w()) {
            x(new of7(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        ye3 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        mo7 mo7Var = this.f;
        if (mo7Var == null) {
            return;
        }
        vy8.e("Must be called from the main thread.");
        String str = this.c.b;
        ua0.b(str);
        synchronized (mo7Var.D) {
            mo7Var.D.put(str, this);
        }
        rd6 b = sd6.b();
        b.a = new nl7(mo7Var, str, this);
        b.d = (char) 8413;
        mo7Var.e(1, b.a());
        vy8.e("Must be called from the main thread.");
        if (w()) {
            x(new of7(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(mo7 mo7Var) {
        sb5 sb5Var;
        mo7 mo7Var2 = this.f;
        if (mo7Var2 != mo7Var) {
            if (mo7Var2 != null) {
                this.c.m();
                this.e.b();
                vy8.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    bq2.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (mo7Var2.D) {
                    sb5Var = (sb5) mo7Var2.D.remove(str);
                }
                rd6 b = sd6.b();
                b.a = new nl7(mo7Var2, sb5Var, str);
                b.d = (char) 8414;
                mo7Var2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = mo7Var;
            if (mo7Var != null) {
                this.d.b = mo7Var;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}

package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class ni7 {
    public static final String v;
    public final y03 a;
    public final String b;
    public pw3 c;
    public final List d;
    public long e;
    public jl3 f;
    public Long g;
    public j95 h;
    public int i;
    public final jj7 j;
    public final jj7 k;
    public final jj7 l;
    public final jj7 m;
    public final jj7 n;
    public final jj7 o;
    public final jj7 p;
    public final jj7 q;
    public final jj7 r;
    public final jj7 s;
    public final jj7 t;
    public final jj7 u;

    static {
        Pattern pattern = ua0.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public ni7() {
        String str = v;
        ua0.b(str);
        this.b = str;
        this.a = new y03("MediaControlChannel", null);
        this.d = Collections.synchronizedList(new ArrayList());
        this.i = -1;
        jj7 jj7Var = new jj7(86400000L, "load");
        this.j = jj7Var;
        jj7 jj7Var2 = new jj7(86400000L, "pause");
        this.k = jj7Var2;
        jj7 jj7Var3 = new jj7(86400000L, "play");
        this.l = jj7Var3;
        jj7 jj7Var4 = new jj7(86400000L, "stop");
        jj7 jj7Var5 = new jj7(10000L, "seek");
        this.m = jj7Var5;
        jj7 jj7Var6 = new jj7(86400000L, "volume");
        this.n = jj7Var6;
        jj7 jj7Var7 = new jj7(86400000L, "mute");
        this.o = jj7Var7;
        jj7 jj7Var8 = new jj7(86400000L, "status");
        this.p = jj7Var8;
        jj7 jj7Var9 = new jj7(86400000L, "activeTracks");
        jj7 jj7Var10 = new jj7(86400000L, "trackStyle");
        jj7 jj7Var11 = new jj7(86400000L, "queueInsert");
        jj7 jj7Var12 = new jj7(86400000L, "queueUpdate");
        this.q = jj7Var12;
        jj7 jj7Var13 = new jj7(86400000L, "queueRemove");
        jj7 jj7Var14 = new jj7(86400000L, "queueReorder");
        jj7 jj7Var15 = new jj7(86400000L, "queueFetchItemIds");
        this.r = jj7Var15;
        jj7 jj7Var16 = new jj7(86400000L, "queueFetchItemRange");
        this.t = jj7Var16;
        this.s = new jj7(86400000L, "queueFetchItems");
        jj7 jj7Var17 = new jj7(86400000L, "setPlaybackRate");
        this.u = jj7Var17;
        jj7 jj7Var18 = new jj7(86400000L, "skipAd");
        k(jj7Var);
        k(jj7Var2);
        k(jj7Var3);
        k(jj7Var4);
        k(jj7Var5);
        k(jj7Var6);
        k(jj7Var7);
        k(jj7Var8);
        k(jj7Var9);
        k(jj7Var10);
        k(jj7Var11);
        k(jj7Var12);
        k(jj7Var13);
        k(jj7Var14);
        k(jj7Var15);
        k(jj7Var16);
        k(jj7Var16);
        k(jj7Var17);
        k(jj7Var18);
        d();
    }

    public static wf8 c(JSONObject jSONObject) {
        CastSdkAdapter.mediaError(jSONObject);
        wf8 wf8Var = new wf8((byte) 25);
        Pattern pattern = ua0.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return wf8Var;
    }

    public static int[] j(JSONArray jSONArray) {
        try {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void a(ui7 ui7Var, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = iv8.b(num);
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            int i2 = this.i;
            if (i2 != -1) {
                jSONObject.put("sequenceNumber", i2);
            }
        } catch (JSONException unused) {
        }
        n(l, jSONObject.toString());
        this.q.a(l, new ph7(this, ui7Var, (byte) 1));
    }

    public final long b(long j, double d, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 >= 0) {
            return j3;
        }
        return 0L;
    }

    public final void d() {
        this.e = 0L;
        this.f = null;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((jj7) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            y03 y03Var = this.a;
            Log.w(y03Var.a, y03Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        j95 j95Var = this.h;
        if (j95Var != null) {
            sb5 sb5Var = (sb5) j95Var.b;
            Iterator it = sb5Var.h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                be4.c();
            } else {
                Iterator it2 = sb5Var.i.iterator();
                while (it2.hasNext()) {
                    ((rb5) it2.next()).onMetadataUpdated();
                }
            }
        }
    }

    public final void g() {
        j95 j95Var = this.h;
        if (j95Var != null) {
            sb5 sb5Var = (sb5) j95Var.b;
            Iterator it = sb5Var.h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                be4.c();
            } else {
                Iterator it2 = sb5Var.i.iterator();
                while (it2.hasNext()) {
                    ((rb5) it2.next()).onPreloadStatusUpdated();
                }
            }
        }
    }

    public final void h() {
        j95 j95Var = this.h;
        if (j95Var != null) {
            sb5 sb5Var = (sb5) j95Var.b;
            Iterator it = sb5Var.h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                be4.c();
            } else {
                Iterator it2 = sb5Var.i.iterator();
                while (it2.hasNext()) {
                    ((rb5) it2.next()).onQueueStatusUpdated();
                }
            }
        }
    }

    public final void i() {
        j95 j95Var = this.h;
        if (j95Var != null) {
            sb5 sb5Var = (sb5) j95Var.b;
            Iterator it = sb5Var.j.values().iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    be4.c();
                    return;
                } else {
                    if (sb5Var.h()) {
                        throw null;
                    }
                    if (!sb5Var.h()) {
                        throw null;
                    }
                    throw null;
                }
            }
            Iterator it2 = sb5Var.h.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                be4.c();
            } else {
                Iterator it3 = sb5Var.i.iterator();
                while (it3.hasNext()) {
                    ((rb5) it3.next()).onStatusUpdated();
                }
            }
        }
    }

    public final void k(jj7 jj7Var) {
        this.d.add(jj7Var);
    }

    public final long l() {
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            return ((AtomicLong) pw3Var.c).getAndIncrement();
        }
        y03 y03Var = this.a;
        Log.e(y03Var.a, y03Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((jj7) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        pw3 pw3Var = this.c;
        if (pw3Var == null) {
            y03 y03Var = this.a;
            Log.e(y03Var.a, y03Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        mo7 mo7Var = (mo7) pw3Var.b;
        if (mo7Var == null) {
            le6.f("Device is not connected");
            return;
        }
        String str2 = this.b;
        ua0.b(str2);
        if (TextUtils.isEmpty(str)) {
            bq2.j("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            y03 y03Var2 = mo7.H;
            Log.w(y03Var2.a, y03Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            bq2.j("Message exceeds maximum size524288");
        } else {
            rd6 b = sd6.b();
            b.a = new ul7(mo7Var, str2, str, (byte) 1);
            b.d = (char) 8405;
            mo7Var.e(1, b.a()).addOnFailureListener(new ws0(pw3Var, j, (byte) 6));
        }
    }

    public final long o() {
        long r3 = 0L;
        ce3 ce3Var;
        jl3 jl3Var = this.f;
        MediaInfo mediaInfo = jl3Var == null ? null : jl3Var.a;
        if (mediaInfo != null && jl3Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    jl3 jl3Var2 = this.f;
                    if (jl3Var2.G != null) {
                        long longValue = l.longValue();
                        jl3 jl3Var3 = this.f;
                        if (jl3Var3 != null && (ce3Var = jl3Var3.G) != null) {
                            long j = ce3Var.b;
                            r3 = !ce3Var.d ? b(j, 1.0d, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = jl3Var2 == null ? null : jl3Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.getStreamDuration() : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        jl3 jl3Var4 = this.f;
                        MediaInfo mediaInfo3 = jl3Var4 != null ? jl3Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.getStreamDuration() : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = jl3Var.d;
                r3 = jl3Var.h;
                int i = jl3Var.e;
                if (d != 0.0d && i == 2) {
                    return b(r3, d, mediaInfo.getStreamDuration());
                }
            }
        }
        return r3;
    }

    public final long p() {
        try {
        jl3 jl3Var = this.f;
        if (jl3Var != null) {
            return jl3Var.b;
        }
        throw new ci7();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}

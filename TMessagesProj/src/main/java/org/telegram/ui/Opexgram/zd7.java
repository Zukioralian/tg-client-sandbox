package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.cast.MediaInfo;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zd7 implements z45, ny2 {
    public static zd7 b;
    public static final to9 d = new to9((byte) 1);
    public Object a;

    public zd7(Object obj) {
        this.a = obj;
    }

    private static ly2 loadInfo(yr4 request, long elapsed, long duration, boolean includeResponse) {
        ly2 info = new ly2(request.a, request.b, elapsed);
        if (includeResponse) {
            y56 response = request.d;
            info.d = response.c;
            info.e = response.d;
            info.f = duration;
            info.g = response.b;
        }
        return info;
    }

    @Override
    public final void f(qy2 loadable, long elapsed, long duration, boolean released) {
        yr4 request = (yr4) loadable;
        ((s71) this.a).x(request, elapsed, duration);
    }

    @Override
    public final void p(qy2 loadable, long elapsed, long duration, int retryCount) {
        yr4 request = (yr4) loadable;
        s71 source = (s71) this.a;
        ly2 info = loadInfo(request, elapsed, duration, retryCount != 0);
        source.r.s(new my2(info), request.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, retryCount);
    }

    @Override
    public final void j(qy2 loadable, long elapsed, long duration) {
        yr4 request = (yr4) loadable;
        s71 source = (s71) this.a;
        my2 event = new my2(loadInfo(request, elapsed, duration, true));
        source.n.getClass();
        source.r.m(event, request.c);
        j71 manifest = (j71) request.f;
        int previousSize = source.J == null ? 0 : source.J.l.size();
        long firstStart = manifest.b(0).b;
        int removed = 0;
        while (removed < previousSize && source.J.b(removed).b < firstStart) {
            removed++;
        }
        if (manifest.d) {
            boolean stale = false;
            if (previousSize - removed > manifest.l.size()) {
                ak7.f("DashMediaSource", "Loaded out of sync manifest");
                stale = true;
            } else if (source.P != -9223372036854775807L && manifest.h * 1000L <= source.P) {
                ak7.f("DashMediaSource", "Loaded stale dynamic manifest: " + manifest.h + ", " + source.P);
                stale = true;
            }
            if (stale) {
                if (source.O++ < source.n.m(request.c)) {
                    source.I.postDelayed(source.w, Math.min((source.O - 1) * 1000, 5000));
                } else {
                    source.H = new iv0();
                }
                return;
            }
            source.O = 0;
        }
        source.J = manifest;
        source.K &= manifest.d;
        source.L = elapsed - duration;
        source.M = elapsed;
        source.Q += removed;
        android.net.Uri requested = request.b.a;
        synchronized (source.u) {
            for (Object entry : source.B) {
                if (requested.equals(((kz2) entry).a)) {
                    source.B = !manifest.m.isEmpty() ? manifest.m : sj2.u(new kz2(pz7.a(request.d.c)));
                    break;
                }
            }
        }
        if (!source.J.d || source.N != -9223372036854775807L) {
            source.z(true);
            return;
        }
        d4 timing = source.J.i;
        if (timing == null) {
            source.w();
            return;
        }
        String scheme = timing.b;
        if ("urn:mpeg:dash:utc:direct:2014".equals(scheme) || "urn:mpeg:dash:utc:direct:2012".equals(scheme)) {
            try {
                source.N = et6.W(timing.c) - source.M;
                source.z(true);
            } catch (wr4 error) {
                source.y(error);
            }
        } else if ("urn:mpeg:dash:utc:http-iso:2014".equals(scheme) || "urn:mpeg:dash:utc:http-iso:2012".equals(scheme)) {
            source.A(timing, new r71());
        } else if ("urn:mpeg:dash:utc:http-xsdate:2014".equals(scheme) || "urn:mpeg:dash:utc:http-xsdate:2012".equals(scheme)) {
            source.A(timing, new ke2((byte) 16));
        } else if ("urn:mpeg:dash:utc:ntp:2014".equals(scheme) || "urn:mpeg:dash:utc:ntp:2012".equals(scheme)) {
            source.w();
        } else {
            source.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override
    public final oy2 w(qy2 loadable, long elapsed, long duration, IOException error, int errorCount) {
        yr4 request = (yr4) loadable;
        s71 source = (s71) this.a;
        my2 event = new my2(loadInfo(request, elapsed, duration, true));
        i8 failure = new i8(error, errorCount, (byte) 7);
        int locations;
        int excluded = 0;
        synchronized (source.u) {
            locations = source.B.size();
            for (Object entry : source.B) {
                Long until = (Long) source.A.get(((kz2) entry).b);
                if (until != null && until > elapsed) {
                    excluded++;
                }
            }
        }
        jy2 options = new jy2(locations, excluded, 1, 0, false);
        source.n.getClass();
        ky2 fallback = kf9.l(options, failure);
        if (fallback != null && fallback.a == 1) {
            android.net.Uri requested = request.b.a;
            kz2 location = null;
            synchronized (source.u) {
                for (Object entry : source.B) {
                    kz2 candidate = (kz2) entry;
                    if (requested.equals(candidate.a)) {
                        location = candidate;
                        break;
                    }
                }
                if (location != null) {
                    source.A.put(location.b, elapsed + fallback.b);
                }
            }
            if (location != null) {
                source.I.postDelayed(source.w, 0L);
                source.r.q(event, request.c, error, true);
                source.n.getClass();
                return di.n;
            }
        }
        source.n.getClass();
        long delay = kf9.n(failure);
        oy2 action = delay == -9223372036854775807L ? di.p : new oy2(0, delay);
        boolean retry = action.a();
        source.r.q(event, request.c, error, !retry);
        if (!retry) {
            source.n.getClass();
        }
        return action;
    }

    public final void b(ar5 stream) {
        jg2 wrapper = (jg2) stream;
        jf2 period = (jf2) this.a;
        period.y.b(period);
    }

    public final void t() {
        jf2 period = (jf2) this.a;
        period.z--;
        if (period.z > 0) {
            return;
        }
        int count = 0;
        for (jg2 wrapper : period.F) {
            wrapper.b();
            count += wrapper.U.a;
        }
        bm6[] groups = new bm6[count];
        int index = 0;
        for (jg2 wrapper : period.F) {
            wrapper.b();
            int wrapperCount = wrapper.U.a;
            for (int group = 0; group < wrapperCount; group++) {
                wrapper.b();
                groups[index++] = wrapper.U.a(group);
            }
        }
        period.E = new cm6(groups);
        period.y.a(period);
    }

    public zd7(com.google.android.gms.cast.MediaInfo mediaInfo) {
        ye3 item = new ye3(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo == null) {
            bq2.j("media cannot be null.");
            throw null;
        }
        this.a = item;
    }

    public zd7(org.json.JSONObject json) throws org.json.JSONException {
        this.a = new ye3(json);
    }

    public final ye3 g() {
        ye3 item = (ye3) this.a;
        if (item.a == null) {
            bq2.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(item.d) && item.d < 0.0d) {
            bq2.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(item.e)) {
            bq2.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (Double.isNaN(item.f) || item.f < 0.0d) {
            bq2.j("preloadTime cannot be negative or Nan.");
            return null;
        }
        return item;
    }

    public zd7(byte state) {
        this(state == 2 ? new bq9(to9.b, descriptorMessageInfoFactory()) : state == 13 ? new j56(xq6.b) : Byte.valueOf(state));
    }

    private static eq9 descriptorMessageInfoFactory() {
        try {
            Class<?> factoryClass = Class.forName("com.google.protobuf.DescriptorMessageInfoFactory");
            java.lang.reflect.Method getInstance = factoryClass.getDeclaredMethod("getInstance");
            return (eq9) getInstance.invoke(null);
        } catch (Exception ignored) {
            return d;
        }
    }

    public static zd7 D(android.content.Context context) {
        return F(context.getApplicationContext());
    }

    public static zd7 F(android.content.Context context) {
        if (b == null) {
            b = new zd7(context);
        }
        return b;
    }

    public zd7(android.content.Context context) {
        this.a = x66.a(context);
    }

    public synchronized void E() {
        x66 preferences = (x66) this.a;
        preferences.a.lock();
        try {
            preferences.b.edit().clear().apply();
        } finally {
            preferences.a.unlock();
        }
    }

    public static String B(String key) {
        return key.startsWith("gcm.n.") ? key.substring(6) : key;
    }

    public static boolean s(android.os.Bundle bundle) {
        String enabled = bundle.getString("gcm.n.e");
        if ("1".equals(enabled)) {
            return true;
        }
        return "1".equals(bundle.getString("gcm.notification.e"));
    }
    @Override
    public Object get() {
        String packageName = ((android.content.Context) ((nl2) this.a).a).getPackageName();
        if (packageName == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
        return packageName;
    }

    public h56 l() {
        j56 flow = (j56) this.a;
        Object state = ak.a.getObjectVolatile(flow, j56.e);
        if (state == qk7.c) {
            state = null;
        }
        return (h56) state;
    }
    public void A(h56 update) {
        update.getClass();
        j56 flow = (j56) this.a;
        while (true) {
            Object rawState = ak.a.getObjectVolatile(flow, j56.e);
            Object currentState = rawState == qk7.c ? null : rawState;
            h56 current = (h56) currentState;
            h56 next;
            if (current instanceof r85 || em2.a(current, xq6.b) || current instanceof xw1) {
                next = update;
            } else if (current instanceof u71) {
                next = update.a > current.a ? update : current;
            } else {
                throw new vx0();
            }
            Object expected = rawState == null ? qk7.c : rawState;
            if (flow.d(expected, next)) {
                return;
            }
        }
    }

    public boolean k(String key) {
        String value = q(key);
        return "1".equals(value) || Boolean.parseBoolean(value);
    }

    public String q(String key) {
        android.os.Bundle bundle = (android.os.Bundle) this.a;
        if (!bundle.containsKey(key) && key.startsWith("gcm.n.")) {
            String alternateKey = key.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(alternateKey)) {
                key = alternateKey;
            }
        }
        return bundle.getString(key);
    }

    public Integer m(String key) {
        String value = q(key);
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(value));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + B(key) + "(" + value + ") into an int");
            return null;
        }
    }

    public JSONArray n(String key) {
        String value = q(key);
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        try {
            return new JSONArray(value);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + B(key) + ": " + value + ", falling back to default");
            return null;
        }
    }

    public String o(Resources resources, String packageName, String key) {
        String value = q(key);
        if (!TextUtils.isEmpty(value)) {
            return value;
        }
        String locKey = q(key.concat("_loc_key"));
        if (TextUtils.isEmpty(locKey)) {
            return null;
        }
        int identifier = resources.getIdentifier(locKey, "string", packageName);
        if (identifier == 0) {
            Log.w("NotificationParams", B(key.concat("_loc_key")) + " resource not found: " + key + " Default value will be used.");
            return null;
        }
        JSONArray locArgs = n(key.concat("_loc_args"));
        String[] args = null;
        if (locArgs != null) {
            int length = locArgs.length();
            args = new String[length];
            for (int i = 0; i < length; i++) {
                args[i] = locArgs.optString(i);
            }
        }
        if (args == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, args);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + B(key) + ": " + Arrays.toString(args) + " Default value will be used.", e);
            return null;
        }
    }

    public Bundle u() {
        Bundle bundle = (Bundle) this.a;
        Bundle result = new Bundle(bundle);
        for (String key : bundle.keySet()) {
            if (!key.startsWith("google.c.a.") && !key.equals("from")) {
                result.remove(key);
            }
        }
        return result;
    }


    public final void r(int i, long j) {
        try {
        f73 f73Var = (f73) this.a;
        if (i == 136) {
            f73Var.b(i);
            f73Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            f73Var.e(i).e = j;
            return;
        }
        if (i == 145) {
            f73Var.e(i).b = j;
            return;
        }
        if (i == 146) {
            f73Var.e(i).c = j;
            return;
        }
        if (i == 240) {
            if (f73Var.C) {
                return;
            }
            f73Var.a(i);
            if (f73Var.K == -1) {
                f73Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (f73Var.C) {
                return;
            }
            f73Var.a(i);
            if (f73Var.J == -1) {
                f73Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw wr4.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw wr4.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            f73Var.e(i).a = j;
            return;
        }
        if (i == 29637) {
            f73Var.b(i);
            f73Var.B.e = j;
            return;
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    f73Var.b(i);
                    f73Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    f73Var.b(i);
                    f73Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    f73Var.b(i);
                    f73Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    f73Var.b(i);
                    f73Var.B.f = -1;
                    return;
                } else {
                    f73Var.b(i);
                    f73Var.B.f = 5;
                    return;
                }
            case 152:
                f73Var.e(i).d = j == 1;
                return;
            case 155:
                f73Var.X = f73Var.j(j);
                return;
            case 159:
                f73Var.b(i);
                f73Var.B.Q = (int) j;
                return;
            case 176:
                f73Var.b(i);
                f73Var.B.o = (int) j;
                return;
            case 179:
                if (f73Var.C) {
                    return;
                }
                f73Var.a(i);
                f73Var.H = f73Var.j(j);
                return;
            case 186:
                f73Var.b(i);
                f73Var.B.p = (int) j;
                return;
            case 215:
                f73Var.b(i);
                f73Var.B.d = (int) j;
                return;
            case 231:
                f73Var.T = f73Var.j(j);
                return;
            case 238:
                f73Var.e0 = (int) j;
                return;
            case 247:
                if (f73Var.C) {
                    return;
                }
                f73Var.a(i);
                f73Var.I = (int) j;
                return;
            case 251:
                f73Var.f0 = true;
                return;
            case 16871:
                f73Var.b(i);
                f73Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw wr4.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw wr4.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw wr4.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw wr4.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw wr4.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                f73Var.E = j + f73Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                f73Var.b(i);
                if (i3 == 0) {
                    f73Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    f73Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    f73Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        f73Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                f73Var.b(i);
                f73Var.B.r = (int) j;
                return;
            case 21682:
                f73Var.b(i);
                f73Var.B.t = (int) j;
                return;
            case 21690:
                f73Var.b(i);
                f73Var.B.s = (int) j;
                return;
            case 21930:
                f73Var.b(i);
                f73Var.B.a0 = j == 1;
                return;
            case 21938:
                f73Var.b(i);
                f73Var.B.q = (int) j;
                return;
            case 21998:
                f73Var.b(i);
                f73Var.B.h = (int) j;
                return;
            case 22186:
                f73Var.b(i);
                f73Var.B.U = j;
                return;
            case 22203:
                f73Var.b(i);
                f73Var.B.V = j;
                return;
            case 25188:
                f73Var.b(i);
                f73Var.B.R = (int) j;
                return;
            case 30114:
                f73Var.g0 = j;
                return;
            case 30321:
                f73Var.b(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    f73Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    f73Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    f73Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        f73Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                f73Var.b(i);
                f73Var.B.g = (int) j;
                return;
            case 2807729:
                f73Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        f73Var.b(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            f73Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                f73Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        f73Var.b(i);
                        int g = xv0.g((int) j);
                        if (g != -1) {
                            f73Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        f73Var.b(i);
                        int f = xv0.f((int) j);
                        if (f != -1) {
                            f73Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        f73Var.b(i);
                        f73Var.B.D = (int) j;
                        return;
                    case 21949:
                        f73Var.b(i);
                        f73Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }


    public final void d(int r23, int r24, org.telegram.ui.Opexgram.ys1 r25) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Opexgram.zd7.d(int, int, ys1):void");
    }


    public final void y(int i, long j, long j2) {
        try {
        f73 f73Var = (f73) this.a;
        f73Var.q0.getClass();
        if (i == 128) {
            f73Var.e(i).h = null;
            f73Var.e(i).i = null;
            return;
        }
        if (i == 160) {
            f73Var.f0 = false;
            f73Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            e73 e73Var = new e73();
            e73Var.o = -1;
            e73Var.p = -1;
            e73Var.q = -1;
            e73Var.r = -1;
            e73Var.s = -1;
            e73Var.t = 0;
            e73Var.u = -1;
            e73Var.v = 0.0f;
            e73Var.w = 0.0f;
            e73Var.x = 0.0f;
            e73Var.y = null;
            e73Var.z = -1;
            e73Var.A = -1;
            e73Var.B = -1;
            e73Var.C = -1;
            e73Var.D = 1000;
            e73Var.E = 200;
            e73Var.F = -1.0f;
            e73Var.G = -1.0f;
            e73Var.H = -1.0f;
            e73Var.I = -1.0f;
            e73Var.J = -1.0f;
            e73Var.K = -1.0f;
            e73Var.L = -1.0f;
            e73Var.M = -1.0f;
            e73Var.N = -1.0f;
            e73Var.O = -1.0f;
            e73Var.Q = 1;
            e73Var.R = -1;
            e73Var.S = -1;
            e73Var.T = 8000;
            e73Var.U = 0L;
            e73Var.V = 0L;
            e73Var.X = false;
            e73Var.b0 = true;
            e73Var.c0 = "eng";
            f73Var.B = e73Var;
            e73Var.a = f73Var.y;
            return;
        }
        if (i == 187) {
            if (f73Var.C) {
                return;
            }
            f73Var.a(i);
            f73Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            f73Var.D = -1;
            f73Var.E = -1L;
            return;
        }
        if (i == 20533) {
            f73Var.b(i);
            f73Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = f73Var.u;
            if (j3 != -1 && j3 != j) {
                throw wr4.a("Multiple Segment elements not supported", null);
            }
            f73Var.u = j;
            f73Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (f73Var.C) {
                return;
            }
            f73Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (f73Var.P == -1 || f73Var.S) {
                f73Var.g();
                return;
            } else {
                f73Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            b73 b73Var = new b73();
            b73Var.b = -9223372036854775807L;
            b73Var.c = -9223372036854775807L;
            f73Var.A = b73Var;
            return;
        }
        if (i != 183 || f73Var.C) {
            return;
        }
        f73Var.a(i);
        f73Var.I = -1;
        f73Var.J = -1L;
        f73Var.K = -1L;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }


    public final void z(int i, String str) {
        try {
        f73 f73Var = (f73) this.a;
        if (i == 133) {
            f73Var.e(i).h = str;
            return;
        }
        if (i == 134) {
            f73Var.b(i);
            f73Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                f73Var.y = str.equals("webm");
                return;
            }
            throw wr4.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            f73Var.e(i).i = str;
            return;
        }
        if (i == 21358) {
            f73Var.b(i);
            f73Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            f73Var.b(i);
            f73Var.B.c0 = str;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }


    public final void c(StringBuilder sb, Iterator it) {
        gp2 gp2Var = (gp2) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(gp2.e(entry.getKey()));
            sb.append("=");
            sb.append(gp2.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) gp2Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(gp2.e(entry2.getKey()));
                sb.append("=");
                sb.append(gp2.e(entry2.getValue()));
            }
        }
    }
}

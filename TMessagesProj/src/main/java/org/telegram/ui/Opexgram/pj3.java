package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class pj3 extends yh3 {
    public static final int A;
    public final di f;
    public final wi3 i;
    public final vg5 j;
    public final nj3 k;
    public final bl l;
    public final boolean m;
    public final bd n;
    public final ni3 o;
    public final ad p;
    public final ComponentName q;
    public volatile int s;
    public nj3 t;
    public byte u;
    public final Bundle v;
    public sj2 w;
    public sj2 x;
    public mr5 y;
    public vx4 z;
    public final boolean r = true;
    public final qi g = new qi(0);
    public final qi h = new qi(0);

    static {
        A = Build.VERSION.SDK_INT >= 31 ? ConnectionsManager.FileTypeVideo : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0122, code lost:

        if (r8.equals(r3) == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pj3(wi3 wi3Var, Uri uri, Handler handler, Bundle bundle, gb5 gb5Var, gb5 gb5Var2, mr5 mr5Var, vx4 vx4Var, Bundle bundle2) {
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName H;
        PendingIntent foregroundService;
        ni3 ni3Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        this.i = wi3Var;
        boolean z2 = true;
        this.w = gb5Var;
        this.x = gb5Var2;
        this.y = mr5Var;
        this.z = vx4Var;
        this.v = new Bundle(bundle2);
        Context context = wi3Var.f;
        this.j = vg5.o(context);
        this.k = new nj3(this);
        di diVar = new di(wi3Var);
        this.f = diVar;
        this.s = 300000;
        this.l = new bl(wi3Var.l.getLooper(), diVar);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str = et6.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str2 = Build.MANUFACTURER;
                if (str2.equals("Google") || str2.equals("motorola") || str2.equals("vivo") || str2.equals("Sony") || str2.equals("Nothing") || str2.equals("unknown")) {
                    z = true;
                    this.m = z;
                    if (!gb5Var2.isEmpty()) {
                        N();
                    }
                    PackageManager packageManager = context.getPackageManager();
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() != 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else {
                        if (queryBroadcastReceivers.size() > 1) {
                            ak7.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
                        }
                        componentName = null;
                    }
                    this.q = componentName;
                    if (componentName != null || i < 31) {
                        H = H(context, "androidx.media3.session.MediaLibraryService");
                        H = H == null ? H(context, "androidx.media3.session.MediaSessionService") : H;
                        if (H != null) {
                        }
                    } else {
                        H = componentName;
                    }
                    z2 = false;
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
                    if (H != null) {
                        ad adVar = new ad(this, (byte) 4);
                        this.p = adVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str3 = et6.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(adVar, intentFilter);
                        } else {
                            context.registerReceiver(adVar, intentFilter, 4);
                        }
                        intent2.setPackage(context.getPackageName());
                        foregroundService = PendingIntent.getBroadcast(context, 0, intent2, A);
                        H = new ComponentName(context, context.getClass());
                    } else {
                        intent2.setComponent(H);
                        int i2 = A;
                        foregroundService = z2 ? i >= 26 ? PendingIntent.getForegroundService(context, 0, intent2, i2) : PendingIntent.getService(context, 0, intent2, i2) : PendingIntent.getBroadcast(context, 0, intent2, i2);
                        this.p = null;
                    }
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", wi3Var.i});
                    if (i >= 31) {
                        pendingIntent = foregroundService;
                        componentName2 = H;
                    } else {
                        componentName2 = null;
                        pendingIntent = null;
                    }
                    ni3Var = new ni3(context, join, componentName2, pendingIntent, bundle);
                    this.o = ni3Var;
                    if (i >= 31 && componentName != null) {
                        om.i(ni3Var, componentName);
                    }
                    ni3Var.E(this, handler);
                    this.n = z ? new bd(context, new xi3(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.m = z;
        if (!gb5Var2.isEmpty()) {
        }
        PackageManager packageManager2 = context.getPackageManager();
        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent3.setPackage(context.getPackageName());
        queryBroadcastReceivers = packageManager2.queryBroadcastReceivers(intent3, 0);
        if (queryBroadcastReceivers.size() != 1) {
        }
        this.q = componentName;
        if (componentName != null) {
        }
        H = H(context, "androidx.media3.session.MediaLibraryService");
        if (H == null) {
        }
        if (H != null) {
        }
        z2 = false;
        Intent intent22 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (H != null) {
        }
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", wi3Var.i});
        if (i >= 31) {
        }
        ni3Var = new ni3(context, join2, componentName2, pendingIntent, bundle);
        this.o = ni3Var;
        if (i >= 31) {
            om.i(ni3Var, componentName);
        }
        ni3Var.E(this, handler);
        this.n = z ? new bd(context, new xi3(this, (byte) 0)) : null;
    }

    public static zd3 D(String str, Uri uri, String str2, Bundle bundle) {
        md3 md3Var = new md3();
        if (str == null) {
            str = "";
        }
        md3Var.a = str;
        di diVar = new di((byte) 27, false);
        diVar.b = uri;
        diVar.c = str2;
        diVar.d = bundle;
        md3Var.i = new vd3(diVar);
        return md3Var.a();
    }

    public static ComponentName H(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // yh3
    public final void A(long j) {
        if (j < 0) {
            return;
        }
        F(10, new zi3(this, j, (byte) 0), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void B() {
        F(3, new aj3(this, (byte) 8), ((di3) this.o.b).c(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nx4 E(ky4 ky4Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        hx4 N = ky4Var.N();
        boolean z = ky4Var.f0(16) && !ky4Var.H0();
        boolean z2 = N != null || et6.d0(ky4Var, this.r);
        Object obj = null;
        if (N != null) {
            i2 = 7;
        } else {
            int i6 = yt2.a;
            if (ky4Var.N() != null) {
                i = 7;
            } else {
                int g = ky4Var.g();
                if (g == 1) {
                    i = 0;
                } else if (g == 2) {
                    if (!z2) {
                        i = 6;
                    }
                    i = 2;
                } else if (g == 3) {
                    if (!z2) {
                        i = 3;
                    }
                    i = 2;
                } else {
                    if (g != 4) {
                        bq2.j(rq5.o(g, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        vx4 a = uv8.a(this.z, ky4Var.i());
        long j4 = 128;
        int i7 = 0;
        while (i7 < a.a.a.size()) {
            int a2 = a.a.a(i7);
            Object obj2 = obj;
            if (a2 == 1) {
                j3 = z2 ? 516L : 514L;
            } else if (a2 == 2) {
                j3 = 16384;
            } else if (a2 == 3) {
                j3 = 1;
            } else if (a2 != 31) {
                switch (a2) {
                    case 5:
                        j3 = 256;
                        break;
                    case 6:
                    case 7:
                        j3 = 16;
                        break;
                    case 8:
                    case 9:
                        j3 = 32;
                        break;
                    case 10:
                        j3 = 4096;
                        break;
                    case 11:
                        j3 = 8;
                        break;
                    case 12:
                        j3 = 64;
                        break;
                    case 13:
                        j3 = 4194304;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        j3 = 2621440;
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        j3 = 262144;
                        break;
                    default:
                        j3 = 0;
                        break;
                }
            } else {
                j3 = 240640;
            }
            j4 |= j3;
            i7++;
            obj = obj2;
        }
        nx4 nx4Var = obj;
        if (!this.x.isEmpty() && gw0.b(2, this.w)) {
            j4 &= -17;
        }
        if (!this.x.isEmpty() && gw0.b(3, this.w)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ky4Var.f0(17)) {
            int e0 = ky4Var.e0();
            int i8 = yt2.a;
            j = e0 == -1 ? -1L : e0;
        } else {
            j = -1;
        }
        float f = ky4Var.getPlaybackParameters().a;
        float f2 = (ky4Var.isPlaying() && z) ? f : 0.0f;
        Bundle bundle = N != null ? new Bundle(N.c) : new Bundle();
        bundle.putAll(this.v);
        bundle.putFloat("EXO_SPEED", f);
        zd3 K0 = ky4Var.K0();
        if (K0 != null) {
            String str2 = K0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long currentPosition = ky4Var.getCurrentPosition();
            j6 = ky4Var.U();
            j2 = currentPosition;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.w.size(); i9++) {
            gw0 gw0Var = (gw0) this.w.get(i9);
            lr5 lr5Var = gw0Var.a;
            Bundle bundle2 = gw0Var.d;
            if (lr5Var != null) {
                Bundle bundle3 = lr5Var.c;
                String str3 = lr5Var.b;
                if (gw0Var.f && lr5Var.a == 0) {
                    mr5 mr5Var = this.y;
                    if ((lr5Var != null && mr5Var.a.contains(lr5Var)) || (((i5 = gw0Var.b) != -1 && a.a(i5)) || gw0.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            bq2.j("You must specify an action to build a CustomAction");
                            return nx4Var;
                        }
                        bq2.j("You must specify a name to build a CustomAction");
                        return nx4Var;
                    }
                }
            }
        }
        if (N != null) {
            int i10 = yt2.a;
            int i11 = N.a;
            if (i11 == -110) {
                i4 = 8;
            } else if (i11 == -109) {
                i4 = 11;
            } else if (i11 == -6) {
                i4 = 2;
            } else if (i11 == -2) {
                i4 = 1;
            } else if (i11 != 1) {
                switch (i11) {
                    case -107:
                        i4 = 9;
                        break;
                    case -106:
                        i4 = 7;
                        break;
                    case -105:
                        i4 = 6;
                        break;
                    case -104:
                        i4 = 5;
                        break;
                    case -103:
                        i4 = 4;
                        break;
                    case -102:
                        i4 = 3;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 10;
            }
            i3 = i4;
            str = N.getMessage();
        } else {
            str = nx4Var;
            i3 = 0;
        }
        return new nx4(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    public final void F(int i, oj3 oj3Var, qj3 qj3Var, boolean z) {
        if (this.i.i()) {
            return;
        }
        if (qj3Var != null) {
            L(new rh1(this, qj3Var, i, oj3Var, z));
            return;
        }
        ak7.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void G(final lr5 lr5Var, final int i, final oj3 oj3Var, final qj3 qj3Var) {
        if (qj3Var != null) {
            L(new Runnable() { // from class: ej3
                @Override // java.lang.Runnable
                public final void run() {
                    final pj3 pj3Var = pj3.this;
                    final lr5 lr5Var2 = lr5Var;
                    final char c = i;
                    final oj3 oj3Var2 = oj3Var;
                    pj3Var.I(qj3Var, new oj3() { // from class: hj3
                        @Override // oj3
                        public final void a(rh3 rh3Var) {
                            oj3 oj3Var3 = oj3Var2;
                            di diVar = pj3.this.f;
                            lr5 lr5Var3 = lr5Var2;
                            if (lr5Var3 != null) {
                                if (!diVar.O(rh3Var, lr5Var3)) {
                                    return;
                                }
                            } else if (!diVar.N(rh3Var, c)) {
                                return;
                            }
                            try {
                                oj3Var3.a(rh3Var);
                            } catch (RemoteException e) {
                                ak7.g("MediaSessionLegacyStub", "Exception in " + rh3Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = lr5Var;
        if (lr5Var == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        ak7.b("MediaSessionLegacyStub", sb.toString());
    }

    public final void I(qj3 qj3Var, oj3 oj3Var) {
        if (this.i.i()) {
            return;
        }
        if (!((di3) this.o.b).a.isActive()) {
            ak7.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + qj3Var.a.b);
            return;
        }
        rh3 A2 = this.f.A(qj3Var);
        if (A2 != null) {
            bl blVar = this.l;
            long j = this.s;
            blVar.removeMessages(1001, A2);
            blVar.sendMessageDelayed(blVar.obtainMessage(1001, A2), j);
            try {
                oj3Var.a(A2);
                return;
            } catch (RemoteException e) {
                ak7.g("MediaSessionLegacyStub", "Exception in " + A2, e);
                return;
            }
        }
        if (this.g.containsKey(qj3Var)) {
            List list = (List) this.h.get(qj3Var);
            list.getClass();
            list.add(oj3Var);
            return;
        }
        mj3 mj3Var = new mj3(qj3Var);
        rh3 rh3Var = new rh3(qj3Var, 0, 0, this.j.p(qj3Var), mj3Var, Bundle.EMPTY);
        hx2 l = this.i.l(rh3Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(oj3Var);
        this.h.put(qj3Var, arrayList);
        l.a(new z42(l, new di(this, qj3Var, mj3Var, rh3Var), (byte) 0), new zr0(this, (byte) 4));
    }

    public final void J(final zd3 zd3Var, final boolean z, final boolean z2) {
        F(31, new oj3() { // from class: yi3
            @Override // oj3
            public final void a(rh3 rh3Var) {
                pj3 pj3Var = pj3.this;
                gs5 o = pj3Var.i.o(rh3Var, sj2.u(zd3Var), -1, -9223372036854775807L);
                lj3 lj3Var = new lj3();
                lj3Var.d = pj3Var;
                lj3Var.c = rh3Var;
                lj3Var.a = z;
                lj3Var.b = z2;
                o.a(new z42(o, lj3Var, (byte) 0), new zr0(pj3Var, (byte) 4));
            }
        }, ((di3) this.o.b).c(), false);
    }

    public final boolean K() {
        wi3 wi3Var = this.i;
        wi3Var.t();
        return this.z.a(17) && wi3Var.t.i().a(17);
    }

    public final void L(Runnable runnable) {
        et6.X(this.i.l, runnable);
    }

    public final void M() {
        int i = Build.VERSION.SDK_INT;
        wi3 wi3Var = this.i;
        ni3 ni3Var = this.o;
        if (i < 31) {
            ComponentName componentName = this.q;
            if (componentName == null) {
                ((di3) ni3Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", wi3Var.b);
                intent.setComponent(componentName);
                ((di3) ni3Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(wi3Var.f, 0, intent, A));
            }
        }
        ad adVar = this.p;
        if (adVar != null) {
            wi3Var.f.unregisterReceiver(adVar);
        }
        bd bdVar = this.n;
        if (bdVar != null && !bdVar.f.getAndSet(true)) {
            bdVar.c.execute(new zc(bdVar, (byte) 0));
        }
        di3 di3Var = (di3) ni3Var.b;
        MediaSession mediaSession = di3Var.a;
        di3Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                ak7.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        di3Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.f.d).clear();
    }

    public final void N() {
        bd bdVar;
        int i;
        sj2 sj2Var = this.x;
        mr5 mr5Var = this.y;
        vx4 vx4Var = this.z;
        String str = gw0.h;
        pj2 pj2Var = new pj2(4);
        for (int i2 = 0; i2 < sj2Var.size(); i2++) {
            gw0 gw0Var = (gw0) sj2Var.get(i2);
            lr5 lr5Var = gw0Var.a;
            if ((lr5Var == null || !mr5Var.a.contains(lr5Var)) && ((i = gw0Var.b) == -1 || !vx4Var.a(i))) {
                if (gw0Var.f) {
                    gw0Var = new gw0(gw0Var.a, gw0Var.b, gw0Var.c, new Bundle(gw0Var.d), false, gw0Var.e, gw0Var.g);
                }
                pj2Var.c(gw0Var);
            } else {
                pj2Var.c(gw0Var);
            }
        }
        this.w = gw0.f(pj2Var.f());
        boolean z = this.m;
        Bundle bundle = this.v;
        if (!z || ((bdVar = this.n) != null && bdVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !gw0.b(2, this.w));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !gw0.b(3, this.w));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.w.isEmpty() || gw0.b(2, this.w)) ? false : true);
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        }
    }

    public final void O() {
        Bundle bundle = this.v;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        N();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((di3) this.o.b).a.setExtras(bundle);
    }

    public final void P(ky4 ky4Var) {
        L(new ij3(this, ky4Var, (byte) 1));
    }

    @Override // yh3
    public final void b(hd3 hd3Var) {
        if (hd3Var != null) {
            F(20, new bj3(this, hd3Var, -1), ((di3) this.o.b).c(), false);
        }
    }

    @Override // yh3
    public final void c(hd3 hd3Var, int i) {
        if (hd3Var != null) {
            if (i == -1 || i >= 0) {
                F(20, new bj3(this, hd3Var, i), ((di3) this.o.b).c(), false);
            }
        }
    }

    @Override // yh3
    public final void d(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final lr5 lr5Var = new lr5(str, Bundle.EMPTY);
            G(lr5Var, 0, new oj3(lr5Var, bundle, resultReceiver) { // from class: dj3
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // oj3
                public final void a(rh3 rh3Var) {
                    wi3 wi3Var = pj3.this.i;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    hj2 m = wi3Var.m(rh3Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.a(new s23((Object) m, (Object) resultReceiver2, (byte) 18), uj1.a);
                    }
                }
            }, ((di3) this.o.b).c());
            return;
        }
        tr5 tr5Var = this.i.j;
        tr5Var.getClass();
        Bundle bundle2 = new Bundle();
        ur5 ur5Var = tr5Var.a;
        bundle2.putInt(tr5.b, 0);
        String str2 = tr5.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(ur5.f, ur5Var.a);
        bundle3.putInt(ur5.g, 0);
        bundle3.putInt(ur5.h, 1011001300);
        bundle3.putString(ur5.i, ur5Var.b);
        bundle3.putString(ur5.j, "");
        bundle3.putBinder(ur5.l, ur5Var.c);
        bundle3.putParcelable(ur5.k, null);
        bundle3.putBundle(ur5.m, ur5Var.d);
        bundle3.putInt(ur5.n, 10);
        MediaSession.Token token = ur5Var.e;
        if (token != null) {
            bundle3.putParcelable(ur5.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // yh3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(String str, Bundle bundle) {
        boolean z;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        lr5 lr5Var = new lr5(str, bundle);
        boolean i = gw0.i(str);
        ni3 ni3Var = this.o;
        Object[] objArr = 0;
        if (!i) {
            G(lr5Var, 0, new aj3(this, lr5Var, bundle), ((di3) ni3Var.b).c());
            return;
        }
        try {
            gw0 c = gw0.c(lr5Var);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                ak7.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            lr5 lr5Var2 = c.a;
            if (lr5Var2 != null) {
                wy8.p(lr5Var2.a == 40010);
                obj.getClass();
                G(null, 40010, new aj3(this, (f85) obj), ((di3) ni3Var.b).c());
                return;
            }
            wi3 wi3Var = this.i;
            wi3Var.t();
            ky4 ky4Var = wi3Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!ky4Var.k()) {
                    z = true;
                }
                if (!z) {
                    F(1, new aj3(this, (byte) 6), ((di3) ni3Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    F(i2, new fj3(this, c, objArr == true ? 1 : 0), ((di3) ni3Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    J((zd3) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            ak7.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(lr5Var.b), e);
        }
    }

    @Override // yh3
    public final void f() {
        F(12, new aj3(this, (byte) 5), ((di3) this.o.b).c(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    @Override // yh3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Intent intent) {
        boolean z;
        qj3 c = ((di3) this.o.b).c();
        c.getClass();
        rh3 rh3Var = new rh3(c, 0, 0, false, null, Bundle.EMPTY);
        wi3 wi3Var = this.i;
        pj3 pj3Var = wi3Var.h;
        Context context = wi3Var.f;
        si3 si3Var = wi3Var.d;
        KeyEvent a = j98.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            wi3Var.t();
            wi3Var.e.getClass();
            if (a.getAction() != 0) {
                int keyCode = a.getKeyCode();
                if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                    switch (keyCode) {
                    }
                    return true;
                }
                return true;
            }
            int keyCode2 = a.getKeyCode();
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
            mc3 mc3Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                mc3 mc3Var2 = si3Var.a;
                if (mc3Var2 != null) {
                    si3Var.removeCallbacks(mc3Var2);
                    mc3 mc3Var3 = si3Var.a;
                    si3Var.a = null;
                    mc3Var = mc3Var3;
                }
                if (mc3Var != null) {
                    et6.X(si3Var, mc3Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                mc3 mc3Var4 = si3Var.a;
                if (mc3Var4 != null) {
                    si3Var.removeCallbacks(mc3Var4);
                    mc3 mc3Var5 = si3Var.a;
                    si3Var.a = null;
                    mc3Var = mc3Var5;
                }
                if (mc3Var != null) {
                    et6.X(si3Var, mc3Var);
                }
            } else {
                mc3 mc3Var6 = si3Var.a;
                if (mc3Var6 == null) {
                    mc3 mc3Var7 = new mc3((Object) si3Var, (Object) rh3Var, (Object) a, (byte) 4);
                    si3Var.a = mc3Var7;
                    si3Var.postDelayed(mc3Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (mc3Var6 != null) {
                    si3Var.removeCallbacks(mc3Var6);
                    si3Var.a = null;
                }
                z = true;
                if (!wi3Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || wi3Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    pj3Var.y();
                    return true;
                }
            }
            z = false;
            if (!wi3Var.x) {
            }
        }
        return false;
    }

    @Override // yh3
    public final void h() {
        F(1, new aj3(this, (byte) 12), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void i() {
        F(1, new aj3(this, (byte) 6), ((di3) this.o.b).c(), false);
    }

    @Override // yh3
    public final void j(String str, Bundle bundle) {
        J(D(str, null, null, bundle), true, true);
    }

    @Override // yh3
    public final void k(String str, Bundle bundle) {
        J(D(null, null, str, bundle), true, true);
    }

    @Override // yh3
    public final void l(Uri uri, Bundle bundle) {
        J(D(null, uri, null, bundle), true, true);
    }

    @Override // yh3
    public final void m() {
        F(2, new aj3(this, (byte) 7), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void n(String str, Bundle bundle) {
        J(D(str, null, null, bundle), true, false);
    }

    @Override // yh3
    public final void o(String str, Bundle bundle) {
        J(D(null, null, str, bundle), true, false);
    }

    @Override // yh3
    public final void p(Uri uri, Bundle bundle) {
        J(D(null, uri, null, bundle), true, false);
    }

    @Override // yh3
    public final void q(hd3 hd3Var) {
        if (hd3Var == null) {
            return;
        }
        F(20, new fj3(this, hd3Var, (byte) 1), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void r() {
        F(11, new aj3(this, (byte) 4), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void s(long j) {
        F(5, new zi3(this, j, (byte) 1), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void t(final float f) {
        if (f <= 0.0f) {
            return;
        }
        F(13, new oj3() { // from class: jj3
            @Override // oj3
            public final void a(rh3 rh3Var) {
                wi3 wi3Var = pj3.this.i;
                wi3Var.t();
                wi3Var.t.b(f);
            }
        }, ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void u(h85 h85Var) {
        v(h85Var);
    }

    @Override // yh3
    public final void v(h85 h85Var) {
        f85 c = yt2.c(h85Var);
        if (c != null) {
            G(null, 40010, new aj3(this, c), ((di3) this.o.b).c());
            return;
        }
        ak7.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + h85Var);
    }

    @Override // yh3
    public final void w(int i) {
        F(15, new cj3(this, i, (byte) 0), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void x(int i) {
        F(14, new cj3(this, i, (byte) 1), ((di3) this.o.b).c(), true);
    }

    @Override // yh3
    public final void y() {
        wi3 wi3Var = this.i;
        wi3Var.t();
        boolean f0 = wi3Var.t.f0(9);
        ni3 ni3Var = this.o;
        if (f0) {
            F(9, new aj3(this, (byte) 10), ((di3) ni3Var.b).c(), true);
        } else {
            F(8, new aj3(this, (byte) 11), ((di3) ni3Var.b).c(), true);
        }
    }

    @Override // yh3
    public final void z() {
        wi3 wi3Var = this.i;
        wi3Var.t();
        boolean f0 = wi3Var.t.f0(7);
        ni3 ni3Var = this.o;
        if (f0) {
            F(7, new aj3(this, (byte) 2), ((di3) ni3Var.b).c(), true);
        } else {
            F(6, new aj3(this, (byte) 3), ((di3) ni3Var.b).c(), true);
        }
    }
}

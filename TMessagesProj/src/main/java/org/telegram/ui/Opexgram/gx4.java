package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;

public class gx4 extends vg3 implements jh3 {
    public static final ArrayList E;
    public static final ArrayList F;
    public final a82 n;
    public final MediaRouter p;
    public final ih3 r;
    public final MediaRouter.VolumeCallback s;
    public final MediaRouter.RouteCategory t;
    public int v;
    public boolean w;
    public boolean x;
    public final ArrayList y;
    public final ArrayList z;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        E = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        F = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public gx4(Context context, a82 a82Var) {
        super(context, new vg5((Object) new ComponentName("android", gx4.class.getName()), (byte) 26));
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.n = a82Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.p = mediaRouter;
        this.r = new ih3(this);
        this.s = lh3.a(this);
        this.t = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689663), false);
        B();
    }

    @Override
    public final Object i(mm1 mm1Var, Context context) {
        throw new AbstractMethodError();
    }

    @Override
    public final void j() {
        throw new AbstractMethodError();
    }

    public static fx4 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof fx4) {
            return (fx4) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.x;
        ih3 ih3Var = this.r;
        MediaRouter mediaRouter = this.p;
        if (z) {
            mediaRouter.removeCallback(ih3Var);
        }
        this.x = true;
        mediaRouter.addCallback(this.v, ih3Var, (this.w ? 1 : 0) | 2);
    }

    public final void B() {
        A();
        MediaRouter mediaRouter = this.p;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z |= n((MediaRouter.RouteInfo) obj);
        }
        if (z) {
            y();
        }
    }

    public void C(fx4 fx4Var) {
        MediaRouter.UserRouteInfo userRouteInfo = fx4Var.b;
        ch3 ch3Var = fx4Var.a;
        userRouteInfo.setName(ch3Var.d);
        userRouteInfo.setPlaybackType(ch3Var.l);
        userRouteInfo.setPlaybackStream(ch3Var.m);
        userRouteInfo.setVolume(ch3Var.p);
        userRouteInfo.setVolumeMax(ch3Var.q);
        userRouteInfo.setVolumeHandling((!ch3Var.e() || eh3.g()) ? ch3Var.o : 0);
        userRouteInfo.setDescription(ch3Var.e);
    }

    @Override // jh3
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        fx4 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // jh3
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        fx4 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // vg3
    public final ug3 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new dx4(((ex4) this.y.get(p)).a);
        }
        return null;
    }

    @Override // vg3
    public final void f(zf3 zf3Var) {
        boolean z;
        int i = 0;
        if (zf3Var != null) {
            zf3Var.a();
            ArrayList c = zf3Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | 8388608;
                i++;
            }
            z = zf3Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.v == i && this.w == z) {
            return;
        }
        this.v = i;
        this.w = z;
        B();
    }

    public final boolean n(MediaRouter.RouteInfo routeInfo) {
        String format;
        String str;
        if (s(routeInfo) != null || o(routeInfo) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo r = r();
        Context context = this.a;
        if (r == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        if (p(format) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str = format + "_" + i;
                if (p(str) < 0) {
                    break;
                }
                i++;
            }
            format = str;
        }
        ex4 ex4Var = new ex4(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        wf3 wf3Var = new wf3(format, name2 != null ? name2.toString() : "");
        u(ex4Var, wf3Var);
        ex4Var.c = wf3Var.b();
        this.y.add(ex4Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ex4) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ex4) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(ch3 ch3Var) {
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((fx4) arrayList.get(i)).a == ch3Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.p.getDefaultRoute();
    }

    public boolean t(ex4 ex4Var) {
        return ex4Var.a.isConnecting();
    }

    public void u(ex4 ex4Var, wf3 wf3Var) {
        MediaRouter.RouteInfo routeInfo = ex4Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            wf3Var.a(E);
        }
        if ((supportedTypes & 2) != 0) {
            wf3Var.a(F);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = wf3Var.a;
        Bundle bundle2 = wf3Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & 8388608) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(ex4Var)) {
            bundle2.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle2.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle2.putString("status", description.toString());
        }
    }

    public final void v(ch3 ch3Var) {
        vg3 c = ch3Var.c();
        MediaRouter mediaRouter = this.p;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((ex4) this.y.get(o)).b.equals(ch3Var.b)) {
                return;
            }
            ch3Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.t);
        fx4 fx4Var = new fx4(ch3Var, createUserRoute);
        createUserRoute.setTag(fx4Var);
        createUserRoute.setVolumeCallback(this.s);
        C(fx4Var);
        this.z.add(fx4Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(ch3 ch3Var) {
        int q;
        if (ch3Var.c() == this || (q = q(ch3Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((fx4) this.z.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.p.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(ch3 ch3Var) {
        if (ch3Var.g()) {
            if (ch3Var.c() != this) {
                int q = q(ch3Var);
                if (q >= 0) {
                    z(((fx4) this.z.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(ch3Var.b);
            if (p >= 0) {
                z(((ex4) this.y.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            xf3 xf3Var = ((ex4) arrayList2.get(i)).c;
            if (xf3Var == null) {
                bq2.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(xf3Var)) {
                    bq2.j("route descriptor already added");
                    return;
                }
                arrayList.add(xf3Var);
            }
        }
        g(new q02(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.p.selectRoute(8388611, routeInfo);
    }
}

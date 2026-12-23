package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2.RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class ef3 extends vg3 {
    public final MediaRouter2 n;
    public final zd7 p;
    public final ArrayMap r;
    public final MediaRouter2.RouteCallback s;
    public final df3 t;
    public final ze3 v;
    public final ip w;
    public ArrayList x;
    public final ArrayMap y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public ef3(Context context, zd7 zd7Var) {
        super(context, null);
        this.r = new ArrayMap();
        this.t = new df3(this);
        this.v = new ze3(this);
        this.x = new ArrayList();
        this.y = new ArrayMap();
        this.n = MediaRouter2.getInstance(context);
        this.p = zd7Var;
        this.w = new ip(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.s = new cf3(this, (byte) 1);
        } else {
            this.s = new cf3(this, (byte) 0);
        }
    }

    @Override
    public final Object i(mm1 mm1Var, Context context) {
        throw new AbstractMethodError();
    }

    @Override
    public final void j() {
        throw new AbstractMethodError();
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(ug3 ug3Var) {
        MediaRouter2.RoutingController routingController;
        if ((ug3Var instanceof af3) && (routingController = ((af3) ug3Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // vg3
    public final tg3 c(String str) {
        Iterator it = this.r.entrySet().iterator();
        while (it.hasNext()) {
            af3 af3Var = (af3) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, af3Var.f)) {
                return af3Var;
            }
        }
        return null;
    }

    @Override // vg3
    public final ug3 d(String str) {
        return new bf3((String) this.y.get(str), null);
    }

    @Override // vg3
    public final ug3 e(String str, String str2) {
        String str3 = (String) this.y.get(str);
        ArrayMap<?, af3> controllers = this.r;
        for (af3 af3Var : controllers.values()) {
            if (TextUtils.equals(str2, af3Var.p())) {
                return new bf3(str3, af3Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new bf3(str3, null);
    }

    @Override // vg3
    public final void f(zf3 zf3Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = eh3.c == null ? 0 : eh3.c().B;
        MediaRouter2.RouteCallback mediaRouter2$RouteCallback = this.s;
        ze3 ze3Var = this.v;
        df3 df3Var = this.t;
        if (i <= 0) {
            this.n.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.n.unregisterTransferCallback(df3Var);
            this.n.unregisterControllerCallback(ze3Var);
            return;
        }
        hh3 hh3Var = eh3.c().u;
        boolean z = hh3Var == null ? false : hh3Var.d;
        if (zf3Var == null) {
            zf3Var = new zf3(wg3.c, false);
        }
        zf3Var.a();
        ArrayList c = zf3Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        w72 w72Var = new w72((byte) 21);
        w72Var.M(c);
        wg3 N = w72Var.N();
        boolean b = zf3Var.b();
        if (N == null) {
            bq2.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", N.a);
        bundle.putBoolean("activeScan", b);
        MediaRouter2 mediaRouter2 = this.n;
        N.a();
        if (N.b.contains(null)) {
            yd1.c();
            build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle.getBoolean("activeScan");
            ArrayList arrayList = new ArrayList();
            ArrayList c2 = N.c();
            int size = c2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = c2.get(i2);
                i2++;
                str = (String) obj;
                str.getClass();
                switch (str) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str = "android.media.route.feature.LIVE_VIDEO";
                        break;
                }
                arrayList.add(str);
            }
            build = new RouteDiscoveryPreference.Builder(arrayList, z2).build();
        }
        ip ipVar = this.w;
        mediaRouter2.registerRouteCallback(ipVar, mediaRouter2$RouteCallback, build);
        this.n.registerTransferCallback(ipVar, df3Var);
        this.n.registerControllerCallback(ipVar, ze3Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MediaRoute2Info c = wb3.c(obj);
            if (TextUtils.equals(c.getId(), str)) {
                return c;
            }
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.n.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info c = wb3.c(it.next());
            if (c != null && !arraySet.contains(c) && !c.isSystemRoute()) {
                arraySet.add(c);
                arrayList.add(c);
            }
        }
        if (arrayList.equals(this.x)) {
            return;
        }
        this.x = arrayList;
        ArrayMap arrayMap = this.y;
        arrayMap.clear();
        ArrayList arrayList2 = this.x;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info c2 = wb3.c(obj);
            Bundle extras = c2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + c2);
            } else {
                arrayMap.put(c2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.x;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info c3 = wb3.c(obj2);
            xf3 x = vu5.x(c3);
            if (c3 != null) {
                arrayList3.add(x);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                xf3 xf3Var = (xf3) obj3;
                if (xf3Var == null) {
                    bq2.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(xf3Var)) {
                        bq2.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(xf3Var);
                }
            }
        }
        g(new q02(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        wf3 wf3Var;
        af3 af3Var = (af3) this.r.get(routingController);
        if (af3Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = vu5.h(selectedRoutes);
        int i = 0;
        xf3 x = vu5.x(wb3.c(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689659);
        xf3 xf3Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    xf3Var = new xf3(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (xf3Var == null) {
            wf3Var = new wf3(routingController.getId(), string);
            Bundle bundle2 = wf3Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            wf3Var = new wf3(xf3Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = wf3Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        wf3Var.c.clear();
        wf3Var.a(x.b());
        ArrayList arrayList = wf3Var.b;
        arrayList.clear();
        if (!h.isEmpty()) {
            int size = h.size();
            while (i < size) {
                Object obj = h.get(i);
                i++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    bq2.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        xf3 b = wf3Var.b();
        ArrayList h2 = vu5.h(routingController.getSelectableRoutes());
        ArrayList h3 = vu5.h(routingController.getDeselectableRoutes());
        q02 q02Var = (q02) this.l;
        if (q02Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<xf3> list = q02Var.b;
        if (!list.isEmpty()) {
            for (xf3 xf3Var2 : list) {
                String d = xf3Var2.d();
                arrayList2.add(new sg3(xf3Var2, h.contains(d) ? 3 : 1, h3.contains(d), h2.contains(d), true));
            }
        }
        af3Var.o = b;
        af3Var.l(b, arrayList2);
    }

    public final void s(String str) {
        MediaRoute2Info o = o(str);
        if (o != null) {
            this.n.transferTo(o);
            return;
        }
        Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
    }
}

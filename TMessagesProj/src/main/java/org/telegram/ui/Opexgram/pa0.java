package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collections;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.chromecast.ChromecastOptionsProvider;
import org.telegram.tgnet.ConnectionsManager;

public final class pa0 {
    public static final y03 l = new y03("CastContext", null);
    public static final Object m = new Object();
    public static volatile pa0 n;
    public final Context a;
    public final bh7 b;
    public final or5 c;
    public final nf7 d;
    public final ra0 e;
    public final wt1 f;
    public final dg7 g;
    public final gk7 h;
    public final List i;
    public final kn7 j;
    public final tg7 k;

    public pa0(Context context, ra0 ra0Var, List list, bm7 bm7Var, wt1 wt1Var) throws ew3 {
        gi7 gi7Var;
        ck7 ck7Var;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ra0Var;
        this.f = wt1Var;
        this.i = list;
        this.h = new gk7(context);
        this.j = bm7Var.e;
        if (TextUtils.isEmpty(ra0Var.a)) {
            this.k = null;
        } else {
            this.k = new tg7(context, ra0Var, bm7Var);
        }
        HashMap hashMap = new HashMap();
        tg7 tg7Var = this.k;
        if (tg7Var != null) {
            hashMap.put(tg7Var.b, tg7Var.c);
        }
        byte b = 1;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                tg7 tg7Var2 = (tg7) it.next();
                vy8.i(tg7Var2, "Additional SessionProvider must not be null.");
                String str = tg7Var2.b;
                vy8.g(str, "Category for SessionProvider must not be null or empty string.");
                vy8.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, tg7Var2.c);
            }
        }
        ra0Var.x = new h69(1);
        try {
            bh7 a = hg7.a(context, ra0Var, bm7Var, hashMap);
            this.b = a;
            try {
                rg7 rg7Var = (rg7) a;
                Parcel r = CastSdkAdapter.query(rg7Var, rg7Var.p(), 6);
                IBinder readStrongBinder = r.readStrongBinder();
                if (readStrongBinder == null) {
                    gi7Var = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    gi7Var = queryLocalInterface instanceof gi7 ? (gi7) queryLocalInterface : new gi7(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                }
                r.recycle();
                this.d = new nf7(gi7Var);
                try {
                    rg7 rg7Var2 = (rg7) a;
                    Parcel r2 = CastSdkAdapter.query(rg7Var2, rg7Var2.p(), 5);
                    IBinder readStrongBinder2 = r2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        ck7Var = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        ck7Var = queryLocalInterface2 instanceof ck7 ? (ck7) queryLocalInterface2 : new ck7(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                    }
                    r2.recycle();
                    or5 or5Var = new or5(ck7Var, context);
                    this.c = or5Var;
                    vy8.g("PrecacheManager", "The log tag cannot be null or empty.");
                    kn7 kn7Var = this.j;
                    if (kn7Var != null) {
                        kn7Var.f = or5Var;
                        kn7Var.c.post(new vm7(kn7Var, b));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    gy7 gy7Var = new gy7(context, newFixedThreadPool instanceof jm9 ? (jm9) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new zm9((ScheduledExecutorService) newFixedThreadPool) : new jm9(newFixedThreadPool));
                    vy8.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = gy7Var.c;
                    gy7.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!gy7Var.f && connectivityManager != null && fi.b(gy7Var.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            gy7Var.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), gy7Var.b);
                        gy7Var.f = true;
                    }
                    dg7 dg7Var = new dg7();
                    this.g = dg7Var;
                    try {
                        rg7 rg7Var3 = (rg7) a;
                        Parcel p = rg7Var3.p();
                        wp7.d(p, dg7Var);
                        CastSdkAdapter.call(rg7Var3, p, 3);
                        dg7Var.b.add(this.h.a);
                        if (!Collections.unmodifiableList(ra0Var.s).isEmpty()) {
                            y03 y03Var = l;
                            Log.i(y03Var.a, y03Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(Collections.unmodifiableList(this.e.s))), new Object[0]));
                            gk7 gk7Var = this.h;
                            List unmodifiableList = Collections.unmodifiableList(this.e.s);
                            gk7Var.getClass();
                            gk7.f.b(nv1.j(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(k79.a((String) it2.next()));
                            }
                            gk7.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(gk7Var.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (gk7Var.c) {
                                for (String str2 : linkedHashSet) {
                                    xj7 xj7Var = (xj7) gk7Var.c.get(k79.a(str2));
                                    if (xj7Var != null) {
                                        hashMap2.put(str2, xj7Var);
                                    }
                                }
                                gk7Var.c.clear();
                                gk7Var.c.putAll(hashMap2);
                            }
                            gk7.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(gk7Var.c.keySet())), new Object[0]);
                            synchronized (gk7Var.d) {
                                gk7Var.d.clear();
                                gk7Var.d.addAll(linkedHashSet);
                            }
                            gk7Var.m();
                        }
                        wt1Var.j(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new j95(this, (byte) 17));
                        rd6 b2 = sd6.b();
                        b2.a = new vn5(wt1Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        b2.c = new nt1[]{qn7.d};
                        b2.b = false;
                        b2.d = (char) 8427;
                        wt1Var.e(0, b2.a()).addOnSuccessListener(new do9());
                    } catch (RemoteException e) {
                        cn1.g("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    cn1.g("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                cn1.g("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            cn1.g("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static pa0 c(Context context) {
        vy8.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ra0 castOptions = CastSdkAdapter.options(d.getCastOptions(applicationContext));
                    wt1 wt1Var = new wt1(applicationContext, wt1.u, te.g, h82.c);
                    try {
                        n = new pa0(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new bm7(applicationContext, eh3.d(applicationContext), castOptions, wt1Var), wt1Var);
                    } catch (ew3 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            vx a = e87.a(context);
            Bundle bundle = a.a.getPackageManager().getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck).metaData;
            if (bundle == null) {
                l.c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (ChromecastOptionsProvider) Class.forName(string).asSubclass(ChromecastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            cn1.g("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final wg3 a() {
        vy8.e("Must be called from the main thread.");
        try {
            rg7 rg7Var = (rg7) this.b;
            Parcel r = CastSdkAdapter.query(rg7Var, rg7Var.p(), 1);
            Bundle bundle = (Bundle) wp7.a(r, Bundle.CREATOR);
            r.recycle();
            return wg3.b(bundle);
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", bh7.class.getSimpleName());
            return null;
        }
    }

    public final or5 b() {
        vy8.e("Must be called from the main thread.");
        return this.c;
    }
}

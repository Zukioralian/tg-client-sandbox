package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class gk7 extends xg3 {
    public static final y03 f = new y03("MRDiscoveryCallback", null);
    public final by5 e;
    public final Map c = Collections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = Collections.synchronizedSet(new LinkedHashSet());
    public final dk7 a = new dk7(this);

    public gk7(Context context) {
        this.e = new by5(context, (byte) 17);
    }

    @Override // xg3
    public final void d(ch3 ch3Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(ch3Var, true);
    }

    @Override // xg3
    public final void e(ch3 ch3Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(ch3Var, true);
    }

    @Override // xg3
    public final void f(ch3 ch3Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(ch3Var, false);
    }

    public final void m() {
        y03 y03Var = f;
        y03Var.b(nv1.j(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        y03Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ya5(Looper.getMainLooper(), (byte) 3).post(new kj7(this, (byte) 1));
        }
    }

    public final void n() {
        by5 by5Var = this.e;
        eh3 eh3Var = (eh3) by5Var.c;
        if (eh3Var == null) {
            eh3Var = eh3.d((Context) by5Var.b);
            by5Var.c = eh3Var;
        }
        eh3Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = wx7.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                wg3 wg3Var = new wg3(bundle, arrayList);
                if (((xj7) this.c.get(str)) == null) {
                    this.c.put(str, new xj7(wg3Var));
                }
                f.b("Adding mediaRouter callback for control category " + wx7.a(str), new Object[0]);
                by5 by5Var2 = this.e;
                eh3 eh3Var2 = (eh3) by5Var2.c;
                if (eh3Var2 == null) {
                    eh3Var2 = eh3.d((Context) by5Var2.b);
                    by5Var2.c = eh3Var2;
                }
                eh3Var2.a(wg3Var, this, 4);
            }
        }
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(ch3 ch3Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        y03 y03Var = f;
        y03Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), ch3Var);
        synchronized (this.c) {
            y03Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : ((Map<?, ?>) this.c).entrySet()) {
                String str = (String) entry.getKey();
                xj7 xj7Var = (xj7) entry.getValue();
                if (ch3Var.h(xj7Var.b)) {
                    y03 y03Var2 = f;
                    if (z) {
                        y03Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = xj7Var.a.add(ch3Var);
                        if (!remove) {
                            Log.w(y03Var2.a, y03Var2.d("Route " + String.valueOf(ch3Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        y03Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = xj7Var.a.remove(ch3Var);
                        if (!remove) {
                            Log.w(y03Var2.a, y03Var2.d("Route " + String.valueOf(ch3Var) + " already removed from appId " + str, new Object[0]));
                        }
                    }
                    z2 = remove;
                }
            }
        }
        if (z2) {
            f.b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                HashMap hashMap = new HashMap();
                synchronized (this.c) {
                    try {
                        for (Object key : this.c.keySet()) {
                            String str2 = (String) key;
                            xj7 xj7Var2 = (xj7) this.c.get(k79.a(str2));
                            if (xj7Var2 == null) {
                                int i = ke8.n;
                                z3 = zg8.x;
                            } else {
                                LinkedHashSet linkedHashSet = xj7Var2.a;
                                int i2 = ke8.n;
                                Object[] array = linkedHashSet.toArray();
                                z3 = ke8.z(array.length, array);
                            }
                            if (!z3.isEmpty()) {
                                hashMap.put(str2, z3);
                            }
                        }
                    } finally {
                    }
                }
                ug7.a(hashMap.entrySet());
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
        }
    }
}

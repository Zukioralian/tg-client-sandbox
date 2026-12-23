package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;

public final class ej7 extends xg3 {
    public static final y03 b = new y03("MediaRouterCallback", null);
    public final ai7 a;

    public ej7(ai7 ai7Var) {
        vy8.h(ai7Var);
        this.a = ai7Var;
    }

    @Override // xg3
    public final void d(ch3 ch3Var) {
        try {
            ai7 ai7Var = this.a;
            String str = ch3Var.c;
            Bundle bundle = ch3Var.s;
            Parcel p = ai7Var.p();
            p.writeString(str);
            wp7.c(p, bundle);
            CastSdkAdapter.call(ai7Var, p, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", ai7.class.getSimpleName());
        }
    }

    @Override // xg3
    public final void e(ch3 ch3Var) {
        try {
            ai7 ai7Var = this.a;
            String str = ch3Var.c;
            Bundle bundle = ch3Var.s;
            Parcel p = ai7Var.p();
            p.writeString(str);
            wp7.c(p, bundle);
            CastSdkAdapter.call(ai7Var, p, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", ai7.class.getSimpleName());
        }
    }

    @Override // xg3
    public final void f(ch3 ch3Var) {
        try {
            ai7 ai7Var = this.a;
            String str = ch3Var.c;
            Bundle bundle = ch3Var.s;
            Parcel p = ai7Var.p();
            p.writeString(str);
            wp7.c(p, bundle);
            CastSdkAdapter.call(ai7Var, p, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", ai7.class.getSimpleName());
        }
    }

    @Override // xg3
    public final void h(eh3 eh3Var, ch3 ch3Var, int i) {
        ai7 proxy = this.a;
        String routeId = ch3Var.c;
        y03 logger = b;
        Log.i(logger.a, logger.d("onRouteSelected with reason = %d, routeId = %s", Integer.valueOf(i), routeId));
        if (ch3Var.l != 1) {
            return;
        }
        try {
            String selectedId = routeId;
            CastDevice group;
            if (routeId != null && routeId.endsWith("-groupRoute") && (group = CastDevice.getFromBundle(ch3Var.s)) != null) {
                String deviceId = group.getDeviceId();
                if (deviceId.startsWith("__cast_nearby__")) {
                    deviceId = deviceId.substring(16);
                }
                eh3.b();
                ArrayList routes = eh3.c().j;
                int size = routes.size();
                for (int index = 0; index < size; index++) {
                    ch3 route = (ch3) routes.get(index);
                    String candidateId = route.c;
                    CastDevice candidate;
                    if (candidateId != null && !candidateId.endsWith("-groupRoute") && (candidate = CastDevice.getFromBundle(route.s)) != null) {
                        String candidateDeviceId = candidate.getDeviceId();
                        if (candidateDeviceId.startsWith("__cast_nearby__")) {
                            candidateDeviceId = candidateDeviceId.substring(16);
                        }
                        if (TextUtils.equals(candidateDeviceId, deviceId)) {
                            logger.b("routeId is changed from %s to %s", routeId, candidateId);
                            selectedId = candidateId;
                            break;
                        }
                    }
                }
            }
            Parcel reply = CastSdkAdapter.query(proxy, proxy.p(), 7);
            int version = reply.readInt();
            reply.recycle();
            Parcel data = proxy.p();
            data.writeString(selectedId);
            if (version >= 220400000) {
                data.writeString(routeId);
            }
            wp7.c(data, ch3Var.s);
            CastSdkAdapter.call(proxy, data, version >= 220400000 ? 8 : 4);
        } catch (RemoteException failure) {
            logger.a(failure, "Unable to call %s on %s.", "onRouteSelected", ai7.class.getSimpleName());
        }
    }

    @Override // xg3
    public final void j(eh3 eh3Var, ch3 ch3Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = ch3Var.c;
        y03 y03Var = b;
        Log.i(y03Var.a, y03Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (ch3Var.l != 1) {
            y03Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            ai7 ai7Var = this.a;
            Bundle bundle = ch3Var.s;
            Parcel p = ai7Var.p();
            p.writeString(str);
            wp7.c(p, bundle);
            p.writeInt(i);
            CastSdkAdapter.call(ai7Var, p, 6);
        } catch (RemoteException e) {
            y03Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", ai7.class.getSimpleName());
        }
    }
}

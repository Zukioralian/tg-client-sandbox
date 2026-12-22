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
            ai7Var.t(p, 1);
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
            ai7Var.t(p, 2);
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
            ai7Var.t(p, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", ai7.class.getSimpleName());
        }
    }

    @Override // xg3
    public final void h(eh3 eh3Var, ch3 ch3Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        ai7 ai7Var = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = ch3Var.c;
        y03 y03Var = b;
        Log.i(y03Var.a, y03Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (ch3Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(ch3Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    eh3.b();
                    ArrayList arrayList = eh3.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ch3 ch3Var2 = (ch3) obj;
                        str = ch3Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(ch3Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                y03Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                y03Var.a(e, "Unable to call %s on %s.", "onRouteSelected", ai7.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel r = ai7Var.r(ai7Var.p(), 7);
        int readInt = r.readInt();
        r.recycle();
        Bundle bundle = ch3Var.s;
        if (readInt < 220400000) {
            Parcel p = ai7Var.p();
            p.writeString(str);
            wp7.c(p, bundle);
            ai7Var.t(p, 4);
            return;
        }
        Parcel p2 = ai7Var.p();
        p2.writeString(str);
        p2.writeString(str2);
        wp7.c(p2, bundle);
        ai7Var.t(p2, 8);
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
            ai7Var.t(p, 6);
        } catch (RemoteException e) {
            y03Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", ai7.class.getSimpleName());
        }
    }
}

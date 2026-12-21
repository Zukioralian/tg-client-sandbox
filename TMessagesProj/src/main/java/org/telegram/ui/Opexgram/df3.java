package org.telegram.ui.Opexgram;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

public final class df3 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ ef3 a;

    public df3(ef3 ef3Var) {
        this.a = ef3Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        ef3 ef3Var = this.a;
        ug3 ug3Var = (ug3) ef3Var.r.remove(routingController);
        if (ug3Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        a82 a82Var = (a82) ef3Var.p.a;
        if (ug3Var != a82Var.e) {
            int i = a82.F;
            return;
        }
        ch3 c = a82Var.c();
        if (a82Var.e() != c) {
            a82Var.j(c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        ch3 ch3Var;
        ef3 ef3Var = this.a;
        ef3Var.r.remove(routingController);
        if (routingController2 == ef3Var.n.getSystemController()) {
            a82 a82Var = (a82) ef3Var.p.a;
            ch3 c = a82Var.c();
            if (a82Var.e() != c) {
                a82Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = wb3.c(selectedRoutes.get(0)).getId();
        ef3Var.r.put(routingController2, new af3(ef3Var, routingController2, id));
        a82 a82Var2 = (a82) ef3Var.p.a;
        ArrayList arrayList = a82Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                ch3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ch3Var = (ch3) obj;
            if (ch3Var.c() == a82Var2.r && TextUtils.equals(id, ch3Var.b)) {
                break;
            }
        }
        if (ch3Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            a82Var2.j(ch3Var, 3);
        }
        ef3Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}

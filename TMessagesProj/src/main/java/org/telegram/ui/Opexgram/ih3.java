package org.telegram.ui.Opexgram;
import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

public final class ih3 extends MediaRouter.Callback {
    public final gx4 a;

    public ih3(gx4 gx4Var) {
        this.a = gx4Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        gx4 gx4Var = this.a;
        if (gx4Var.n(routeInfo)) {
            gx4Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        gx4 gx4Var = this.a;
        gx4Var.getClass();
        if (gx4.s(routeInfo) != null || (o = gx4Var.o(routeInfo)) < 0) {
            return;
        }
        ex4 ex4Var = (ex4) gx4Var.y.get(o);
        String str = ex4Var.b;
        CharSequence name = ex4Var.a.getName(gx4Var.a);
        wf3 wf3Var = new wf3(str, name != null ? name.toString() : "");
        gx4Var.u(ex4Var, wf3Var);
        ex4Var.c = wf3Var.b();
        gx4Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        gx4 gx4Var = this.a;
        int o = gx4Var.o(routeInfo);
        if (o >= 0) {
            ex4 ex4Var = (ex4) gx4Var.y.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != ex4Var.c.a.getInt("presentationDisplayId", -1)) {
                xf3 xf3Var = ex4Var.c;
                if (xf3Var == null) {
                    bq2.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(xf3Var.a);
                ArrayList c = xf3Var.c();
                ArrayList b = xf3Var.b();
                HashSet a = xf3Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                ex4Var.c = new xf3(bundle);
                gx4Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        gx4 gx4Var = this.a;
        gx4Var.getClass();
        if (gx4.s(routeInfo) != null || (o = gx4Var.o(routeInfo)) < 0) {
            return;
        }
        gx4Var.y.remove(o);
        gx4Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        ch3 a;
        gx4 gx4Var = this.a;
        if (routeInfo == gx4Var.p.getSelectedRoute(8388611)) {
            fx4 s = gx4.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = gx4Var.o(routeInfo);
            if (o >= 0) {
                ex4 ex4Var = (ex4) gx4Var.y.get(o);
                a82 a82Var = gx4Var.n;
                String str = ex4Var.b;
                a82Var.a.removeMessages(262);
                bh3 d = a82Var.d(a82Var.s);
                if (d == null || (a = d.a(str)) == null) {
                    return;
                }
                a.l();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        gx4 gx4Var = this.a;
        gx4Var.getClass();
        if (gx4.s(routeInfo) != null || (o = gx4Var.o(routeInfo)) < 0) {
            return;
        }
        ex4 ex4Var = (ex4) gx4Var.y.get(o);
        int volume = routeInfo.getVolume();
        if (volume != ex4Var.c.a.getInt("volume")) {
            xf3 xf3Var = ex4Var.c;
            if (xf3Var == null) {
                bq2.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(xf3Var.a);
            ArrayList c = xf3Var.c();
            ArrayList b = xf3Var.b();
            HashSet a = xf3Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            ex4Var.c = new xf3(bundle);
            gx4Var.y();
        }
    }
}

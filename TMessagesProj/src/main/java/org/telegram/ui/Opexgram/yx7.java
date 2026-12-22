package org.telegram.ui.Opexgram;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

public final class yx7 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ gy7 a;

    public yx7(gy7 gy7Var) {
        this.a = gy7Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.a.a(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        gy7 gy7Var = this.a;
        synchronized (gy7Var.h) {
            if (gy7Var.d == null || gy7Var.e == null) {
                return;
            }
            gy7.j.b("the network is lost", new Object[0]);
            if (gy7Var.e.remove(network)) {
                gy7Var.d.remove(network);
            }
            gy7Var.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        gy7 gy7Var = this.a;
        synchronized (gy7Var.h) {
            if (gy7Var.d == null || gy7Var.e == null) {
                return;
            }
            gy7.j.b("all networks are unavailable.", new Object[0]);
            gy7Var.d.clear();
            gy7Var.e.clear();
            gy7Var.b();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }
}

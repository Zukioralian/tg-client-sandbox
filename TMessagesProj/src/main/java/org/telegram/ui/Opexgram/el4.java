package org.telegram.ui.Opexgram;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import org.telegram.messenger.AndroidUtilities;

public final class el4 extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        AndroidUtilities.runOnUIThread(new tf4((byte) 12));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AndroidUtilities.runOnUIThread(new tf4((byte) 12));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AndroidUtilities.runOnUIThread(new tf4((byte) 12));
    }
}

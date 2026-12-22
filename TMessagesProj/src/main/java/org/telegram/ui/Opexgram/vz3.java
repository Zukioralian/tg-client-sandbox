package org.telegram.ui.Opexgram;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

public final class vz3 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final z11 a;

    public vz3(z11 z11Var) {
        this.a = z11Var;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        this.a.i(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public abstract class a89 {
    public static int a(int i, int i2) {
        if (i2 < 0) {
            gk3.d("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            i3 = Integer.highestOneBit(i2 - 1) << 1;
        }
        return i3 < 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : i3;
    }
}

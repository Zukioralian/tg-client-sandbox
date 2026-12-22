package org.telegram.ui.Opexgram;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;

public final class w14 implements NotificationCenter.NotificationCenterDelegate {
    public final int a;
    public final Utilities.Callback b;

    public w14(int i, Utilities.Callback callback) {
        this.a = i;
        this.b = callback;
    }

    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        NotificationCenter.d(this.a, this.b, i, i2, objArr);
    }
}

package org.telegram.ui.Opexgram;
import android.app.KeyguardManager;
import android.content.Context;

public abstract class lq2 {
    public static KeyguardManager a(Context context) {
        return (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public static boolean b(KeyguardManager keyguardManager) {
        return keyguardManager.isDeviceSecure();
    }
}

package org.telegram.ui.Opexgram;
import android.os.PowerManager;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;

public final /* synthetic */ class ho0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt6 b;

    public /* synthetic */ ho0(mt6 mt6Var, byte b) {
        this.a = b;
        this.b = mt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt6 mt6Var = this.b;
        switch (b) {
            case 0:
                if (mt6Var.b) {
                    mt6Var.b = false;
                    ConnectionsManager.getInstance(mt6Var.a).setAppPaused(true, false);
                    try {
                        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) mt6Var.c;
                        if (wakeLock != null && wakeLock.isHeld()) {
                            ((PowerManager.WakeLock) mt6Var.c).release();
                        }
                    } catch (Throwable th) {
                        FileLog.e("ChatExport: releasing the wake lock failed", th);
                    }
                    mt6Var.c = null;
                    break;
                }
                break;
            default:
                if (!mt6Var.b) {
                    mt6Var.b = true;
                    ConnectionsManager.getInstance(mt6Var.a).setAppPaused(false, false);
                    try {
                        PowerManager.WakeLock newWakeLock = ((PowerManager) ApplicationLoader.applicationContext.getSystemService("power")).newWakeLock(1, "telegram:chat_export");
                        mt6Var.c = newWakeLock;
                        newWakeLock.setReferenceCounted(false);
                        ((PowerManager.WakeLock) mt6Var.c).acquire();
                        break;
                    } catch (Throwable th2) {
                        FileLog.e("ChatExport: acquiring the wake lock failed", th2);
                    }
                }
                break;
        }
    }
}

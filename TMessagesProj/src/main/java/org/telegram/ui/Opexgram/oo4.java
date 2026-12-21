package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.io.File;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

public final class oo4 implements NotificationCenter.NotificationCenterDelegate {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final Utilities.Callback d;
    public final e74 e = new e74(this, (byte) 24);
    public long f;
    public boolean h;

    public oo4(int i, TLRPC.Document document, String str, Utilities.Callback callback) {
        this.a = i;
        this.b = document;
        this.c = str;
        this.d = callback;
    }

    public final void a(File file, boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        int i = this.a;
        NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
        notificationCenter.removeObserver(this, NotificationCenter.fileLoaded);
        notificationCenter.removeObserver(this, NotificationCenter.fileLoadFailed);
        notificationCenter.removeObserver(this, NotificationCenter.fileLoadProgressChanged);
        AndroidUtilities.cancelRunOnUIThread(this.e);
        if (z) {
            try {
                FileLoader.getInstance(i).cancelLoadFile(this.b);
            } catch (Throwable unused) {
            }
        }
        this.d.run(file);
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (objArr.length < 1 || !this.c.equals(objArr[0])) {
            return;
        }
        if (i == NotificationCenter.fileLoadProgressChanged) {
            this.f = SystemClock.elapsedRealtime();
        } else {
            a(i == NotificationCenter.fileLoaded ? ro4.a(this.a, this.b) : null, false);
        }
    }
}

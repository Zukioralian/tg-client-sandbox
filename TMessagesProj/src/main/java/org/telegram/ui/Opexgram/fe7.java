package org.telegram.ui.Opexgram;
import android.os.Process;

public final class fe7 extends Thread {
    public fe7(ThreadGroup group, String name) {
        super(group, name);
    }
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}

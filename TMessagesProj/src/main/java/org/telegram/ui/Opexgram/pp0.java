package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;

public final /* synthetic */ class pp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pp0(sp0 sp0Var, String str, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                try {
                    FileLoader.getInstance(sp0Var.a).cancelLoadFile(str);
                    break;
                } catch (Throwable th) {
                    FileLog.e("ChatExport: cancelling " + str + " failed", th);
                    return;
                }
            case 1:
                List m = sp0Var.m(str);
                if (m != null) {
                    Iterator it = m.iterator();
                    while (it.hasNext()) {
                        sp0Var.b((rp0) it.next(), false);
                    }
                    sp0Var.i();
                    break;
                }
                break;
            default:
                if (sp0Var.f.containsKey(str)) {
                    sp0Var.y = SystemClock.elapsedRealtime();
                    break;
                }
                break;
        }
    }
}

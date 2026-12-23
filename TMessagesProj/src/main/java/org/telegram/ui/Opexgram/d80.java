package org.telegram.ui.Opexgram;
import android.os.Trace;

public final class d80 implements Runnable {
    public static final /* synthetic */ d80 b = new d80((byte) 3);
    public final /* synthetic */ byte a;

    public d80(j95 j95Var, int i) {
        this.a = (byte) 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                try {
                    int i = vl6.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (sn1.j != null) {
                        sn1.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = vl6.a;
                    Trace.endSection();
                    throw th;
                }
            case 2:
            case 3:
            case 4:
            default:
                return;
        }
    }

    public /* synthetic */ d80(byte b2) {
        this.a = b2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final /* synthetic */ void c() {
    }

    private final void d() {
    }

    private final void e() {
    }
}

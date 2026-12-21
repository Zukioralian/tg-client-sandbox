package org.telegram.ui.Opexgram;
import org.telegram.utils.glass.GlassEngine;

public final /* synthetic */ class zg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GlassEngine b;

    public /* synthetic */ zg0(GlassEngine glassEngine, byte b) {
        this.a = b;
        this.b = glassEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        GlassEngine glassEngine = this.b;
        switch (b) {
            case 0:
                glassEngine.invalidate();
                break;
            case 1:
            default:
                glassEngine.invalidate();
                break;
        }
    }
}

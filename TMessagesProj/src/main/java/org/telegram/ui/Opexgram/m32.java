package org.telegram.ui.Opexgram;
import android.view.Choreographer;
import org.telegram.messenger.utils.FrameMetricsOverlayView;
import org.telegram.ui.Components.MapGlassSnapshot;
import org.telegram.utils.twidget.WidgetSandboxSession;
import org.webrtc.RenderSynchronizer;

public final /* synthetic */ class m32 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((FrameMetricsOverlayView) obj).opex_lambda$start$1(j);
                break;
            case 1:
                ((MapGlassSnapshot) obj).opex_lambda$new$0(j);
                break;
            case 2:
                ej4 ej4Var = (ej4) obj;
                ej4Var.z = false;
                if (!ej4Var.L) {
                    ej4Var.o();
                    break;
                }
                break;
            case 3:
                ((Runnable) obj).run();
                break;
            case 4:
                RenderSynchronizer.b((RenderSynchronizer) obj, j);
                break;
            default:
                WidgetSandboxSession.q((WidgetSandboxSession) obj, j);
                break;
        }
    }
}

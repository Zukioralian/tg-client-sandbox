package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.WidgetSandboxSession;
import org.telegram.utils.twidget.WidgetStressRunner;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

public final /* synthetic */ class kd implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        VideoFrame.I420Buffer opex_lambda$toI420$1;
        Object opex_lambda$uiRun$6;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return AndroidUtilities.f((Utilities.Callback0Return) obj);
            case 1:
                return new fo2((JsReplyProxyBoundaryInterface) obj);
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                return ((WidgetSandboxSession) obj).frame();
            default:
                opex_lambda$uiRun$6 = WidgetStressRunner.opex_lambda$uiRun$6((Runnable) obj);
                return opex_lambda$uiRun$6;
        }
    }
}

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
        VideoFrame.I420Buffer lambda$toI420$1;
        Object lambda$uiRun$6;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return AndroidUtilities.f((Utilities.Callback0Return) obj);
            case 1:
                return new fo2((JsReplyProxyBoundaryInterface) obj);
            case 2:
                lambda$toI420$1 = ((TextureBufferImpl) obj).lambda$toI420$1();
                return lambda$toI420$1;
            case 3:
                return ((WidgetSandboxSession) obj).frame();
            default:
                lambda$uiRun$6 = WidgetStressRunner.lambda$uiRun$6((Runnable) obj);
                return lambda$uiRun$6;
        }
    }
}

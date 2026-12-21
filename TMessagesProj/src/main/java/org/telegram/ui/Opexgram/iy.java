package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class iy implements BlurredBackgroundProviderBuilder.ColorProvider, lx2, vi3, m01, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ iy(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // vi3
    public final void a(qh3 qh3Var, int i) {
        qh3Var.c(i, this.b, this.c);
    }

    @Override // m01
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ky4) obj).B(this.b, this.c);
                break;
            default:
                ((ky4) obj).k0(this.b, this.c);
                break;
        }
    }

    public final Object call(long j) {
        return PeerConnectionFactory.g(this.b, this.c, j);
    }

    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return BlurredBackgroundProviderBuilder.a(this.b, this.c, resourcesProvider, z);
    }

    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((xx4) obj).E(this.b, this.c);
                break;
            default:
                ((xx4) obj).E(this.b, this.c);
                break;
        }
    }
}

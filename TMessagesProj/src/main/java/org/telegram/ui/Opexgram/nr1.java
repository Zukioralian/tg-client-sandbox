package org.telegram.ui.Opexgram;
import org.telegram.messenger.GenericProvider;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.LoginActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class nr1 implements lx2, GenericProvider, m01, NativeLifecycleLock.NativePointerCallable, s42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ nr1(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // m01
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ky4 ky4Var = (ky4) obj;
        switch (b) {
            case 3:
                ky4Var.O(z);
                break;
            case 4:
                ky4Var.h0(z);
                break;
            default:
                ky4Var.n(z);
                break;
        }
    }

    public final Bulletin c(BulletinFactory bulletinFactory) {
        return ShareAlert.r0(this.b, bulletinFactory);
    }

    public final Object call(long j) {
        throw new UnsupportedOperationException();
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        xx4 xx4Var = (xx4) obj;
        switch (b) {
            case 0:
                xx4Var.s(z);
                break;
            default:
                xx4Var.d(z);
                break;
        }
    }

    @Override // org.telegram.messenger.GenericProvider
    public final Object provide(Object obj) {
        return LoginActivity.k(this.b, (Void) obj);
    }
}

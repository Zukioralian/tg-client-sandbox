package org.telegram.ui.Opexgram;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;

public final /* synthetic */ class hp implements lx2, m01, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ hp(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    public final void accept(Object obj) {
        ((ky4) obj).seekTo(this.b);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$0;
        switch (this.a) {
            case 2:
                return MediaStream.m(this.b, j);
            case 3:
                return MediaStream.f(this.b, j);
            case 4:
                return MediaStream.k(this.b, j);
            case 5:
                lambda$setTrack$0 = RtpSender.lambda$setTrack$0(this.b, j);
                return lambda$setTrack$0;
            default:
                return TimestampAligner.b(this.b, j);
        }
    }

    public final void invoke(Object obj) {
        vo voVar;
        ab1 ab1Var = (ab1) obj;
        eb1 eb1Var = ab1Var.a;
        if (ab1Var != eb1Var.l || (voVar = eb1Var.p) == null) {
            return;
        }
        voVar.f(this.b);
    }
}

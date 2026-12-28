package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.pnv.internal.FirebasePhoneNumberVerificationRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.GenericProvider;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EmojiView;
import org.webrtc.EglThread;

public final /* synthetic */ class cn1 implements EglThread.ReleaseMonitor, s42, GenericProvider, Vector.TLDeserializer, jy0, lx2, mx2, AlertDialog.OnButtonClickListener, Continuation, FeedTelemetry.Clock {
    public final /* synthetic */ byte a;

    public /* synthetic */ cn1(xr1 xr1Var) {
        this.a = (byte) 13;
    }

    public static /* synthetic */ void e(Object obj, Object obj2) {
        throw new bb6("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void f(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void g(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void h(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // mx2
    public final void a(Object obj, ny1 ny1Var) {
        ((xx4) obj).c(new wx4(ny1Var));
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        px1 lambda$getComponents$0;
        wx1 components$lambda$0;
        switch (this.a) {
            case 8:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 11:
                ut2 ut2Var = ExecutorsRegistrar.a;
                return uq6.a;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(ir5Var);
                return lambda$getComponents$0;
            default:
                components$lambda$0 = FirebasePhoneNumberVerificationRegistrar.getComponents$lambda$0(ir5Var);
                return components$lambda$0;
        }
    }

    public final Bulletin c(BulletinFactory bulletinFactory) {
        return bulletinFactory.createCopyLinkBulletin();
    }

    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    public final void invoke(Object obj) {
        xx4 xx4Var = (xx4) obj;
        switch (this.a) {
            case 12:
                xx4Var.onPlayerError(new gr1(2, new vx0("Player release timed out."), 1003));
                break;
            default:
                xx4Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // org.telegram.messenger.FeedTelemetry.Clock
    public final long now() {
        return SystemClock.uptimeMillis();
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        alertDialog.dismiss();
    }

    public final boolean onRelease(EglThread eglThread) {
        return EglThread.b(eglThread);
    }

    @Override // org.telegram.messenger.GenericProvider
    public final Object provide(Object obj) {
        return EmojiView.u((Integer) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 16:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public /* synthetic */ cn1(byte b) {
        this.a = b;
    }
}

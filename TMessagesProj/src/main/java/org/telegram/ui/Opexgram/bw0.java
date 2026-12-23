package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Executable;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ContactsActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class bw0 implements ky0, AlertDialog.OnButtonClickListener, NativeLifecycleLock.NativeDisposer, lx2 {
    public final /* synthetic */ byte a;

    public bw0(byte a) {
        this.a = a;
    }

    public bw0(wc wcVar, int i, byte b) {
        this.a = b;
    }

    public bw0(wc wcVar, int i, int i2, boolean z) {
        this.a = (byte) 27;
    }

    public bw0(wc wcVar, Object obj, byte b) {
        this.a = b;
    }

    public bw0(wc wcVar, String str, long j, long j2) {
        this.a = (byte) 21;
    }

    public bw0(wc wcVar, boolean z) {
        this.a = (byte) 20;
    }

    public bw0(wc wcVar, boolean z, int i, byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ Class c() {
        return Executable.class;
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return MethodHandle.class;
    }

    public static /* synthetic */ void g(Object obj, String str) {
        rp2 exception = new rp2();
        exception.initCause(new IllegalStateException(str + obj));
        throw exception;
    }

    @Override // ky0
    public final List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    public final void dispose(long j) {
        org.webrtc.JniCommon.nativeReleaseRef(j);
    }

    public final void invoke(Object obj) {
        xc xcVar = (xc) obj;
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                xcVar.getClass();
                break;
            case 16:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                xcVar.getClass();
                break;
            case 20:
                xcVar.getClass();
                break;
            case 21:
                xcVar.getClass();
                break;
            case 22:
                xcVar.getClass();
                break;
            case 23:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                xcVar.getClass();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                xcVar.getClass();
                break;
            default:
                xcVar.getClass();
                break;
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        alertDialog.dismiss();
    }
}

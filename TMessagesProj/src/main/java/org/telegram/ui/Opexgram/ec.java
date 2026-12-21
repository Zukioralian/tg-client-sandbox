package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

public final /* synthetic */ class ec implements AlertDialog.OnButtonClickListener, wb5, Continuation, ContactsActivity.ContactsActivityDelegate, NativeLifecycleLock.NativePointerCallable, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ec(BaseFragment baseFragment, String str, boolean z) {
        this.a = (byte) 5;
        this.b = z;
        this.d = str;
        this.c = baseFragment;
    }

    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (e50) this.d);
        return lambda$onCarHardwareResult$0;
    }

    public final Object call(long j) {
        return RtpSender.b((RtpSender) this.c, (MediaStreamTrack) this.d, this.b, j);
    }

    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        StarGiftSheet.q2((StarGiftSheet) this.c, (TwoStepVerificationActivity) this.d, this.b, inputCheckPasswordSRP);
    }

    public final void didSelectContact(TLRPC.User user, String str, ContactsActivity contactsActivity) {
        LaunchActivity.I1((LaunchActivity) this.c, this.b, (int[]) this.d, user, str, contactsActivity);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.o0((BaseFragment) obj2, (TLRPC.User) obj, z, alertDialog, i);
                break;
            case 1:
                CallLogActivity.y((CallLogActivity) obj2, z, (boolean[]) obj, alertDialog, i);
                break;
            case 5:
                LoginActivity.m(z, (String) obj, (BaseFragment) obj2, alertDialog, i);
                break;
            default:
                PassportActivity.B((PassportActivity) obj2, (TLRPC.TL_secureRequiredType) obj, z, alertDialog, i);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (sy8.a() && ((Integer) task.getResult()).intValue() == 402) ? ni3.c((Context) this.c, (Intent) this.d, this.b).continueWith(new p7((byte) 1), new cn1((byte) 16)) : task;
    }

    public /* synthetic */ ec(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ ec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }
}

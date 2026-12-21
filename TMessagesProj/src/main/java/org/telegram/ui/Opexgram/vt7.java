package org.telegram.ui.Opexgram;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class vt7 extends o87 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt7(TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        switch (b) {
            case 1:
                this.c = taskCompletionSource;
                super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 8);
                break;
            default:
                this.c = taskCompletionSource;
                break;
        }
    }

    @Override // o87
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) eq7.a(parcel, Status.CREATOR);
                    Location location = (Location) eq7.a(parcel, Location.CREATOR);
                    eq7.b(parcel);
                    d29.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    h03 h03Var = (h03) eq7.a(parcel, h03.CREATOR);
                    eq7.b(parcel);
                    Status status2 = h03Var.a;
                    g03 g03Var = new g03();
                    g03Var.a = h03Var;
                    d29.a(status2, g03Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}

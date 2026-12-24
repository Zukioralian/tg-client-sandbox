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
        super(b == 1 ? "com.google.android.gms.location.internal.ISettingsCallbacks" : "com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        this.c = taskCompletionSource;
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

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(Status status, qq1 qq1Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void n(Status status, pk2 pk2Var) {
        throw new UnsupportedOperationException();
    }
}

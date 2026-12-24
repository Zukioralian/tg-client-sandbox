package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class mw8 extends o87 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw8(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // o87
    public final void f(Status status, qq1 qq1Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                d29.a(status, qq1Var, this.c);
                break;
        }
    }

    @Override // o87
    public final void n(Status status, pk2 pk2Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                d29.a(status, pk2Var, this.c);
                break;
        }
    }

    private final void r(Status status, qq1 qq1Var) {
    }

    private final void s(Status status, pk2 pk2Var) {
    }

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        throw new AbstractMethodError();
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        throw new AbstractMethodError();
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        throw new AbstractMethodError();
    }
}

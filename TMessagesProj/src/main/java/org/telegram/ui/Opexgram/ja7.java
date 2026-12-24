package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class ja7 extends o87 {
    public final /* synthetic */ TaskCompletionSource b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja7(TaskCompletionSource taskCompletionSource) {
        super((byte) 0, false);
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.firebase.pnv.internal.IFpnvCallbacks");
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

    @Override
    public final void f(Status status, qq1 qq1Var) {
        throw new AbstractMethodError();
    }

    @Override
    public final void n(Status status, pk2 pk2Var) {
        throw new AbstractMethodError();
    }
}

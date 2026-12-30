package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

public abstract class di2 extends o87 implements o87.CommonTransactions {
    public di2() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 1);
    }

    @Override // o87
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Status status = (Status) rb7.a(parcel, Status.CREATOR);
        rb7.d(parcel);
        r(status);
        return true;
    }

    public abstract void r(Status status);
}

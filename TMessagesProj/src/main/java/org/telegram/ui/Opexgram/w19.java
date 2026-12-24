package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import android.os.Parcel;
import java.util.Arrays;

public final class w19 extends qw8 {
    public final byte[] c;

    public w19(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // qw8
    public final byte[] r() {
        return this.c;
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

package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class rm9 extends x2 {
    public static final Parcelable.Creator<rm9> CREATOR = new up9((byte) 3);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static rm9 b(di diVar) {
        rm9 rm9Var = new rm9();
        ls lsVar = (ls) diVar.b;
        rm9Var.a = lsVar.a;
        rm9Var.b = lsVar.b;
        rm9Var.e = lsVar.c;
        rm9Var.c = 0;
        rm9Var.d = 0L;
        return rm9Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        d09.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i5);
        d09.s(parcel, r);
    }
}

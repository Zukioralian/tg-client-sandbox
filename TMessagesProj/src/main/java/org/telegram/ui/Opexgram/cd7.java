package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

public final class cd7 extends x2 {
    public static final Parcelable.Creator<cd7> CREATOR = new na7((byte) 15);
    public final int a;
    public final IBinder b;
    public final sz0 c;
    public final boolean d;
    public final boolean e;

    public cd7(int i, IBinder iBinder, sz0 sz0Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = sz0Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object ko9Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd7)) {
            return false;
        }
        cd7 cd7Var = (cd7) obj;
        if (!this.c.equals(cd7Var.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            ko9Var = null;
        } else {
            int i = z3.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            ko9Var = queryLocalInterface instanceof gh2 ? (gh2) queryLocalInterface : new ko9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = cd7Var.b;
        if (iBinder2 != null) {
            int i2 = z3.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof gh2 ? (gh2) queryLocalInterface2 : new ko9(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return rx8.a(ko9Var, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.f(parcel, 2, this.b);
        d09.k(parcel, 3, this.c, i);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.s(parcel, r);
    }
}

package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

public final class qa0 extends x2 {
    public final String a;
    public final String b;
    public final rk7 c;
    public final c34 d;
    public final boolean e;
    public final boolean f;
    public static final y03 h = new y03("CastMediaOptions", null);
    public static final Parcelable.Creator<qa0> CREATOR = new na7((byte) 28);

    public qa0(String str, String str2, IBinder iBinder, c34 c34Var, boolean z, boolean z2) {
        rk7 rk7Var;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            rk7Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            rk7Var = queryLocalInterface instanceof rk7 ? (rk7) queryLocalInterface : new rk7(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = rk7Var;
        this.d = c34Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        rk7 rk7Var = this.c;
        if (rk7Var != null) {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                Parcel r = rk7Var.r(rk7Var.p(), 2);
                xh2 r2 = p44.r(r.readStrongBinder());
                r.recycle();
                if (p44.s(r2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", rk7.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        rk7 rk7Var = this.c;
        d09.f(parcel, 4, rk7Var == null ? null : rk7Var.b);
        d09.k(parcel, 5, this.d, i);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        d09.s(parcel, r);
    }
}

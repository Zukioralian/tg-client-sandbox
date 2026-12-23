package org.telegram.ui.Opexgram;
import android.os.Parcel;

public final class mp9 extends p87 {
    public mp9(android.os.IBinder binder, String descriptor, byte kind) {
        super(binder, descriptor, kind);
    }

    public final vp9 x(p44 p44Var, fp9 fp9Var) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = jq7.a;
        obtain.writeStrongBinder(p44Var);
        obtain.writeInt(1);
        fp9Var.writeToParcel(obtain, 0);
        Parcel r = r(obtain, 3);
        vp9 createFromParcel = r.readInt() == 0 ? null : vp9.CREATOR.createFromParcel(r);
        r.recycle();
        return createFromParcel;
    }
}

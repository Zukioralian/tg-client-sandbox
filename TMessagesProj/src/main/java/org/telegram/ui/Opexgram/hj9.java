package org.telegram.ui.Opexgram;
import android.os.Parcel;

public final class hj9 extends p87 {
    public hj9(android.os.IBinder binder, String descriptor, byte transactionOffset) {
        super(binder, descriptor, transactionOffset);
    }
    public final xh2 x(p44 p44Var, String str, int i, p44 p44Var2) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(i);
        zp7.b(p, p44Var2);
        Parcel n = n(p, 2);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }

    public final xh2 y(p44 p44Var, String str, int i, p44 p44Var2) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(i);
        zp7.b(p, p44Var2);
        Parcel n = n(p, 3);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }
}

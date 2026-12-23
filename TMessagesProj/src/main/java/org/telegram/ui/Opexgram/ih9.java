package org.telegram.ui.Opexgram;
import android.os.Parcel;

public final class ih9 extends p87 {
    public ih9(android.os.IBinder binder, String descriptor, byte transactionOffset) {
        super(binder, descriptor, transactionOffset);
    }
    public final xh2 A(p44 p44Var, String str, int i, p44 p44Var2) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(i);
        zp7.b(p, p44Var2);
        Parcel n = n(p, 8);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }

    public final xh2 x(p44 p44Var, String str, int i) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(i);
        Parcel n = n(p, 2);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }

    public final xh2 y(p44 p44Var, String str, int i) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(i);
        Parcel n = n(p, 4);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }

    public final xh2 z(p44 p44Var, String str, boolean z, long j) {
        Parcel p = p();
        zp7.b(p, p44Var);
        p.writeString(str);
        p.writeInt(z ? 1 : 0);
        p.writeLong(j);
        Parcel n = n(p, 7);
        xh2 r = p44.r(n.readStrongBinder());
        n.recycle();
        return r;
    }
}

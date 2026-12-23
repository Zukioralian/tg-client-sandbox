package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class rf9 extends p87 implements wf9 {
    public rf9(android.os.IBinder binder, String descriptor, byte discriminator) {
        super(binder, descriptor, discriminator);
    }

    public final pf9 x(p44 p44Var, eg9 eg9Var) {
        pf9 pf9Var;
        Parcel p = p();
        int i = iq7.a;
        p.writeStrongBinder(p44Var);
        p.writeInt(1);
        eg9Var.writeToParcel(p, 0);
        Parcel r = r(p, 1);
        IBinder readStrongBinder = r.readStrongBinder();
        if (readStrongBinder == null) {
            pf9Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            pf9Var = queryLocalInterface instanceof pf9 ? (pf9) queryLocalInterface : new pf9(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        r.recycle();
        return pf9Var;
    }
}

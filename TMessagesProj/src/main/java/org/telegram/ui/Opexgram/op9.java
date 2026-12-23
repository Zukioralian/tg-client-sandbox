package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class op9 extends p87 implements qp9 {
    public op9(IBinder binder, String descriptor, byte kind) {
        super(binder, descriptor, kind);
    }

    public final mp9 x(p44 p44Var, xp9 xp9Var) {
        mp9 mp9Var;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = jq7.a;
        obtain.writeStrongBinder(p44Var);
        obtain.writeInt(1);
        xp9Var.writeToParcel(obtain, 0);
        Parcel r = r(obtain, 1);
        IBinder readStrongBinder = r.readStrongBinder();
        if (readStrongBinder == null) {
            mp9Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            mp9Var = queryLocalInterface instanceof mp9 ? (mp9) queryLocalInterface : new mp9(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
        }
        r.recycle();
        return mp9Var;
    }
}

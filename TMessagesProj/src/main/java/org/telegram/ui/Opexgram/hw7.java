package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class hw7 {
    public static kr8 a;

    public static vg5 a(Bitmap bitmap) {
        vy8.i(bitmap, "image must not be null");
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            kr8 kr8Var = a;
            vy8.i(kr8Var, "IBitmapDescriptorFactory is not initialized");
            rf8 rf8Var = (rf8) kr8Var;
            Parcel p = rf8Var.p();
            fq7.b(p, bitmap);
            Parcel o = rf8Var.o(p, 6);
            xh2 r = p44.r(o.readStrongBinder());
            o.recycle();
            return new vg5(r);
        } catch (RemoteException e) {
            f67.k(e);
            return null;
        }
    }

    public static vg5 b(int i) {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            kr8 kr8Var = a;
            vy8.i(kr8Var, "IBitmapDescriptorFactory is not initialized");
            rf8 rf8Var = (rf8) kr8Var;
            Parcel p = rf8Var.p();
            p.writeInt(i);
            Parcel o = rf8Var.o(p, 1);
            xh2 r = p44.r(o.readStrongBinder());
            o.recycle();
            return new vg5(r);
        } catch (RemoteException e) {
            f67.k(e);
            return null;
        }
    }
}

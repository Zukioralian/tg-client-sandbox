package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class q09 {
    public static void a(lh2 lh2Var) {
        if (lh2Var != null) {
            try {
                kh2 kh2Var = (kh2) lh2Var;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    obtain.writeInt(0);
                    kh2Var.a.transact(3006, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            } catch (RemoteException unused) {
            }
        }
    }
}

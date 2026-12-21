package org.telegram.ui.Opexgram;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public abstract class ja3 extends Binder implements lh2 {
    public static lh2 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof lh2)) {
            return (lh2) queryLocalInterface;
        }
        kh2 kh2Var = new kh2();
        kh2Var.a = iBinder;
        return kh2Var;
    }
}

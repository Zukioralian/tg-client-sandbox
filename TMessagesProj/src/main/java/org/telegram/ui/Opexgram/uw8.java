package org.telegram.ui.Opexgram;
import android.os.Parcel;

public abstract class uw8 extends o87 implements z19, o87.LocationTransactions {
    public uw8() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override // o87
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        qf8 qf8Var = (qf8) eq7.a(parcel, qf8.CREATOR);
        eq7.b(parcel);
        j(qf8Var);
        return true;
    }
}

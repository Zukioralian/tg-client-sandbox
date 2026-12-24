package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

public final class tv7 extends o87 implements xk9 {
    public static final /* synthetic */ int c = 0;
    public final zk b;

    public tv7(zk zkVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = zkVar;
    }

    @Override // o87
    public final boolean e(Parcel parcel, int i) {
        zk zkVar = this.b;
        if (i == 1) {
            LocationResult locationResult = (LocationResult) eq7.a(parcel, LocationResult.CREATOR);
            eq7.b(parcel);
            zkVar.c().a(new a76((Object) locationResult, (byte) 8));
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            r();
            return true;
        }
        LocationAvailability locationAvailability = (LocationAvailability) eq7.a(parcel, LocationAvailability.CREATOR);
        eq7.b(parcel);
        zkVar.c().a(new j95((Object) locationAvailability, (byte) 14));
        return true;
    }

    public final void r() {
        this.b.c().a(new a76((Object) this, (byte) 9));
    }

    public final void s(kx2 kx2Var) {
        zk zkVar = this.b;
        synchronized (zkVar) {
            kx2 kx2Var2 = (kx2) zkVar.c;
            if (kx2Var2 != kx2Var) {
                kx2Var2.b = null;
                zkVar.c = kx2Var;
            }
        }
    }

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        throw new AbstractMethodError();
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        throw new AbstractMethodError();
    }

    @Override
    public final void f(Status status, qq1 qq1Var) {
        throw new AbstractMethodError();
    }

    @Override
    public final void n(Status status, pk2 pk2Var) {
        throw new AbstractMethodError();
    }
}

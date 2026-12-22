package org.telegram.ui.Opexgram;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

public final class c50 extends Binder {
    public final sj2 a;

    public c50(List list) {
        this.a = sj2.q(list);
    }

    public static sj2 a(IBinder iBinder) {
        if (iBinder instanceof c50) {
            return ((c50) iBinder).a;
        }
        pj2 builder = sj2.p();
        int index = 0;
        int more = 1;
        while (more != 0) {
            Parcel request = Parcel.obtain();
            Parcel response = Parcel.obtain();
            try {
                request.writeInt(index);
                try {
                    iBinder.transact(1, request, response, 0);
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
                while (true) {
                    more = response.readInt();
                    if (more != 1) {
                        break;
                    }
                    Bundle bundle = response.readBundle();
                    bundle.getClass();
                    builder.c(bundle);
                    index++;
                }
            } finally {
                response.recycle();
                request.recycle();
            }
        }
        return builder.f();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = 0;
        if (parcel2 == null) {
            return false;
        }
        sj2 sj2Var = this.a;
        int size = sj2Var.size();
        int readInt = parcel.readInt();
        while (true) {
            if (readInt < size) {
                if (parcel2.dataSize() >= u60.a) {
                    i3 = 2;
                    break;
                }
                parcel2.writeInt(1);
                parcel2.writeBundle((Bundle) sj2Var.get(readInt));
                readInt++;
            } else {
                break;
            }
        }
        parcel2.writeInt(i3);
        return true;
    }
}

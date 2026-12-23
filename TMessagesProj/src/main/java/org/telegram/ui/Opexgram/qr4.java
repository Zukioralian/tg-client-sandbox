package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import androidx.versionedparcelable.VersionedParcelable;
import sun.misc.Unsafe;

public abstract class qr4 {
    public static final j01 a = new j01("CLOSED", (byte) 1);

    public static final Object a(sm5 sm5Var, long j, j42 j42Var) {
        while (true) {
            sm5 sm5Var2 = sm5Var;
            while (true) {
                if (sm5Var2.d >= j && !sm5Var2.d()) {
                    return sm5Var2;
                }
                Object objectVolatile = ak.a.getObjectVolatile(sm5Var2, zy0.a);
                j01 j01Var = a;
                if (objectVolatile == j01Var) {
                    return j01Var;
                }
                sm5Var = (sm5) ((zy0) objectVolatile);
                if (sm5Var == null) {
                    sm5 sm5Var3 = (sm5) j42Var.invoke(Long.valueOf(sm5Var2.d + 1), sm5Var2);
                    while (true) {
                        Unsafe unsafe = ak.a;
                        long j2 = zy0.a;
                        if (unsafe.compareAndSwapObject(sm5Var2, j2, (Object) null, sm5Var3)) {
                            if (sm5Var2.d()) {
                                sm5Var2.e();
                            }
                            sm5Var2 = sm5Var3;
                        } else if (unsafe.getObjectVolatile(sm5Var2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static VersionedParcelable b(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(qr4.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).getVersionedParcel();
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }
}

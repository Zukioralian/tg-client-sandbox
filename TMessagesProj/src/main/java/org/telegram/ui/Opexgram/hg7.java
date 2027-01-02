package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

public abstract class hg7 {
    public static final y03 a = new y03("CastDynamiteModule", null);

    public static bh7 a(Context context, ra0 ra0Var, bm7 bm7Var, HashMap hashMap) throws android.os.RemoteException, ew3 {
        bh7 rg7Var;
        dh7 b = b(context);
        p44 p44Var = new p44(context.getApplicationContext());
        Parcel p = b.p();
        wp7.d(p, p44Var);
        wp7.c(p, ra0Var);
        wp7.d(p, bm7Var);
        p.writeMap(hashMap);
        Parcel r = b.r(p, 1);
        IBinder readStrongBinder = r.readStrongBinder();
        if (readStrongBinder == null) {
            rg7Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            rg7Var = queryLocalInterface instanceof bh7 ? (bh7) queryLocalInterface : new rg7(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        r.recycle();
        return rg7Var;
    }

    public static dh7 b(Context context) throws ew3 {
        try { if (false) OpexgramThrow.declare(km1.class);
            IBinder b = mm1.c(context, mm1.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof dh7 ? (dh7) queryLocalInterface : new dh7(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (km1 e) {
            throw new ew3(e);
        }
    }
}

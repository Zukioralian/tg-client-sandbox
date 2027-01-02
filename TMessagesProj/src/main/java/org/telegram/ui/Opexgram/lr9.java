package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;

public final class lr9 extends f82 {
    public static final y03 I = new y03("CastClientImplCxless", null);
    public final CastDevice F;
    public final Bundle G;
    public final String H;

    public lr9(Context context, Looper looper, ny0 ny0Var, CastDevice castDevice, Bundle bundle, String str, l82 l82Var, m82 m82Var) {
        super(10, ny0Var, l82Var, m82Var, context, looper);
        this.F = castDevice;
        this.G = bundle;
        this.H = str;
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof lg7 ? (lg7) queryLocalInterface : new lg7(iBinder);
    }

    @Override // uu
    public final void c() {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            try {
                ((lg7) k()).x();
            } finally {
                super.c();
            }
        } catch (RemoteException | IllegalStateException e) {
            I.a(e, "Error while disconnecting the controller interface", new Object[0]);
        }
    }

    @Override // uu
    public final nt1[] f() {
        return qn7.e;
    }

    @Override // uu
    public final Bundle h() {
        Bundle bundle = new Bundle();
        I.b("getRemoteService()", new Object[0]);
        CastDevice castDevice = this.F;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", 0L);
        bundle.putString("connectionless_client_record_id", this.H);
        Bundle bundle2 = this.G;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 19390000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}

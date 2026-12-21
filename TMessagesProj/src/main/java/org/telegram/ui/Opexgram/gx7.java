package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class gx7 extends f82 {
    public final nv5 F;
    public final nv5 G;
    public final nv5 H;

    public gx7(ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(23, ny0Var, l82Var, m82Var, context, looper);
        this.F = new nv5(0);
        this.G = new nv5(0);
        this.H = new nv5(0);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof uc9 ? (uc9) queryLocalInterface : new uc9(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // uu
    public final nt1[] f() {
        return cr7.a;
    }

    @Override // uu
    public final int i() {
        return 11717000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // uu
    public final void t(int i) {
        super.t(i);
        synchronized (this.F) {
            this.F.clear();
        }
        synchronized (this.G) {
            this.G.clear();
        }
        synchronized (this.H) {
            this.H.clear();
        }
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}

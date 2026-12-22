package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class ed7 extends f82 {
    public ed7(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof dc7 ? (dc7) queryLocalInterface : new dc7(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // uu
    public final nt1[] f() {
        return en7.b;
    }

    @Override // uu
    public final int i() {
        return 17895000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // uu
    public final boolean p() {
        return true;
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}

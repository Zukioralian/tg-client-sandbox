package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

public final class w97 extends f82 {
    public w97(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = fa7.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof ha7 ? (ha7) queryLocalInterface : new da7(iBinder);
    }

    @Override // uu
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // uu
    public final nt1[] f() {
        return bn7.b;
    }

    @Override // uu
    public final int i() {
        return 17895000;
    }

    @Override // uu
    public final void j(gh2 gh2Var, Set set) {
        if (set != null) {
            super.j(gh2Var, set);
        }
    }

    @Override // uu
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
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

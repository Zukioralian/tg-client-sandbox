package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

public final class pa7 implements bb7 {
    public final db7 a;

    public pa7(db7 db7Var) {
        this.a = db7Var;
    }

    @Override // bb7
    public final wu b(wu wuVar) {
        db7 db7Var = this.a;
        try {
            ya7 ya7Var = db7Var.o;
            ni3 ni3Var = ya7Var.I;
            ((Set) ni3Var.b).add(wuVar);
            wuVar.g.set((xb7) ni3Var.c);
            ue ueVar = wuVar.o;
            f82 f82Var = (f82) ya7Var.w.get(ueVar);
            vy8.i(f82Var, "Appropriate Api was not requested.");
            if (!f82Var.q() && db7Var.i.containsKey(ueVar)) {
                wuVar.o(new Status(17, null, null, null));
                return wuVar;
            }
            try {
                wuVar.n(f82Var);
            } catch (DeadObjectException e) {
                wuVar.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                wuVar.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return wuVar;
        } catch (DeadObjectException unused) {
            oa7 oa7Var = new oa7(this, this);
            wa7 wa7Var = db7Var.e;
            wa7Var.sendMessage(wa7Var.obtainMessage(1, oa7Var));
            return wuVar;
        }
    }

    @Override // bb7
    public final void n(int i) {
        db7 db7Var = this.a;
        db7Var.h();
        db7Var.p.m(i);
    }

    @Override // bb7
    public final boolean s() {
        db7 db7Var = this.a;
        db7Var.o.getClass();
        db7Var.h();
        return true;
    }

    @Override // bb7
    public final void a() {
    }

    @Override // bb7
    public final void c() {
    }

    @Override // bb7
    public final void h(Bundle bundle) {
    }

    @Override // bb7
    public final void t(sz0 sz0Var, ve veVar, boolean z) {
    }
}

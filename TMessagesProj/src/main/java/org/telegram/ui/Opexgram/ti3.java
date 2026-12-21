package org.telegram.ui.Opexgram;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

public final class ti3 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ wi3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti3(wi3 wi3Var, Looper looper) {
        super(looper);
        this.c = wi3Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wi3 wi3Var;
        boolean z;
        sj2 sj2Var;
        qi qiVar;
        int i;
        rh3 rh3Var;
        nm6 nm6Var;
        boolean z2;
        int i2;
        wi3 wi3Var2 = this.c;
        rk3 rk3Var = wi3Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            f67.g(message.what, "Invalid message what=");
            return;
        }
        gy4 gy4Var = wi3Var2.s;
        wi3Var2.t();
        kg6 L0 = wi3Var2.t.L0();
        wi3Var2.t();
        gy4 c = gy4Var.c(L0, wi3Var2.t.J0(), wi3Var2.s.k);
        wi3Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        gy4 z6 = rk3Var.z(c);
        di diVar = rk3Var.b;
        gy4 y = rk3Var.y(z6);
        nm6 nm6Var2 = y.F;
        kg6 kg6Var = y.j;
        sj2 z7 = diVar.z();
        qi qiVar2 = (qi) diVar.c;
        int i3 = 0;
        while (i3 < z7.size()) {
            rh3 rh3Var2 = (rh3) z7.get(i3);
            try {
                if (diVar.K(rh3Var2)) {
                    diVar.Z();
                    qz0 qz0Var = (qz0) qiVar2.get(rh3Var2);
                    qz0Var.getClass();
                    kg6 kg6Var2 = qz0Var.h;
                    diVar.Z();
                    qz0 qz0Var2 = (qz0) qiVar2.get(rh3Var2);
                    qz0Var2.getClass();
                    nm6 nm6Var3 = qz0Var2.i;
                    boolean z8 = (z4 && kg6Var.equals(kg6Var2)) ? z3 : false;
                    if (z5 && nm6Var2.equals(nm6Var3)) {
                        nm6Var = nm6Var3;
                        z2 = z3;
                    } else {
                        nm6Var = nm6Var3;
                        z2 = false;
                    }
                    v30 E = diVar.E(rh3Var2);
                    if (E == null) {
                        if (!wi3Var2.g(rh3Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = E.b();
                    }
                    diVar.Z();
                    diVar.Z();
                    diVar.Z();
                    qz0 qz0Var3 = (qz0) qiVar2.get(rh3Var2);
                    vx4 vx4Var = qz0Var3 != null ? qz0Var3.e : null;
                    wi3Var2.t();
                    vx4 a = uv8.a(vx4Var, wi3Var2.t.i());
                    sj2Var = z7;
                    try {
                        qh3 qh3Var = rh3Var2.e;
                        qh3Var.getClass();
                        z = z4;
                        rh3Var = rh3Var2;
                        boolean z9 = z8;
                        wi3Var = wi3Var2;
                        qiVar = qiVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            qh3Var.h(i4, y, a, z9, z2);
                            kg6 kg6Var3 = z9 ? kg6Var2 : kg6Var;
                            nm6 nm6Var4 = z2 ? nm6Var : nm6Var2;
                            diVar.Z();
                            qz0 qz0Var4 = (qz0) qiVar.get(rh3Var);
                            if (qz0Var4 != null) {
                                qz0Var4.h = kg6Var3;
                                qz0Var4.i = nm6Var4;
                            }
                        } catch (DeadObjectException unused) {
                            rk3Var.b.S(rh3Var);
                            i3 = i + 1;
                            z4 = z;
                            qiVar2 = qiVar;
                            z7 = sj2Var;
                            wi3Var2 = wi3Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            ak7.g("MediaSessionImpl", "Exception in " + rh3Var, e);
                            i3 = i + 1;
                            z4 = z;
                            qiVar2 = qiVar;
                            z7 = sj2Var;
                            wi3Var2 = wi3Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        wi3Var = wi3Var2;
                        z = z4;
                        qiVar = qiVar2;
                        i = i3;
                        rh3Var = rh3Var2;
                        rk3Var.b.S(rh3Var);
                        i3 = i + 1;
                        z4 = z;
                        qiVar2 = qiVar;
                        z7 = sj2Var;
                        wi3Var2 = wi3Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        wi3Var = wi3Var2;
                        z = z4;
                        qiVar = qiVar2;
                        i = i3;
                        rh3Var = rh3Var2;
                        ak7.g("MediaSessionImpl", "Exception in " + rh3Var, e);
                        i3 = i + 1;
                        z4 = z;
                        qiVar2 = qiVar;
                        z7 = sj2Var;
                        wi3Var2 = wi3Var;
                        z3 = true;
                    }
                } else {
                    wi3Var = wi3Var2;
                    z = z4;
                    sj2Var = z7;
                    qiVar = qiVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                wi3Var = wi3Var2;
                z = z4;
                sj2Var = z7;
            } catch (RemoteException e3) {
                e = e3;
                wi3Var = wi3Var2;
                z = z4;
                sj2Var = z7;
            }
            i3 = i + 1;
            z4 = z;
            qiVar2 = qiVar;
            z7 = sj2Var;
            wi3Var2 = wi3Var;
            z3 = true;
        }
        boolean z10 = z3;
        this.a = z10;
        this.b = z10;
    }
}

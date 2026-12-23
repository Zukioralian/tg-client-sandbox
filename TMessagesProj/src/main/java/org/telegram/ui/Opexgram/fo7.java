package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class fo7 extends zf7 {
    @Override
    public boolean b(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, android.os.Parcel data, android.os.Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(android.os.Parcel data, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void s(android.os.Bundle bundle) {
        throw new AbstractMethodError();
    }
    public final /* synthetic */ mo7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo7(mo7 mo7Var) {
        super((byte) 1);
        this.c = mo7Var;
    }

    @Override // zf7
    public final void A(df7 df7Var) {
        mo7.k(this.c).post(new gv7(this, df7Var, (byte) 18));
    }

    @Override // zf7
    public final void B(int i) {
        mo7.k(this.c).post(new pn7(this, i, (byte) 0));
    }

    @Override // zf7
    public final void C(long j) {
        mo7.f(this.c, j, 0);
    }

    @Override // zf7
    public final void D(int i, long j) {
        mo7.f(this.c, j, i);
    }

    @Override // zf7
    public final void F(int i) {
        mo7.k(this.c).post(new pn7(this, i, (byte) 3));
    }

    @Override // zf7
    public final void G(String str, String str2) {
        mo7.H.b("Receive (type=text, ns=%s) %s", str, str2);
        mo7.k(this.c).post(new ad5(this, str, str2, false, (byte) 4));
    }

    @Override // zf7
    public final void r(gi giVar, String str, String str2, boolean z) {
        mo7 mo7Var = this.c;
        mo7Var.u = giVar;
        mo7Var.v = str;
        ej9 ej9Var = new ej9(new Status(0), giVar, str, str2, z);
        synchronized (mo7Var.s) {
            TaskCompletionSource taskCompletionSource = mo7Var.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(ej9Var);
            }
            mo7Var.p = null;
        }
    }

    @Override // zf7
    public final void t(int i) {
        this.c.i(i);
    }

    @Override // zf7
    public final void u(int i) {
        mo7 mo7Var = this.c;
        mo7.g(mo7Var, i);
        if (mo7Var.E != null) {
            mo7.k(mo7Var).post(new pn7(this, i, (byte) 2));
        }
    }

    @Override // zf7
    public final void v(int i) {
        mo7.g(this.c, i);
    }

    @Override // zf7
    public final void w(re7 re7Var) {
        mo7.k(this.c).post(new z42(this, re7Var, (byte) 17));
    }

    @Override // zf7
    public final void x(int i) {
        mo7.g(this.c, i);
    }

    @Override // zf7
    public final void z(int i) {
        mo7.k(this.c).post(new pn7(this, i, (byte) 1));
    }
}

package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import java.util.Set;

public final class vb7 extends la7 implements l82, m82 {
    public static final bm2 l = ac7.a;
    public final Context c;
    public final ya5 d;
    public final bm2 e;
    public final Set f;
    public final ny0 i;
    public zu5 j;
    public jb7 k;

    public vb7(Context context, ya5 ya5Var, ny0 ny0Var) {
        super((byte) 1);
        this.c = context;
        this.d = ya5Var;
        this.i = ny0Var;
        this.f = (Set) ny0Var.a;
        this.e = l;
    }

    @Override // l82
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // m82
    public final void onConnectionFailed(sz0 sz0Var) {
        this.k.b(sz0Var);
    }

    @Override // l82
    public final void onConnectionSuspended(int i) {
        jb7 jb7Var = this.k;
        hb7 hb7Var = (hb7) jb7Var.f.p.get(jb7Var.b);
        if (hb7Var != null) {
            if (hb7Var.k) {
                hb7Var.k(new sz0(17, null, null));
            } else {
                hb7Var.onConnectionSuspended(i);
            }
        }
    }

    @Override // la7
    public final void s(rc7 rc7Var) {
        this.d.post(new z42(this, rc7Var, false, (byte) 13));
    }

    @Override // o87
    public final boolean e(android.os.Parcel parcel, int code) {
        return false;
    }

    @Override // o87
    public final boolean c(int code, android.os.Parcel parcel, android.os.Parcel reply) {
        return false;
    }

    @Override // o87
    public final void f(com.google.android.gms.common.api.Status status, qq1 qq1Var) {
        throw new AbstractMethodError();
    }

    @Override // o87
    public final void n(com.google.android.gms.common.api.Status status, pk2 pk2Var) {
        throw new AbstractMethodError();
    }
}

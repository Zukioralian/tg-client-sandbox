package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class vc7 implements pb5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt1 b;
    public final /* synthetic */ af c;

    public /* synthetic */ vc7(wt1 wt1Var, af afVar, byte b) {
        this.a = b;
        this.b = wt1Var;
        this.c = afVar;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        af afVar = this.c;
        wt1 wt1Var = this.b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ed7 ed7Var = (ed7) obj;
        switch (b) {
            case 0:
                oc7 oc7Var = new oc7(wt1Var, taskCompletionSource, b2);
                dc7 dc7Var = (dc7) ed7Var.k();
                Parcel c = dc7Var.c();
                rb7.c(c, oc7Var);
                rb7.b(c, afVar);
                c.writeStrongBinder(null);
                dc7Var.d(c, 2);
                break;
            default:
                oc7 oc7Var2 = new oc7(wt1Var, taskCompletionSource, (byte) 0);
                dc7 dc7Var2 = (dc7) ed7Var.k();
                Parcel c2 = dc7Var2.c();
                rb7.c(c2, oc7Var2);
                rb7.b(c2, afVar);
                dc7Var2.d(c2, 1);
                break;
        }
    }
}

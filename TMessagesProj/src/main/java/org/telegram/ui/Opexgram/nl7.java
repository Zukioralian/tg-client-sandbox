package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class nl7 implements pb5 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mo7 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ sb5 d;

    public /* synthetic */ nl7(mo7 mo7Var, sb5 sb5Var, String str) {
        this.b = mo7Var;
        this.d = sb5Var;
        this.c = str;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        sb5 sb5Var = this.d;
        String str = this.c;
        mo7 mo7Var = this.b;
        lr9 lr9Var = (lr9) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                vy8.j("Not active connection", mo7Var.G != 1);
                if (sb5Var != null) {
                    lg7 lg7Var = (lg7) lr9Var.k();
                    Parcel p = lg7Var.p();
                    p.writeString(str);
                    lg7Var.u(p, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                vy8.j("Not active connection", mo7Var.G != 1);
                lg7 lg7Var2 = (lg7) lr9Var.k();
                Parcel p2 = lg7Var2.p();
                p2.writeString(str);
                lg7Var2.u(p2, 12);
                if (sb5Var != null) {
                    lg7 lg7Var3 = (lg7) lr9Var.k();
                    Parcel p3 = lg7Var3.p();
                    p3.writeString(str);
                    lg7Var3.u(p3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ nl7(mo7 mo7Var, String str, sb5 sb5Var) {
        this.b = mo7Var;
        this.c = str;
        this.d = sb5Var;
    }
}

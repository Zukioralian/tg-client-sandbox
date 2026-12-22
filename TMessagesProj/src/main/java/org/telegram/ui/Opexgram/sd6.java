package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class sd6 {
    public final nt1[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public sd6(nt1[] nt1VarArr, boolean z, int i) {
        this.a = nt1VarArr;
        boolean z2 = false;
        if (nt1VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = (char) i;
    }

    public static rd6 b() {
        rd6 rd6Var = new rd6();
        rd6Var.b = true;
        rd6Var.d = (char) 0;
        return rd6Var;
    }

    public abstract void c(f82 f82Var, TaskCompletionSource taskCompletionSource);
}

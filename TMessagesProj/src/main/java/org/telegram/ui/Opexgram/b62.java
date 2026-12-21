package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class b62 implements l56 {
    public final ft6 a;
    public final TaskCompletionSource b;

    public b62(ft6 ft6Var, TaskCompletionSource taskCompletionSource) {
        this.a = ft6Var;
        this.b = taskCompletionSource;
    }

    @Override // l56
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // l56
    public final boolean b(tr trVar) {
        if (trVar.b == 4 && !this.a.a(trVar)) {
            String str = trVar.c;
            if (str != null) {
                this.b.setResult(new lr(str, trVar.e, trVar.f));
                return true;
            }
            f67.j("Null token");
        }
        return false;
    }
}

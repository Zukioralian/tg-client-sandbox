package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class k62 implements l56 {
    public final TaskCompletionSource a;

    public k62(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // l56
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // l56
    public final boolean b(tr trVar) {
        int i = trVar.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(trVar.a);
        return true;
    }
}

package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class ea7 implements Runnable {
    private final TaskCompletionSource a;

    public ea7() {
        this.a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public ea7(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}

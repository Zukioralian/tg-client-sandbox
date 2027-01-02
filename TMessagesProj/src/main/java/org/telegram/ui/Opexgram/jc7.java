package org.telegram.ui.Opexgram;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

public final class jc7 extends pb7 {
    public final sd6 b;
    public final TaskCompletionSource c;
    public final b99 d;

    public jc7(int i, sd6 sd6Var, TaskCompletionSource taskCompletionSource, b99 b99Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = sd6Var;
        this.d = b99Var;
        if (i == 2 && sd6Var.b) {
            bq2.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // mc7
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = vu7.a(status);
                break;
            default:
                int i = status.getStatusCode();
                int i2 = status.getStatusCode();
                String str = status.getStatusMessage();
                if (i != 8) {
                    if (str == null) {
                        str = d08.a(i2);
                    }
                    a = new gx1(str);
                    break;
                } else {
                    if (str == null) {
                        str = d08.a(i2);
                    }
                    a = new wo(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override // mc7
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // mc7
    public final void c(by5 by5Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) by5Var.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new by5(by5Var, taskCompletionSource));
    }

    @Override // mc7
    public final void d(hb7 hb7Var) {
        TaskCompletionSource taskCompletionSource = this.c;
        try { if (false) OpexgramThrow.declare(RemoteException.class); if (false) OpexgramThrow.declare(DeadObjectException.class);
            this.b.c(hb7Var.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw OpexgramThrow.sneaky(e);
        } catch (RemoteException e2) {
            a(mc7.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // pb7
    public final nt1[] f(hb7 hb7Var) {
        return this.b.a;
    }

    @Override // pb7
    public final boolean g(hb7 hb7Var) {
        return this.b.b;
    }

    @Override // pb7
    public final int h(hb7 hb7Var) {
        return this.b.c;
    }
}

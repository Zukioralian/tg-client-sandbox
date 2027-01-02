package org.telegram.ui.Opexgram;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class fc7 extends pb7 {
    public final TaskCompletionSource b;
    public /* synthetic */ byte c;
    public Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fc7(ix2 ix2Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = ix2Var;
    }

    @Override // mc7
    public final void a(Status status) {
        this.b.trySetException(new we(status));
    }

    @Override // mc7
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // mc7
    public final /* bridge */ /* synthetic */ void c(by5 by5Var, boolean z) {
        byte b = this.c;
    }

    @Override // mc7
    public final void d(hb7 hb7Var) {
        try { if (false) OpexgramThrow.declare(RemoteException.class); if (false) OpexgramThrow.declare(DeadObjectException.class);
            k(hb7Var);
        } catch (DeadObjectException e) {
            a(mc7.e(e));
            throw OpexgramThrow.sneaky(e);
        } catch (RemoteException e2) {
            a(mc7.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // pb7
    public final nt1[] f(hb7 hb7Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((tb7) obj).a.b;
            default:
                tb7 tb7Var = (tb7) hb7Var.f.get((ix2) obj);
                if (tb7Var == null) {
                    return null;
                }
                return tb7Var.a.b;
        }
    }

    @Override // pb7
    public final boolean g(hb7 hb7Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((tb7) obj).a.c;
            default:
                tb7 tb7Var = (tb7) hb7Var.f.get((ix2) obj);
                return tb7Var != null && tb7Var.a.c;
        }
    }

    @Override // pb7
    public final int h(hb7 hb7Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((tb7) obj).a.d;
            default:
                tb7 tb7Var = (tb7) hb7Var.f.get((ix2) obj);
                if (tb7Var != null) {
                    return tb7Var.a.d;
                }
                return -1;
        }
    }

    public final void k(hb7 hb7Var) {
        switch (this.c) {
            case 0:
                tb7 tb7Var = (tb7) this.d;
                ub7 ub7Var = tb7Var.a;
                ub7Var.e.a.accept(hb7Var.b, this.b);
                ix2 ix2Var = ub7Var.a.b;
                if (ix2Var != null) {
                    hb7Var.f.put(ix2Var, tb7Var);
                    break;
                }
                break;
            default:
                tb7 tb7Var2 = (tb7) hb7Var.f.remove((ix2) this.d);
                if (tb7Var2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((db5) tb7Var2.b.c).b.accept(hb7Var.b, this.b);
                    tb7Var2.a.a.b = null;
                    break;
                }
        }
    }

    public fc7(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fc7(tb7 tb7Var, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = tb7Var;
    }

    private final /* bridge */ /* synthetic */ void i(by5 by5Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(by5 by5Var, boolean z) {
    }
}

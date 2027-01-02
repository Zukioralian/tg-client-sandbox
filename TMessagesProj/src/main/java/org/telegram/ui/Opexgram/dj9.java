package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class dj9 extends sd6 implements xu {
    public TaskCompletionSource d;
    public final /* synthetic */ sq7[] e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj9(sq7[] sq7VarArr) {
        super(null, false, 9004);
        this.e = sq7VarArr;
    }

    @Override // xu
    public final void a(com.google.android.gms.common.api.Result oe5Var) {
        Exception lx1Var;
        Status status = (Status) oe5Var;
        boolean b = status.isSuccess();
        TaskCompletionSource taskCompletionSource = this.d;
        if (b) {
            taskCompletionSource.setResult(null);
            return;
        }
        String str = status.getStatusMessage();
        if (str == null || str.isEmpty()) {
            str = "User Action indexing error, please try again.";
        }
        switch (status.getStatusCode()) {
            case 17510:
                lx1Var = new lx1(str);
                break;
            case 17511:
                lx1Var = new lx1(str);
                break;
            case 17512:
            default:
                lx1Var = new gx1(str);
                break;
            case 17513:
                lx1Var = new lx1(str);
                break;
            case 17514:
                lx1Var = new qe7(str);
                break;
        }
        taskCompletionSource.setException(lx1Var);
    }

    @Override // sd6
    public final void c(f82 f82Var, TaskCompletionSource taskCompletionSource) {
        try {
        this.d = taskCompletionSource;
        ye7 ye7Var = (ye7) ((wf7) f82Var).k();
        o88 o88Var = new o88(this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
        int i = cq7.a;
        obtain.writeStrongBinder(o88Var);
        obtain.writeTypedArray(this.e, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            ye7Var.a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}

package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;

public final class ul8 extends wu {
    public final f38 q;

    public ul8(f38 f38Var, kb7 kb7Var) {
        super(new ve("ClearcutLogger.API", new bm2((byte) 10), new ue()), kb7Var);
        this.q = f38Var;
    }

    @Override // xu
    public void a(com.google.android.gms.common.api.Result result) {
        throw new AbstractMethodError();
    }

    @Override
    protected com.google.android.gms.common.api.Result createFailedResult(Status status) {
        throw new AbstractMethodError();
    }

    @Override // wu
    public final void n(f82 f82Var) throws android.os.RemoteException {
        f38 f38Var = this.q;
        tw8 tw8Var = (tw8) f82Var;
        or8 or8Var = new or8(this);
        try {
            mm8 mm8Var = f38Var.n;
            int c = mm8Var.c();
            byte[] bArr = new byte[c];
            fe8.b(mm8Var, bArr, c);
            f38Var.b = bArr;
            ff9 ff9Var = (ff9) tw8Var.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = xp7.a;
            obtain.writeStrongBinder(or8Var);
            obtain.writeInt(1);
            f38Var.writeToParcel(obtain, 0);
            try {
                ff9Var.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null));
        }
    }
}

package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

public final /* synthetic */ class z77 implements OnCompleteListener, xb6, pb5 {
    public final /* synthetic */ Object a;

    public /* synthetic */ z77(Object obj) {
        this.a = obj;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        try {
        aa7 aa7Var = (aa7) this.a;
        w97 w97Var = (w97) obj;
        w97Var.getClass();
        ja7 ja7Var = new ja7((TaskCompletionSource) obj2);
        ha7 ha7Var = (ha7) w97Var.k();
        df dfVar = new df(new wx0(-1, -1, 0, true), false);
        dfVar.c = false;
        da7 da7Var = (da7) ha7Var;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = e97.a;
        obtain.writeStrongBinder(ja7Var);
        obtain.writeInt(1);
        aa7Var.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        dfVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            da7Var.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xb6
    public final Object b() {
        ir5 ir5Var = (ir5) this.a;
        Iterator it = ((Iterable) ((ni5) ir5Var.c).c(new fi5((byte) 10))).iterator();
        while (it.hasNext()) {
            ((di) ir5Var.d).U((zr) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ((ScheduledFuture) this.a).cancel(false);
    }
}

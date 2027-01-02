package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

public final /* synthetic */ class ul7 implements pb5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo7 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ul7(mo7 mo7Var, String str, String str2, byte b) {
        this.a = b;
        this.b = mo7Var;
        this.c = str;
        this.d = str2;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                mo7 mo7Var = this.b;
                String str = this.c;
                String str2 = this.d;
                lr9 lr9Var = (lr9) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vy8.j("Not connected to device", mo7Var.G == 2);
                lg7 lg7Var = (lg7) lr9Var.k();
                Parcel p = lg7Var.p();
                p.writeString(str);
                p.writeString(str2);
                int i = wp7.a;
                p.writeInt(0);
                lg7Var.u(p, 14);
                synchronized (mo7Var.s) {
                    if (mo7Var.p != null) {
                        mo7Var.i(2477);
                    }
                    mo7Var.p = taskCompletionSource;
                }
                return;
            default:
                mo7 mo7Var2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                lr9 lr9Var2 = (lr9) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = mo7Var2.C;
                long incrementAndGet = mo7Var2.r.incrementAndGet();
                vy8.j("Not connected to device", mo7Var2.G == 2);
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    lg7 lg7Var2 = (lg7) lr9Var2.k();
                    Parcel p2 = lg7Var2.p();
                    p2.writeString(str3);
                    p2.writeString(str4);
                    p2.writeLong(incrementAndGet);
                    lg7Var2.u(p2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}

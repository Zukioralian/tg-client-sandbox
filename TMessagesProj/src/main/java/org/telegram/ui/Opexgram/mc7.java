package org.telegram.ui.Opexgram;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

public abstract class mc7 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public mc7(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(by5 by5Var, boolean z);

    public abstract void d(hb7 hb7Var);
}

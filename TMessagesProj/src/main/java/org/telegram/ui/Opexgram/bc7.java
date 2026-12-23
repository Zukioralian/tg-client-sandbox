package org.telegram.ui.Opexgram;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

public final class bc7 extends mc7 {
    public final wu b;

    public bc7(int i, wu wuVar) {
        super(i);
        this.b = wuVar;
    }

    @Override // mc7
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // mc7
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, x93.k(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // mc7
    public final void c(by5 by5Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) by5Var.b;
        wu wuVar = this.b;
        map.put(wuVar, valueOf);
        wuVar.addStatusListener(new dd7(by5Var, wuVar));
    }

    @Override // mc7
    public final void d(hb7 hb7Var) {
        try {
            wu wuVar = this.b;
            try {
                try {
                    wuVar.n(hb7Var.b);
                } catch (DeadObjectException e) {
                    wuVar.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                wuVar.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}

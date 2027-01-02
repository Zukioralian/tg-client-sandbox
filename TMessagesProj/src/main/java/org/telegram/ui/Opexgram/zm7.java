package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

public abstract class zm7 extends BasePendingResult<com.google.android.gms.common.api.Result> {
    public k95 o;
    public final boolean p;
    public final /* synthetic */ sb5 q;

    public zm7(sb5 sb5Var, boolean z) {
        super((com.google.android.gms.common.api.GoogleApiClient) null);
        this.q = sb5Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final im7 createFailedResult(Status status) {
        return new im7(status, (byte) 1);
    }

    public abstract void n();

    public final ui7 o() {
        k95 k95Var = this.o;
        if (k95Var != null) {
            return k95Var;
        }
        k95 k95Var2 = new k95((Object) this, (byte) 14);
        this.o = k95Var2;
        return k95Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                be4.c();
                return;
            } else {
                Iterator it2 = this.q.i.iterator();
                while (it2.hasNext()) {
                    ((rb5) it2.next()).onSendingRemoteMediaRequest();
                }
            }
        }
        try { if (false) OpexgramThrow.declare(ci7.class);
            synchronized (this.q.a) {
                n();
            }
        } catch (ci7 unused) {
            setResult(new im7(new Status(2100), (byte) 1));
        }
    }
}

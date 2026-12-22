package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_takeout;

public final class fo0 {
    public final int a;
    public final zp0 b;
    public final DispatchQueue c;
    public long d;
    public final ArrayList e = new ArrayList();
    public volatile boolean f;

    public fo0(zp0 zp0Var, DispatchQueue dispatchQueue) {
        this.a = zp0Var.a;
        this.b = zp0Var;
        this.c = dispatchQueue;
    }

    public final void a() {
        ArrayList arrayList;
        this.f = true;
        synchronized (this.e) {
            arrayList = new ArrayList(this.e);
            this.e.clear();
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) obj).intValue(), true);
            } catch (Throwable th) {
                FileLog.e("ChatExport: cancelling request failed", th);
            }
        }
    }

    public final void b(boolean z) {
        if (this.d == 0) {
            return;
        }
        df4.a();
        TL_takeout.account_finishTakeoutSession account_finishtakeoutsession = new TL_takeout.account_finishTakeoutSession();
        account_finishtakeoutsession.success = z;
        try {
            ConnectionsManager.getInstance(this.a).sendRequest(TL_takeout.wrap(this.d, account_finishtakeoutsession), new ab((byte) 5), 66560);
        } catch (Throwable th) {
            FileLog.e("ChatExport: finishTakeoutSession could not be sent", th);
        }
        this.d = 0L;
    }

    public final void c(TLObject tLObject, int i, eo0 eo0Var) {
        int sendRequest = ConnectionsManager.getInstance(this.a).sendRequest(tLObject, new wd(this, eo0Var, (byte) 17), i);
        synchronized (this.e) {
            this.e.add(Integer.valueOf(sendRequest));
        }
    }

    public final TLObject d(TLObject tLObject) {
        long j = this.d;
        return j != 0 ? TL_takeout.wrap(j, tLObject) : tLObject;
    }
}

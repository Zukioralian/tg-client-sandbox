package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

public final class x46 {
    public static final x46[] m = new x46[5];
    public final int a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public ArrayList d = new ArrayList();
    public ArrayList e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    public x46(int i) {
        this.a = i;
    }

    public static x46 a(int i) {
        x46[] x46VarArr = m;
        x46 x46Var = x46VarArr[i];
        if (x46Var != null) {
            return x46Var;
        }
        x46 x46Var2 = new x46(i);
        x46VarArr[i] = x46Var2;
        return x46Var2;
    }

    public static String b(TL_stars.StarsTransaction starsTransaction) {
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        return starsTransaction.id + '|' + starsTransaction.date + '|' + (starsAmount == null ? 0L : starsAmount.amount) + '|' + (starsTransaction.refund ? 1 : 0);
    }

    public final void c(boolean z) {
        if (this.f) {
            if (this.g || !z) {
                return;
            } else {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
        }
        int i = this.j + 1;
        this.j = i;
        boolean z2 = this.h && !z;
        this.f = true;
        this.g = !z2;
        this.i = false;
        this.e = new ArrayList();
        d();
        e(i, "", z2);
    }

    public final void d() {
        ArrayList arrayList = new ArrayList(this.b);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void e(int i, String str, boolean z) {
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 100;
        this.k = ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new ec2(this, i, z, (byte) 2));
    }
}

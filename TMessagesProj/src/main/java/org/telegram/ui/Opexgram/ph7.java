package org.telegram.ui.Opexgram;
import android.util.Log;
import java.util.Iterator;

public final class ph7 implements ui7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui7 b;
    public final /* synthetic */ ni7 c;

    public /* synthetic */ ph7(ni7 ni7Var, ui7 ui7Var, byte b) {
        this.a = b;
        this.c = ni7Var;
        this.b = ui7Var;
    }

    @Override // ui7
    public final void i(String str, long j, int i, wf8 wf8Var, long j2, long j3) {
        int i2;
        byte b = this.a;
        ni7 ni7Var = this.c;
        switch (b) {
            case 0:
                ni7Var.g = null;
                ui7 ui7Var = this.b;
                if (ui7Var != null) {
                    ui7Var.i(str, j, i, wf8Var, j2, j3);
                    break;
                }
                break;
            default:
                if (this.b != null) {
                    if (i == 2001) {
                        Object[] objArr = {Integer.valueOf(ni7Var.i)};
                        y03 y03Var = ni7Var.a;
                        Log.w(y03Var.a, y03Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                        Iterator it = ((sb5) ni7Var.h.b).i.iterator();
                        while (it.hasNext()) {
                            ((rb5) it.next()).zzh();
                        }
                        i2 = 2001;
                    } else {
                        i2 = i;
                    }
                    this.b.i(str, j, i2, wf8Var, j2, j3);
                    break;
                }
                break;
        }
    }

    @Override // ui7
    public final void l(String str, long j, long j2, long j3) {
        switch (this.a) {
            case 0:
                ui7 ui7Var = this.b;
                if (ui7Var != null) {
                    ui7Var.l(str, j, j2, j3);
                    break;
                }
                break;
            default:
                ui7 ui7Var2 = this.b;
                if (ui7Var2 != null) {
                    ui7Var2.l(str, j, j2, j3);
                    break;
                }
                break;
        }
    }
}

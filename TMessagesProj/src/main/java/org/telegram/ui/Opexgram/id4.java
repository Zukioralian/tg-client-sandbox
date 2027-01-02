package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.*;

public final /* synthetic */ class id4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld4 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ id4(ld4 ld4Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ld4Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.c instanceof TLGen_payments_StarsStatus) {
                    this.b.f = ((TLGen_payments_StarsStatus) this.c).balance;
                    this.b.f();
                }
                return;
            case 1:
                if (this.c instanceof TLGen_users_UserFull) {
                    this.b.c = pb4.f(this.c, false);
                    this.b.d = pb4.f(this.c, true);
                    this.b.e = true;
                    this.b.f();
                }
                return;
            case 2:
                if (this.c instanceof Vector) {
                    this.b.a = ((Vector) this.c).objects.size();
                } else if (this.b.a < 0) {
                    this.b.a = 0;
                }
                this.b.f();
                return;
            default:
                if (this.c instanceof TLGen_BotMenuButton) {
                    this.b.b = (TLGen_BotMenuButton) this.c;
                    this.b.f();
                }
                return;
        }
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.Stars.StarsController;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class o16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback2 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;

    public /* synthetic */ o16(Utilities.Callback2 callback2, boolean z, String str, byte b) {
        this.a = b;
        this.b = callback2;
        this.c = z;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                StarsController.opex_lambda$buy$31(this.b, this.c, this.d);
                break;
            case 1:
                StarsController.opex_lambda$buyGift$42(this.b, this.c, this.d);
                break;
            default:
                StarsController.opex_lambda$buyGiveaway$55(this.b, this.c, this.d);
                break;
        }
    }
}

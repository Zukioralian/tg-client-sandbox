package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.SlotsDrawable;

/* loaded from: classes2.dex */
public final /* synthetic */ class iw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SlotsDrawable b;

    public /* synthetic */ iw5(SlotsDrawable slotsDrawable, byte b) {
        this.a = b;
        this.b = slotsDrawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SlotsDrawable slotsDrawable = this.b;
        switch (b) {
            case 0:
                slotsDrawable.opex_lambda$setDiceNumber$5();
                break;
            case 1:
                slotsDrawable.opex_lambda$setDiceNumber$7();
                break;
            case 2:
                slotsDrawable.opex_lambda$setBaseDice$0();
                break;
            default:
                slotsDrawable.opex_lambda$setBaseDice$2();
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.ui.bots.AffiliateProgramFragment;

public final /* synthetic */ class j7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AffiliateProgramFragment b;

    public /* synthetic */ j7(AffiliateProgramFragment affiliateProgramFragment, byte b) {
        this.a = b;
        this.b = affiliateProgramFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AffiliateProgramFragment affiliateProgramFragment = this.b;
        switch (b) {
            case 0:
                affiliateProgramFragment.opex_lambda$update$6();
                break;
            case 1:
                affiliateProgramFragment.opex_lambda$new$7();
                break;
            default:
                affiliateProgramFragment.opex_lambda$createView$2();
                break;
        }
    }
}

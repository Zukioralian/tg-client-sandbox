package org.telegram.ui.Opexgram;

import org.telegram.ui.FiltersSetupActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class ww1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FiltersSetupActivity b;

    public /* synthetic */ ww1(FiltersSetupActivity filtersSetupActivity, byte b) {
        this.a = b;
        this.b = filtersSetupActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        FiltersSetupActivity filtersSetupActivity = this.b;
        switch (b) {
            case 0:
                filtersSetupActivity.lambda$updateRows$0();
                break;
            case 1:
                filtersSetupActivity.lambda$createView$7();
                break;
            case 2:
                filtersSetupActivity.lambda$onDefaultTabMoved$8();
                break;
            default:
                filtersSetupActivity.lambda$createView$2();
                break;
        }
    }
}

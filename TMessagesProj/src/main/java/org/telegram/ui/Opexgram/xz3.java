package org.telegram.ui.Opexgram;

import org.telegram.ui.NewContactBottomSheet;

/* loaded from: classes3.dex */
public final /* synthetic */ class xz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NewContactBottomSheet b;

    public /* synthetic */ xz3(NewContactBottomSheet newContactBottomSheet, byte b) {
        this.a = b;
        this.b = newContactBottomSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        NewContactBottomSheet newContactBottomSheet = this.b;
        switch (b) {
            case 0:
                newContactBottomSheet.opex_lambda$dismiss$25();
                break;
            default:
                newContactBottomSheet.opex_lambda$show$24();
                break;
        }
    }
}

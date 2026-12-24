package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ScrimOptions;

/* loaded from: classes2.dex */
public final /* synthetic */ class xf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ScrimOptions b;

    public /* synthetic */ xf0(ScrimOptions scrimOptions, byte b) {
        this.a = b;
        this.b = scrimOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ScrimOptions scrimOptions = this.b;
        switch (b) {
            case 0:
                scrimOptions.dismissFast();
                break;
            case 1:
                scrimOptions.dismiss();
                break;
            case 2:
                scrimOptions.lambda$dismissFast$4();
                break;
            case 3:
                scrimOptions.lambda$dismiss$2();
                break;
            case 4:
                scrimOptions.lambda$dismissFast$3();
                break;
            default:
                scrimOptions.lambda$dismiss$1();
                break;
        }
    }
}

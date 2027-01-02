package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.RLottieDrawable;

/* loaded from: classes2.dex */
public final /* synthetic */ class se0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RLottieDrawable b;

    public /* synthetic */ se0(RLottieDrawable rLottieDrawable, byte b) {
        this.a = b;
        this.b = rLottieDrawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RLottieDrawable rLottieDrawable = this.b;
        switch (b) {
            case 0:
                rLottieDrawable.restart();
                break;
            case 1:
                rLottieDrawable.opex_lambda$uiRunnableGenerateCacheImpl$2();
                break;
            case 2:
                rLottieDrawable.uiRunnableNoFrameImpl();
                break;
            case 3:
                rLottieDrawable.uiRunnableImpl();
                break;
            case 4:
                rLottieDrawable.uiRunnableGenerateCacheImpl();
                break;
            case 5:
                rLottieDrawable.uiRunnableCacheFinishedImpl();
                break;
            case 6:
                rLottieDrawable.loadFrameRunnableInternal();
                break;
            case 7:
                rLottieDrawable.checkChoreographerInternal();
                break;
            default:
                rLottieDrawable.start();
                break;
        }
    }
}

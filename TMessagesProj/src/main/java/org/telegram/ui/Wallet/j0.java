package org.telegram.ui.Wallet;

import android.graphics.Bitmap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

/* loaded from: classes4.dex */
public final /* synthetic */ class j0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                GramWalletWidget.lambda$showSignData$17((GramWalletWidget.Window) obj3, (ButtonWithCounterView) obj2, (ButtonWithCounterView) obj);
                break;
            case 1:
                WalletActivity.AnonymousClass26.lambda$onViewAttachedToWindow$0((Utilities.Callback2) obj3, (String[]) obj2, (boolean[]) obj);
                break;
            case 2:
                ((WalletCard2DView) obj3).lambda$new$1((WalletCard2DMaterial) obj2, (Runnable) obj);
                break;
            default:
                ((WalletGiftStickers.Sticker) obj3).lambda$outline$1((int[]) obj2, (Bitmap) obj);
                break;
        }
    }
}

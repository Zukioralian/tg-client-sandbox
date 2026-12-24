package org.telegram.ui.Wallet;

import android.graphics.Bitmap;
import org.telegram.ui.Opexgram.q47;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n(GramWalletStreaming.AnonymousClass2 anonymousClass2, q47 q47Var, int i) {
        this.c = anonymousClass2;
        this.d = q47Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((GramWalletStreaming.AnonymousClass2) obj2).lambda$onTextMessage$1((q47) obj, i);
                break;
            default:
                ((WalletCard2DMaterial) obj2).lambda$setIcon$2(i, (Bitmap[]) obj);
                break;
        }
    }

    public /* synthetic */ n(WalletCard2DMaterial walletCard2DMaterial, int i, Bitmap[] bitmapArr) {
        this.c = walletCard2DMaterial;
        this.b = i;
        this.d = bitmapArr;
    }
}

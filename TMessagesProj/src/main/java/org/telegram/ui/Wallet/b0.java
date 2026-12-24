package org.telegram.ui.Wallet;

import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BottomSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                GramWalletWidget.lambda$showGuarded$25((GramWalletWidget.Window) obj2, (BottomSheet) obj);
                break;
            case 1:
                ((WalletCardComponent.AnonymousClass1) obj2).lambda$onDraw$0((Canvas) obj);
                break;
            case 2:
                ((WalletCardComponent.AnonymousClass3) obj2).lambda$onDraw$0((Canvas) obj);
                break;
            case 3:
                ((WalletCardComponent.AnonymousClass4) obj2).lambda$onDraw$0((Canvas) obj);
                break;
            default:
                ((WalletGiftStickers) obj2).lambda$loadCard$8((TLRPC.UserFull) obj);
                break;
        }
    }
}

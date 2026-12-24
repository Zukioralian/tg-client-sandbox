package org.telegram.ui.Wallet;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes4.dex */
public final /* synthetic */ class r0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ r0(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean lambda$$0;
        boolean lambda$$02;
        boolean syncRotation;
        boolean lambda$$03;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                lambda$$0 = ((WalletActivity.AnonymousClass6) view).lambda$$0();
                return lambda$$0;
            case 1:
                lambda$$02 = ((WalletActivity.AnonymousClass9) view).lambda$$0();
                return lambda$$02;
            case 2:
                syncRotation = ((WalletGiftStickers) view).syncRotation();
                return syncRotation;
            default:
                lambda$$03 = ((WalletSendEnterAmount.AnonymousClass2) view).lambda$$0();
                return lambda$$03;
        }
    }
}

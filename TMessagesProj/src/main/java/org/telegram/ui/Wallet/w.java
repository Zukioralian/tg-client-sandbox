package org.telegram.ui.Wallet;

import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

/* loaded from: classes4.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w(GramWalletWidget.Window window, ButtonWithCounterView buttonWithCounterView, int[] iArr, ButtonWithCounterView buttonWithCounterView2) {
        this.a = (byte) 0;
        this.b = window;
        this.c = buttonWithCounterView;
        this.e = iArr;
        this.d = buttonWithCounterView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                GramWalletWidget.lambda$showTransaction$2((GramWalletWidget.Window) obj4, (ButtonWithCounterView) obj3, (int[]) obj, (ButtonWithCounterView) obj2);
                break;
            case 1:
                ((WalletEngine2) obj4).lambda$prepareRotateKey$37((Utilities.Callback4) obj3, (WalletEngine2.PreparedRotation) obj2, (String) obj);
                break;
            case 2:
                ((WalletEngine2) obj4).lambda$rotateKey$55((WalletEngine2.RotationCallbacks) obj3, (byte[]) obj2, (String) obj);
                break;
            default:
                ((WalletEngine2.SendCallbacks) obj4).lambda$dispatch$0((WalletEngine2.SendPhase) obj3, (String) obj2, (String) obj);
                break;
        }
    }

    public /* synthetic */ w(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = str;
    }
}

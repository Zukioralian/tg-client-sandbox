package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes4.dex */
public final /* synthetic */ class ob2 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ob2(StarGiftSheet starGiftSheet, boolean z, Browser.Progress progress, Runnable runnable, DialogInterface dialogInterface) {
        this.a = 1;
        this.c = starGiftSheet;
        this.b = z;
        this.d = progress;
        this.e = runnable;
        this.f = dialogInterface;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                GramWalletTonConnect.p((GramWalletTonConnect) obj5, (GramWalletTonConnect.Pending) obj4, (w92) obj3, this.b, (GramWallet.SecretPhrase) obj2, (byte[]) obj);
                break;
            default:
                ((StarGiftSheet) obj5).lambda$startTONTransfer$195(this.b, (Browser.Progress) obj4, (Runnable) obj3, (DialogInterface) obj2, (Boolean) obj);
                break;
        }
    }

    public /* synthetic */ ob2(GramWalletTonConnect gramWalletTonConnect, GramWalletTonConnect.Pending pending, w92 w92Var, boolean z, GramWallet.SecretPhrase secretPhrase) {
        this.a = 0;
        this.c = gramWalletTonConnect;
        this.d = pending;
        this.e = w92Var;
        this.b = z;
        this.f = secretPhrase;
    }
}

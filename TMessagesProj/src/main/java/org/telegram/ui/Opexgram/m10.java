package org.telegram.ui.Opexgram;
import android.content.Context;
import java.io.File;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.bots.BotShareSheet;

public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object p;

    public /* synthetic */ m10(AlertDialog alertDialog, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, Theme.ResourcesProvider resourcesProvider, Runnable runnable, Utilities.Callback2 callback2) {
        this.a = 0;
        this.d = alertDialog;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.l = resourcesProvider;
        this.n = runnable;
        this.p = callback2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject payload = this.f;
        Object obj = this.p;
        Object obj2 = this.n;
        Object obj3 = this.e;
        Object obj4 = this.l;
        Object obj5 = this.h;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                BotShareSheet.n0((AlertDialog) obj6, (Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) payload, (File[]) obj5, (Theme.ResourcesProvider) obj4, (Runnable) obj2, (Utilities.Callback2) obj);
                break;
            case 1:
                GramWalletTonConnect.p0((GramWalletTonConnect) obj6, (TL_wallet.tonConnectPending) obj3, (TL_wallet.tonConnectRequest) payload, (GramWallet.SecretPhrase) obj5, (String) obj4, (byte[]) obj2, (mb2) obj, this.b, this.c);
                break;
            default:
                JoinCallAlert.opex_lambda$open$3((AlertDialog) obj6, this.f, (AccountInstance) obj5, (JoinCallAlert.JoinCallAlertDelegate) obj4, this.b, (Context) obj3, (BaseFragment) obj2, this.c, (TLRPC.Peer) obj);
                break;
        }
    }

    public /* synthetic */ m10(AlertDialog alertDialog, TLObject tLObject, AccountInstance accountInstance, JoinCallAlert.JoinCallAlertDelegate joinCallAlertDelegate, long j, Context context, BaseFragment baseFragment, int i, TLRPC.Peer peer) {
        this.a = 2;
        this.d = alertDialog;
        this.f = tLObject;
        this.h = accountInstance;
        this.l = joinCallAlertDelegate;
        this.b = j;
        this.e = context;
        this.n = baseFragment;
        this.c = i;
        this.p = peer;
    }

    public /* synthetic */ m10(GramWalletTonConnect gramWalletTonConnect, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, GramWallet.SecretPhrase secretPhrase, String str, byte[] bArr, mb2 mb2Var, long j, int i) {
        this.a = 1;
        this.d = gramWalletTonConnect;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = secretPhrase;
        this.l = str;
        this.n = bArr;
        this.p = mb2Var;
        this.b = j;
        this.c = i;
    }
}

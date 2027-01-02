package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Wallet.GramWalletStorage;

public final /* synthetic */ class wb implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wb(Context context, String str, long j, boolean z, Browser.Progress progress) {
        this.d = context;
        this.e = str;
        this.b = j;
        this.c = z;
        this.f = progress;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                AlertsCreator.E((Context) obj3, (String) obj2, this.b, this.c, (Browser.Progress) obj);
                break;
            case 1:
                AudioPlayerAlert.S0((AudioPlayerAlert) obj3, this.b, this.c, (TLRPC.Document) obj2, (Runnable) obj);
                break;
            case 2:
                GramWalletStorage.f((GramWalletStorage) obj3, this.b, (String) obj2, this.c, (Utilities.Callback) obj);
                break;
            case 3:
                ((MessagesStorage) obj3).opex_lambda$getDialogReadMax$279(this.c, this.b, (Integer[]) obj2, (CountDownLatch) obj);
                break;
            default:
                xa4 xa4Var = (xa4) obj3;
                ib4 ib4Var = (ib4) obj2;
                gg ggVar = (gg) obj;
                if (!this.c) {
                    if (ib4Var != null) {
                        lb4.b(this.b, ib4Var);
                    }
                    if (ggVar == null) {
                        str = "network";
                    } else {
                        str = "http " + ggVar.b;
                    }
                    xa4Var.run(str);
                    break;
                } else {
                    xa4Var.run(null);
                    lb4.n(true);
                    break;
                }
        }
    }

    public /* synthetic */ wb(MessagesStorage messagesStorage, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.d = messagesStorage;
        this.c = z;
        this.b = j;
        this.e = numArr;
        this.f = countDownLatch;
    }

    public /* synthetic */ wb(AudioPlayerAlert audioPlayerAlert, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.d = audioPlayerAlert;
        this.b = j;
        this.c = z;
        this.e = document;
        this.f = runnable;
    }

    public /* synthetic */ wb(GramWalletStorage gramWalletStorage, long j, String str, boolean z, Utilities.Callback callback) {
        this.d = gramWalletStorage;
        this.b = j;
        this.e = str;
        this.c = z;
        this.f = callback;
    }

    public /* synthetic */ wb(boolean z, xa4 xa4Var, ib4 ib4Var, long j, gg ggVar) {
        this.c = z;
        this.d = xa4Var;
        this.e = ib4Var;
        this.b = j;
        this.f = ggVar;
    }
}

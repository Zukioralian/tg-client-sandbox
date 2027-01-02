package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.bots.BotBiometry;

/* loaded from: classes4.dex */
public final /* synthetic */ class m00 implements Utilities.Callback3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m00(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback3
    public final void run(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                ((BotBiometry) obj5).opex_lambda$requestToken$0((Utilities.Callback2) obj4, (Boolean) obj, (ix) obj2, (androidx.biometric.BiometricPrompt.CryptoObject) obj3);
                break;
            case 1:
                ((ChatEditActivity) obj5).opex_lambda$createView$26((View) obj4, (Boolean) obj, (Boolean) obj2, (Boolean) obj3);
                break;
            case 2:
                ((GramWallet) obj5).opex_lambda$getSecretPhrase$57((Utilities.Callback2) obj4, (TL_wallet.secretPhraseParts) obj, (TLRPC.TL_error) obj2, (TLRPC.InputCheckPasswordSRP) obj3);
                break;
            default:
                ((LiveCommentsView) obj5).opex_lambda$new$3((LiveCommentsView.Message) obj4, (Boolean) obj, (Boolean) obj2, (Boolean) obj3);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;

import android.text.style.CharacterStyle;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes3.dex */
public final /* synthetic */ class ig0 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ig0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        Object obj6 = this.d;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ((ChatActivity) obj7).opex_lambda$didPressTonAddress$474((boolean[]) obj6, (Browser.Progress) obj5, (TLGen_User[]) obj4, (i80) obj3, (TLGen_WalletUserAddress) obj, (String) obj2);
                break;
            case 1:
                ((ChatActivity) obj7).opex_lambda$didLongPressUsername$484((Browser.Progress) obj5, (ChatMessageCell) obj6, (String) obj4, (CharacterStyle) obj3, (TLObject) obj, (Boolean) obj2);
                break;
            case 2:
                ((ChatActivity) obj7).opex_lambda$loadFullRichMessage$439((Browser.Progress) obj5, (int[]) obj6, (ChatMessageCell) obj4, (MessageObject) obj3, (TLGen_messages_Messages) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                GramWallet.V((GramWallet) obj7, (ui1) obj6, (GramWallet.PreparedDisableBackup) obj5, (GramWallet.SecretPhrase) obj4, (TL_wallet.walletTransaction) obj3, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                GramWallet.y((GramWallet) obj7, (TL_wallet.walletTransaction) obj6, (SendMessagesHelper) obj5, (MessageObject) obj4, (Runnable) obj3, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 5:
                GramWalletTonConnect.h0((GramWalletTonConnect) obj7, (Utilities.Callback) obj6, (TLGen_TonConnectSession) obj5, (String) obj4, (byte[]) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 6:
                GramWalletTonConnect.E0((GramWalletTonConnect) obj7, (Utilities.Callback) obj6, (GramWalletTonConnect.Pending) obj5, (GramWallet.SecretPhrase) obj4, (TLMethod_wallet_sendTransfer) obj3, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                ((NewsLinks) obj7).opex_lambda$showUsernameMenu$12((Browser.Progress) obj5, (LinkSpanDrawable.LinksTextView) obj6, (String) obj4, (CharacterStyle) obj3, (TLObject) obj, (Boolean) obj2);
                break;
            default:
                ((NewsLinks) obj7).opex_lambda$showTonAddressMenu$30((boolean[]) obj6, (Browser.Progress) obj5, (TLGen_User[]) obj4, (i80) obj3, (TLGen_WalletUserAddress) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ ig0(Object obj, Browser.Progress progress, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = progress;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}

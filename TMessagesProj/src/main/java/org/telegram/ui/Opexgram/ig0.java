package org.telegram.ui.Opexgram;

import android.text.style.CharacterStyle;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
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
                ChatActivity chat = (ChatActivity) obj7;
                boolean[] cancelled = (boolean[]) obj6;
                Browser.Progress progress = (Browser.Progress) obj5;
                TLRPC.User[] user = (TLRPC.User[]) obj4;
                i80 open = (i80) obj3;
                TL_wallet.walletUserAddress address = (TL_wallet.walletUserAddress) obj;
                if (cancelled[0]) {
                    return;
                }
                if (progress != null) {
                    progress.end();
                }
                user[0] = address != null && address.user_id != 0 ? chat.getMessagesController().getUser(address.user_id) : null;
                open.run();
                break;
            case 1:
                ((ChatActivity) obj7).lambda$didLongPressUsername$484((Browser.Progress) obj5, (ChatMessageCell) obj6, (String) obj4, (CharacterStyle) obj3, (TLObject) obj, (Boolean) obj2);
                break;
            case 2:
                ((ChatActivity) obj7).lambda$loadFullRichMessage$439((Browser.Progress) obj5, (int[]) obj6, (ChatMessageCell) obj4, (MessageObject) obj3, (TLRPC.messages_Messages) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                ((GramWallet) obj7).lambda$disableBackup$18((ui1) obj6, (GramWallet.PreparedDisableBackup) obj5, (GramWallet.SecretPhrase) obj4, (TL_wallet.walletTransaction) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                ((GramWallet) obj7).lambda$send$42((TL_wallet.walletTransaction) obj6, (SendMessagesHelper) obj5, (MessageObject) obj4, (Runnable) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 5:
                ((GramWalletTonConnect) obj7).lambda$disconnectSessionOnUIThread$15((Utilities.Callback) obj6, (TL_wallet.tonConnectSession) obj5, (String) obj4, (byte[]) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 6:
                ((GramWalletTonConnect) obj7).lambda$broadcast$65((Utilities.Callback) obj6, (GramWalletTonConnect.Pending) obj5, (GramWallet.SecretPhrase) obj4, (TL_wallet.sendTransfer) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                ((NewsLinks) obj7).lambda$showUsernameMenu$12((Browser.Progress) obj5, (LinkSpanDrawable.LinksTextView) obj6, (String) obj4, (CharacterStyle) obj3, (TLObject) obj, (Boolean) obj2);
                break;
            default:
                ((NewsLinks) obj7).lambda$showTonAddressMenu$30((boolean[]) obj6, (Browser.Progress) obj5, (TLRPC.User[]) obj4, (i80) obj3, (TL_wallet.walletUserAddress) obj, (String) obj2);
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

package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.ScannedLinkPreview;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletSendSelectSender;
import org.telegram.ui.Wallet.WalletTonConnectSessionsFragment;
import org.telegram.utils.twidget.WidgetProfileDebug;
import org.telegram.utils.twidget.WidgetSandboxSession;

/* loaded from: classes4.dex */
public final /* synthetic */ class ck5 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ck5(AlertDialog alertDialog, Utilities.Callback callback, TLRPC.InputPeer inputPeer) {
        this.a = (byte) 8;
        this.d = alertDialog;
        this.c = callback;
        this.b = inputPeer;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ScannedLinkPreview.ResolvedLink.lambda$resolve$0((Utilities.Callback) obj4, (MessagesController) obj3, (String) obj2, (Long) obj);
                break;
            case 1:
                ((SelectAnimatedEmojiDialog) obj4).lambda$search$30((String) obj2, (ArrayList) obj3, (Runnable) obj);
                break;
            case 2:
                ((SelectAnimatedEmojiDialog) obj4).lambda$search$24((LinkedHashSet) obj3, (Runnable) obj2, (ArrayList) obj);
                break;
            case 3:
                ((StarGiftSheet) obj4).lambda$openTransfer$159((Long) obj3, (GiftRecipientSheet[]) obj2, (Browser.Progress) obj);
                break;
            case 4:
                ((StarGiftSheet) obj4).lambda$depositWalletGift$186((Browser.Progress) obj3, (GiftRecipientSheet) obj2, (String) obj);
                break;
            case 5:
                ((StarGiftSheet) obj4).lambda$openTransfer$158((Browser.Progress) obj3, (GiftRecipientSheet[]) obj2, (TLRPC.TL_error) obj);
                break;
            case 6:
                StickersDialogs.lambda$showNameEditorDialog$1((AlertDialog) obj4, (AlertDialog) obj3, (EditTextBoldCursor) obj2, (Boolean) obj);
                break;
            case 7:
                ((StoryEntry) obj4).lambda$setupGradient$7((Bitmap) obj3, (Runnable) obj2, (int[]) obj);
                break;
            case 8:
                StoryPrivacyBottomSheet.ChoosePeerSheet.lambda$new$0((AlertDialog) obj3, (Utilities.Callback) obj4, (TLRPC.InputPeer) obj2, (Boolean) obj);
                break;
            case 9:
                WalletActivity.lambda$createTransactionSheetContent$89((TL_wallet.walletTransaction) obj4, (a17) obj3, (TL_wallet.walletTransaction[]) obj2, (TL_wallet.walletTransaction) obj);
                break;
            case 10:
                WalletActivity.lambda$createTransactionSheetContent$90((ButtonWithCounterView) obj4, (NewBottomSheet[]) obj3, (Theme.ResourcesProvider) obj2, (String) obj);
                break;
            case 11:
                ((WalletKeysBackupFragment) obj4).lambda$onClick$32((GramWallet) obj3, (ArrayList) obj2, (Utilities.Callback) obj);
                break;
            case 12:
                ((WalletSendSelectSender) obj4).lambda$selectRecipient$4((GramWallet) obj3, (TLRPC.User) obj2, (String) obj);
                break;
            case 13:
                WalletSendSelectSender.lambda$fillItems$23((TLRPC.User) obj4, (CharSequence) obj3, (CharSequence) obj2, (View) obj);
                break;
            case 14:
                WalletTonConnectSessionsFragment.lambda$openSessionSheet$2((ButtonWithCounterView) obj4, (NewBottomSheet) obj3, (Theme.ResourcesProvider) obj2, (String) obj);
                break;
            default:
                WidgetProfileDebug.lambda$watch$0((WidgetSandboxSession) obj4, (boolean[]) obj3, (String) obj2, (String) obj);
                break;
        }
    }

    public /* synthetic */ ck5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ ck5(SelectAnimatedEmojiDialog selectAnimatedEmojiDialog, String str, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = selectAnimatedEmojiDialog;
        this.b = str;
        this.d = arrayList;
    }
}

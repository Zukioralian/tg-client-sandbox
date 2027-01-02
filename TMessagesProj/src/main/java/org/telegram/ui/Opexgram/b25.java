package org.telegram.ui.Opexgram;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.TelegramMediaSession;
import org.telegram.messenger.UserNameResolver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv.pageTableCell;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stars.TL_starGiftCollection;
import org.telegram.tgnet.tl.TL_stories.StoryItem;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.ReactedHeaderView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.SlotsDrawable;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.ThemeSmallPreviewView;
import org.telegram.ui.Components.TranscribeButton;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.recorder.StoryPrivacySelector;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletImportFragment;
import org.telegram.ui.Wallet.WalletTestPhraseFragment;
import org.telegram.ui.Wallet.WalletWordCell;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichTableCell;
import org.telegram.utils.twidget.WidgetSandboxSession;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class b25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b25(int i, Utilities.Callback callback, GramWallet gramWallet) {
        this.a = (byte) 24;
        this.b = i;
        this.c = callback;
        this.d = gramWallet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ProfileActivity.A1((ProfileActivity) obj2, (String) obj, i);
                break;
            case 1:
                ((ProfileGiftsContainer) obj2).opex_lambda$new$6(i, (TL_stars.TL_starGiftCollection) obj);
                break;
            case 2:
                AndroidUtilities.runOnUIThread(new b25(obj2, i, (Object) a75.e((Bitmap) obj), (byte) 3));
                break;
            case 3:
                i75 i75Var = (i75) obj2;
                File file = (File) obj;
                ArrayList arrayList = i75Var.v;
                if (i75Var.L == i) {
                    i75Var.L = -1;
                }
                if (i == i75Var.M) {
                    File file2 = i75Var.I;
                    if (file2 != null && file2 != i75Var.J && !file2.equals(file)) {
                        i75Var.I.delete();
                    }
                    i75Var.I = file;
                    i75Var.K = i;
                    i75Var.w0();
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList.clear();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        ((Utilities.Callback) obj3).run(file);
                    }
                    break;
                } else {
                    if (file != null) {
                        file.delete();
                    }
                    if (!arrayList.isEmpty()) {
                        i75Var.m0();
                        break;
                    }
                }
                break;
            case 4:
                ReactedHeaderView.g((ReactedHeaderView) obj2, i, (TLRPC.TL_messages_messageReactionsList) obj);
                break;
            case 5:
                ReportBottomSheet.M0((Runnable) obj2, (BulletinFactory) obj, i);
                break;
            case 6:
                RichEditorListView.opex_lambda$applyEditInsideTable$91((RichTableCell) obj2, (TL_iv.pageTableCell) obj, i);
                break;
            case 7:
                SecretChatHelper.o((SecretChatHelper) obj2, (TLRPC.Message) obj, i);
                break;
            case 8:
                ((SendGiftSheet) obj2).opex_lambda$scheduleStarGift$7((Integer) obj, i);
                break;
            case 9:
                ShareAlert.ShareSearchAdapter.a((ShareAlert.ShareSearchAdapter) obj2, i, (ArrayList) obj);
                break;
            case 10:
                SharedMediaLayout.A0((SharedMediaLayout) obj2, i, (RecyclerListView) obj);
                break;
            case 11:
                SharedMediaLayout.q((SharedMediaLayout) obj2, i, (TL_stories.StoryItem) obj);
                break;
            case 12:
                SlotsDrawable.s((SlotsDrawable) obj2, i, (ChatMessageCell) obj);
                break;
            case 13:
                ((StarGiftSheet.CraftTopView) obj2).opex_lambda$playAnimation$9(i, (TL_stars.StarGift) obj);
                break;
            case 14:
                StarsController.M0((StarsController) obj2, i, (TLObject) obj);
                break;
            case 15:
                StarsIntroActivity.opex_lambda$showTransactionSheet$41((Context) obj2, i, (String) obj);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StoryPrivacySelector.opex_lambda$getSaved$5((MessagesStorage) obj2, (HashSet) obj, i);
                break;
            case 17:
                SuggestEmojiView.f((SuggestEmojiView) obj2, (String) obj, i);
                break;
            case 18:
                TelegramMediaSession.b((TelegramMediaSession) obj2, (MessagesStorage) obj, i);
                break;
            case 19:
                ThemeEditorView.EditorAlert.SearchAdapter.a((ThemeEditorView.EditorAlert.SearchAdapter) obj2, (String) obj, i);
                break;
            case 20:
                ThemeSmallPreviewView.f((ThemeSmallPreviewView) obj2, (ChatThemeBottomSheet.ChatThemeItem) obj, i);
                break;
            case 21:
                TodoItemMenu.n((TodoItemMenu) obj2, (Utilities.Callback) obj, i);
                break;
            case 22:
                TranscribeButton.k((MessageObject) obj2, (ChatMessageCell.ChatMessageCellDelegate) obj, i);
                break;
            case 23:
                UserNameResolver.a((UserNameResolver) obj2, (String) obj, i);
                break;
            case 24:
                WalletActivity.opex_lambda$openOnramp$49(i, (Utilities.Callback) obj2, (GramWallet) obj);
                break;
            case 25:
                WalletActivity.opex_lambda$createTransactionSheetContent$95((Context) obj2, i, (TL_wallet.walletTransaction[]) obj);
                break;
            case 26:
                ((WalletImportFragment) obj2).opex_lambda$rebuildCells$6(i, (WalletWordCell) obj);
                break;
            case 27:
                ((WalletTestPhraseFragment) obj2).opex_lambda$createView$2(i, (WalletWordCell) obj);
                break;
            default:
                ((WidgetSandboxSession) obj2).opex_lambda$onWorkerSignal$8(i, (String) obj);
                break;
        }
    }

    public /* synthetic */ b25(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ b25(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

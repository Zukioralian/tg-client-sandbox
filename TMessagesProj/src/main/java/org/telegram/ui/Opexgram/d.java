package org.telegram.ui.Opexgram;
import android.content.Context;
import android.util.Pair;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.CacheFetcher;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.SimpleTextView;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.bots.BotShareSheet;
import org.telegram.ui.community.CommunityUtils;

public final /* synthetic */ class d implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d(int i, BaseFragment baseFragment, Browser.Progress progress, AlertDialog alertDialog) {
        this.a = (byte) 6;
        this.d = i;
        this.b = baseFragment;
        this.c = progress;
        this.e = alertDialog;
    }

    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                AIEditorAlert.E0((AIEditorAlert) obj5, (SimpleTextView) obj4, this.d, (TLMethod_messages_composeMessageWithAI) obj3, (TLGen_messages_ComposedMessageWithAI) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                AIEditorAlert.n0((AIEditorAlert) obj5, (SimpleTextView) obj4, this.d, (TLMethod_messages_composeRichMessageWithAI) obj3, (TLGen_messages_ComposedRichMessageWithAI) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                ArticleViewer.V((ArticleViewer.BlockChannelCell) obj5, this.d, (TLMethod_channels_joinChannel) obj4, (TLGen_Chat) obj3, (TLGen_messages_ChatInviteJoinResult) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                BotShareSheet.p0((int[]) obj5, (Utilities.Callback) obj4, (NotificationCenter.NotificationCenterDelegate[]) obj3, this.d, (TLGen_messages_WebPagePreview) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                CacheFetcher.b((CacheFetcher) obj5, (Pair) obj4, this.e, this.d, (Long) obj, obj2);
                break;
            case 5:
                CommunityUtils.f((AlertDialog[]) obj5, (BaseFragment) obj4, this.d, (TLGen_Chat) obj3, (ArrayList) obj, (TLRPC.TL_error) obj2);
                break;
            case 6:
                GiftOfferSheet.opex_lambda$openOfferAcceptAlert$10(this.d, (BaseFragment) obj5, (Browser.Progress) obj4, (AlertDialog) obj3, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                PasskeysActivity.f((ButtonWithCounterView) obj5, (Context) obj4, (BottomSheet) obj3, this.d, (TLGen_Passkey) obj, (String) obj2);
                break;
            case 8:
                TranslateAlert2.k0((boolean[]) obj5, (ArrayList) obj4, this.d, (Utilities.Callback2) obj3, (String) obj, (Boolean) obj2);
                break;
            default:
                WalletActivity.opex_lambda$createTransactionSheetContent$64((Runnable[]) obj5, (TextView[]) obj4, this.d, (Theme.ResourcesProvider) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ d(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }

    public /* synthetic */ d(ArticleViewer.BlockChannelCell blockChannelCell, int i, TLMethod_channels_joinChannel tL_channels_joinChannel, TLGen_Chat chat) {
        this.a = (byte) 2;
        this.b = blockChannelCell;
        this.d = i;
        this.c = tL_channels_joinChannel;
        this.e = chat;
    }
}

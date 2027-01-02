package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import org.telegram.tgnet.tl.TL_stars;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.SearchDownloadsContainer;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.spoilers.SpoilersTextView;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesController;
import org.webrtc.PeerConnectionFactory;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.*;
public final /* synthetic */ class fl5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fl5(SharedMediaLayout.MediaSearchAdapter mediaSearchAdapter, String str, ArrayList arrayList) {
        this.a = (byte) 9;
        this.c = mediaSearchAdapter;
        this.d = str;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SearchAdapterHelper.a((SearchAdapterHelper) obj3, (ArrayList) obj2, (HashMap) obj);
                break;
            case 1:
                SearchDownloadsContainer.a((SearchDownloadsContainer) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 2:
                SecretChatHelper.t((SecretChatHelper) obj3, (TLRPC.EncryptedChat) obj2, (TLRPC.EncryptedChat) obj);
                break;
            case 3:
                SecretMediaViewer.l((SecretMediaViewer) obj3, (Runnable) obj2, (MessageObject) obj);
                break;
            case 4:
                SendMessagesHelper.a((SendMessagesHelper) obj3, (TLRPC.TL_error) obj2, (TLMethod_messages_forwardMessages) obj);
                break;
            case 5:
                SendMessagesHelper.h1((SendMessagesHelper) obj3, (String) obj2, (Runnable) obj);
                break;
            case 6:
                ShareAlert.L0((ShareAlert) obj3, (TLObject) obj2, (Context) obj);
                break;
            case 7:
                SharedMediaLayout.t((SharedMediaLayout) obj3, (String) obj2, (BaseFragment) obj);
                break;
            case 8:
                SharedMediaLayout.R((SharedMediaLayout) obj3, (TL_stories.StoryItem) obj2, (ItemOptions) obj);
                break;
            case 9:
                SharedMediaLayout.MediaSearchAdapter.e((SharedMediaLayout.MediaSearchAdapter) obj3, (String) obj, (ArrayList) obj2);
                break;
            case 10:
                SpoilersTextView.c((SpoilersTextView) obj3, (LinkSpanDrawable) obj2, (ClickableSpan) obj);
                break;
            case 11:
                ((StarGiftSheet) obj3).opex_lambda$openTransfer$160((Long) obj2, (GiftRecipientSheet[]) obj);
                break;
            case 12:
                ((StarGiftSheet) obj3).opex_lambda$repollMessage$108((TLObject) obj2, (MessageObject) obj);
                break;
            case 13:
                ((StarGiftSheet) obj3).opex_lambda$onResellPressed$32((Browser.Progress) obj2, (TL_stars.TL_starGiftUnique) obj);
                break;
            case 14:
                ((StarGiftSheet) obj3).opex_lambda$onResellPressed$34((Browser.Progress) obj2, (TLRPC.TL_error) obj);
                break;
            case 15:
                StarGiftSheet.opex_lambda$showGiftMovedBulletin$192((Runnable) obj3, (TLRPC.Document) obj2, (CharSequence) obj);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((StarGiftSheet) obj3).opex_lambda$show$128((AlertDialog) obj2, (MessageObject) obj);
                break;
            case 17:
                ((StarGiftSheet) obj3).opex_lambda$set$65((TL_stars.TL_starGiftUnique) obj2, (String) obj);
                break;
            case 18:
                StarsController.K0((StarsController) obj3, (TLObject) obj2, (Runnable) obj);
                break;
            case 19:
                StarsController.p0((StarsController) obj3, (HashSet) obj2, (Runnable) obj);
                break;
            case 20:
                StarsController.h1((StarsController) obj3, (boolean[]) obj2, (Utilities.Callback) obj);
                break;
            case 21:
                StarsController.q0((StarsController) obj3, (boolean[]) obj2, (NotificationCenter.NotificationCenterDelegate[]) obj);
                break;
            case 22:
                StarsController.A0((StarsController) obj3, (boolean[]) obj2, (Utilities.Callback2) obj);
                break;
            case 23:
                StarsIntroActivity.opex_lambda$showMediaPriceSheet$98((boolean[]) obj3, (EditTextBoldCursor) obj2, (BottomSheet[]) obj);
                break;
            case 24:
                StickersAlert.w0((StickersAlert) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 25:
                StickersAlert.O0((StickersAlert) obj3, (ArrayList) obj2, (Boolean) obj);
                break;
            case 26:
                StickersAlert.L0((StickersAlert) obj3, (String) obj2, (SendMessagesHelper.ImportingSticker) obj);
                break;
            case 27:
                TLObject tLObject = (TLObject) obj;
                StickersAlert.k1(tLObject, (TLRPC.TL_error) obj2, (StickersAlert) obj3);
                break;
            case 28:
                TextView textView = (TextView) obj;
                StickersAlert.Q0(textView, (String) obj2, (StickersAlert) obj3);
                break;
            default:
                ((StoriesController) obj3).opex_lambda$checkStoryLimit$28((TLObject) obj2, (TLRPC.TL_error) obj);
                break;
        }
    }

    public /* synthetic */ fl5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}

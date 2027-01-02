package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.KeyEvent;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities$Callback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class mm2 implements Utilities$Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mm2(MessagesController messagesController, AlertDialog alertDialog, BaseFragment baseFragment, Runnable runnable, long j, Runnable runnable2) {
        this.a = (byte) 1;
        this.d = messagesController;
        this.b = alertDialog;
        this.e = baseFragment;
        this.f = runnable;
        this.c = j;
        this.g = runnable2;
    }

    @Override // org.telegram.messenger.Utilities$Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((InviteLinkBottomSheet) obj6).lambda$new$1((AlertDialog) obj5, (Context) obj4, this.c, (TLRPC.TL_chatInviteExported) obj3, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj);
                break;
            case 1:
                MessagesController.A7((MessagesController) obj6, (AlertDialog) obj5, (BaseFragment) obj4, (Runnable) obj3, this.c, (Runnable) obj2, (TL_account.contentSettings) obj);
                break;
            case 2:
                StarGiftSheet.x4((StarGiftSheet) obj6, (boolean[]) obj4, (AlertDialog) obj5, (GiftRecipientSheet) obj3, this.c, (TL_stars.starGiftDepositPayload) obj2, (Long) obj);
                break;
            default:
                ((TopicsTabsView) obj6).lambda$showTopicOptions$10((ActionBarMenuSubItem) obj5, (ItemOptions) obj4, this.c, (TLRPC.User) obj3, (TLRPC.Chat) obj2, (TLRPC.ChannelParticipant) obj);
                break;
        }
    }

    public /* synthetic */ mm2(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }

    public /* synthetic */ mm2(StarGiftSheet starGiftSheet, boolean[] zArr, AlertDialog alertDialog, GiftRecipientSheet giftRecipientSheet, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = starGiftSheet;
        this.e = zArr;
        this.b = alertDialog;
        this.f = giftRecipientSheet;
        this.c = j;
        this.g = stargiftdepositpayload;
    }
}

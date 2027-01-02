package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_allStickers;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.BulletinFactory;

public final /* synthetic */ class fi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;

    public /* synthetic */ fi1(ArrayList arrayList, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr, MessageObject messageObject, BaseFragment baseFragment, int i, int i2, ChatMessageCell chatMessageCell) {
        this.a = (byte) 4;
        this.l = arrayList;
        this.b = tL_messageMediaPoll;
        this.e = bArr;
        this.f = messageObject;
        this.h = baseFragment;
        this.c = i;
        this.d = i2;
        this.n = chatMessageCell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        Object obj6 = this.l;
        switch (b) {
            case 0:
                DialogsSearchAdapter.p((DialogsSearchAdapter) obj5, this.c, this.d, (TLRPC.TL_error) obj4, (String) obj3, (TLObject) obj2, (TLRPC.TL_messages_search) obj, (ArrayList) obj6);
                break;
            case 1:
                DialogsSearchAdapter.k((DialogsSearchAdapter) obj5, this.c, this.d, (TLRPC.TL_error) obj4, (String) obj3, (TLObject) obj2, (TLRPC.TL_messages_searchGlobal) obj, (ArrayList) obj6);
                break;
            case 2:
                ((MediaDataController) obj5).opex_lambda$processLoadStickersResponse$73((TLObject) obj2, (ArrayList) obj6, this.c, (m33) obj4, (TLRPC.StickerSet) obj3, (TLRPC.TL_messages_allStickers) obj, this.d);
                break;
            case 3:
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj5;
                byte[] bArr = (byte[]) obj4;
                MessageObject messageObject = (MessageObject) obj2;
                ((SendMessagesHelper) obj3).sendVote(messageObject, null, new fi1(xk4.d(tL_messageMediaPoll, bArr), tL_messageMediaPoll, bArr, messageObject, (BaseFragment) obj, this.c, this.d, (ChatMessageCell) obj6));
                break;
            default:
                ArrayList arrayList = (ArrayList) obj6;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) obj5;
                byte[] bArr2 = (byte[]) obj4;
                MessageObject messageObject2 = (MessageObject) obj3;
                BaseFragment baseFragment = (BaseFragment) obj2;
                ChatMessageCell chatMessageCell = (ChatMessageCell) obj;
                if (arrayList == null) {
                    arrayList = xk4.d(tL_messageMediaPoll2, bArr2);
                }
                xk4.a.remove(Long.valueOf(messageObject2.getPollId()));
                if (arrayList != null) {
                    TLRPC.PollResults pollResults = tL_messageMediaPoll2.results;
                    pollResults.results = arrayList;
                    pollResults.flags |= 2;
                    pollResults.total_voters = this.c;
                    xk4.c(this.d, chatMessageCell, messageObject2);
                    break;
                } else if (baseFragment.getContext() != null) {
                    w80.w(BulletinFactory.of(baseFragment), R.string.ErrorOccurred);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fi1(MediaDataController mediaDataController, TLObject tLObject, ArrayList arrayList, int i, m33 m33Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tLRPC$TL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = mediaDataController;
        this.h = tLObject;
        this.l = arrayList;
        this.c = i;
        this.e = m33Var;
        this.f = stickerSet;
        this.n = tLRPC$TL_messages_allStickers;
        this.d = i2;
    }

    public /* synthetic */ fi1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr, SendMessagesHelper sendMessagesHelper, MessageObject messageObject, BaseFragment baseFragment, int i, int i2, ChatMessageCell chatMessageCell) {
        this.a = (byte) 3;
        this.b = tL_messageMediaPoll;
        this.e = bArr;
        this.f = sendMessagesHelper;
        this.h = messageObject;
        this.n = baseFragment;
        this.c = i;
        this.d = i2;
        this.l = chatMessageCell;
    }

    public /* synthetic */ fi1(DialogsSearchAdapter dialogsSearchAdapter, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dialogsSearchAdapter;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.n = tLMethod;
        this.l = arrayList;
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.SlotsDrawable;

/* loaded from: classes2.dex */
public final /* synthetic */ class jw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ MessageObject d;
    public final /* synthetic */ ChatMessageCell e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ jw5(TLRPC.Document document, int i, MessageObject messageObject, ChatMessageCell chatMessageCell, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = messageObject;
        this.e = chatMessageCell;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ChatMessageCell chatMessageCell = this.e;
        MessageObject messageObject = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                SlotsDrawable.opex_lambda$setDiceNumber$6(document, i, messageObject, chatMessageCell, tL_messages_stickerSet);
                break;
            default:
                SlotsDrawable.opex_lambda$setBaseDice$1(document, i, messageObject, chatMessageCell, tL_messages_stickerSet);
                break;
        }
    }
}

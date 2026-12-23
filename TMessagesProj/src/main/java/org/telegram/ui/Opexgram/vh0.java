package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChatActivity;

public final class vh0 implements Runnable {
    public final ChatActivity a;
    public final int b;
    public final int c;
    public final long d;
    public final TLObject e;
    public final int f;
    public final MessageObject h;
    public final TLRPC.TL_messages_getDiscussionMessage l;
    public final TLRPC.Chat n;
    public final MessageObject p;

    public vh0(ChatActivity chatActivity, int i, int i2, long j, TLObject tLObject, int i3, MessageObject messageObject, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, MessageObject messageObject2) {
        this.a = chatActivity;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = tLObject;
        this.f = i3;
        this.h = messageObject;
        this.l = tL_messages_getDiscussionMessage;
        this.n = chat;
        this.p = messageObject2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.opexDiscussionMessageLoaded(this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p);
    }
}

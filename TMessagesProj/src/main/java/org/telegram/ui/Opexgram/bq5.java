package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tlgen.*;

public final class bq5 implements Runnable {
    public final SendMessagesHelper a;
    public final TLMethod_messages_forwardMessages b;
    public final ArrayList c;
    public final long d;
    public final int e;
    public final boolean f;
    public final boolean h;
    public final m33 l;
    public final ArrayList n;
    public final MessageObject p;
    public final TLGen_Peer r;

    public bq5(int i, long j, m33 m33Var, ArrayList arrayList, ArrayList arrayList2, MessageObject messageObject, SendMessagesHelper sendMessagesHelper, TLGen_Peer peer, TLMethod_messages_forwardMessages tL_messages_forwardMessages, boolean z, boolean z2) {
        this.a = sendMessagesHelper;
        this.b = tL_messages_forwardMessages;
        this.c = arrayList;
        this.d = j;
        this.e = i;
        this.f = z;
        this.h = z2;
        this.l = m33Var;
        this.n = arrayList2;
        this.p = messageObject;
        this.r = peer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SendMessagesHelper.v1(this.e, this.d, this.l, this.c, this.n, this.p, this.a, this.r, this.b, this.f, this.h);
    }
}

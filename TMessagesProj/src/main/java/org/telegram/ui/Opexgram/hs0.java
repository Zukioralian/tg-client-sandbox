package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChatUsersActivity;

public final class hs0 implements Utilities.Callback {
    public final ChatUsersActivity a;
    public final long b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_chatAdminRights e;
    public final TLRPC.TL_chatBannedRights f;
    public final String g;
    public final boolean h;

    public hs0(ChatUsersActivity chatUsersActivity, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.a = chatUsersActivity;
        this.b = j;
        this.c = i;
        this.d = tLObject;
        this.e = tL_chatAdminRights;
        this.f = tL_chatBannedRights;
        this.g = str;
        this.h = z;
    }

    public final void run(Object obj) {
        ChatUsersActivity.n(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, (Integer) obj);
    }
}

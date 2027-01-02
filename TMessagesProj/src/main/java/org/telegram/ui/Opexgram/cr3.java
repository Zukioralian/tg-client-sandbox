package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;

public final class cr3 implements RequestDelegate {
    public final MessagesController a;
    public final long b;
    public final Runnable c;
    public final TLGen_Chat d;
    public final TLGen_User e;
    public final MessagesController.ErrorDelegate f;
    public final BaseFragment g;
    public final TLMethod_channels_editAdmin h;
    public final boolean i;
    public final boolean j;

    public cr3(MessagesController messagesController, long j, Runnable runnable, TLGen_Chat chat, TLGen_User user, MessagesController.ErrorDelegate errorDelegate, BaseFragment baseFragment, TLMethod_channels_editAdmin tL_channels_editAdmin, boolean z, boolean z2) {
        this.a = messagesController;
        this.b = j;
        this.c = runnable;
        this.d = chat;
        this.e = user;
        this.f = errorDelegate;
        this.g = baseFragment;
        this.h = tL_channels_editAdmin;
        this.i = z;
        this.j = z2;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        MessagesController.R1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, tLObject, tL_error);
    }
}

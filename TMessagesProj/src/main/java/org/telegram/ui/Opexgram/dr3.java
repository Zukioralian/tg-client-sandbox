package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Stars.StarGiftSheet;

public final /* synthetic */ class dr3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dr3(MessagesController messagesController, long j, Runnable runnable, BaseFragment baseFragment, TLMethod_messages_editChatAdmin tLRPC$TL_messages_editChatAdmin, MessagesController.ErrorDelegate errorDelegate) {
        this.a = 0;
        this.c = messagesController;
        this.b = j;
        this.d = runnable;
        this.e = baseFragment;
        this.f = tLRPC$TL_messages_editChatAdmin;
        this.g = errorDelegate;
    }

    @Override
    public final void run(TLObject response, TLRPC.TL_error error) {
        switch (this.a) {
            case 0:
                MessagesController.Y2((MessagesController) this.c, this.b, (Runnable) this.d,
                        (BaseFragment) this.e, (TLMethod_messages_editChatAdmin) this.f,
                        (MessagesController.ErrorDelegate) this.g, response, error);
                return;
            default:
                StarGiftSheet.x3(this.b, (CharSequence) this.g, (Browser.Progress) this.d,
                        response, error, (TL_stars.TL_starGiftUnique) this.f,
                        (AlertDialog) this.e, (StarGiftSheet) this.c);
                return;
        }
    }

    public /* synthetic */ dr3(StarGiftSheet starGiftSheet, Browser.Progress progress, AlertDialog alertDialog, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.a = 1;
        this.c = starGiftSheet;
        this.d = progress;
        this.e = alertDialog;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}

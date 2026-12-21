package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_editChatAdmin;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Stars.StarGiftSheet;

public final /* synthetic */ class dr3 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dr3(MessagesController messagesController, long j, Runnable runnable, BaseFragment baseFragment, TLRPC.TL_messages_editChatAdmin tLRPC$TL_messages_editChatAdmin, MessagesController.ErrorDelegate errorDelegate) {
        this.c = messagesController;
        this.b = j;
        this.d = runnable;
        this.e = baseFragment;
        this.f = tLRPC$TL_messages_editChatAdmin;
        this.g = errorDelegate;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        StarGiftSheet starGiftSheet = this.c;
        switch (b) {
            case 0:
                ((MessagesController) starGiftSheet).lambda$setUserAdminRole$119(this.b, (Runnable) obj3, (BaseFragment) obj2, (TLRPC.TL_messages_editChatAdmin) tL_starGiftUnique, (MessagesController.ErrorDelegate) obj, tLObject, tL_error);
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j = this.b;
                CharSequence charSequence = (CharSequence) obj;
                StarGiftSheet.x3(j, charSequence, (Browser.Progress) obj3, tLObject, tL_error, tL_starGiftUnique2, (AlertDialog) obj2, starGiftSheet);
                break;
        }
    }

    public /* synthetic */ dr3(StarGiftSheet starGiftSheet, Browser.Progress progress, AlertDialog alertDialog, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = starGiftSheet;
        this.d = progress;
        this.e = alertDialog;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}

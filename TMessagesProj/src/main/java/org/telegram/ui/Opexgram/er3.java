package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.Theme;

/* loaded from: classes.dex */
public final /* synthetic */ class er3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesController b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ Theme.ThemeInfo d;
    public final /* synthetic */ Theme.ThemeAccent e;

    public /* synthetic */ er3(MessagesController messagesController, TLObject tLObject, Theme.ThemeInfo themeInfo, Theme.ThemeAccent themeAccent, byte b) {
        this.a = b;
        this.b = messagesController;
        this.c = tLObject;
        this.d = themeInfo;
        this.e = themeAccent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Theme.ThemeAccent themeAccent = this.e;
        Theme.ThemeInfo themeInfo = this.d;
        TLObject tLObject = this.c;
        MessagesController messagesController = this.b;
        switch (b) {
            case 0:
                messagesController.opex_lambda$didReceivedNotification$54(tLObject, themeInfo, themeAccent);
                break;
            default:
                messagesController.opex_lambda$didReceivedNotification$52(tLObject, themeInfo, themeAccent);
                break;
        }
    }
}

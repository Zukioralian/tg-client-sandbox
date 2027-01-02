package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;

public final class cq3 implements RequestDelegate {
    public final byte a;
    public final MessagesController b;
    public final Theme.ThemeInfo c;
    public final Theme.ThemeAccent d;

    public cq3(MessagesController messagesController, Theme.ThemeInfo themeInfo, Theme.ThemeAccent themeAccent, byte b) {
        this.a = b;
        this.b = messagesController;
        this.c = themeInfo;
        this.d = themeAccent;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                this.b.opex_lambda$didReceivedNotification$53(this.c, this.d, tLObject, tL_error);
                break;
            default:
                this.b.opex_lambda$didReceivedNotification$55(this.c, this.d, tLObject, tL_error);
                break;
        }
    }
}

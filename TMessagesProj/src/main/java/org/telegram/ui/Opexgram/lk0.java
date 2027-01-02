package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.SimpleActionBarMenuOverlay;
import org.telegram.ui.Components.ChatAttachAlert;

public final /* synthetic */ class lk0 implements Utilities.Callback0Return {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlert b;

    public /* synthetic */ lk0(ChatAttachAlert chatAttachAlert, byte b) {
        this.a = b;
        this.b = chatAttachAlert;
    }

    public final Object run() {
        SimpleActionBarMenuOverlay headerMenuOverlay;
        Long opex_lambda$new$31;
        byte b = this.a;
        ChatAttachAlert chatAttachAlert = this.b;
        switch (b) {
            case 0:
                headerMenuOverlay = chatAttachAlert.getHeaderMenuOverlay();
                return headerMenuOverlay;
            default:
                opex_lambda$new$31 = chatAttachAlert.opex_lambda$new$31();
                return opex_lambda$new$31;
        }
    }
}

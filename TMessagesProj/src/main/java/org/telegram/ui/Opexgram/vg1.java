package org.telegram.ui.Opexgram;

import org.telegram.tlgen.*;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class vg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DialogsActivity b;
    public final /* synthetic */ TLGen_AttachMenuBot_attachMenuBot c;
    public final /* synthetic */ LaunchActivity d;

    public /* synthetic */ vg1(DialogsActivity dialogsActivity, TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = dialogsActivity;
        this.c = tL_attachMenuBot;
        this.d = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot = this.c;
        DialogsActivity dialogsActivity = this.b;
        switch (b) {
            case 0:
                dialogsActivity.opex_lambda$showItemOptions$184(tL_attachMenuBot, launchActivity);
                break;
            default:
                dialogsActivity.opex_lambda$showItemOptions$181(tL_attachMenuBot, launchActivity);
                break;
        }
    }
}

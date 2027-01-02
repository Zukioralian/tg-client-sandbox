package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.LinkActionView;

/* loaded from: classes2.dex */
public final /* synthetic */ class mv2 implements AlertDialog.OnButtonClickListener, ActionBarPopupWindow.OnDispatchKeyEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkActionView b;

    public /* synthetic */ mv2(LinkActionView linkActionView, byte b) {
        this.a = b;
        this.b = linkActionView;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        LinkActionView linkActionView = this.b;
        switch (b) {
            case 0:
                linkActionView.opex_lambda$new$3(alertDialog, i);
                break;
            default:
                linkActionView.opex_lambda$revokeLink$10(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow.OnDispatchKeyEventListener
    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        this.b.opex_lambda$new$8(keyEvent);
    }
}

package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.bots.BotKeyboardView;

/* loaded from: classes2.dex */
public final /* synthetic */ class sj0 implements BotKeyboardView.BotKeyboardViewDelegate, AlertDialog.OnButtonClickListener, EditTextCaption.EditTextCaptionDelegate, ActionBarPopupWindow.OnDispatchKeyEventListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ sj0(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.opex_lambda$new$3(alertDialog, i);
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow.OnDispatchKeyEventListener
    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        this.a.opex_lambda$onSendLongClick$44(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextCaption.EditTextCaptionDelegate
    public final void onSpansChanged() {
        this.a.opex_lambda$createMessageEditText$62();
    }

    @Override // org.telegram.ui.bots.BotKeyboardView.BotKeyboardViewDelegate
    public final void didPressedButton(org.telegram.tgnet.tl.TL_keyboard.KeyboardButton button) {
        this.a.opex_lambda$setButtons$130(button);
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.ui.SelectAnimatedEmojiDialog;

public final class cb4 extends SelectAnimatedEmojiDialog.SelectAnimatedEmojiDialogWindow {
    public final /* synthetic */ db4 a;

    public cb4(db4 db4Var, bb4 bb4Var) {
        super(bb4Var, -2, -2);
        this.a = db4Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        db4 db4Var = this.a;
        if (db4Var.p == this) {
            db4Var.p = null;
        }
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;

public final class yh4 implements AlertDialog.OnButtonClickListener {
    public final Runnable a;

    public yh4(Runnable runnable) {
        this.a = runnable;
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.run();
    }
}

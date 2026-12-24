package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;

public final /* synthetic */ class hm4 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm4 b;

    public /* synthetic */ hm4(lm4 lm4Var, byte b) {
        this.a = b;
        this.b = lm4Var;
    }

    @Override
    public final void run(Object obj) {
        byte b = this.a;
        lm4 lm4Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                if (num.intValue() != 4) {
                    xl4.c(num.intValue());
                    lm4Var.i();
                    lm4Var.h();
                }
                break;
            case 1:
                xl4.s(((Integer) obj).intValue());
                lm4Var.i();
                break;
            default:
                View view = (View) obj;
                if (view instanceof TextCell) {
                    ((TextCell) view).valueTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, lm4Var.getResourceProvider()));
                }
                break;
        }
    }
}

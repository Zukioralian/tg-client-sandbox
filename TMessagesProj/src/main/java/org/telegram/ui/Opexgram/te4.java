package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.ui.ActionBar.BaseFragment;

public final class te4 implements View.OnClickListener {
    public final byte a;
    public final we4 b;

    public te4(we4 we4Var, byte b) {
        this.a = b;
        this.b = we4Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.presentFragment(new lm4());
                return;
            default:
                this.b.presentFragment(new oa4());
                return;
        }
    }
}

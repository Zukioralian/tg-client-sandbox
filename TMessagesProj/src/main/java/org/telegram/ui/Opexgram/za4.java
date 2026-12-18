package org.telegram.ui.Opexgram;

import android.content.Context;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;

public final class za4 extends EditTextCell {
    public final /* synthetic */ db4 a;

    public za4(db4 db4Var, Context context, String str, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context, str, false, false, i, resourcesProvider);
        this.a = db4Var;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence) {
        this.a.updateDoneButton();
    }
}

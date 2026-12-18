package org.telegram.ui.Opexgram;

import android.widget.EditText;

import org.telegram.ui.ActionBar.ActionBarMenuItem;

public final class en4 extends ActionBarMenuItem.ActionBarMenuItemSearchListener {
    public final /* synthetic */ gn4 a;

    public en4(gn4 gn4Var) {
        this.a = gn4Var;
    }

    @Override
    public final void onSearchCollapse() {
        this.a.f(null);
    }

    @Override
    public final void onTextChanged(EditText editText) {
        this.a.f(editText.getText().toString());
    }
}

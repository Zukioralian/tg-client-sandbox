package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;

public final class yc4 extends EditTextCell {
    public final /* synthetic */ bd4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc4(bd4 bd4Var, Context context, String str, Theme.ResourcesProvider resourcesProvider) {
        super(context, str, false, false, 64, resourcesProvider);
        this.a = bd4Var;
    }

    public final void onTextChanged(CharSequence charSequence) {
        super.onTextChanged(charSequence);
        this.a.g();
    }
}

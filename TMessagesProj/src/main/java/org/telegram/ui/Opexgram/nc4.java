package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;

public final class nc4 extends EditTextCell {
    public final /* synthetic */ oc4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc4(oc4 oc4Var, Context context, String str, boolean z, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context, str, z, false, i, resourcesProvider);
        this.a = oc4Var;
    }

    public final void onTextChanged(CharSequence charSequence) {
        super.onTextChanged(charSequence);
        this.a.k();
    }
}

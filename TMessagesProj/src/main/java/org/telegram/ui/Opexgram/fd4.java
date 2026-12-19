package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;

public final class fd4 extends EditTextCell {
    public final /* synthetic */ ps6 a;
    public final /* synthetic */ gd4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd4(gd4 gd4Var, Context context, String str, Theme.ResourcesProvider resourcesProvider, ps6 ps6Var) {
        super(context, str, true, false, t90.AUDIO_CONTENT_BUFFER_SIZE, resourcesProvider);
        this.b = gd4Var;
        this.a = ps6Var;
    }

    public final void onTextChanged(CharSequence charSequence) {
        super.onTextChanged(charSequence);
        this.b.e = true;
        this.a.run();
    }
}

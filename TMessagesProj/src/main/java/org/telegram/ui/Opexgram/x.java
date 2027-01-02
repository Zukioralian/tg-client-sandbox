package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.TranslateAlert3;

public final /* synthetic */ class x implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ItemOptions b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ x(ItemOptions itemOptions, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = itemOptions;
        this.c = z;
        this.d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AIEditorAlert.opex_lambda$addChecked$37(this.b, this.c, this.d, view);
                break;
            default:
                TranslateAlert3.opex_lambda$addChecked$7(this.b, this.c, this.d, view);
                break;
        }
    }
}

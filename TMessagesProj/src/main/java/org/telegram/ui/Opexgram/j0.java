package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import android.view.View;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class j0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ int c;

    public /* synthetic */ j0(byte b, int i, Utilities.Callback utilities$Callback) {
        this.a = b;
        this.b = utilities$Callback;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AIEditorAlert.Tabs.opex_lambda$addTab$0(this.b, this.c, view);
                break;
            default:
                AIEditorAlert.Tabs.opex_lambda$addTab$1(this.b, this.c, view);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class c0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AIEditorAlert.AiStyleAlert b;

    public /* synthetic */ c0(AIEditorAlert.AiStyleAlert aiStyleAlert, byte b) {
        this.a = b;
        this.b = aiStyleAlert;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        AIEditorAlert.AiStyleAlert aiStyleAlert = this.b;
        switch (b) {
            case 0:
                aiStyleAlert.lambda$new$0(view);
                break;
            default:
                aiStyleAlert.onAnotherExample(view);
                break;
        }
    }
}

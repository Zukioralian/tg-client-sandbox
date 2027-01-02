package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class j implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AIEditorAlert b;

    public /* synthetic */ j(AIEditorAlert aIEditorAlert, byte b) {
        this.a = b;
        this.b = aIEditorAlert;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        AIEditorAlert aIEditorAlert = this.b;
        switch (b) {
            case 0:
                aIEditorAlert.selectStyle((TL_aicompose.AiComposeTone) obj);
                break;
            case 1:
                aIEditorAlert.opex_lambda$selectStyle$24((TL_aicompose.AiComposeTone) obj);
                break;
            case 2:
                aIEditorAlert.selectTab(((Integer) obj).intValue());
                break;
            default:
                aIEditorAlert.opex_lambda$new$1((TL_aicompose.AiComposeTone) obj);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.messenger.LanguageDetector;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class h implements LanguageDetector.StringCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AIEditorAlert b;

    public /* synthetic */ h(AIEditorAlert aIEditorAlert, byte b) {
        this.a = b;
        this.b = aIEditorAlert;
    }

    public final void run(String str) {
        byte b = this.a;
        AIEditorAlert aIEditorAlert = this.b;
        switch (b) {
            case 0:
                aIEditorAlert.opex_lambda$setText$25(str);
                break;
            default:
                aIEditorAlert.opex_lambda$setText$27(str);
                break;
        }
    }
}

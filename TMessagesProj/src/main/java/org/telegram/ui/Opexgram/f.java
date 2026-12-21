package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AIEditorAlert b;

    public /* synthetic */ f(AIEditorAlert aIEditorAlert, byte b) {
        this.a = b;
        this.b = aIEditorAlert;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AIEditorAlert aIEditorAlert = this.b;
        switch (b) {
            case 0:
                aIEditorAlert.lambda$updateButton$20();
                break;
            case 1:
                aIEditorAlert.lambda$updateButton$21();
                break;
            case 2:
                aIEditorAlert.lambda$selectStyle$23();
                break;
            case 3:
                aIEditorAlert.lambda$new$10();
                break;
            default:
                aIEditorAlert.showStyleHint();
                break;
        }
    }
}

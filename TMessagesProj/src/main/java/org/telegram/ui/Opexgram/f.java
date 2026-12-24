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
                AIEditorAlert.e1(aIEditorAlert);
                break;
            case 1:
                AIEditorAlert.J0(aIEditorAlert);
                break;
            case 2:
                AIEditorAlert.F0(aIEditorAlert);
                break;
            case 3:
                AIEditorAlert.a1(aIEditorAlert);
                break;
            default:
                AIEditorAlert.R0(aIEditorAlert);
                break;
        }
    }
}

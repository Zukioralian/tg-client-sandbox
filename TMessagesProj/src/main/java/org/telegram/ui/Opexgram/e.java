package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.Instance;
import org.telegram.ui.Components.AIEditorAlert;

public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AIEditorAlert b;

    public /* synthetic */ e(AIEditorAlert aIEditorAlert, byte b) {
        this.a = b;
        this.b = aIEditorAlert;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        AIEditorAlert aIEditorAlert = this.b;
        switch (b) {
            case 0:
                aIEditorAlert.opex_lambda$updateButton$16(view);
                break;
            case 1:
                aIEditorAlert.opex_lambda$updateButton$17(view);
                break;
            case 2:
                aIEditorAlert.opex_lambda$updateButton$18(view);
                break;
            case 3:
                aIEditorAlert.opex_lambda$updateButton$19(view);
                break;
            case 4:
                aIEditorAlert.collapse(view);
                break;
            case 5:
                aIEditorAlert.onToLangMenu(view);
                break;
            case 6:
                aIEditorAlert.toggleEmojify(view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                aIEditorAlert.copyResult(view);
                break;
            case 8:
                aIEditorAlert.opex_lambda$ensureAlwaysCell$29(view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                aIEditorAlert.opex_lambda$new$0(view);
                break;
            default:
                aIEditorAlert.opex_lambda$new$9(view);
                break;
        }
    }
}

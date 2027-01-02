package org.telegram.ui.Opexgram;

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.ui.DialogsActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class zg1 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ zg1(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Activity activity = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                DialogsActivity.opex_lambda$onResume$84(activity, bool);
                break;
            default:
                DialogsActivity.opex_lambda$askForPermissons$127(activity, bool);
                break;
        }
    }
}

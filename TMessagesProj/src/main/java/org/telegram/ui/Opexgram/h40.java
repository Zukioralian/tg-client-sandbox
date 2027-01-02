package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.LanguageSelectActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class h40 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ h40(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                Browser.opex_lambda$openUrl$2(i, dialogInterface);
                break;
            default:
                LanguageSelectActivity.opex_lambda$createView$2(i, dialogInterface);
                break;
        }
    }
}

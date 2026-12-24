package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.ui.ChatRightsEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class kr0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ kr0(byte b) {
        this.a = b;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                ChatRightsEditActivity.lambda$createView$3(dialogInterface, i);
                break;
            default:
                ChatRightsEditActivity.lambda$createView$1(dialogInterface, i);
                break;
        }
    }
}

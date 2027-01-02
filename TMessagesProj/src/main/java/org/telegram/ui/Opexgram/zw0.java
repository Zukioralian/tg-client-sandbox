package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.community.CommunityUtils;

/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zw0(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                CommunityUtils.opex_lambda$showChatsToAddToCommunity$1(i2, i, (AlertDialog[]) obj, dialogInterface);
                break;
            default:
                PasskeysController.opex_lambda$create$5(i2, i, (Utilities.Callback2) obj, dialogInterface);
                break;
        }
    }
}

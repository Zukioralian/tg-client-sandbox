package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.messenger.MessagesController;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.LaunchActivity;

/* loaded from: classes2.dex */
public final /* synthetic */ class j9 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j9(int i, int[] iArr, ct2 ct2Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = ct2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createDeleteMessagesAlert$229((int[]) obj2, i, (Runnable) obj, dialogInterface);
                break;
            case 1:
                LaunchActivity.opex_lambda$runLinkRequest$119(i, (int[]) obj2, (ct2) obj, dialogInterface);
                break;
            default:
                ((MessagesController) obj2).opex_lambda$checkCanOpenChat$477(i, (BaseFragment) obj, dialogInterface);
                break;
        }
    }

    public /* synthetic */ j9(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}

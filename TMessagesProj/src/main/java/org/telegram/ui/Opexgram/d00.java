package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.DatePicker;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class d00 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d00(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                BoostViaGiftsBottomSheet.r0((BoostViaGiftsBottomSheet) callback, dialogInterface);
                break;
            case 1:
                BoostViaGiftsBottomSheet.K0((BoostViaGiftsBottomSheet) callback, dialogInterface);
                break;
            default:
                ChatRightsEditActivity.lambda$createView$4((DatePicker) callback, dialogInterface);
                break;
        }
    }
}

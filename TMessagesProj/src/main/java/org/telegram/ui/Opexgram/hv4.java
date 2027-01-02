package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.PhotoPickerActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class hv4 implements AlertDialog.OnButtonClickListener, AlertsCreator.ScheduleDatePickerDelegate, RecyclerListView.OnItemLongClickListener, ActionBarPopupWindow.OnDispatchKeyEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoPickerActivity b;

    public /* synthetic */ hv4(PhotoPickerActivity photoPickerActivity, byte b) {
        this.a = b;
        this.b = photoPickerActivity;
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        PhotoPickerActivity photoPickerActivity = this.b;
        switch (b) {
            case 1:
                PhotoPickerActivity.onScheduleSelected(photoPickerActivity, z, i, i2);
                break;
            default:
                PhotoPickerActivity.onScheduleSelectedFromPopup(photoPickerActivity, z, i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        PhotoPickerActivity.onClearSearchConfirmed(this.b, alertDialog, i);
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow.OnDispatchKeyEventListener
    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        PhotoPickerActivity.onSendPopupKeyEvent(this.b, keyEvent);
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
    public final boolean onItemClick(View view, int i) {
        boolean opex_lambda$createView$2;
        opex_lambda$createView$2 = PhotoPickerActivity.onPhotoLongClick(this.b, view, i);
        return opex_lambda$createView$2;
    }
}

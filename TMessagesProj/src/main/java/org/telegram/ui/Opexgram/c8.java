package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.Paint.Views.PaintToolsView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;

public final /* synthetic */ class c8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ c8(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                AlertDialog.opex_lambda$makeButtonLoading$10(view);
                break;
            case 1:
                view.callOnClick();
                break;
            case 2:
                view.setVisibility(8);
                break;
            case 3:
                PaintToolsView.c(view);
                break;
            case 4:
                PhotoViewer.opex_lambda$showPhotoQualityHint$178(view);
                break;
            case 5:
                PhotoViewer.O1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                StickersActivity.opex_lambda$onClick$0(view);
                break;
            case 9:
                StickersActivity.opex_lambda$onClick$1(view);
                break;
            default:
                StickersActivity.opex_lambda$onClick$2(view);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessageObject;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChooseDownloadQualityLayout;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.PaintingOverlay;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.Components.VideoSeekPreviewImage;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SpeedButtonsLayout;

public final /* synthetic */ class rv4 implements SpeedButtonsLayout.Callback, AlertsCreator.ScheduleDatePickerDelegate, AlertDialog.OnButtonClickListener, PaintingOverlay.VideoPosition, ImageReceiver.ImageReceiverDelegate, ChooseDownloadQualityLayout.Callback, VideoSeekPreviewImage.VideoSeekPreviewImageDelegate, b54 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ rv4(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        PhotoViewer.g1(this.a);
    }

    public final void b(float f, boolean z, boolean z2) {
        PhotoViewer.K1(this.a, f, z, z2);
    }

    @Override
    public final void onReady() {
        a();
    }

    @Override
    public final void onSpeedSelected(float speed, boolean isFinal, boolean closeMenu) {
        b(speed, isFinal, closeMenu);
    }

    @Override
    public final long get() {
        return PhotoViewer.T0(this.a);
    }

    @Override
    public final void onQualitySelected(MessageObject messageObject, VideoPlayer.Quality quality) {
        PhotoViewer.k(this.a, messageObject, quality);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        this.a.opex_lambda$showScheduleDatePickerDialog$89(z, i, i2);
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        this.a.opex_lambda$setParentActivity$81(imageReceiver, z, z2, z3);
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // org.telegram.messenger.ImageReceiver.ImageReceiverDelegate
    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 opex_lambda$setParentActivity$7;
        opex_lambda$setParentActivity$7 = this.a.opex_lambda$setParentActivity$7(view, l77Var);
        return opex_lambda$setParentActivity$7;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.opex_lambda$switchToEditMode$118(alertDialog, i);
    }
}

package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import org.telegram.messenger.GalleryPhotoPool;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.PhotoAlbumPickerActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class dv4 implements GalleryPhotoPool.Keep, ActionBarPopupWindow.OnDispatchKeyEventListener, AlertsCreator.ScheduleDatePickerDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoAlbumPickerActivity b;

    public /* synthetic */ dv4(PhotoAlbumPickerActivity photoAlbumPickerActivity, byte b) {
        this.a = b;
        this.b = photoAlbumPickerActivity;
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        PhotoAlbumPickerActivity photoAlbumPickerActivity = this.b;
        switch (b) {
            case 3:
                photoAlbumPickerActivity.lambda$createView$3(z, i, i2);
                break;
            default:
                photoAlbumPickerActivity.lambda$createView$6(z, i, i2);
                break;
        }
    }

    @Override // org.telegram.messenger.GalleryPhotoPool.Keep
    public final boolean keep(MediaController.PhotoEntry photoEntry) {
        boolean lambda$onFragmentCreate$0;
        boolean lambda$onGalleryUpdate$9;
        byte b = this.a;
        PhotoAlbumPickerActivity photoAlbumPickerActivity = this.b;
        switch (b) {
            case 0:
                lambda$onFragmentCreate$0 = photoAlbumPickerActivity.lambda$onFragmentCreate$0(photoEntry);
                return lambda$onFragmentCreate$0;
            default:
                lambda$onGalleryUpdate$9 = PhotoAlbumPickerActivity.lambda$onGalleryUpdate$9(photoAlbumPickerActivity, photoEntry);
                return lambda$onGalleryUpdate$9;
        }
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow.OnDispatchKeyEventListener
    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        this.b.lambda$createView$5(keyEvent);
    }
}

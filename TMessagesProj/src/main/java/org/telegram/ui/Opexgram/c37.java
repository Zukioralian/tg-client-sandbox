package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.blur3.utils.BitmapMemoizedMetadata;
import org.telegram.ui.Components.chat.WallpaperBitmapProvider;
import org.telegram.ui.WebAppDisclaimerAlert;
import org.telegram.utils.wallpaper.WallpaperMaskStore;

public final /* synthetic */ class c37 implements BitmapMemoizedMetadata.Provider, WallpaperMaskStore.Source, AlertDialog.OnButtonClickListener {
    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration a(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void b(String str) {
        throw new UnsupportedOperationException(str);
    }

    public final Object get(Bitmap bitmap) {
        return Integer.valueOf(WallpaperBitmapProvider.b(bitmap));
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        WebAppDisclaimerAlert.c(alertDialog, i);
    }

    @Override // org.telegram.utils.wallpaper.WallpaperMaskStore.Source
    public final InputStream open() {
        InputStream opex_lambda$loadBundled$0;
        opex_lambda$loadBundled$0 = WallpaperMaskStore.opex_lambda$loadBundled$0();
        return opex_lambda$loadBundled$0;
    }
}

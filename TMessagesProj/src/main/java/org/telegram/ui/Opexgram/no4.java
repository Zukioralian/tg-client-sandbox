package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.utils.wallpaper.WallpaperMaskLoader;
import org.telegram.utils.wallpaper.WallpaperMaskStore;

public final /* synthetic */ class no4 implements qo4, StoryEntry.DecodeBitmap, WallpaperMaskStore.Source {
    public final /* synthetic */ byte a;
    public final /* synthetic */ File b;

    public /* synthetic */ no4(File file, byte b) {
        this.a = b;
        this.b = file;
    }

    public final void c(OutputStream outputStream) {
        byte b = this.a;
        File file = this.b;
        switch (b) {
            case 0:
                ro4.c(file, outputStream);
                break;
            default:
                ro4.c(file, outputStream);
                break;
        }
    }

    public final Bitmap decode(BitmapFactory.Options options) {
        byte b = this.a;
        File file = this.b;
        switch (b) {
            case 2:
                return StoryEntry.o(file, options);
            default:
                return StoryEntry.b(file, options);
        }
    }

    @Override
    public final InputStream open() throws java.io.FileNotFoundException {
        File file = this.b;
        switch (this.a) {
            case 4:
                return Theme.l(file);
            case 5:
                return ThemePreviewActivity.M(file);
            case 6:
                return ThemePreviewActivity.q(file);
            default:
                return WallpaperMaskLoader.f(file);
        }
    }
}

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

    public final InputStream open() {
        InputStream lambda$getAccentPatternMask$14;
        InputStream lambda$saveAccentWallpaper$26;
        InputStream lambda$applyWallpaperBackground$21;
        byte b = this.a;
        File file = this.b;
        switch (b) {
            case 4:
                lambda$getAccentPatternMask$14 = Theme.lambda$getAccentPatternMask$14(file);
                return lambda$getAccentPatternMask$14;
            case 5:
                lambda$saveAccentWallpaper$26 = ThemePreviewActivity.lambda$saveAccentWallpaper$26(file);
                return lambda$saveAccentWallpaper$26;
            case 6:
                lambda$applyWallpaperBackground$21 = ThemePreviewActivity.lambda$applyWallpaperBackground$21(file);
                return lambda$applyWallpaperBackground$21;
            default:
                return WallpaperMaskLoader.f(file);
        }
    }
}

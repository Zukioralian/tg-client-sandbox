package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.PictureInPictureParams;
import android.content.res.AssetManager;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import org.telegram.messenger.FilesMigrationService;

public abstract /* synthetic */ class gd {
    public static /* synthetic */ Notification.Builder a(FilesMigrationService filesMigrationService, String str) {
        return new Notification.Builder(filesMigrationService, str);
    }

    public static /* synthetic */ PictureInPictureParams.Builder b() {
        return new PictureInPictureParams.Builder();
    }

    public static /* synthetic */ SurfaceTexture c() {
        return new SurfaceTexture(false);
    }

    public static /* synthetic */ Typeface.Builder d(AssetManager assetManager, String str) {
        return new Typeface.Builder(assetManager, str);
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void g() {
    }
}

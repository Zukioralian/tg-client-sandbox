package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

public interface dj4 {
    float getBackgroundAlpha();

    View getInvalidateTarget();

    Bitmap getPhotoBitmap();

    int getPhotoInvert();

    String getPhotoKey();

    int getPhotoOrientation();

    ImageReceiver getSideImage();

    SurfaceView getVideoSurfaceView();

    TextureView getVideoTextureView();

    boolean isActive();

    boolean isAvailable();

    boolean isMusic();

    boolean isSideVideo();

    boolean isVideo();
}

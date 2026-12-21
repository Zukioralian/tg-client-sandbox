package org.telegram.ui.Opexgram;
import android.media.MediaDescription;
import android.net.Uri;

public abstract class gd3 {
    public static Uri a(MediaDescription mediaDescription) {
        return mediaDescription.getMediaUri();
    }

    public static void b(MediaDescription.Builder builder, Uri uri) {
        builder.setMediaUri(uri);
    }
}

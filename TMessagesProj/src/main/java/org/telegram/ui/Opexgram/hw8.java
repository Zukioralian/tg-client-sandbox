package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Objects;

public abstract class hw8 {
    public static String a(ArrayList<gm6> tracks) {
        int size = tracks.size();
        boolean audio = false;
        String imageType = null;
        for (int i = 0; i < size; i++) {
            String mime = tracks.get(i).a.g.t;
            if (ev3.m(mime)) {
                return "video/mp4";
            }
            if (ev3.i(mime)) {
                audio = true;
            } else if (ev3.k(mime)) {
                if (Objects.equals(mime, "image/heic")) {
                    imageType = "image/heif";
                } else if (Objects.equals(mime, "image/avif")) {
                    imageType = "image/avif";
                }
            }
        }
        return audio ? "audio/mp4" : imageType != null ? imageType : "application/mp4";
    }
}

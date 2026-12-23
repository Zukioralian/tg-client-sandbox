package com.google.android.gms.cast;

import org.json.JSONException;
import org.json.JSONObject;

public final class MediaInfoJsonAdapter {
    private MediaInfoJsonAdapter() {
    }

    public static MediaInfo fromJson(JSONObject json) throws JSONException {
        return new MediaInfo(json);
    }

    public static JSONObject toJson(MediaInfo mediaInfo) {
        return mediaInfo.zza();
    }

    public static void updateBreakInfo(MediaInfo mediaInfo, JSONObject json) throws JSONException {
        mediaInfo.zzr(json);
    }
}

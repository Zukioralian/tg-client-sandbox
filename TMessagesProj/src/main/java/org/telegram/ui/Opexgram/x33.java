package org.telegram.ui.Opexgram;

import android.text.TextUtils;

import org.json.JSONArray;
import org.json.JSONObject;

public abstract class x33 {
    public static final int a;

    static {
        a = 0;
        li7.a(-0xb7e278721628L);
    }

    public static String a(String key, JSONObject object) {
        return object.isNull(key) ? li7.a(-0xb7e178721628L) : object.optString(key);
    }

    public static JSONObject b(JSONArray results, f43 candidate, boolean matchDuration) {
        final String artist = candidate.a;
        final int duration = candidate.c;
        final boolean noArtist = TextUtils.isEmpty(artist);
        if (matchDuration ? duration <= 0 : noArtist) {
            return null;
        }
        final int tolerance = noArtist ? 2 : 8;
        JSONObject plainResult = null;
        final int count = Math.min(results.length(), 10);
        for (int i = 0; i < count; i++) {
            JSONObject result = results.optJSONObject(i);
            if (result == null || result.optBoolean(li7.a(-0xb74078721628L))) {
                continue;
            }
            final boolean noSyncedLyrics = TextUtils.isEmpty(a(li7.a(-0xb74d78721628L), result));
            if (noSyncedLyrics && TextUtils.isEmpty(a(li7.a(-0xb75a78721628L), result))) {
                continue;
            }
            if (matchDuration) {
                int resultDuration = result.optInt(li7.a(-0xb76678721628L));
                if (resultDuration <= 0 || Math.abs(resultDuration - duration) > tolerance) {
                    continue;
                }
            }
            if (!matchDuration || noArtist) {
                String resultArtist = a(li7.a(-0xb76f78721628L), result);
                String resultTrack = a(li7.a(-0xb77a78721628L), result);
                String track = g43.d(candidate.b);
                if (track.isEmpty() || !track.equals(g43.d(resultTrack))) {
                    continue;
                }
                if (!TextUtils.isEmpty(artist)) {
                    String[] artists = g43.b(artist);
                    String[] resultArtists = g43.b(resultArtist);
                    boolean matchesArtist = false;
                    for (String part : artists) {
                        if (part.isEmpty()) {
                            continue;
                        }
                        for (String resultPart : resultArtists) {
                            if (part.equals(resultPart)) {
                                matchesArtist = true;
                                break;
                            }
                        }
                        if (matchesArtist) {
                            break;
                        }
                    }
                    if (!matchesArtist) {
                        continue;
                    }
                }
            }
            if (!noSyncedLyrics) {
                return result;
            }
            if (plainResult == null) {
                plainResult = result;
            }
        }
        return plainResult;
    }

    public static w33 c(JSONObject object, boolean keepSynced, boolean weak) {
        if (object.optBoolean(li7.a(-0xb6dc78721628L))) {
            return w33.e;
        }
        String synced = a(li7.a(-0xb6e978721628L), object);
        String file = a(li7.a(-0xb6f678721628L), object);
        String plain = a(li7.a(-0xb70178721628L), object);
        if (TextUtils.isEmpty(synced) && TextUtils.isEmpty(plain)) {
            return w33.d;
        }
        if (!keepSynced && TextUtils.isEmpty(plain)) {
            b43 parsed = new c43(synced, li7.a(-0xb70d78721628L), li7.a(-0xb70e78721628L),
                li7.a(-0xb70f78721628L), li7.a(-0xb71678721628L), li7.a(-0xb71778721628L),
                0, false, false).a();
            plain = parsed == null ? li7.a(-0xb71878721628L) : parsed.b;
            if (TextUtils.isEmpty(plain)) {
                return w33.d;
            }
        }
        if (!keepSynced) {
            synced = li7.a(-0xb71978721628L);
            file = li7.a(-0xb71a78721628L);
        }
        c43 lyrics = new c43(synced, file, plain, li7.a(-0xb71b78721628L),
            a(li7.a(-0xb72278721628L), object), a(li7.a(-0xb72d78721628L), object),
            object.optInt(li7.a(-0xb73778721628L)), false, false);
        if (weak) {
            lyrics = new c43(lyrics.a, lyrics.b, lyrics.c, lyrics.d, lyrics.e, lyrics.f,
                lyrics.g, lyrics.h, true);
        }
        return new w33(0, lyrics, 0);
    }
}

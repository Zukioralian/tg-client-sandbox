package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.audioinfo.AudioInfo;

public abstract class gi4 {
    public static long a;
    public static String b;

    public static void a(fi4 fi4Var, hr2 hr2Var, b43 b43Var, int i) {
        if (hr2Var == null) {
            return;
        }
        AndroidUtilities.runOnUIThread(new yv2(fi4Var, hr2Var, b43Var, i));
    }

    public static String b(b43 b43Var) {
        boolean a2 = b43Var.a();
        String str = b43Var.c;
        List list = b43Var.a;
        if (!a2) {
            return new StringBuilder(str).append(li7.a(-206074551604776L)).toString();
        }
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((a43) list.get(i2)).b > 0) {
                i++;
            }
        }
        StringBuilder n = nv1.n(str);
        n.append(", ");
        n.append(list.size());
        n.append(" timed lines");
        n.append(i > 0 ? ", " + i + " with stated ends" : "");
        return n.toString();
    }

    public static fi4 c(MessageObject messageObject, hr2 hr2Var) {
        fi4 fi4Var = new fi4();
        gf f = f(messageObject);
        if (f == null) {
            AndroidUtilities.runOnUIThread(new e74(hr2Var, (byte) 13));
            return fi4Var;
        }
        Utilities.externalNetworkQueue.postRunnable(new b04((Object) f, (Object) fi4Var, (Object) hr2Var, (byte) 22));
        return fi4Var;
    }

    public static void d(gf gfVar, String str, long j) {
        Locale locale = Locale.US;
        String a2 = "opexgram lyrics: \"%s\" / \"%s\" (%ds) -> %s in %d ms";
        String str2 = (String) gfVar.b;
        String str3 = (String) gfVar.c;
        if (TextUtils.isEmpty(str3)) {
            str3 = (String) gfVar.d;
        }
        FileLog.d(String.format(locale, a2, str2, str3, Integer.valueOf(gfVar.a), str, Long.valueOf(SystemClock.elapsedRealtime() - j)));
    }

    public static void e(gf query, fi4 cancellation, hr2 callback) {
        if (cancellation != null && cancellation.a) {
            return;
        }
        final long started = SystemClock.elapsedRealtime();
        final String cacheKey = (String) query.f;
        c43 cached = readCache(cacheKey);
        if (cached != null) {
            b43 lyrics = cached.a();
            d(query, lyrics == null ? "cached miss" : "cache hit (" + b(lyrics) + ")", started);
            a(cancellation, callback, lyrics, lyrics == null ? 1 : 0);
            return;
        }

        c43 embedded = readEmbeddedLyrics((String) query.e, query.a);
        b43 embeddedLyrics = embedded == null ? null : embedded.a();
        if (embeddedLyrics != null && embeddedLyrics.a()) {
            d43.b(cacheKey, embedded);
            d(query, "id3 -> ".concat(b(embeddedLyrics)), started);
            a(cancellation, callback, embeddedLyrics, 0);
            return;
        }

        boolean failed = false;
        boolean instrumental = false;
        if (SystemClock.elapsedRealtime() >= a) {
            ArrayList<f43> candidates = createCandidates(query);
            for (int i = 0; i < candidates.size(); i++) {
                if (cancellation != null && cancellation.a) {
                    return;
                }
                if (SystemClock.elapsedRealtime() - started > 20000) {
                    failed = true;
                    break;
                }
                f43 candidate = candidates.get(i);
                w33 result = requestCandidate(candidate);
                if (result.b == 0) {
                    c43 record = (c43) result.c;
                    b43 lyrics = record.a();
                    if (lyrics != null && (embeddedLyrics == null || !record.i && lyrics.a())) {
                        d43.b(cacheKey, record);
                        StringBuilder message = new StringBuilder(li7.a(-0xbafc78721628L));
                        message.append(i + 1).append(li7.a(-0xbb1578721628L)).append(candidates.size());
                        message.append(li7.a(-0xbb1778721628L)).append(candidate.a);
                        message.append(li7.a(-0xbb1a78721628L)).append(candidate.b);
                        message.append(li7.a(-0xbb2078721628L));
                        message.append(li7.a(candidate.d ? -0xbb2278721628L : -0xbb2c78721628L));
                        message.append(li7.a(record.i ? -0xbb2d78721628L : -0xbb3578721628L));
                        message.append(li7.a(-0xbb3678721628L)).append(b(lyrics));
                        d(query, message.toString(), started);
                        a(cancellation, callback, lyrics, 0);
                        return;
                    }
                } else if (result.b == 2) {
                    instrumental = true;
                    break;
                } else if (result.b == 3) {
                    failed = true;
                    if (result.a > 0) {
                        a = SystemClock.elapsedRealtime() + result.a * 1000L;
                        break;
                    }
                }
            }
        } else {
            failed = true;
        }

        if (cancellation != null && cancellation.a) {
            return;
        }
        if (embeddedLyrics != null) {
            d43.b(cacheKey, embedded);
            d(query, "id3 fallback -> ".concat(b(embeddedLyrics)), started);
            a(cancellation, callback, embeddedLyrics, 0);
            return;
        }
        if (!failed || instrumental) {
            d43.b(cacheKey, new c43(null, null, null, null, null, null, 0, true, false));
        }
        d(query, li7.a(failed && !instrumental ? -0xbb4c78721628L : -0xbb6278721628L), started);
        a(cancellation, callback, null, failed && !instrumental ? 2 : 1);
    }

    private static c43 readCache(String key) {
        File cache = d43.a(key);
        if (cache == null || !cache.exists()) {
            return null;
        }
        try (RandomAccessFile input = new RandomAccessFile(cache, "r")) {
            byte[] bytes = new byte[(int) input.length()];
            input.readFully(bytes);
            JSONObject object = new JSONObject(new String(bytes, "UTF-8"));
            if (object.optInt("v") != 4) {
                cache.delete();
                return null;
            }
            long miss = object.optLong("miss");
            if (miss > 0) {
                if (System.currentTimeMillis() - miss > 604800000L) {
                    cache.delete();
                    return null;
                }
                return new c43(null, null, null, null, null, null, 0, true, false);
            }
            long weak = object.optLong("weak");
            if (weak > 0 && System.currentTimeMillis() - weak > 86400000L) {
                cache.delete();
                return null;
            }
            cache.setLastModified(System.currentTimeMillis());
            return new c43(object.optString("synced"), object.optString("file"), object.optString("plain"),
                object.optString("source"), object.optString("artist"), object.optString("track"),
                object.optInt("duration"), false, false);
        } catch (Throwable error) {
            FileLog.e(error, false);
            cache.delete();
            return null;
        }
    }

    private static c43 readEmbeddedLyrics(String path, int duration) {
        if (!TextUtils.isEmpty(path)) {
            try {
                File file = new File(path);
                if (file.exists() && file.length() != 0 && file.length() <= 209715200L) {
                    AudioInfo info = AudioInfo.getAudioInfo(file);
                    if (info != null) {
                        String lyrics = info.getLyrics();
                        if (!TextUtils.isEmpty(lyrics) && !TextUtils.isEmpty(lyrics.trim())) {
                            ArrayList lines = hu8.a(lyrics);
                            return new c43(lines != null ? lyrics : "", "", lines != null ? "" : lyrics.trim(),
                                "id3", info.getArtist(), info.getTitle(), duration, false, false);
                        }
                    }
                }
            } catch (Throwable error) {
                FileLog.e(error, false);
            }
        }
        return null;
    }

    private static ArrayList<f43> createCandidates(gf query) {
        ArrayList<f43> candidates = new ArrayList<>();
        HashSet<String> seen = new HashSet<>();
        String artist = g43.e((String) query.b);
        String title = g43.e((String) query.c);
        int duration = query.a;
        if (!artist.isEmpty()) {
            String trimmedTitle = title;
            if (title.length() > artist.length() && title.regionMatches(true, 0, artist, 0, artist.length())) {
                String suffix = title.substring(artist.length()).trim();
                int start = 0;
                while (start < suffix.length()) {
                    char separator = suffix.charAt(start);
                    if (separator != '-' && separator != 8211 && separator != 8212 && separator != ':') {
                        break;
                    }
                    start++;
                }
                suffix = suffix.substring(start).trim();
                if (!suffix.isEmpty()) {
                    trimmedTitle = suffix;
                }
            }
            if (!trimmedTitle.equals(title)) {
                g43.a(candidates, seen, artist, trimmedTitle, duration, false);
            }
        }
        g43.a(candidates, seen, artist, title, duration, false);
        String[] split = g43.f(title);
        if (split != null) {
            g43.a(candidates, seen, split[0], split[1], duration, false);
            if (!artist.isEmpty()) {
                g43.a(candidates, seen, artist, split[1], duration, false);
            }
        }
        String filename = g43.e(g43.g((String) query.d));
        if (!filename.isEmpty()) {
            split = g43.f(filename);
            if (split != null) {
                g43.a(candidates, seen, split[0], split[1], duration, false);
            } else if (title.isEmpty() && !artist.isEmpty()) {
                g43.a(candidates, seen, artist, filename, duration, false);
            }
        }
        if (!candidates.isEmpty()) {
            f43 first = candidates.get(0);
            g43.a(candidates, seen, first.a, first.b, duration, true);
        } else if (!title.isEmpty()) {
            g43.a(candidates, seen, "", title, duration, true);
        } else if (!filename.isEmpty()) {
            g43.a(candidates, seen, "", filename, duration, true);
        }
        while (candidates.size() > 5) {
            candidates.remove(candidates.size() - 1);
        }
        return candidates;
    }

    private static w33 requestCandidate(f43 candidate) {
        int parserState = x33.a;
        w33 result = w33.d;
        StringBuilder url = new StringBuilder("https://lrclib.net");
        if (candidate.d && TextUtils.isEmpty(candidate.a)) {
            url.append("/api/search?q=").append(nu8.a(candidate.b));
        } else {
            url.append(li7.a(candidate.d ? -0xb7a678721628L : -0xb7b278721628L));
            url.append("?artist_name=").append(nu8.a(candidate.a));
            url.append("&track_name=").append(nu8.a(candidate.b));
            if (!candidate.d && candidate.c > 0) {
                url.append("&duration=").append(candidate.c);
            }
        }
        n0 response = request(url.toString());
        if (response == null) {
            return new w33(3, null, 0);
        }
        if (response.a == 404) {
            return result;
        }
        if (response.a / 100 != 2 || TextUtils.isEmpty(response.c)) {
            return new w33(3, null, response.b);
        }
        try {
            if (!candidate.d) {
                return x33.c(new JSONObject(response.c), true, false);
            }
            JSONArray results = new JSONArray(response.c);
            JSONObject match = x33.b(results, candidate, true);
            if (match != null) {
                return x33.c(match, true, TextUtils.isEmpty(candidate.a));
            }
            match = x33.b(results, candidate, false);
            if (match != null) {
                return x33.c(match, false, true);
            }
        } catch (Throwable error) {
            FileLog.e(error, false);
            return new w33(3, null, 0);
        }
        return result;
    }

    private static n0 request(String url) {
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(12000);
            connection.setRequestProperty("Accept", "application/json");
            connection.setRequestProperty("Accept-Encoding", "gzip");
            connection.setRequestProperty("User-Agent", "Opexgram/" + BuildVars.BUILD_VERSION_STRING + " (https://t.me/opexgram)");
            int status = connection.getResponseCode();
            if (status == 429) {
                String retryAfter = connection.getHeaderField("Retry-After");
                int seconds = 0;
                if (!TextUtils.isEmpty(retryAfter)) {
                    try {
                        seconds = Math.max(0, Math.min(3600, Integer.parseInt(retryAfter.trim())));
                    } catch (Throwable ignored) {
                    }
                }
                return new n0(status, seconds, null);
            }
            return new n0(status, 0, status / 100 == 2 ? nu8.b(connection) : null);
        } catch (Throwable error) {
            FileLog.e(error, false);
            return null;
        } finally {
            if (connection != null) {
                try {
                    connection.disconnect();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    public static gf f(MessageObject messageObject) {
        if (!messageObject.isMusic()) {
            return null;
        }
        String artist = messageObject.getMusicAuthor(false);
        if (artist == null) {
            artist = "";
        }
        String title = messageObject.getMusicTitle(false);
        if (title == null) {
            title = "";
        }
        String filename = FileLoader.getDocumentFileName(messageObject.getDocument());
        if (filename == null) {
            filename = "";
        }
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(filename)) {
            return null;
        }
        int duration = (int) Math.round(messageObject.getDuration());
        String path = null;
        try {
            String attachment = messageObject.messageOwner.attachPath;
            if (!TextUtils.isEmpty(attachment) && new File(attachment).exists()) {
                path = attachment;
            } else {
                File file = FileLoader.getInstance(messageObject.currentAccount).getPathToMessage(messageObject.messageOwner);
                if (file != null && file.exists()) {
                    path = file.getAbsolutePath();
                }
            }
        } catch (Throwable error) {
            FileLog.e(error, false);
        }
        return new gf(artist, title, filename, duration, path);
    }
}

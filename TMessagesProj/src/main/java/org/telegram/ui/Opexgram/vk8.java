package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class vk8 {
    public static id3 a(s81 s81Var, String str, byte[] bArr, Map map) throws jd3 {
        y56 source = new y56(s81Var);
        Map empty = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(str);
        wy8.l(uri, "The uri must be set.");
        y81 original = new y81(uri, 2, bArr, map, 0L, -1L, null, 1);
        y81 current = original;
        int redirects = 0;
        try {
            while (true) {
                w81 stream = new w81(source, current);
                try {
                    byte[] data = p60.b(stream);
                    ly2 event = new ly2(-1L, original, SystemClock.elapsedRealtime());
                    event.d = source.c;
                    event.e = source.d;
                    event.g = data.length;
                    my2 info = new my2(event);
                    pr1 result = new pr1(data);
                    result.c = info;
                    return new id3(result);
                } catch (dh2 error) {
                    String location = null;
                    if ((error.c == 307 || error.c == 308) && redirects < 5 && error.d != null) {
                        List locations = (List) error.d.get("Location");
                        if (locations != null && !locations.isEmpty()) {
                            location = (String) locations.get(0);
                        }
                    }
                    if (location == null) {
                        throw error;
                    }
                    redirects++;
                    x81 next = current.a();
                    next.a = Uri.parse(location);
                    current = next.a();
                } finally {
                    String initialized = et6.a;
                    try {
                        stream.close();
                    } catch (IOException ignored) {
                    }
                }
            }
        } catch (Exception error) {
            throw new jd3(original, source.c, source.a.getResponseHeaders(), source.b, error);
        }
    }

    public static boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean c(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}

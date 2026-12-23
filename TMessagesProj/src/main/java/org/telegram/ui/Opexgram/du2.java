package org.telegram.ui.Opexgram;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public final class du2 {
    public static final d4 b = new d4("LibraryVersion", "", (byte) 2);
    public static final du2 c = new du2();
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    public final String a(String libraryName) {
        vy8.g(libraryName, "Please provide a valid libraryName");
        if (a.containsKey(libraryName)) {
            return a.get(libraryName);
        }
        String version = null;
        InputStream stream = null;
        try {
            try {
                stream = du2.class.getResourceAsStream("/" + libraryName + ".properties");
                if (stream != null) {
                    Properties properties = new Properties();
                    properties.load(stream);
                    version = properties.getProperty("version", null);
                    if (Log.isLoggable(b.b, Log.VERBOSE)) {
                        Log.v("LibraryVersion", prefix(libraryName + " version is " + version));
                    }
                } else if (Log.isLoggable(b.b, Log.WARN)) {
                    Log.w("LibraryVersion", prefix("Failed to get app version for libraryName: " + libraryName));
                }
            } catch (IOException exception) {
                if (Log.isLoggable(b.b, Log.ERROR)) {
                    Log.e("LibraryVersion", prefix("Failed to get app version for libraryName: " + libraryName), exception);
                }
            }
        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException ignored) {
                }
            }
        }
        if (version == null) {
            if (Log.isLoggable(b.b, Log.DEBUG)) {
                Log.d("LibraryVersion", prefix(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"));
            }
            version = "UNKNOWN";
        }
        a.put(libraryName, version);
        return version;
    }

    private static String prefix(String message) {
        return b.c == null ? message : b.c.concat(message);
    }
}

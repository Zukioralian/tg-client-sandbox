package org.telegram.ui.Opexgram;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

public final class pr {
    public final long a;

    public pr(long j) {
        this.a = j;
    }

    public static pr a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        pr prVar = null;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("nextRequestWaitMillis")) {
                    long j = jsonReader.peek() == JsonToken.STRING
                            ? Long.parseLong(jsonReader.nextString())
                            : jsonReader.nextLong();
                    prVar = new pr(j);
                    break;
                }
                jsonReader.skipValue();
            }
            if (prVar == null) {
                throw new IOException("Response is missing nextRequestWaitMillis field.");
            }
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
        jsonReader.close();
        return prVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pr)) {
            return false;
        }
        return this.a == ((pr) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.a + "}";
    }
}

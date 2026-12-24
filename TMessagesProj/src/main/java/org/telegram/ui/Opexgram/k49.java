package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class k49 {
    public static Map a(String str, Bundle bundle) {
        Map map = (Map) bundle.getSerializable(str);
        if (map == null) {
            return tg8.l;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : ((Map<?, ?>) map).entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                hashMap.put((Integer) entry.getKey(), (Integer) entry.getValue());
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }
}

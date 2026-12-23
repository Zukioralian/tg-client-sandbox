package org.telegram.ui.Opexgram;
import java.util.LinkedHashMap;
import java.util.Map;

public class u47 {
    public final String a;
    public final LinkedHashMap b;

    public u47(String str) {
        if (!j29.a(str)) {
            bq2.j("'name' is not a valid token.");
            throw null;
        }
        this.a = str;
        this.b = new LinkedHashMap();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        for (Object element : this.b.entrySet()) {
            Map.Entry entry = (Map.Entry) element;
            sb.append("; ");
            sb.append((String) entry.getKey());
            String str = (String) entry.getValue();
            if (str != null && str.length() != 0) {
                sb.append("=");
                sb.append(str);
            }
        }
        return sb.toString();
    }
}

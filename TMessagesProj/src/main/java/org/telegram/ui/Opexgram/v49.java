package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public abstract class v49 {
    public static final void a(StringBuilder sb, Iterator it, kf9 kf9Var) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(kf9.s(entry.getKey()));
            sb.append(" : ");
            sb.append(kf9.s(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(kf9.s(entry2.getKey()));
                sb.append(" : ");
                sb.append(kf9.s(entry2.getValue()));
            }
        }
    }
}

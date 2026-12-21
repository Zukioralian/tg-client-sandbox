package org.telegram.ui.Opexgram;
import java.util.Calendar;
import java.util.Locale;

public abstract class d48 {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (wf8.v == null) {
            wf8.v = new wf8((byte) 14);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", xu0.p(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}

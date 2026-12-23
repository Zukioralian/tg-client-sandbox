package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

public final class pb1 extends zo6 {
    public static final mb1 b = new mb1();
    public final ArrayList a = new ArrayList();

    public pb1(ob1 type) {
        Objects.requireNonNull(type);
        Locale locale = Locale.US;
        this.a.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            this.a.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (ho2.a >= 9) {
            this.a.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override
    public final String toString() {
        DateFormat format = (DateFormat) this.a.get(0);
        if (format instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) format).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + format.getClass().getSimpleName() + ')';
    }

    @Override
    public final void write(cq2 writer, Object value) throws IOException {
        Date date = (Date) value;
        if (date == null) {
            writer.i();
            return;
        }
        DateFormat format = (DateFormat) this.a.get(0);
        String result;
        synchronized (this.a) {
            result = format.format(date);
        }
        writer.r(result);
    }
}

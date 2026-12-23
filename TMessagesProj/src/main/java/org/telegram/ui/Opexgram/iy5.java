package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;

public final class iy5 extends zo6 {
    public static final a b = new a();
    public final SimpleDateFormat a = new SimpleDateFormat("MMM d, yyyy");

    private iy5() {
    }

    public iy5(int unused) {
        this();
    }

    @Override
    public final void write(cq2 writer, Object value) throws IOException {
        Date date = (Date) value;
        if (date == null) {
            writer.i();
            return;
        }
        String result;
        synchronized (this) {
            result = this.a.format(date);
        }
        writer.r(result);
    }

    public static class a implements ap6 {
        @Override
        public final zo6 create(fd2 gson, kq6 type) {
            return type.a == Date.class ? new iy5(0) : null;
        }
    }
}

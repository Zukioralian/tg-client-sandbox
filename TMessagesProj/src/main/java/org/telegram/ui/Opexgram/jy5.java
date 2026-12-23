package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.sql.Time;
import java.text.SimpleDateFormat;

public final class jy5 extends zo6 {
    public static final a b = new a();
    public final SimpleDateFormat a = new SimpleDateFormat("hh:mm:ss a");

    private jy5() {
    }

    public jy5(int unused) {
        this();
    }

    @Override
    public final void write(cq2 writer, Object value) throws IOException {
        Time time = (Time) value;
        if (time == null) {
            writer.i();
            return;
        }
        String result;
        synchronized (this) {
            result = this.a.format(time);
        }
        writer.r(result);
    }

    public static class a implements ap6 {
        @Override
        public final zo6 create(fd2 gson, kq6 type) {
            return type.a == Time.class ? new jy5(0) : null;
        }
    }
}

package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.sql.Timestamp;

public final class ly5 extends zo6 {
    public static final ky5 b = new ky5();
    public final zo6 a;

    public ly5(zo6 delegate) {
        this.a = delegate;
    }

    @Override
    public final void write(cq2 writer, Object value) throws IOException {
        Timestamp timestamp = (Timestamp) value;
        this.a.write(writer, timestamp);
    }
}

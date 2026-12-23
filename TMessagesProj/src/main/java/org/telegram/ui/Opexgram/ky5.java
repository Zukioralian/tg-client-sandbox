package org.telegram.ui.Opexgram;

import java.sql.Timestamp;
import java.util.Date;

public class ky5 implements ap6 {
    @Override
    public final zo6 create(fd2 gson, kq6 type) {
        if (type.a != Timestamp.class) {
            return null;
        }
        gson.getClass();
        zo6 adapter = gson.b(new kq6(Date.class));
        return new ly5(adapter);
    }
}

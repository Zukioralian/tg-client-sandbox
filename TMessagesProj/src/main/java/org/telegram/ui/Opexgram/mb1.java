package org.telegram.ui.Opexgram;

import java.util.Date;

public class mb1 implements ap6 {
    @Override
    public final zo6 create(fd2 gson, kq6 type) {
        return type.a == Date.class ? new pb1(ob1.a) : null;
    }

    @Override
    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }
}

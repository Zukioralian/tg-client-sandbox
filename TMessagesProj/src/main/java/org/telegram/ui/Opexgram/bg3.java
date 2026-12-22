package org.telegram.ui.Opexgram;

public final class bg3 {
    public final Object a;
    public final byte b;

    public bg3(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof ch3) {
            this.b = (byte) 2;
        } else {
            eu4.f();
            throw null;
        }
    }
}

package org.telegram.ui.Opexgram;

public final class np2 implements it6 {
    public final byte a;

    public np2(byte b) {
        this.a = b;
    }

    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((jt6) obj2).b((String) obj);
                break;
            default:
                ((jt6) obj2).add(((Boolean) obj).booleanValue());
                break;
        }
    }
}

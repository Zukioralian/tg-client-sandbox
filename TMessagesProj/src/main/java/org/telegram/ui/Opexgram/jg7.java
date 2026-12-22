package org.telegram.ui.Opexgram;

public final class jg7 {
    public final Object a;
    public final Object b;
    public final Object c;

    public jg7(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.a;
        return new IllegalArgumentException(x93.k(String.valueOf(obj), "=", String.valueOf(this.c), rq5.s("Multiple entries with same key: ", String.valueOf(obj), "=", String.valueOf(this.b), " and ")));
    }
}

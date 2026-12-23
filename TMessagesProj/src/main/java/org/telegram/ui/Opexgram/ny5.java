package org.telegram.ui.Opexgram;

public abstract class ny5 {
    public static final boolean a;
    public static final iy5.a b;
    public static final jy5.a c;
    public static final ky5 d;

    static {
        boolean supported;
        try {
            Class.forName("java.sql.Date");
            supported = true;
        } catch (ClassNotFoundException ignored) {
            supported = false;
        }
        a = supported;
        if (supported) {
            new my5(java.sql.Date.class);
            new my5(java.sql.Timestamp.class);
            b = iy5.b;
            c = jy5.b;
            d = ly5.b;
        } else {
            b = null;
            c = null;
            d = null;
        }
    }
}

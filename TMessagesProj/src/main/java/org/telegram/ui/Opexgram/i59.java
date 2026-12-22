package org.telegram.ui.Opexgram;

public abstract class i59 {
    public static final m59 a;
    public static final m59 b;

    static {
        m59 m59Var = null;
        try {
            m59Var = (m59) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = m59Var;
        b = new m59();
    }
}

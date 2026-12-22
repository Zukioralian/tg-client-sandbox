package org.telegram.ui.Opexgram;

public abstract class n39 {
    public static final b39 a;
    public static final b39 b;

    static {
        b39 b39Var = null;
        try {
            b39Var = (b39) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b39Var;
        b = new b39();
    }
}

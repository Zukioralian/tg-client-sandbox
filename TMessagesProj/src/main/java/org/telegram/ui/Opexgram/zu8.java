package org.telegram.ui.Opexgram;

public abstract class zu8 {
    public static final qu8 a = new qu8();
    public static final qu8 b;

    static {
        qu8 qu8Var = null;
        try {
            qu8Var = (qu8) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qu8Var;
    }
}

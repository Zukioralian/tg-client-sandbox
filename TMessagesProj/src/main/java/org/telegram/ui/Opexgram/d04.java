package org.telegram.ui.Opexgram;

public abstract class d04 {
    public static final c04 a;
    public static final c04 b;

    static {
        u45 u45Var = u45.c;
        c04 c04Var = null;
        try {
            c04Var = (c04) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c04Var;
        b = new c04();
    }
}

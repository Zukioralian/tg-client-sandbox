package org.telegram.ui.Opexgram;

public abstract class us1 {
    public static final ts1 a = new ts1();
    public static final ts1 b;

    static {
        u45 u45Var = u45.c;
        ts1 ts1Var = null;
        try {
            ts1Var = (ts1) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ts1Var;
    }
}

package org.telegram.ui.Opexgram;

public abstract class z53 {
    public static final y53 a;
    public static final y53 b;

    static {
        u45 u45Var = u45.c;
        y53 y53Var = null;
        try {
            y53Var = (y53) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = y53Var;
        b = new y53();
    }
}

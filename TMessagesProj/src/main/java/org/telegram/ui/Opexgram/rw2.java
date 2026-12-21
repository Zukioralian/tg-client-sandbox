package org.telegram.ui.Opexgram;

public abstract class rw2 {
    public static final qw2 a;
    public static final qw2 b;

    static {
        u45 u45Var = u45.c;
        qw2 qw2Var = null;
        try {
            qw2Var = (qw2) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qw2Var;
        b = new qw2();
    }
}

package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class po9 {
    public static final oo9 a = new oo9();
    public static final oo9 b;

    static {
        oo9 oo9Var = null;
        try {
            oo9Var = (oo9) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oo9Var;
    }
}

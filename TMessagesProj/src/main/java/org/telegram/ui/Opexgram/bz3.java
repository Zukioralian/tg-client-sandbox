package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class bz3 extends Exception {
    public final zy3 a;

    public bz3(String str, IOException iOException) {
        super(str, iOException);
        this.a = zy3.INTERNAL_ERROR;
    }

    public bz3(zy3 zy3Var, String str) {
        super(str);
        this.a = zy3Var;
    }
}

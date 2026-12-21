package org.telegram.ui.Opexgram;
import java.io.Serializable;

public abstract class n19 {
    public static db6 a(db6 db6Var) {
        return !(db6Var instanceof gb6) ? db6Var instanceof fb6 ? db6Var : db6Var instanceof Serializable ? new fb6(db6Var) : new gb6(db6Var) : db6Var;
    }
}

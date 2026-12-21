package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class q38 {
    public static void a(s81 s81Var) {
        if (s81Var != null) {
            try {
                s81Var.close();
            } catch (IOException unused) {
            }
        }
    }
}

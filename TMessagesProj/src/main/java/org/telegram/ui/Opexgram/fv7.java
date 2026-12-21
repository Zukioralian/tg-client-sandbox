package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class fv7 {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            le6.i(e);
        }
    }
}

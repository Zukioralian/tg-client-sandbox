package org.telegram.ui.Opexgram;

import java.io.Closeable;
import java.io.IOException;

public abstract class dq8 {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException ignored) {
            }
        }
    }
}

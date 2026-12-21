package org.telegram.ui.Opexgram;
import java.io.IOException;

public class v81 extends IOException {
    public final int a;

    public v81(int i) {
        this.a = i;
    }

    public v81(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public v81(String str, int i) {
        super(str);
        this.a = i;
    }

    public v81(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}

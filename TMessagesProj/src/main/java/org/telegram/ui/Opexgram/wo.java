package org.telegram.ui.Opexgram;

public class wo extends Exception {
    public wo() {
        super();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(String str) {
        super(str);
        vy8.g(str, "Detail message must not be empty");
    }

    public wo(String str, Throwable th) {
        super(str, th);
    }
}

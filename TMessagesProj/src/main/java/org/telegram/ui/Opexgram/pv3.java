package org.telegram.ui.Opexgram;

public final class pv3 extends Exception {
    public final byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv3(String str, Throwable th) {
        super(str, th);
        vy8.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public pv3(String str, int i) {
        super(str);
        vy8.g(str, "Provided message must not be empty.");
        this.a = (byte) (i);
    }
}

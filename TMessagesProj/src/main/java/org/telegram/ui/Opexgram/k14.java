package org.telegram.ui.Opexgram;

public final class k14 extends RuntimeException {
    public k14(String message) {
        super(message);
    }
    public Throwable a;

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}

package org.telegram.ui.Opexgram;

public enum gu2 {
    ON_CREATE,
    ON_START,
    ON_RESUME,
    ON_PAUSE,
    ON_STOP,
    ON_DESTROY,
    ON_ANY;

    public static final eu2 Companion = new eu2();

    public final hu2 a() {
        switch (fu2.a[ordinal()]) {
            case 1:
            case 2:
                return hu2.c;
            case 3:
            case 4:
                return hu2.d;
            case 5:
                return hu2.e;
            case 6:
                return hu2.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}

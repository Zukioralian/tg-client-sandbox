package org.telegram.ui.Opexgram;

public final class OpexgramThrow {
    private OpexgramThrow() {
    }

    public static RuntimeException sneaky(Throwable t) {
        return OpexgramThrow.<RuntimeException>sneaky0(t);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneaky0(Throwable t) throws T {
        throw (T) t;
    }

    public static <T extends Throwable> void declare(Class<T> cls) throws T {
    }
}

package org.telegram.ui.Opexgram;

public final class lz4 extends mz4 {
    public lz4() {
        super("NOT_NULL", 3);
    }

    public final boolean apply(Object obj) {
        return obj != null;
    }

    public final String toString() {
        return "Predicates.notNull()";
    }
}

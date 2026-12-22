package org.telegram.ui.Opexgram;

public final class kz4 extends mz4 {
    public kz4() {
        super("IS_NULL", 2);
    }

    public final boolean apply(Object obj) {
        return obj == null;
    }

    public final String toString() {
        return "Predicates.isNull()";
    }
}

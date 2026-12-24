package org.telegram.ui.Opexgram;

public enum mz4 implements gz4 {
    ALWAYS_TRUE {
        @Override
        public boolean apply(Object obj) {
            return true;
        }

        @Override
        public String toString() {
            return "Predicates.alwaysTrue()";
        }
    },
    ALWAYS_FALSE {
        @Override
        public boolean apply(Object obj) {
            return false;
        }

        @Override
        public String toString() {
            return "Predicates.alwaysFalse()";
        }
    },
    IS_NULL {
        @Override
        public boolean apply(Object obj) {
            return obj == null;
        }

        @Override
        public String toString() {
            return "Predicates.isNull()";
        }
    },
    NOT_NULL {
        @Override
        public boolean apply(Object obj) {
            return obj != null;
        }

        @Override
        public String toString() {
            return "Predicates.notNull()";
        }
    };

    public static final mz4 a = ALWAYS_TRUE;
    public static final mz4[] b = values();

    @Override
    public abstract boolean apply(Object obj);

    @Override
    public abstract String toString();
}

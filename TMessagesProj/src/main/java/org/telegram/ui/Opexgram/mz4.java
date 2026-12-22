package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public abstract class mz4 implements gz4 {
    public static final iz4 a;
    public static final /* synthetic */ mz4[] b;

    static {
        iz4 iz4Var = new iz4();
        a = iz4Var;
        b = new mz4[]{iz4Var, new mz4() { // from class: jz4
            @Override // gz4
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new mz4() { // from class: kz4
            @Override // gz4
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new mz4() { // from class: lz4
            @Override // gz4
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static mz4 valueOf(String str) {
        return (mz4) Enum.valueOf(mz4.class, str);
    }

    public static mz4[] values() {
        return (mz4[]) b.clone();
    }
}

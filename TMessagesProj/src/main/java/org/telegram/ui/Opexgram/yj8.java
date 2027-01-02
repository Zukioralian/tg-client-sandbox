package org.telegram.ui.Opexgram;

public abstract class yj8 {
    public static Exception a(o0 o0Var, String str, Exception exc) {
        try {
        if (exc instanceof n41) {
            return new n41(o0Var, str);
        }
        if (exc instanceof l62) {
            return new l62(o0Var, str);
        }
        throw new o32();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}

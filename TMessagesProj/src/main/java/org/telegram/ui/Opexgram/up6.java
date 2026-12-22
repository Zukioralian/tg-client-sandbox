package org.telegram.ui.Opexgram;
import java.util.Locale;

public class up6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        Locale locale = (Locale) obj;
        cq2Var.r(locale == null ? null : locale.toString());
    }
}

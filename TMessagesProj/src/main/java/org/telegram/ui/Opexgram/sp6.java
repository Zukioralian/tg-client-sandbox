package org.telegram.ui.Opexgram;
import java.util.Currency;

public class sp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        cq2Var.r(((Currency) obj).getCurrencyCode());
    }
}

package org.telegram.ui.Opexgram;

public class bq6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) {
        Boolean bool = (Boolean) obj;
        cq2Var.r(bool == null ? "null" : bool.toString());
    }
}

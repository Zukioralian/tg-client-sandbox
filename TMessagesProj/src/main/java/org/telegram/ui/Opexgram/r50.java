package org.telegram.ui.Opexgram;

public class r50 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r50(String str, q50 q50Var) {
        super(yz4.l(str, ", frames: ").append(q50Var.a()).toString());
        StringBuilder l = yz4.l(str, ", frames: ");
        l.append(q50Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r50(String str, q50 q50Var, Exception exc) {
        super(yz4.l(str, ", frames: ").append(q50Var.a()).toString(), exc);
        StringBuilder l = yz4.l(str, ", frames: ");
        l.append(q50Var.a());
    }
}

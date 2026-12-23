package org.telegram.ui.Opexgram;
import java.util.Map;

public final /* synthetic */ class mc1 implements gz4 {
    public final /* synthetic */ byte a;

    public mc1(byte discriminator) {
        this.a = discriminator;
    }

    @Override // gz4
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                if (((Map.Entry) obj).getKey() != null) {
                    break;
                }
                break;
            case 1:
                if (((String) obj) != null) {
                    break;
                }
                break;
            default:
                am2 am2Var = (am2) obj;
                if (am2Var.b.equals("com.apple.iTunes") && am2Var.c.equals("iTunSMPB")) {
                    break;
                }
                break;
        }
        return true;
    }
}

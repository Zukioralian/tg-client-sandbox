package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class dr5 implements xq5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dr5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xq5
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yq5 yq5Var = new yq5();
                yq5Var.c = ((so2) obj).create(yq5Var, yq5Var);
                return yq5Var;
            default:
                return (Iterator) obj;
        }
    }
}

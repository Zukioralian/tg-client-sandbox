package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class v34 extends zo6 {
    public static final u34 b = new u34(new v34((byte) 0), (byte) 0);
    public final /* synthetic */ byte a;

    public /* synthetic */ v34(byte b2) {
        this.a = b2;
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                cq2Var.q((Number) obj);
                break;
            case 1:
                Number number = (Number) obj;
                if (number != null) {
                    double doubleValue = number.doubleValue();
                    fd2.a(doubleValue);
                    cq2Var.n(doubleValue);
                    break;
                } else {
                    cq2Var.i();
                    break;
                }
            case 2:
                Number number2 = (Number) obj;
                if (number2 != null) {
                    float floatValue = number2.floatValue();
                    fd2.a(floatValue);
                    if (!(number2 instanceof Float)) {
                        number2 = Float.valueOf(floatValue);
                    }
                    cq2Var.q(number2);
                    break;
                } else {
                    cq2Var.i();
                    break;
                }
            default:
                cq2Var.i();
                break;
        }
    }
}

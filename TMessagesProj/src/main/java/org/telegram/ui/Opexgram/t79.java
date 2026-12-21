package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

public final class t79 {
    public final wt1 a;
    public final AtomicLong b;

    public t79(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new wt1(context, wt1.o, new yd6("mlkit:vision"), h82.c);
                break;
            case 2:
                this.b = new AtomicLong(-1L);
                this.a = new wt1(context, wt1.o, new yd6("mlkit:vision"), h82.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new wt1(context, wt1.o, new yd6("mlkit:natural_language"), h82.c);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;

public final /* synthetic */ class zn2 implements v32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co2 b;

    public /* synthetic */ zn2(co2 co2Var, byte b) {
        this.a = b;
        this.b = co2Var;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        byte b = this.a;
        co2 co2Var = this.b;
        switch (b) {
            case 0:
                g31 g31Var = (g31) obj;
                g31Var.getClass();
                Log.w(ga5.a(co2.class).b(), "CorruptionException in " + co2Var.a + " DataStore running in process " + Process.myPid(), g31Var);
                return new by3(true);
            default:
                Context context = (Context) obj;
                context.getClass();
                String str = co2Var.a;
                LinkedHashSet linkedHashSet = iu5.a;
                linkedHashSet.getClass();
                return pv0.a(new gu5(context, str, ju5.a, new h91(linkedHashSet, null, (byte) 2), new hu5(3, null)));
        }
    }
}

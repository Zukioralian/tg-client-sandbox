package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.List;

public final class co2 {
    public static final /* synthetic */ hq2[] d;
    public final String a;
    public final ThreadLocal b;
    public final j53 c;

    static {
        n45 n45Var = new n45(z70.NO_RECEIVER, co2.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ga5.a.getClass();
        d = new hq2[]{n45Var};
    }

    public co2(Context context, String str) {
        j53 j53Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        byte b = 0;
        j53 j53Var2 = new j53((Object) new zn2(this, b), (byte) 28);
        byte b2 = 1;
        zn2 zn2Var = new zn2(this, b2);
        pd1 pd1Var = bk1.a;
        pc1 pc1Var = pc1.c;
        cb6 cb6Var = new cb6();
        pc1Var.getClass();
        h21 a = i18.a(v08.c(pc1Var, cb6Var));
        vt2 vt2Var = new vt2(str, j53Var2, zn2Var, a);
        d[0].getClass();
        j53 j53Var3 = (j53) vt2Var.c;
        if (j53Var3 == null) {
            synchronized (vt2Var.b) {
                if (((j53) vt2Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    z91 z91Var = new z91(new qv1(new pv1(new oz4((byte) 0, applicationContext, vt2Var), b2)), pv0.a(new f81((List) zn2Var.invoke(applicationContext), null, b)), j53Var2, a);
                    byte b3 = 25;
                    vt2Var.c = new j53(new j53(z91Var, b3), b3);
                }
                j53Var = (j53) vt2Var.c;
                j53Var.getClass();
            }
            j53Var3 = j53Var;
        }
        this.c = j53Var3;
    }

    public final void a(v32 v32Var) {
    }

    public final Object b(pz4 pz4Var, Long l) {
        pz4Var.getClass();
        return mw7.a(new ao2(this, pz4Var, l, null, (byte) 0));
    }
}

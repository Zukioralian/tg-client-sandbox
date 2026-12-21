package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Scope;

public abstract class ac7 {
    public static final bm2 a;
    public static final ve b;

    static {
        ue ueVar = new ue();
        bm2 bm2Var = new bm2((byte) 2);
        a = bm2Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new ve("SignIn.API", bm2Var, ueVar);
    }
}

package org.telegram.ui.Opexgram;

public final /* synthetic */ class c89 implements a55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn6 b;

    public /* synthetic */ c89(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override // a55
    public final Object get() {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("json"), ke2.s);
            case 1:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("proto"), cp9.s);
            case 2:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("json"), b99.t);
            case 3:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("proto"), wv3.t);
            case 4:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("json"), do9.t);
            case 5:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("proto"), kf9.v);
            case 6:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("json"), su0.v);
            default:
                return nn6Var.a("FIREBASE_ML_SDK", new lp1("proto"), cp9.v);
        }
    }
}

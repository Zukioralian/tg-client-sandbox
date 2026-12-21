package org.telegram.ui.Opexgram;

public abstract class tn7 {
    public static final nt1 a;
    public static final nt1 b;
    public static final nt1[] c;

    static {
        nt1 nt1Var = new nt1("GET_CREDENTIAL", 1L);
        a = nt1Var;
        nt1 nt1Var2 = new nt1("CREDENTIAL_REGISTRY", 1L);
        nt1 nt1Var3 = new nt1("CLEAR_REGISTRY", 2L);
        nt1 nt1Var4 = new nt1("CLEAR_CREATION_OPTIONS", 1L);
        nt1 nt1Var5 = new nt1("CLEAR_CREDENTIAL_STATE", 1L);
        nt1 nt1Var6 = new nt1("CREATE_CREDENTIAL", 3L);
        b = nt1Var6;
        c = new nt1[]{nt1Var, nt1Var2, nt1Var3, nt1Var4, nt1Var5, nt1Var6, new nt1("REGISTER_CREATION_OPTIONS", 1L), new nt1("REGISTER_EXPORT", 1L), new nt1("IMPORT_CREDENTIALS", 1L), new nt1("SIGNAL_CREDENTIAL_STATE", 1L), new nt1("CLEAR_EXPORT", 1L), new nt1("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new nt1("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new nt1("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}

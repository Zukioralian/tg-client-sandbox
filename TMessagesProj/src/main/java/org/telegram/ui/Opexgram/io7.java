package org.telegram.ui.Opexgram;

public abstract class io7 {
    public static final nt1 a;
    public static final nt1[] b;

    static {
        nt1 nt1Var = new nt1("wallet", 1L);
        nt1 nt1Var2 = new nt1("wallet_biometric_auth_keys", 1L);
        nt1 nt1Var3 = new nt1("wallet_payment_dynamic_update", 2L);
        a = nt1Var3;
        b = new nt1[]{nt1Var, nt1Var2, nt1Var3, new nt1("wallet_1p_initialize_buyflow", 1L), new nt1("wallet_warm_up_ui_process", 1L), new nt1("wallet_get_setup_wizard_intent", 4L), new nt1("wallet_get_payment_card_recognition_intent", 1L)};
    }
}

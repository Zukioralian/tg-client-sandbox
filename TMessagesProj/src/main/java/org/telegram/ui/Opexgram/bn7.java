package org.telegram.ui.Opexgram;

public abstract class bn7 {
    public static final nt1 a;
    public static final nt1[] b;

    static {
        nt1 nt1Var = new nt1("fpnv_exchange_credential_response_for_phone_number_api", -1, 1L, true);
        nt1 nt1Var2 = new nt1("fpnv_get_consent_screen_intent", -1, 1L, true);
        nt1 nt1Var3 = new nt1("fpnv_get_digital_credential_payload_api", -1, 1L, true);
        nt1 nt1Var4 = new nt1("fpnv_get_verification_support_info", -1, 1L, true);
        a = nt1Var4;
        b = new nt1[]{nt1Var, nt1Var2, nt1Var3, nt1Var4, new nt1("fpnv_test_sessions", -1, 1L, true), new nt1("fpnv_verify_phone_number", -1, 1L, true)};
    }
}

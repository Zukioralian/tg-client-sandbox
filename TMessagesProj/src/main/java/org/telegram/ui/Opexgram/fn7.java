package org.telegram.ui.Opexgram;

public abstract class fn7 {
    public static final nt1 a;
    public static final nt1[] b;

    static {
        nt1 nt1Var = new nt1("auth_api_credentials_begin_sign_in", 9L);
        nt1 nt1Var2 = new nt1("auth_api_credentials_sign_out", 2L);
        a = nt1Var2;
        b = new nt1[]{nt1Var, nt1Var2, new nt1("auth_api_credentials_authorize", 1L), new nt1("auth_api_credentials_revoke_access", 1L), new nt1("auth_api_credentials_save_password", 4L), new nt1("auth_api_credentials_get_sign_in_intent", 6L), new nt1("auth_api_credentials_save_account_linking_token", 3L), new nt1("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}

package org.telegram.ui.Opexgram;
import java.util.LinkedHashMap;

public abstract class n55 {
    public static final LinkedHashMap a;

    static {
        gr4[] gr4VarArr = {new gr4(wp1.UNKNOWN_ERR, new o0((byte) 26)), new gr4(wp1.ABORT_ERR, new o0((byte) 0)), new gr4(wp1.ATTESTATION_NOT_PRIVATE_ERR, new o0((byte) 16)), new gr4(wp1.CONSTRAINT_ERR, new o0((byte) 1)), new gr4(wp1.DATA_ERR, new o0((byte) 3)), new gr4(wp1.INVALID_STATE_ERR, new o0((byte) 10)), new gr4(wp1.ENCODING_ERR, new o0((byte) 4)), new gr4(wp1.NETWORK_ERR, new o0((byte) 12)), new gr4(wp1.NOT_ALLOWED_ERR, new o0((byte) 14)), new gr4(wp1.NOT_SUPPORTED_ERR, new o0((byte) 17)), new gr4(wp1.SECURITY_ERR, new o0((byte) 22)), new gr4(wp1.TIMEOUT_ERR, new o0((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(l63.a(12));
        l63.c(linkedHashMap, gr4VarArr);
        a = linkedHashMap;
    }
}

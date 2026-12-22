package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public final class at8 extends pe7 {
    public ka8 b;

    @Override // pe7
    public final void r(xm8 xm8Var) {
        String str;
        int i = xm8Var.a;
        switch (i) {
            case 4000:
                str = "TARGET_NODE_NOT_CONNECTED";
                break;
            case 4001:
                str = "DUPLICATE_LISTENER";
                break;
            case 4002:
                str = "UNKNOWN_LISTENER";
                break;
            case 4003:
                str = "DATA_ITEM_TOO_LARGE";
                break;
            case 4004:
                str = "INVALID_TARGET_NODE";
                break;
            case 4005:
                str = "ASSET_UNAVAILABLE";
                break;
            case 4006:
                str = "DUPLICATE_CAPABILITY";
                break;
            case 4007:
                str = "UNKNOWN_CAPABILITY";
                break;
            case 4008:
                str = "WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED";
                break;
            case 4009:
                str = "UNSUPPORTED_BY_TARGET";
                break;
            case 4010:
                str = "ACCOUNT_KEY_CREATION_FAILED";
                break;
            default:
                str = d08.a(i);
                break;
        }
        gc8 gc8Var = new gc8(new Status(i, str, null, null), xm8Var.b);
        ka8 ka8Var = this.b;
        if (ka8Var != null) {
            ka8Var.a(gc8Var);
            this.b = null;
        }
    }
}

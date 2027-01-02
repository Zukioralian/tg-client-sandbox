package org.telegram.ui.Opexgram;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a51 b;

    public /* synthetic */ f41(a51 a51Var, byte b) {
        this.a = b;
        this.b = a51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a51 a51Var = this.b;
        switch (b) {
            case 0:
                a51Var.onError(new t31((CharSequence) null, (byte) 2));
                break;
            case 1:
                a51Var.onError(new t31((CharSequence) null, (byte) 2));
                break;
            case 2:
                a51Var.onResult(null);
                break;
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            case 6:
                a51Var.onResult(null);
                break;
            case 7:
                throw new UnsupportedOperationException();
            case 8:
                a51Var.onResult(null);
                break;
            case 9:
                a51Var.onError(new e62("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                a51Var.onError(new e62("No provider data returned.", (byte) 2));
                break;
        }
    }
}

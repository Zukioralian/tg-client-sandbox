package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.tlgen.*;

public interface vc4 {
    int getAccount();

    void hideProgress(boolean z);

    void onAlreadyLoggedIn(int i);

    void onAuthorized(TLGen_auth_Authorization_authorization tL_auth_authorization);

    void showAlert(String str, String str2);

    void showFieldError(View view);

    void showProgress(int i);
}

package org.telegram.ui.Opexgram;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public final class kd7 implements Runnable {
    public static final w03 c = new w03("RevokeAccessOperation", new String[0]);
    public final String a;
    public final z56 b;

    public kd7(String str) {
        vy8.f(str);
        this.a = str;
        this.b = new z56(null, (byte) 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        w03 w03Var = c;
        Status status = Status.RESULT_INTERNAL_ERROR;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.RESULT_SUCCESS;
            } else {
                Log.e(w03Var.b, w03Var.b("Unable to revoke access!", new Object[0]));
            }
            w03Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(w03Var.b, w03Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(w03Var.b, w03Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.setResult(status);
    }
}

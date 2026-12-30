package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

public abstract class uo8 {
    public static x82 a(Context context, GoogleSignInOptions googleSignInOptions) {
        vy8.h(googleSignInOptions);
        return new x82(context, new ve("Auth.GOOGLE_SIGN_IN_API", new bm2((byte) 9), new ue()), googleSignInOptions, new h82(new b99((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        z82 z82Var;
        GoogleSignInAccount googleSignInAccount;
        w03 w03Var = yd7.a;
        Status status = Status.RESULT_INTERNAL_ERROR;
        if (intent == null) {
            z82Var = new z82(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                z82Var = new z82(null, status);
            } else {
                z82Var = new z82(googleSignInAccount2, Status.RESULT_SUCCESS);
            }
        }
        Status status3 = z82Var.a;
        return (!status3.isSuccess() || (googleSignInAccount = z82Var.b) == null) ? Tasks.forException(vu7.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}

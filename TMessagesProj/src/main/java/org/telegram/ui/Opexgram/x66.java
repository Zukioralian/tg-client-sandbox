package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.Storage;
import java.util.concurrent.locks.ReentrantLock;

public final class x66 {
    public static final ReentrantLock c = new ReentrantLock();
    public static x66 d;
    public final ReentrantLock a = new ReentrantLock();
    public final SharedPreferences b;
    private final Storage storage;

    public x66(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
        this.storage = Storage.getInstance(context);
    }

    public static x66 a(Context context) {
        vy8.h(context);
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        try {
            x66 x66Var = d;
            if (x66Var == null) {
                x66Var = new x66(context.getApplicationContext());
                d = x66Var;
            }
            return x66Var;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String f(String str, String str2) {
        return x93.k(str, ":", str2, new StringBuilder(str.length() + 1 + String.valueOf(str2).length()));
    }

    public final GoogleSignInAccount b() {
        return this.storage.getSavedDefaultGoogleSignInAccount();
    }

    public final void c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        this.storage.saveDefaultGoogleSignInAccount(googleSignInAccount, googleSignInOptions);
    }

    public final void d(String str, String str2) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            this.b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String e(String str) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}

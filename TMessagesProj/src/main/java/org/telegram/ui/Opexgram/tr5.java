package org.telegram.ui.Opexgram;
import android.media.session.MediaSession;
import android.os.Bundle;

public final class tr5 {
    public static final String b;
    public static final String c;
    public final ur5 a;

    static {
        ae3.a("media3.session");
        String str = et6.a;
        b = "0";
        c = "1";
    }

    public tr5(int i, String str, rk3 rk3Var, Bundle bundle, MediaSession.Token token) {
        this.a = new ur5(i, str, rk3Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tr5) {
            return this.a.equals(((tr5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}

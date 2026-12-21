package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.regex.Pattern;

public final class ft6 {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ft6 c;
    public final wv3 a;

    public ft6(wv3 wv3Var) {
        this.a = wv3Var;
    }

    public final boolean a(tr trVar) {
        if (TextUtils.isEmpty(trVar.c)) {
            return true;
        }
        long j = trVar.f + trVar.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}

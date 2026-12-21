package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Stars.StarsIntroActivity;

public final class y46 {
    public final int a;
    public final a36 b;
    public final jm5 c = new jm5(this, (byte) 27);
    public CharSequence d;

    public y46(int i, a36 a36Var) {
        this.a = i;
        this.b = a36Var;
    }

    public final CharSequence a() {
        ArrayList arrayList = x46.a(this.a).d;
        double l = b56.l(arrayList, 0L, Long.MAX_VALUE);
        if (Math.round(l) <= 0) {
            return LocaleController.getString(R.string.OpexgramStarsSpendingInfo);
        }
        int g = b56.g(System.currentTimeMillis());
        double l2 = b56.l(arrayList, b56.j(g), b56.j(g + 1));
        return AndroidUtilities.replaceCharSequence("%2$s", AndroidUtilities.replaceCharSequence("%1$s", LocaleController.getString(R.string.OpexgramStarsSpendingSummary), StarsIntroActivity.replaceStarsWithPlain(b56.m(l2), 0.7f)), StarsIntroActivity.replaceStarsWithPlain(b56.m(l), 0.7f));
    }
}

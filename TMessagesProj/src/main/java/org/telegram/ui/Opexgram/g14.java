package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.NewsSettingsActivity;

public final class g14 implements Utilities.Callback {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final NewsSettingsActivity.Delegate d;
    public final boolean e;

    public g14(boolean[] zArr, int[] iArr, boolean z, NewsSettingsActivity.Delegate delegate, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = delegate;
        this.e = z2;
    }

    @Override
    public final void run(Object obj) {
        NewsSettingsActivity.h(this.a, this.b, this.c, this.d, this.e, (Boolean) obj);
    }
}

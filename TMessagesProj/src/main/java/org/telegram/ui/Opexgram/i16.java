package org.telegram.ui.Opexgram;
import android.util.LongSparseArray;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;

public abstract class i16 {
    public static int a(Theme.ResourcesProvider resourcesProvider) {
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        return cw0.o(color, 255);
    }

    public static int b(int i, Theme.ResourcesProvider resourcesProvider) {
        int i2 = Theme.key_windowBackgroundWhite;
        return cw0.f(AndroidUtilities.computePerceivedBrightness(Theme.getColor(i2, resourcesProvider)) < 0.5f ? 0.3f : 0.16f, Theme.getColor(i2, resourcesProvider), i);
    }

    public static int c(Theme.ResourcesProvider resourcesProvider) {
        return cw0.k(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2, resourcesProvider), Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
    }

    public static int d(int i, Theme.ResourcesProvider resourcesProvider) {
        return cw0.f(0.38f, i, AndroidUtilities.computePerceivedBrightness(Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider)) < 0.5f ? -1 : -16777216);
    }
}

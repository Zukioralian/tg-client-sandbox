package org.telegram.ui.Opexgram;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;

public final class ng4 {
    public final Typeface[] a;
    public final Typeface[] b;

    public ng4() {
        int[] iArr = og4.i;
        this.a = new Typeface[iArr.length];
        this.b = new Typeface[iArr.length];
    }

    public static Typeface b(Typeface[] typefaceArr, int i) {
        Typeface typeface = null;
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i3 = 0; i3 < typefaceArr.length; i3++) {
            if (typefaceArr[i3] != null) {
                int[] iArr = og4.i;
                int abs = Math.abs(iArr[i3] - i);
                if (abs < i2 || (abs == i2 && iArr[i3] > i)) {
                    typeface = typefaceArr[i3];
                    i2 = abs;
                }
            }
        }
        return typeface;
    }

    public final Typeface a(int i, boolean z) {
        Typeface[] typefaceArr = this.a;
        Typeface b = b(z ? this.b : typefaceArr, i);
        return b != null ? b : b(typefaceArr, i);
    }
}

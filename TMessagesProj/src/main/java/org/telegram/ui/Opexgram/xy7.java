package org.telegram.ui.Opexgram;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

public abstract class xy7 {
    public static String a(to0 to0Var) {
        byte b = to0Var.a;
        int i = to0Var.b;
        int i2 = to0Var.c;
        int i3 = to0Var.e;
        return b != 1 ? b != 2 ? b != 3 ? b != 8 ? LocaleController.getString(R.string.OpexgramExportPreparing) : i3 > 0 ? LocaleController.formatString(R.string.OpexgramExportMediaProgress, Integer.valueOf(to0Var.d), Integer.valueOf(i3)) : LocaleController.getString(R.string.OpexgramExportMedia) : LocaleController.getString(R.string.OpexgramExportSaving) : LocaleController.getString(R.string.OpexgramExportPacking) : i2 > 0 ? LocaleController.formatString(R.string.OpexgramExportProgress, Integer.valueOf(i), Integer.valueOf(i2)) : LocaleController.formatString(R.string.OpexgramExportProgressUnknown, Integer.valueOf(i));
    }

    public static String b(to0 to0Var) {
        String c = ip0.c(to0Var.n);
        int i = to0Var.f;
        return i > 0 ? LocaleController.formatString(R.string.OpexgramExportDoneFailed, c, Integer.valueOf(i)) : LocaleController.formatString(R.string.OpexgramExportDone, c);
    }

    public static int c(to0 to0Var) {
        byte b = to0Var.a;
        if (b == 1) {
            int i = to0Var.j ? 65 : 90;
            int i2 = to0Var.b;
            int i3 = to0Var.c;
            if (i3 <= 0) {
                return 2;
            }
            return ((Math.min(i2, i3) * (i - 2)) / i3) + 2;
        }
        if (b == 2) {
            int i4 = to0Var.h;
            int i5 = to0Var.i;
            if (i5 <= 0) {
                return 90;
            }
            return ((Math.min(i4, i5) << 3) / i5) + 90;
        }
        if (b == 3) {
            return 99;
        }
        if (b == 4) {
            return 100;
        }
        if (b != 8) {
            return 0;
        }
        int i6 = to0Var.d;
        int i7 = to0Var.e;
        if (i7 <= 0) {
            return 65;
        }
        return ((Math.min(i6, i7) * 25) / i7) + 65;
    }
}

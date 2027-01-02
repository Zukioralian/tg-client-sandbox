package org.telegram.ui.Opexgram;

import java.util.Calendar;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.time.FastDateFormat;

public abstract class iy8 {
    public static volatile FastDateFormat a;
    public static volatile FastDateFormat b;

    public static String a(int i) {
        long j = i * 1000;
        String b2 = b(j);
        try {
            Calendar calendar = Calendar.getInstance();
            int i2 = calendar.get(6);
            int i3 = calendar.get(1);
            calendar.setTimeInMillis(j);
            int i4 = calendar.get(6);
            if (calendar.get(1) != i3) {
                return LocaleController.getInstance().getFormatterYear().format(j) + li7.a(-189972719212072L) + b2;
            }
            if (i4 == i2) {
                return b2;
            }
            if (i4 + 1 == i2) {
                return LocaleController.getString(R.string.ShortYesterday) + li7.a(-189981309146664L) + b2;
            }
            return LocaleController.getInstance().getFormatterDayMonth().format(j) + li7.a(-189989899081256L) + b2;
        } catch (Throwable unused) {
            return b2;
        }
    }

    public static String b(long j) {
        FastDateFormat formatterDay = LocaleController.getInstance().getFormatterDay();
        AtomicLong atomicLong = uf4.a;
        if (uf4.i(li7.a(-145274994562600L), false)) {
            try {
                FastDateFormat c = c(formatterDay);
                if (c != null) {
                    return c.format(j);
                }
            } catch (Throwable unused) {
            }
        }
        return formatterDay.format(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x005d, code lost:
    
        if (r3 != '\'') goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FastDateFormat c(FastDateFormat fastDateFormat) {
        char c;
        if (fastDateFormat == null) {
            return null;
        }
        if (fastDateFormat != a) {
            String pattern = fastDateFormat.getPattern();
            if (pattern != null && pattern.length() != 0) {
                int i = -1;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 < pattern.length()) {
                        char charAt = pattern.charAt(i2);
                        if (charAt != '\'') {
                            if (!z) {
                                if (charAt == 's' || charAt == 'S') {
                                    break;
                                }
                                if (charAt == 'm' && i < 0) {
                                    i = i2;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            z = !z;
                        }
                        i2++;
                    } else if (i >= 0) {
                        int i3 = i;
                        while (i3 < pattern.length() && pattern.charAt(i3) == 'm') {
                            i3++;
                        }
                        if (i > 0) {
                            c = pattern.charAt(i - 1);
                            if (!Character.isLetter(c)) {
                            }
                        }
                        c = ':';
                        pattern = pattern.substring(0, i3) + c + li7.a(-189998489015848L) + pattern.substring(i3);
                    }
                }
                b = pattern != null ? FastDateFormat.getInstance(pattern, fastDateFormat.getLocale()) : null;
                a = fastDateFormat;
            }
            pattern = null;
            b = pattern != null ? FastDateFormat.getInstance(pattern, fastDateFormat.getLocale()) : null;
            a = fastDateFormat;
        }
        return b;
    }
}

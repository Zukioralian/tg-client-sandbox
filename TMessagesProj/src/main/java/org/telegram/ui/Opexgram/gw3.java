package org.telegram.ui.Opexgram;

import android.graphics.Color;
import android.util.SparseIntArray;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* loaded from: classes3.dex */
public abstract class gw3 {
    public static final Pattern a = Pattern.compile(li7.a(-96084734121512L));
    public static final SparseIntArray b = new SparseIntArray();
    public static int c;

    public static int a(int i) {
        int a2 = fk7.a(0, 40);
        SparseIntArray sparseIntArray = b;
        synchronized (sparseIntArray) {
            if (a2 != c) {
                sparseIntArray.clear();
                c = a2;
            }
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
            int d = zd2.d(i, a2);
            sparseIntArray.put(i, d);
            return d;
        }
    }

    public static boolean b(String str) {
        char charAt;
        return !str.isEmpty() && ((charAt = str.charAt(0)) == 'a' || charAt == 'n' || charAt == 'm' || charAt == 'e' || charAt == 's' || str.trim().endsWith(li7.a(-95607992751656L)));
    }

    public static int c(String str, y43 y43Var) {
        int intValue;
        char charAt;
        String trim = str.trim();
        boolean endsWith = trim.endsWith(li7.a(-95616582686248L));
        if (endsWith) {
            trim = xu0.p(1, 0, trim);
        }
        if (trim.startsWith(li7.a(-95625172620840L))) {
            try {
                intValue = Color.parseColor(trim);
            } catch (Exception unused) {
                intValue = Utilities.parseInt(trim).intValue();
            }
        } else {
            intValue = (trim.isEmpty() || !((charAt = trim.charAt(0)) == 'a' || charAt == 'n' || charAt == 'm' || charAt == 'e' || charAt == 's')) ? Utilities.parseInt(trim).intValue() : d(trim, y43Var);
        }
        return endsWith ? y43Var == fk7.a ? a(intValue) : zd2.d(intValue, y43Var.b(0, 40)) : intValue;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0185, code lost:
    
        if (r1.equals(org.telegram.ui.Opexgram.li7.a(-96020309612072L)) != false) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(java.lang.String r14, org.telegram.ui.Opexgram.y43 r15) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Opexgram.gw3.d(java.lang.String, y43):int");
    }
}

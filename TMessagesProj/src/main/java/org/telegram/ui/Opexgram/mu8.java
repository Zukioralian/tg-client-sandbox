package org.telegram.ui.Opexgram;

public abstract class mu8 {
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:

        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long a(int i, String str) {
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        long j = 0;
        int i2 = 0;
        while (i < str.length() && str.charAt(i) >= '0' && str.charAt(i) <= '9') {
            j = (j * 10) + (str.charAt(i) - '0');
            i2++;
            if (i2 > 12) {
                return -1L;
            }
            i++;
        }
        return j;
    }
}

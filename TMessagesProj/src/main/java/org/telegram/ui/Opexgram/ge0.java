package org.telegram.ui.Opexgram;

public abstract class ge0 implements gz4 {
    public static ge0 a(String str) {
        int length = str.length();
        if (length != 0) {
            return length != 1 ? length != 2 ? new be0(str) : new ee0(str.charAt(0), str.charAt(1)) : new de0(str.charAt(0), (byte) 0);
        }
        return ae0.f;
    }

    public static String d(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Override // gz4
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c);

    public ge0 c() {
        return new be0(this);
    }
}

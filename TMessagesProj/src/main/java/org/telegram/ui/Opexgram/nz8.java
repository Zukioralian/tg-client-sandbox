package org.telegram.ui.Opexgram;

public abstract class nz8 {
    public static long a(long value) {
        short low = (short) value;
        short high = (short) (value >>> 16);
        short sum = (short) (low + high);
        short first = (short) ((short) ((sum << 9) | (sum >>> 23)) + low);
        short mixed = (short) (high ^ low);
        short last = (short) ((low << 13) | (low >>> 19));
        last = (short) (last ^ mixed);
        last = (short) (last ^ (mixed << 5));
        short middle = (short) ((mixed << 10) | (mixed >>> 22));
        return ((((long) first << 16) | middle) << 16) | last;
    }
}

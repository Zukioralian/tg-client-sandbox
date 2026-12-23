package org.telegram.ui.Opexgram;

public abstract class j89 {
    public static byte[] a(byte[]... arrays) {
        int size = 0;
        for (byte[] array : arrays) { size += array.length; }
        byte[] result = new byte[size];
        int offset = 0;
        for (byte[] array : arrays) {
            System.arraycopy(array, 0, result, offset, array.length);
            offset += array.length;
        }
        return result;
    }
}

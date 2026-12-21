package org.telegram.ui.Opexgram;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public abstract class p30 {
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, t90.AUDIO_CONTENT_SAMPLING_RATE};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, ConnectionsManager.RequestFlagNeedQuickAck, 160, 192, 224, FontInfo.NUMBER_OF_CHAR_CODES, 320, 384, 448, t90.AUDIO_CONTENT_BUFFER_SIZE, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static Object a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(p30.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static int b(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0 || i >= 3 || i2 < 0 || i3 >= 19) {
            return -1;
        }
        int i4 = b[i];
        if (i4 == 44100) {
            return ((i2 % 2) + f[i3]) << 1;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 << 2;
    }
}

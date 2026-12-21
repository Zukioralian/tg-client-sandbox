package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;

public final class h61 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final g61 j;

    public h61() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        this.j = Build.VERSION.SDK_INT >= 24 ? new g61(cryptoInfo) : null;
    }
}

package org.telegram.ui.Opexgram;

public final class t83 extends Exception {
    public final String a;
    public final boolean b;
    public final s83 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t83(t02 t02Var, y83 y83Var, boolean z, int i) {
        this(r3, y83Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + t02Var;
        String str2 = t02Var.t;
        StringBuilder l = yz4.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public t83(String str, Throwable th, String str2, boolean z, s83 s83Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = s83Var;
        this.d = str3;
    }
}

package org.telegram.ui.Opexgram;
import android.media.MediaCodec;

public class r83 extends ja1 {
    public final int a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r83(Throwable th, s83 s83Var) {
        super(new StringBuilder("Decoder failed: ").append(s83Var == null ? null : s83Var.a).toString(), th);
        int i;
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(s83Var == null ? null : s83Var.a);
        if (th instanceof MediaCodec.CodecException) {
            ((MediaCodec.CodecException) th).getDiagnosticInfo();
            i = ((MediaCodec.CodecException) th).getErrorCode();
        } else {
            i = 0;
        }
        this.a = i;
    }
}

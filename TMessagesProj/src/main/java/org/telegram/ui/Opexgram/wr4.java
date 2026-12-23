package org.telegram.ui.Opexgram;
import java.io.IOException;

public class wr4 extends IOException {
    public final boolean a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public wr4(String str, Exception exc, boolean z, int i) {
        super(str, exc);
        this.a = z;
        this.b = (byte) i;
    }

    public static wr4 a(String str, Exception exc) {
        return new wr4(str, exc, true, 1);
    }

    public static wr4 b(String str, Exception exc) {
        return new wr4(str, exc, true, 4);
    }

    public static wr4 c(String str) {
        return new wr4(str, null, true, 8);
    }

    public static wr4 d(String str) {
        return new wr4(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        return rq5.p(this.b, "}", sb);
    }
}

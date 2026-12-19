package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Map;

public final class x81 {
    public Uri a;
    public byte b;
    public byte[] c;
    public Map d;
    public long e;
    public long f;
    public String g;
    public byte h;

    public final y81 a() {
        wy8.l(this.a, "The uri must be set.");
        return new y81(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}

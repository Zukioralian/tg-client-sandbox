package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public final class ej9 implements oe5 {
    public final Status a;
    public final gi b;
    public final String c;
    public final String d;
    public final boolean e;

    public ej9(Status status, gi giVar, String str, String str2, boolean z) {
        this.a = status;
        this.b = giVar;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }
}

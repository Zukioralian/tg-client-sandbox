package org.telegram.ui.Opexgram;

public final class pi2 {
    public static final pz4 c = new pz4("|S||P|");
    public static final pz4 d = new pz4("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final co2 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:

        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pi2(kx1 kx1Var) {
        kx1Var.a();
        this.a = new co2(kx1Var.a, "com.google.android.gms.appid");
        kx1Var.a();
        vx1 vx1Var = kx1Var.c;
        String str = vx1Var.e;
        if (str == null) {
            kx1Var.a();
            str = vx1Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] split = str.split(":");
                if (split.length == 4) {
                    str = split[1];
                }
                str = null;
            }
        }
        this.b = str;
    }
}

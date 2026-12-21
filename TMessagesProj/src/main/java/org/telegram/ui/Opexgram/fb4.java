package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;

public final /* synthetic */ class fb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xa4 c;
    public final /* synthetic */ ib4 d;
    public final /* synthetic */ long e;

    public /* synthetic */ fb4(String str, xa4 xa4Var, ib4 ib4Var, long j, byte b) {
        this.a = b;
        this.b = str;
        this.c = xa4Var;
        this.d = ib4Var;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        String str = null;
        switch (this.a) {
            case 0:
                gg b = cy8.b("PUT", lb4.r("/v1/me/caption"), null, lb4.q(), null, null, this.b, 15000);
                if (b != null && b.b / 100 == 2 && (bArr = (byte[]) b.c) != null) {
                    try {
                        str = lb4.k(bArr).optString("caption");
                    } catch (Throwable th) {
                        FileLog.e(th, false);
                    }
                }
                AndroidUtilities.runOnUIThread(new fb4(str, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                String str2 = this.b;
                xa4 xa4Var = this.c;
                if (str2 != null) {
                    ib4 ib4Var = this.d;
                    if (ib4Var != null) {
                        lb4.b(this.e, new ib4(ib4Var.a, ib4Var.c, ib4Var.b, str2));
                    }
                    xa4Var.run(str2);
                    break;
                } else {
                    xa4Var.run(null);
                    break;
                }
        }
    }
}

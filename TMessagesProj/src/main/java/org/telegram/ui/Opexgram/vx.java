package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageInfo;

public final class vx implements ri2 {
    public final Context a;

    public vx(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public final PackageInfo a(int i, String str) {
        try {
        return this.a.getPackageManager().getPackageInfo(str, i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:

        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:

        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(t02 t02Var) {
        String str = t02Var.t;
        if (str == null || !ev3.k(str)) {
            return of4.a(0, 0, 0, 0);
        }
        String str2 = t02Var.t;
        String str3 = et6.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return of4.a(4, 0, 0, 0);
        }
        return of4.a(1, 0, 0, 0);
    }
}

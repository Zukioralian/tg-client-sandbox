package org.telegram.ui.Opexgram;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

public class fv1 implements tu0 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public fv1(File file) {
        this.a = file;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|46|47|(1:49)|50)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(0)|(1:36))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x007f, code lost:

        r9 = new java.io.FileInputStream(r8.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0086, code lost:

        r0.a = r9;
        r0.b = null;
        r0.e = 2;
        r8 = dc9.g(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0090, code lost:

        if (r8 != r5) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0093, code lost:

        r9 = r8;
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009a, code lost:

        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x009b, code lost:

        r9 = r8;
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a9, code lost:

        return new by3(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0076, code lost:

        r8 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static Object a(fv1 fv1Var, k21 k21Var) {
        ev1 ev1Var;
        if (k21Var instanceof ev1) {
            ev1Var = (ev1) k21Var;
            int i = ev1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ev1Var.e = i - Integer.MIN_VALUE;
            } else {
                ev1Var = new ev1(fv1Var, k21Var);
            }
        } else {
            ev1Var = new ev1(fv1Var, k21Var);
        }
        Object obj = ev1Var.c;
        c31 c31Var = c31.a;
        int i2 = ev1Var.e;
        if (i2 == 0) {
            a09.b(obj);
            if (fv1Var.b.get()) {
                le6.f("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(fv1Var.a);
                try {
                    ev1Var.a = fv1Var;
                    ev1Var.b = fileInputStream;
                    ev1Var.e = 1;
                    by3 by3Var = dc9.g(fileInputStream);
                    if ((Object) by3Var != c31Var) {
                        oz7.a(fileInputStream, null);
                        return by3Var;
                    }
                    return c31Var;
                } catch (Throwable th) {
                    oz7.a(fileInputStream, th);
                    throw th;
                }
            } catch (FileNotFoundException e) {
                if (fv1Var.a.exists()) {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(fv1Var.a);
                        try {
                            ev1Var.a = fileInputStream2;
                            ev1Var.b = null;
                            ev1Var.e = 2;
                            by3 by3Var2 = dc9.g(fileInputStream2);
                            if ((Object) by3Var2 == c31Var) {
                                return c31Var;
                            }
                            oz7.a(fileInputStream2, null);
                            return by3Var2;
                        } catch (Throwable th2) {
                            oz7.a(fileInputStream2, th2);
                            throw th2;
                        }
                    } catch (FileNotFoundException e2) {
                        throw new RuntimeException(e2);
                    }
                }
                return new by3(true);
            }
        }
        if (i2 == 1) {
            FileInputStream fileInputStream3 = ev1Var.b;
            try {
                a09.b(obj);
                oz7.a(fileInputStream3, null);
                return obj;
            } catch (Throwable th3) {
                oz7.a(fileInputStream3, th3);
                throw th3;
            }
        }
        if (i2 == 2) {
            Closeable closeable = (Closeable) ev1Var.a;
            try {
                a09.b(obj);
                oz7.a(closeable, null);
                return obj;
            } catch (Throwable th4) {
                oz7.a(closeable, th4);
                throw th4;
            }
        }
        le6.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    @Override // tu0
    public final void close() {
        this.b.set(true);
    }
}

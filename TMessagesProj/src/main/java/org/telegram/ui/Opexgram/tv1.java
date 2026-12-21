package org.telegram.ui.Opexgram;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public final class tv1 implements tu0 {
    public final File a;
    public final yv5 b;
    public final pv1 c;
    public final AtomicBoolean d;
    public final fy3 e;

    public tv1(File file, yv5 yv5Var, pv1 pv1Var) {
        yv5Var.getClass();
        this.a = file;
        this.b = yv5Var;
        this.c = pv1Var;
        this.d = new AtomicBoolean(false);
        this.e = new fy3();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:41|42))(2:43|(6:45|46|47|48|49|(1:51)(1:52))(2:56|57))|14|15|16|(2:(1:19)|20)(2:22|23)))|59|6|7|(0)(0)|14|15|16|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:

        r7 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v0, types: [i91] */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i91 i91Var, k21 k21Var) {
        rv1 rv1Var;
        Object obj;
        int i;
        Throwable th;
        fv1 fv1Var;
        tv1 tv1Var;
        boolean r6;
        Object obj2;
        try {
            if (k21Var instanceof rv1) {
                rv1Var = (rv1) k21Var;
                int i2 = rv1Var.f;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    rv1Var.f = i2 - Integer.MIN_VALUE;
                    obj = rv1Var.d;
                    i = rv1Var.f;
                    if (i != 0) {
                        a09.b(obj);
                        if (this.d.get()) {
                            le6.f("StorageConnection has already been disposed.");
                            return null;
                        }
                        boolean d = this.e.d();
                        fv1 fv1Var2 = new fv1(this.a);
                        try {
                            Boolean valueOf = Boolean.valueOf((boolean) d);
                            rv1Var.a = this;
                            rv1Var.b = fv1Var2;
                            rv1Var.c = d;
                            rv1Var.f = 1;
                            Object a = i91Var.a(fv1Var2, valueOf, rv1Var);
                            c31 c31Var = c31.a;
                            if (a == c31Var) {
                                return c31Var;
                            }
                            tv1Var = this;
                            r6 = d;
                            obj2 = a;
                            fv1Var = fv1Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            fv1Var = fv1Var2;
                            obj = d;
                            fv1Var.close();
                            throw th;
                        }
                    } else {
                        if (i != 1) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r6 = rv1Var.c;
                        fv1Var = rv1Var.b;
                        tv1Var = rv1Var.a;
                        try {
                            a09.b(obj);
                            obj2 = obj;
                        } catch (Throwable th3) {
                            obj = r6;
                            this = tv1Var;
                            th = th3;
                            try {
                                fv1Var.close();
                                throw th;
                            } catch (Throwable th4) {
                                bn8.a(th, th4);
                                throw th;
                            }
                        }
                    }
                    fv1Var.close();
                    th = null;
                    if (th != null) {
                        if (r6 != false) {
                            tv1Var.e.e(null);
                        }
                        return obj2;
                    }
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        th = th5;
                        obj = r6;
                        this = tv1Var;
                        if (obj != null) {
                        }
                        throw th;
                    }
                }
            }
            if (i != 0) {
            }
            fv1Var.close();
            th = null;
            if (th != null) {
            }
        } catch (Throwable th6) {
            th = th6;
            if (obj != null) {
                this.e.e(null);
            }
            throw th;
        }
        rv1Var = new rv1(this, k21Var);
        obj = rv1Var.d;
        i = rv1Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d6 A[Catch: IOException -> 0x0128, all -> 0x0135, TRY_ENTER, TryCatch #2 {IOException -> 0x0128, blocks: (B:18:0x00d6, B:20:0x00dc, B:22:0x00e4, B:24:0x00ef, B:25:0x010f, B:27:0x00e9, B:30:0x011a, B:37:0x0127, B:40:0x0124), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a A[Catch: IOException -> 0x0128, all -> 0x0135, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0128, blocks: (B:18:0x00d6, B:20:0x00dc, B:22:0x00e4, B:24:0x00ef, B:25:0x010f, B:27:0x00e9, B:30:0x011a, B:37:0x0127, B:40:0x0124), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(y91 y91Var, k21 k21Var) {
        sv1 sv1Var;
        int r2;
        c31 c31Var;
        File file;
        dy3 dy3Var;
        j42 j42Var;
        zv1 zv1Var;
        Throwable th;
        zv1 zv1Var2;
        tv1 tv1Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (k21Var instanceof sv1) {
                            sv1Var = (sv1) k21Var;
                            int i = sv1Var.h;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                sv1Var.h = i - Integer.MIN_VALUE;
                                Object obj = sv1Var.e;
                                r2 = sv1Var.h;
                                c31Var = c31.a;
                                if (r2 != 0) {
                                    a09.b(obj);
                                    if (this.d.get()) {
                                        le6.f("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            throw new IOException("Unable to create parent directories of " + file3);
                                        }
                                    }
                                    sv1Var.a = this;
                                    sv1Var.b = y91Var;
                                    fy3 fy3Var = this.e;
                                    sv1Var.c = fy3Var;
                                    sv1Var.h = 1;
                                    if (fy3Var.c(sv1Var) != c31Var) {
                                        dy3Var = fy3Var;
                                        j42Var = y91Var;
                                    }
                                    return c31Var;
                                }
                                if (r2 != 1) {
                                    if (r2 != 2) {
                                        le6.f("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    zv1Var2 = sv1Var.d;
                                    file2 = (File) sv1Var.c;
                                    dy3Var = (dy3) sv1Var.b;
                                    tv1Var = sv1Var.a;
                                    try {
                                        a09.b(obj);
                                        try {
                                            zv1Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = tv1Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? vm.d(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + tv1Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((fy3) dy3Var).e(null);
                                        return kr6.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            zv1Var2.close();
                                        } catch (Throwable th4) {
                                            bn8.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                dy3 dy3Var2 = (dy3) sv1Var.c;
                                j42 j42Var2 = (j42) sv1Var.b;
                                tv1 tv1Var2 = sv1Var.a;
                                a09.b(obj);
                                dy3Var = dy3Var2;
                                this = tv1Var2;
                                j42Var = j42Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                zv1Var = new zv1(file);
                                sv1Var.a = this;
                                sv1Var.b = dy3Var;
                                sv1Var.c = file;
                                sv1Var.d = zv1Var;
                                sv1Var.h = 2;
                                if (j42Var.invoke(zv1Var, sv1Var) != c31Var) {
                                    tv1Var = this;
                                    file2 = file;
                                    zv1Var2 = zv1Var;
                                    zv1Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return c31Var;
                            }
                        }
                        sv1Var.a = this;
                        sv1Var.b = dy3Var;
                        sv1Var.c = file;
                        sv1Var.d = zv1Var;
                        sv1Var.h = 2;
                        if (j42Var.invoke(zv1Var, sv1Var) != c31Var) {
                        }
                        return c31Var;
                    } catch (Throwable th5) {
                        th = th5;
                        zv1Var2 = zv1Var;
                        zv1Var2.close();
                        throw th;
                    }
                    zv1Var = new zv1(file);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                if (r2 != 0) {
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (IOException e2) {
                e = e2;
                file = y91Var;
            }
        } catch (Throwable th6) {
            ((fy3) sv1Var.c).e(null);
            throw th6;
        }
        sv1Var = new sv1(this, k21Var);
        Object obj2 = sv1Var.e;
        r2 = sv1Var.h;
        c31Var = c31.a;
    }

    @Override // tu0
    public final void close() {
        this.d.set(true);
        this.c.invoke();
    }
}

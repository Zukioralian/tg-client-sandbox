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
        if (k21Var instanceof rv1) {
            rv1Var = (rv1) k21Var;
            int i = rv1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                rv1Var.f = i - Integer.MIN_VALUE;
            } else {
                rv1Var = new rv1(this, k21Var);
            }
        } else {
            rv1Var = new rv1(this, k21Var);
        }
        Object obj = rv1Var.d;
        int i2 = rv1Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z = rv1Var.c;
                fv1 fv1Var = rv1Var.b;
                tv1 self = rv1Var.a;
                try {
                    a09.b(obj);
                } catch (Throwable th) {
                    try {
                        fv1Var.close();
                    } catch (Throwable th2) {
                        bn8.a(th, th2);
                    }
                    if (z) {
                        self.e.e(null);
                    }
                    throw th;
                }
                return finishA(self, fv1Var, z, obj);
            }
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        a09.b(obj);
        if (this.d.get()) {
            le6.f("StorageConnection has already been disposed.");
            return null;
        }
        boolean z2 = this.e.d();
        try {
            fv1 fv1Var2 = new fv1(this.a);
            try {
                rv1Var.a = this;
                rv1Var.b = fv1Var2;
                rv1Var.c = z2;
                rv1Var.f = 1;
                Object obj2 = i91Var.a(fv1Var2, Boolean.valueOf(z2), rv1Var);
                if (obj2 == c31.a) {
                    return c31.a;
                }
                return finishA(this, fv1Var2, z2, obj2);
            } catch (Throwable th3) {
                try {
                    fv1Var2.close();
                } catch (Throwable th4) {
                    bn8.a(th3, th4);
                }
                if (z2) {
                    this.e.e(null);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (z2) {
                this.e.e(null);
            }
            throw th5;
        }
    }

    private static Object finishA(tv1 self, fv1 fv1Var, boolean z, Object obj) {
        try {
        Throwable th = null;
        try {
            fv1Var.close();
        } catch (Throwable th2) {
            th = th2;
        }
        if (th != null) {
            if (z) {
                self.e.e(null);
            }
            throw th;
        }
        if (z) {
            self.e.e(null);
        }
        return obj;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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
        try {
        sv1 sv1Var;
        if (k21Var instanceof sv1) {
            sv1Var = (sv1) k21Var;
            int i = sv1Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                sv1Var.h = i - Integer.MIN_VALUE;
            } else {
                sv1Var = new sv1(this, k21Var);
            }
        } else {
            sv1Var = new sv1(this, k21Var);
        }
        Object obj = sv1Var.e;
        int i2 = sv1Var.h;
        c31 c31Var = c31.a;
        tv1 self;
        dy3 dy3Var;
        j42 j42Var;
        if (i2 != 0) {
            if (i2 == 1) {
                dy3Var = (dy3) sv1Var.c;
                j42Var = (j42) sv1Var.b;
                self = sv1Var.a;
                a09.b(obj);
            } else if (i2 == 2) {
                zv1 zv1Var = sv1Var.d;
                File file = (File) sv1Var.c;
                dy3Var = (dy3) sv1Var.b;
                self = sv1Var.a;
                try {
                    a09.b(obj);
                } catch (Throwable th) {
                    try {
                        zv1Var.close();
                    } catch (Throwable th2) {
                        bn8.a(th, th2);
                    }
                    throw th;
                }
                try { if (false) OpexgramThrow.declare(IOException.class);
                    return finishRename(self, file, zv1Var, dy3Var);
                } catch (IOException e2) {
                    if (file.exists()) {
                        file.delete();
                    }
                    ((fy3) dy3Var).e(null);
                    throw e2;
                } catch (Throwable th5) {
                    ((fy3) dy3Var).e(null);
                    throw th5;
                }
            } else {
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            a09.b(obj);
            if (this.d.get()) {
                le6.f("StorageConnection has already been disposed.");
                return null;
            }
            File file2 = this.a;
            File parentFile = file2.getCanonicalFile().getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    throw new IOException("Unable to create parent directories of " + file2);
                }
            }
            sv1Var.a = this;
            sv1Var.b = y91Var;
            fy3 fy3Var = this.e;
            sv1Var.c = fy3Var;
            sv1Var.h = 1;
            Object obj2 = fy3Var.c(sv1Var);
            if (obj2 == c31Var) {
                return c31Var;
            }
            self = this;
            j42Var = y91Var;
            dy3Var = fy3Var;
        }
        File file3 = new File(self.a.getAbsolutePath() + ".tmp");
        try { if (false) OpexgramThrow.declare(IOException.class);
            zv1 zv1Var2;
            try { if (false) OpexgramThrow.declare(IOException.class);
                zv1Var2 = new zv1(file3);
            } catch (IOException e) {
                if (file3.exists()) {
                    file3.delete();
                }
                throw e;
            }
            try {
                sv1Var.a = self;
                sv1Var.b = dy3Var;
                sv1Var.c = file3;
                sv1Var.d = zv1Var2;
                sv1Var.h = 2;
                Object obj3 = j42Var.invoke(zv1Var2, sv1Var);
                if (obj3 == c31Var) {
                    return c31Var;
                }
            } catch (Throwable th3) {
                try {
                    zv1Var2.close();
                } catch (Throwable th4) {
                    bn8.a(th3, th4);
                }
                throw th3;
            }
            return finishRename(self, file3, zv1Var2, dy3Var);
        } catch (IOException e2) {
            if (file3.exists()) {
                file3.delete();
            }
            ((fy3) dy3Var).e(null);
            throw e2;
        } catch (Throwable th5) {
            ((fy3) dy3Var).e(null);
            throw th5;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    private static Object finishRename(tv1 self, File file, zv1 zv1Var, dy3 dy3Var) {
        try {
        Throwable th = null;
        try {
            zv1Var.close();
        } catch (Throwable th2) {
            th = th2;
        }
        if (th != null) {
            if (file.exists()) {
                file.delete();
            }
            throw th;
        }
        if (file.exists()) {
            File file2 = self.a;
            boolean z = Build.VERSION.SDK_INT >= 26 ? vm.d(file, file2) : file.renameTo(file2);
            if (!z) {
                throw new IOException("Unable to rename " + file + " to " + self.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
            }
        }
        ((fy3) dy3Var).e(null);
        return kr6.a;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // tu0
    public final void close() {
        this.d.set(true);
        this.c.invoke();
    }
}

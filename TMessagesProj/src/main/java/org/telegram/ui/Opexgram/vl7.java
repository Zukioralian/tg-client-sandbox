package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;

public abstract class vl7 {
    public static final kf9 a = new kf9((byte) 20);

    public static void a(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context, Executor executor, j35 j35Var, boolean z) {
        try {
        Exception e = null;
        Throwable th = null;
        boolean z2 = false;
        FileInputStream fileInputStream;
        byte[] bArr = null;
        int r6c;
        int r62c;
        boolean r6 = false;
        boolean r62 = false;
        wf1[] wf1VarArr;
        wf1[] wf1VarArr2;
        wf1[] wf1VarArr3;
        byte[] bArr2;
        boolean z3;
        boolean z4 = false;
        int i = 0;
        vf1 vf1Var;
        FileInputStream a2;
        boolean z5 = false;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = readLong == packageInfo.lastUpdateTime;
                            if (z5) {
                                j35Var.h(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z5) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        v35.c(context, false);
                        return;
                    }
                }
                z5 = false;
                if (z5) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            vf1 vf1Var2 = new vf1(assets, executor, j35Var, name, file2);
            byte[] bArr3 = (byte[]) vf1Var2.d;
            if (bArr3 == null) {
                vf1Var2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            } else {
                if (!file2.exists()) {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        z2 = true;
                        vf1Var2.b(4, null);
                    }
                } else if (!file2.canWrite()) {
                    vf1Var2.b(4, null);
                }
                vf1Var2.a = true;
                try {
                    try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(FileNotFoundException.class);
                        fileInputStream = vf1Var2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e$1) {
                        j35Var.h(6, e);
                        fileInputStream = null;
                        bArr = wl7.a;
                        r6c = 8;
                        r62c = 8;
                        if (fileInputStream != null) {
                        }
                        wf1VarArr2 = (wf1[]) vf1Var2.h;
                        if (wf1VarArr2 != null) {
                        }
                        j35 j35Var2 = (j35) vf1Var2.c;
                        wf1VarArr3 = (wf1[]) vf1Var2.h;
                        byte[] bArr4 = (byte[]) vf1Var2.d;
                        if (wf1VarArr3 != null) {
                        }
                        bArr2 = (byte[]) vf1Var2.e;
                        if (bArr2 == null) {
                        }
                        if (z4) {
                        }
                        v35.c(context, (z4 || !z) ? false : z2);
                    } catch (IOException e2) {
                        j35Var.h(7, e2);
                        fileInputStream = null;
                        bArr = wl7.a;
                        r6c = 8;
                        r62c = 8;
                        if (fileInputStream != null) {
                        }
                        wf1VarArr2 = (wf1[]) vf1Var2.h;
                        if (wf1VarArr2 != null) {
                        }
                        j35 j35Var22 = (j35) vf1Var2.c;
                        wf1VarArr3 = (wf1[]) vf1Var2.h;
                        byte[] bArr42 = (byte[]) vf1Var2.d;
                        if (wf1VarArr3 != null) {
                        }
                        bArr2 = (byte[]) vf1Var2.e;
                        if (bArr2 == null) {
                        }
                        if (z4) {
                        }
                        v35.c(context, (z4 || !z) ? false : z2);
                    }
                    if (fileInputStream != null) {
                        try { if (false) OpexgramThrow.declare(IOException.class);
                        } catch (IOException e3) {
                            j35Var.h(7, e3);
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                j35Var.h(7, e4);
                            }
                            wf1VarArr = null;
                            vf1Var2.h = wf1VarArr;
                            wf1VarArr2 = (wf1[]) vf1Var2.h;
                            if (wf1VarArr2 != null) {
                                if (i != 24) {
                                    switch (i) {
                                    }
                                }
                                try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(FileNotFoundException.class);
                                    a2 = vf1Var2.a(assets, "dexopt/baseline.profm");
                                    if (a2 == null) {
                                    }
                                } catch (FileNotFoundException e5) {
                                    j35Var.h(9, e5);
                                } catch (IOException e6) {
                                    j35Var.h(7, e6);
                                } catch (IllegalStateException e7) {
                                    vf1Var2.h = null;
                                    j35Var.h(8, e7);
                                }
                            }
                            j35 j35Var222 = (j35) vf1Var2.c;
                            wf1VarArr3 = (wf1[]) vf1Var2.h;
                            byte[] bArr422 = (byte[]) vf1Var2.d;
                            if (wf1VarArr3 != null) {
                                if (vf1Var2.a) {
                                }
                            }
                            bArr2 = (byte[]) vf1Var2.e;
                            if (bArr2 == null) {
                            }
                            if (z4) {
                            }
                            v35.c(context, (z4 || !z) ? false : z2);
                        } catch (IllegalStateException e8) {
                            j35Var.h(8, e8);
                            fileInputStream.close();
                            wf1VarArr = null;
                            vf1Var2.h = wf1VarArr;
                            wf1VarArr2 = (wf1[]) vf1Var2.h;
                            if (wf1VarArr2 != null) {
                            }
                            j35 j35Var2222 = (j35) vf1Var2.c;
                            wf1VarArr3 = (wf1[]) vf1Var2.h;
                            byte[] bArr4222 = (byte[]) vf1Var2.d;
                            if (wf1VarArr3 != null) {
                            }
                            bArr2 = (byte[]) vf1Var2.e;
                            if (bArr2 == null) {
                            }
                            if (z4) {
                            }
                            v35.c(context, (z4 || !z) ? false : z2);
                        }
                        if (!Arrays.equals(bArr, gm8.b(fileInputStream, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        wf1VarArr = wl7.g(fileInputStream, gm8.b(fileInputStream, 4), (String) vf1Var2.g);
                        try {
                            fileInputStream.close();
                        } catch (IOException e9) {
                            j35Var.h(7, e9);
                        }
                        vf1Var2.h = wf1VarArr;
                    }
                    wf1VarArr2 = (wf1[]) vf1Var2.h;
                    if (wf1VarArr2 != null && (i = Build.VERSION.SDK_INT) >= 24 && i <= 34) {
                        if (i != 24 && i != 25) {
                            switch (i) {
                            }
                        }
                        a2 = vf1Var2.a(assets, "dexopt/baseline.profm");
                        if (a2 == null) {
                            try {
                                if (!Arrays.equals(wl7.b, gm8.b(a2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                vf1Var2.h = wl7.d(a2, gm8.b(a2, 4), bArr3, wf1VarArr2);
                                a2.close();
                                vf1Var = vf1Var2;
                                if (vf1Var != null) {
                                    vf1Var2 = vf1Var;
                                }
                            } finally {
                            }
                        } else {
                            if (a2 != null) {
                                a2.close();
                            }
                            vf1Var = null;
                            if (vf1Var != null) {
                            }
                        }
                    }
                    j35 j35Var22222 = (j35) vf1Var2.c;
                    wf1VarArr3 = (wf1[]) vf1Var2.h;
                    byte[] bArr42222 = (byte[]) vf1Var2.d;
                    if (wf1VarArr3 != null && bArr42222 != null) {
                        if (!vf1Var2.a) {
                            le6.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            return;
                        }
                        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
                            byteArrayOutputStream.write(wl7.a);
                            byteArrayOutputStream.write(bArr42222);
                            if (wl7.i(byteArrayOutputStream, bArr42222, wf1VarArr3)) {
                                vf1Var2.e = byteArrayOutputStream.toByteArray();
                            } else {
                                j35Var22222.h(5, null);
                                vf1Var2.h = null;
                            }
                        } catch (IOException e10) {
                            j35Var22222.h(7, e10);
                        } catch (IllegalStateException e11) {
                            j35Var22222.h(8, e11);
                        }
                        vf1Var2.h = null;
                    }
                    bArr2 = (byte[]) vf1Var2.e;
                    if (bArr2 == null) {
                        z4 = false;
                        z2 = true;
                    } else {
                        try {
                            if (!vf1Var2.a) {
                                le6.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(FileNotFoundException.class);
                                try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(FileNotFoundException.class);
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream((File) vf1Var2.f);
                                        try {
                                            try {
                                                byte[] bArr5 = new byte[t90.AUDIO_CONTENT_BUFFER_SIZE];
                                                while (true) {
                                                    int read = byteArrayInputStream.read(bArr5);
                                                    if (read > 0) {
                                                        fileOutputStream.write(bArr5, 0, read);
                                                    } else {
                                                        z2 = true;
                                                        try {
                                                            vf1Var2.b(1, null);
                                                            fileOutputStream.close();
                                                            byteArrayInputStream.close();
                                                            vf1Var2.e = null;
                                                            vf1Var2.h = null;
                                                            z4 = true;
                                                        } catch (Throwable th$1) {
                                                            th = th$1;
                                                            Throwable th2 = th;
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            } catch (Throwable th3) {
                                                                th2.addSuppressed(th3);
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            Throwable th6 = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th6;
                                            } catch (Throwable th7) {
                                                th6.addSuppressed(th7);
                                                throw th6;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    vf1Var2.b(6, e);
                                    z3 = r62;
                                    vf1Var2.e = null;
                                    vf1Var2.h = null;
                                    z4 = false;
                                    z2 = z3;
                                    if (z4) {
                                    }
                                    v35.c(context, (z4 || !z) ? false : z2);
                                } catch (IOException e13) {
                                    e = e13;
                                    vf1Var2.b(7, e);
                                    z3 = r6;
                                    vf1Var2.e = null;
                                    vf1Var2.h = null;
                                    z4 = false;
                                    z2 = z3;
                                    if (z4) {
                                    }
                                    v35.c(context, (z4 || !z) ? false : z2);
                                }
                            } catch (FileNotFoundException e14) {
                                e = e14;
                                r62 = true;
                                vf1Var2.b(6, e);
                                z3 = r62;
                                vf1Var2.e = null;
                                vf1Var2.h = null;
                                z4 = false;
                                z2 = z3;
                                if (z4) {
                                }
                                v35.c(context, (z4 || !z) ? false : z2);
                            } catch (IOException e15) {
                                e = e15;
                                r6 = true;
                                vf1Var2.b(7, e);
                                z3 = r6;
                                vf1Var2.e = null;
                                vf1Var2.h = null;
                                z4 = false;
                                z2 = z3;
                                if (z4) {
                                }
                                v35.c(context, (z4 || !z) ? false : z2);
                            }
                        } catch (Throwable th9) {
                            vf1Var2.e = null;
                            vf1Var2.h = null;
                            throw th9;
                        }
                    }
                    if (z4) {
                        a(packageInfo, filesDir);
                    }
                    v35.c(context, (z4 || !z) ? false : z2);
                } finally {
                }
                bArr = wl7.a;
                r6c = 8;
                r62c = 8;
            }
            z2 = true;
            z4 = false;
            v35.c(context, (z4 || !z) ? false : z2);
        } catch (PackageManager.NameNotFoundException e16) {
            j35Var.h(7, e16);
            v35.c(context, false);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}

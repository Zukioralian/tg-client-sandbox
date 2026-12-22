package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.media.MediaMetadataRetriever;
import android.os.SystemClock;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.NotificationCenter;
import org.telegram.ui.Components.RLottieNative;

public final class sp0 implements NotificationCenter.NotificationCenterDelegate {
    public volatile boolean E;
    public final int a;
    public final File b;
    public final j53 d;
    public int n;
    public int p;
    public int r;
    public long s;
    public boolean t;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public volatile boolean z;
    public final ArrayDeque e = new ArrayDeque();
    public final HashMap f = new HashMap();
    public final HashMap h = new HashMap();
    public final HashMap l = new HashMap();
    public final DispatchQueue c = new DispatchQueue("opexgram_export_media");

    public sp0(int i, File file, j53 j53Var) {
        this.a = i;
        this.b = file;
        this.d = j53Var;
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    public static void c(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel = fileInputStream2.getChannel();
                    FileChannel channel2 = fileOutputStream.getChannel();
                    long size = channel.size();
                    long j = 0;
                    while (j < size) {
                        long transferTo = channel.transferTo(j, size - j, channel2);
                        if (transferTo <= 0) {
                            break;
                        } else {
                            j += transferTo;
                        }
                    }
                    a(fileInputStream2);
                    a(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    a(fileInputStream);
                    a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static Bitmap d(rp0 rp0Var, File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int[] a = cz7.a(options.outWidth, options.outHeight, rp0Var.e, rp0Var.f, rp0Var.g, rp0Var.h);
        if (a == null) {
            return null;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = Math.max(1, options.outWidth / Math.max(1, a[0]));
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options2);
        if (decodeFile == null) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeFile, a[0], a[1], true);
        if (createScaledBitmap != decodeFile) {
            decodeFile.recycle();
        }
        return createScaledBitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00d3, code lost:
    
        if (r0.toLowerCase(java.util.Locale.US).endsWith(r2) != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap j(rp0 rp0Var, File file) {
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap bitmap;
        Bitmap bitmap2;
        RLottieNative rLottieNative;
        if (rp0Var.i > 0 && rp0Var.j > 0) {
            String str = rp0Var.a;
            String a = ".tgs";
            if (str == null || !str.toLowerCase(Locale.US).endsWith(a)) {
                String str2 = rp0Var.a;
                String a2 = ".webm";
                if (str2 == null || !str2.toLowerCase(Locale.US).endsWith(a2)) {
                    String a3 = ".mp4";
                    if (str2 != null) {
                    }
                }
                try {
                    mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                        bitmap = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable th) {
                        try {
                            FileLog.e("ChatExport: reading a frame of " + file.getName() + " failed", th);
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Throwable unused2) {
                                }
                            }
                            bitmap = null;
                            if (bitmap != null) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Throwable unused3) {
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    FileLog.e("ChatExport: reading a frame of " + file.getName() + " failed", th3);
                    mediaMetadataRetriever = null;
                    return null;
                }
                if (bitmap != null) {
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, rp0Var.i, rp0Var.j, true);
                    if (createScaledBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return createScaledBitmap;
                }
            } else {
                int i = rp0Var.i;
                int i2 = rp0Var.j;
                if (i > 0 && i2 > 0) {
                    try {
                        rLottieNative = ty7.b(file);
                        if (rLottieNative != null) {
                            try {
                                bitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                            } catch (Throwable th4) {
                                FileLog.e("ChatExport: rendering " + file.getName() + " with rlottie failed", th4);
                                rLottieNative.recycle();
                                return null;
                            }
                            try {
                                int frameCount = rLottieNative.getFrameCount();
                                if (rLottieNative.getFrame(frameCount <= 1 ? 0 : Math.min(frameCount - 1, (int) (frameCount * 0.4f)), bitmap2, true) >= 0) {
                                    rLottieNative.recycle();
                                    return bitmap2;
                                }
                                bitmap2.recycle();
                            } catch (Throwable th5) {
                                try {
                                    FileLog.e("ChatExport: rendering " + file.getName() + " with rlottie failed", th5);
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                    }
                                    return null;
                                } finally {
                                    if (rLottieNative != null) {
                                        rLottieNative.recycle();
                                    }
                                }
                            }
                        }
                        rLottieNative.recycle();
                        return null;
                    } catch (Throwable th6) {
                        FileLog.e("ChatExport: rendering " + file.getName() + " with rlottie failed", th6);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void rethrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public static void n(File file, Bitmap bitmap, boolean z) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                bitmap.compress(z ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 87, fileOutputStream2);
                fileOutputStream2.flush();
                a(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                a(fileOutputStream);
                sp0.<RuntimeException>rethrow(th);
            }
        } catch (Throwable th2) {
            a(fileOutputStream);
            sp0.<RuntimeException>rethrow(th2);
        }
    }

    public final void b(rp0 rp0Var, boolean z) {
        this.p++;
        this.y = SystemClock.elapsedRealtime();
        if (!z) {
            this.r++;
            if (rp0Var.e > 0 && rp0Var.a != null) {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(Math.max((int) rp0Var.g, 1), Math.max((int) rp0Var.h, 1), Bitmap.Config.ARGB_8888);
                    new Canvas(createBitmap).drawColor(-1118482);
                    n(k(up0.c(rp0Var.a)), createBitmap, rp0Var.l);
                    createBitmap.recycle();
                } catch (Throwable th) {
                    FileLog.e("ChatExport: placeholder for " + rp0Var.a + " failed", th);
                }
            }
        }
        j53 j53Var = this.d;
        int i = this.p;
        int i2 = this.n;
        this.f.size();
        this.e.size();
        long j = this.s;
        ((uo0) j53Var.b).v = i;
        ((uo0) j53Var.b).w = i2;
        ((uo0) j53Var.b).y = j;
        uo0 uo0Var = (uo0) j53Var.b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uo0Var.v >= uo0Var.w || elapsedRealtime - uo0Var.z >= 120) {
            uo0Var.z = elapsedRealtime;
            uo0Var.h(uo0Var.C ? 8 : 1);
        }
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        File file;
        if (this.z || objArr.length == 0) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            String str = (String) obj;
            byte b = 1;
            if (i != NotificationCenter.fileLoaded) {
                if (i == NotificationCenter.fileLoadFailed) {
                    h(new pp0(this, str, b));
                    return;
                } else {
                    if (i == NotificationCenter.fileLoadProgressChanged) {
                        h(new pp0(this, str, (byte) 2));
                        return;
                    }
                    return;
                }
            }
            if (objArr.length > 1) {
                Object obj2 = objArr[1];
                if (obj2 instanceof File) {
                    file = (File) obj2;
                    h(new wb0(this, str, file, (byte) 22));
                }
            }
            file = null;
            h(new wb0(this, str, file, (byte) 22));
        }
    }

    public final void e(rp0 rp0Var) {
        String attachFileName = FileLoader.getAttachFileName(rp0Var.b);
        List m = attachFileName != null ? m(attachFileName) : null;
        if (m != null) {
            Iterator it = m.iterator();
            while (it.hasNext()) {
                b((rp0) it.next(), false);
            }
        } else {
            b(rp0Var, false);
        }
        i();
    }

    public final void f(File file, String str) {
        File pathToAttach;
        List<rp0> m = m(str);
        if (m == null) {
            return;
        }
        for (rp0 rp0Var : m) {
            if (file != null) {
                try {
                } catch (Throwable th) {
                    FileLog.e("ChatExport: placing " + rp0Var.a + " failed", th);
                    b(rp0Var, false);
                }
                if (file.exists()) {
                    pathToAttach = file;
                    if (pathToAttach == null && pathToAttach.exists()) {
                        g(rp0Var, pathToAttach, str);
                        b(rp0Var, true);
                    } else {
                        b(rp0Var, false);
                    }
                }
            }
            pathToAttach = FileLoader.getInstance(this.a).getPathToAttach(rp0Var.b, true);
            if (pathToAttach == null) {
            }
            b(rp0Var, false);
        }
        i();
    }

    public final void g(rp0 rp0Var, File file, String str) {
        File k = k(rp0Var.a);
        c(file, k);
        this.s = k.length() + this.s;
        this.l.put(str, rp0Var.a);
        o(rp0Var, k);
    }

    public final void h(Runnable runnable) {
        if (this.E) {
            return;
        }
        this.c.postRunnable(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f3, code lost:
    
        if (r11.t == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f7, code lost:
    
        if (r11.v != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00ff, code lost:
    
        if (r11.e.isEmpty() == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0107, code lost:
    
        if (r11.f.isEmpty() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0109, code lost:
    
        r11.v = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x010d, code lost:
    
        if (r11.w == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x010f, code lost:
    
        r11.w = false;
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new op0(r11, r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0119, code lost:
    
        r0 = r11.d;
        ((uo0) r0.b).x = r11.r;
        ((uo0) r0.b).c.postRunnable(new uh0(r0, (byte) 12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0135, code lost:
    
        if (r11.E != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0137, code lost:
    
        r11.E = true;
        r11.c.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x013e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        if (this.z) {
            return;
        }
        while (true) {
            byte b = 3;
            if (this.f.size() >= 4 || this.e.isEmpty()) {
                break;
            }
            rp0 rp0Var = (rp0) this.e.poll();
            HashMap hashMap = this.f;
            try {
                byte[] bArr = rp0Var.k;
                if (bArr != null) {
                    FileOutputStream fileOutputStream = null;
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(k(rp0Var.a));
                        try {
                            fileOutputStream2.write(bArr);
                            fileOutputStream2.flush();
                            this.s += bArr.length;
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable unused) {
                            }
                            b(rp0Var, true);
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    String attachFileName = FileLoader.getAttachFileName(rp0Var.b);
                    if (attachFileName == null || attachFileName.isEmpty()) {
                        b(rp0Var, false);
                    } else {
                        String str = (String) this.l.get(attachFileName);
                        if (str != null) {
                            File k = k(str);
                            if (k.exists()) {
                                File k2 = k(rp0Var.a);
                                c(k, k2);
                                o(rp0Var, k2);
                            }
                            b(rp0Var, true);
                        } else {
                            File pathToAttach = FileLoader.getInstance(this.a).getPathToAttach(rp0Var.b, true);
                            if (pathToAttach == null || !pathToAttach.exists() || pathToAttach.length() <= 0) {
                                List list = (List) hashMap.get(attachFileName);
                                if (list != null) {
                                    list.add(rp0Var);
                                } else {
                                    ArrayList arrayList = new ArrayList(1);
                                    arrayList.add(rp0Var);
                                    hashMap.put(attachFileName, arrayList);
                                    this.h.put(attachFileName, Long.valueOf(SystemClock.elapsedRealtime()));
                                    AndroidUtilities.runOnUIThread(new qp0(this, rp0Var, b));
                                    l();
                                }
                            } else {
                                g(rp0Var, pathToAttach, attachFileName);
                                b(rp0Var, true);
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                FileLog.e("ChatExport: starting a download failed", th3);
                b(rp0Var, false);
            }
        }
    }

    public final File k(String str) {
        File file = new File(this.b, str);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        return file;
    }

    public final void l() {
        if (this.x || this.z || this.v) {
            return;
        }
        this.x = true;
        op0 op0Var = new op0(this, (byte) 4);
        if (this.E) {
            return;
        }
        this.c.postRunnable(op0Var, 10000L);
    }

    public final List m(String str) {
        this.h.remove(str);
        return (List) this.f.remove(str);
    }

    public final void o(rp0 rp0Var, File file) {
        if (rp0Var.e > 0) {
            try {
                Bitmap d = d(rp0Var, file);
                if (d == null) {
                    d = j(rp0Var, file);
                }
                if (d == null) {
                    return;
                }
                n(k(up0.c(rp0Var.a)), d, rp0Var.l);
                d.recycle();
            } catch (Throwable th) {
                FileLog.e("ChatExport: thumbnail for " + rp0Var.a + " failed", th);
            }
        }
    }
}

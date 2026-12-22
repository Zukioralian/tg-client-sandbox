package org.telegram.ui.Opexgram;
import android.os.StatFs;
import java.io.File;
import java.util.Locale;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

public final class ip0 {
    public static final /* synthetic */ int b = 0;
    public final File a;

    static {
    }

    public ip0(File file) {
        this.a = file;
    }

    public static ip0 a() {
        File filesDirFixed = ApplicationLoader.getFilesDirFixed("chatexport");
        if (filesDirFixed == null) {
            return null;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        File file = new File(filesDirFixed, valueOf);
        for (int i = 2; file.exists() && i < 100; i++) {
            StringBuilder n = nv1.n(valueOf);
            n.append("_");
            n.append(i);
            file = new File(filesDirFixed, n.toString());
        }
        if (file.mkdirs()) {
            return new ip0(file);
        }
        FileLog.e("ChatExport: cannot create staging dir " + file);
        return null;
    }

    public static void b(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        try {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    b(file2);
                }
            }
            if (file.delete()) {
                return;
            }
            FileLog.e("ChatExport: cannot delete " + file);
        } catch (Throwable th) {
            FileLog.e("ChatExport: delete failed for " + file, th);
        }
    }

    public static String c(long j) {
        if (j >= 1024) {
            return j < 1048576 ? String.format(Locale.US, "%.1f KB", Double.valueOf(j / 1024.0d)) : j < 1073741824 ? String.format(Locale.US, "%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format(Locale.US, "%.2f GB", Double.valueOf(j / 1.073741824E9d));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(li7.a(-57734971135528L));
        return sb.toString();
    }

    public static long d() {
        try {
            File filesDirFixed = ApplicationLoader.getFilesDirFixed("chatexport");
            if (filesDirFixed == null) {
                return 0L;
            }
            StatFs statFs = new StatFs(filesDirFixed.getAbsolutePath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Throwable th) {
            FileLog.e("ChatExport: StatFs failed", th);
            return Long.MAX_VALUE;
        }
    }
}

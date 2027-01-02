package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

public abstract class rk {
    public static final ConcurrentHashMap a;

    static {
        a = new ConcurrentHashMap();
    }

    public static void a(File file, File file2) {
        try {
        new FileOutputStream(new File(file, ".ok")).close();
        b(file2);
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.isDirectory() && !parentFile.mkdirs()) {
            za.e(parentFile, "mkdirs ");
        } else {
            if (!file.renameTo(file2)) {
                za.e(file, "rename ");
                return;
            }
            a.put(file2.getAbsolutePath(), Boolean.TRUE);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void b(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        File[] listFiles = file.isDirectory() ? file.listFiles() : null;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                b(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        FileLog.e("opexgram asr: can't delete " + file);
    }

    public static File c(kk kkVar) {
        return new File(j(), "model/".concat(kkVar.a));
    }

    public static File d(pk pkVar) {
        return new File(j(), "engine/".concat(pkVar.a));
    }

    public static void e(File file) {
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        za.e(file, "mkdirs ");
    }

    public static boolean f(kk kkVar) {
        return h(c(kkVar));
    }

    public static boolean g(pk pkVar) {
        return pkVar != null && h(d(pkVar));
    }

    public static boolean h(File file) {
        boolean z;
        String absolutePath = file.getAbsolutePath();
        ConcurrentHashMap concurrentHashMap = a;
        Boolean bool = (Boolean) concurrentHashMap.get(absolutePath);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            z = new File(file, ".ok").isFile();
        } catch (Throwable unused) {
            z = false;
        }
        concurrentHashMap.put(absolutePath, Boolean.valueOf(z));
        return z;
    }

    public static File i(String str, String str2) {
        File file = new File(j(), "tmp");
        StringBuilder sb = new StringBuilder(str);
        sb.append("-");
        sb.append(str2);
        return new File(file, x93.l(sb, -48977532818984L));
    }

    public static File j() {
        return new File(ApplicationLoader.getFilesDirFixed(), "opexgram_asr");
    }

    public static File k(File file) {
        return new File(file.getParentFile(), file.getName() + ".tmp");
    }
}

package org.telegram.ui.Opexgram;
import android.content.res.AssetManager;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;

public abstract class go0 {
    public static final /* synthetic */ int a = 0;

    static {
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            FileLog.e("ChatExport: close failed", th);
        }
    }

    public static void b(AssetManager assetManager, String str, File file) {
        try {
        Throwable th = null;
        FileOutputStream fileOutputStream;
        String[] list = assetManager.list(str);
        if (list == null || list.length == 0) {
            cn1.f("ChatExport: asset dir missing or empty: ".concat(str));
            return;
        }
        if (!file.exists() && !file.mkdirs()) {
            za.e(file, "ChatExport: cannot create ");
            return;
        }
        for (String str2 : list) {
            String str3 = str + "/" + str2;
            File file2 = new File(file, str2);
            InputStream inputStream = null;
            try {
                InputStream open = assetManager.open(str3);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait];
                        while (true) {
                            int read = open.read(bArr);
                            if (read <= 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, read);
                            }
                        }
                        fileOutputStream.flush();
                        a(open);
                        a(fileOutputStream);
                    } catch (Throwable th$1) {
                        th = th$1;
                        inputStream = open;
                        a(inputStream);
                        a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}

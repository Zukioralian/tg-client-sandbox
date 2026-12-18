package org.telegram.ui.Opexgram;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

import androidx.core.content.FileProvider;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public abstract class nk4 {
    public static final /* synthetic */ int a = 0;

    public static boolean a(MessageObject messageObject) {
        if (messageObject != null && messageObject.messageOwner != null && !messageObject.isVideo() && !messageObject.isGif() && !messageObject.isRoundVideo() && !messageObject.isSticker() && !messageObject.isAnimatedSticker() && !messageObject.isVoice()) {
            TLRPC.Document document = messageObject.getDocument();
            if (document != null) {
                String str = document.mime_type;
                return str != null && str.startsWith("image/");
            }
            return messageObject.messageOwner.media instanceof TLRPC.TL_messageMediaPhoto;
        }
        return false;
    }

    public static void b(File file, Utilities.Callback<Boolean> callback) {
        if (file != null && file.exists()) {
            Utilities.globalQueue.postRunnable(new ra4(file, callback, (byte) 23));
        } else {
            callback.run(Boolean.FALSE);
        }
    }

    public static File c(File file) {
        if (file == null) {
            return null;
        }
        if (file.exists()) {
            return file;
        }
        File file2 = new File(FileLoader.getDirectory(4), file.getName());
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public static Uri d(File file) throws IOException {
        Context context = ApplicationLoader.applicationContext;
        File file2 = new File(context.getCacheDir(), "clipboard");
        if (!file2.exists() && !file2.mkdirs()) {
            return null;
        }
        File[] listFiles = file2.listFiles();
        if (listFiles != null) {
            long currentTimeMillis = System.currentTimeMillis() - 3600000;
            for (File file3 : listFiles) {
                try {
                    if (file3.lastModified() < currentTimeMillis) {
                        file3.delete();
                    }
                } catch (Throwable unused) {
                }
            }
        }
        String name = file.getName();
        if (name.lastIndexOf(46) <= 0) {
            name = name.concat(".jpg");
        }
        File file4 = new File(file2, name);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file4);
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                fileInputStream.close();
                return FileProvider.getUriForFile(context, ApplicationLoader.getApplicationId() + ".provider", file4);
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                fileInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static File e(int i, MessageObject messageObject) {
        if (messageObject != null && messageObject.messageOwner != null) {
            String str = messageObject.messageOwner.attachPath;
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.exists()) {
                    return file;
                }
            }
            return c(FileLoader.getInstance(i).getPathToMessage(messageObject.messageOwner));
        }
        return null;
    }
}

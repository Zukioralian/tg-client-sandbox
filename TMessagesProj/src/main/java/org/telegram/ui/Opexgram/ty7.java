package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.FileLog;
import org.telegram.ui.Components.RLottieNative;
import org.webrtc.PeerConnection;

public abstract class ty7 {
    public static void a(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:

        r8 = r3.toString("UTF-8");
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RLottieNative b(File file) {
        Throwable th = null;
        FileInputStream fileInputStream;
        boolean z;
        GZIPInputStream gZIPInputStream;
        String str = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            z = fileInputStream.read() == 31 && fileInputStream.read() == 139;
            a(fileInputStream);
        } catch (Throwable unused2) {
            a(fileInputStream);
            z = false;
            if (z) {
            }
        }
        if (z) {
            return RLottieNative.createFromFile(file.getAbsolutePath());
        }
        try {
            gZIPInputStream = new GZIPInputStream(new FileInputStream(file), PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                byte[] bArr = new byte[PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS];
                while (true) {
                    int read = gZIPInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    if (byteArrayOutputStream.size() + read > 8388608) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } catch (Throwable th$1) {
                th = th$1;
                try {
                    FileLog.e("ChatExport: inflating " + file.getName() + " failed", th);
                    a(gZIPInputStream);
                    str = null;
                    if (str != null) {
                    }
                    return null;
                } finally {
                    a(gZIPInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream = null;
        }
        if (str != null || str.isEmpty()) {
            return null;
        }
        return RLottieNative.createFromRawJson(str);
    }
}

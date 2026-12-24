package org.telegram.ui.Opexgram;

import android.os.SystemClock;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public abstract class jk {
    public static DispatchQueue a;
    public static final HashMap b = new HashMap();
    public static final HashMap c = new HashMap();
    public static final ArrayList d = new ArrayList();
    public static final q7 e = new q7((byte) 11);

    public static void a(ik ikVar, long j) {
        ikVar.f += j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - ikVar.g < 200) {
            return;
        }
        ikVar.g = elapsedRealtime;
        AndroidUtilities.runOnUIThread(e);
    }

    public static void b(mk mkVar) {
        ik ikVar = mkVar == null ? null : (ik) b.remove(mkVar.f.a);
        if (ikVar == null) {
            return;
        }
        ikVar.b = true;
        HttpURLConnection httpURLConnection = ikVar.d;
        if (httpURLConnection != null) {
            Utilities.globalQueue.postRunnable(new p(httpURLConnection, (byte) 19));
        }
        j();
    }

    public static fk c() {
        return new fk(LocaleController.getString(R.string.OpexgramAsrCorrupt));
    }

    public static long d(mk mkVar) {
        long j = 0;
        if (mkVar == null) {
            return 0L;
        }
        kk kkVar = mkVar.f;
        long a2 = rk.f(kkVar) ? 0L : kkVar.a();
        pk b2 = pk.b();
        if (b2 != null && !rk.g(b2)) {
            for (ok okVar : b2.c) {
                j += okVar.d;
            }
            return a2 + j;
        }
        return a2;
    }

    public static void e(ik ikVar, pk pkVar, ok okVar, long[] jArr, File file) throws IOException {
        int i = okVar.c;
        int i2 = (int) jArr[0];
        long j = jArr[1];
        long j2 = jArr[3];
        if ((i2 != 0 && i2 != 8) || jArr[2] != i) {
            throw c();
        }
        HttpURLConnection k = k(ikVar, pkVar.b, j2, Math.min(38691997L, j2 + 131100 + j));
        Inflater inflater = null;
        try {
            int responseCode = k.getResponseCode();
            if (responseCode == 200) {
                throw new hk();
            }
            if (responseCode != 206) {
                throw g(responseCode);
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(k.getInputStream(), 262144);
            byte[] bArr = new byte[30];
            int i3 = 0;
            while (i3 < 30) {
                int read = bufferedInputStream.read(bArr, i3, 30 - i3);
                if (read < 0) {
                    throw new EOFException();
                }
                i3 += read;
            }
            if (q(0, bArr) != 67324752) {
                throw c();
            }
            long p = p(26, bArr) + p(28, bArr);
            while (p > 0) {
                long skip = bufferedInputStream.skip(p);
                if (skip > 0) {
                    p -= skip;
                } else if (bufferedInputStream.read() < 0) {
                    throw new EOFException();
                } else {
                    p--;
                }
            }
            gk gkVar = new gk(bufferedInputStream, j + 1);
            FilterInputStream filterInputStream = gkVar;
            if (i2 == 8) {
                Inflater inflater2 = new Inflater(true);
                try {
                    filterInputStream = new InflaterInputStream(gkVar, inflater2, 262144);
                    inflater = inflater2;
                } catch (Throwable th) {
                    inflater = inflater2;
                    if (inflater != null) {
                        inflater.end();
                    }
                    k.disconnect();
                    throw th;
                }
            }
            r(ikVar, filterInputStream, file, i, okVar.e);
            if (inflater != null) {
                inflater.end();
            }
            k.disconnect();
        } catch (Throwable th2) {
            if (inflater != null) {
                inflater.end();
            }
            k.disconnect();
            throw th2;
        }
    }

    public static String f(byte[] bArr) {
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArr.length << 1];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i << 1;
            byte b2 = bArr[i];
            cArr[i2] = charArray[(b2 >> 4) & 15];
            cArr[i2 + 1] = charArray[b2 & 15];
        }
        return new String(cArr);
    }

    public static fk g(int i) {
        return new fk(LocaleController.formatString(R.string.OpexgramAsrHttpError, Integer.valueOf(i)));
    }

    public static HashMap h(ik ikVar, pk pkVar) throws IOException {
        int i;
        String str = pkVar.b;
        long j = 38626441L;
        byte[] m = m(ikVar, str, 38626441L, 38691997L);
        int length = m.length - 22;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            if (q(length, m) == 101010256) {
                break;
            }
            length--;
        }
        if (length < 0) {
            throw c();
        }
        long q = q(length + 12, m);
        long q2 = q(length + 16, m);
        if (q2 >= j) {
            i = (int) (q2 - j);
        } else {
            m = m(ikVar, str, q2, (q2 + q) - 1);
            i = 0;
        }
        int min = (int) Math.min(m.length, i + q);
        HashMap hashMap = new HashMap();
        while (true) {
            int i2 = i + 46;
            if (i2 > min || q(i, m) != 33639248) {
                break;
            }
            int p = p(i + 28, m);
            int p2 = p(i + 30, m);
            int p3 = p(i + 32, m);
            if (i2 + p > min) {
                break;
            }
            String str2 = new String(m, i2, p, StandardCharsets.UTF_8);
            hashMap.put(str2, new long[]{p(i + 10, m), q(i + 20, m), q(i + 24, m), q(i + 42, m)});
            i += p + 46 + p2 + p3;
        }
        return hashMap;
    }

    public static void i(ik ikVar) throws IOException {
        HttpURLConnection k;
        ik ikVar2 = ikVar;
        kk kkVar = ikVar2.a;
        pk b2 = pk.b();
        if (b2 == null) {
            throw new fk(LocaleController.getString(R.string.OpexgramAsrUnsupported));
        }
        boolean g = rk.g(b2);
        boolean f = rk.f(kkVar);
        long j = 0;
        if (!g) {
            for (ok okVar : b2.c) {
                j += okVar.c;
            }
        }
        ikVar2.e = j + (f ? 0L : kkVar.a());
        long j2 = 33554432L;
        if (!g) {
            long j3 = 0;
            for (ok okVar2 : b2.c) {
                j3 += okVar2.c;
            }
            j2 = j3 + 33554432L;
        }
        if (!f) {
            File k2 = rk.k(rk.c(kkVar));
            long j4 = 0;
            for (lk lkVar : kkVar.f) {
                long j5 = lkVar.a;
                if (new File(k2, lkVar.d).length() != j5) {
                    File i = rk.i(kkVar.a, lkVar.d);
                    j4 += j5 - Math.min(j5, i.isFile() ? i.length() : 0L);
                }
            }
            j2 += j4;
        }
        long usableSpace = ApplicationLoader.getFilesDirFixed().getUsableSpace();
        if (usableSpace > 0 && usableSpace < j2) {
            throw new fk(LocaleController.formatString(R.string.OpexgramAsrNoSpace, AndroidUtilities.formatFileSize(j2)));
        }
        rk.e(new File(rk.j(), "tmp"));
        if (!g) {
            File d2 = rk.d(b2);
            File k3 = rk.k(d2);
            rk.e(k3);
            ArrayList arrayList = new ArrayList();
            for (ok okVar3 : b2.c) {
                File file = new File(k3, okVar3.b);
                long j6 = okVar3.c;
                if (file.length() == j6 && okVar3.e.equals(n(ikVar2, file))) {
                    a(ikVar2, j6);
                } else {
                    rk.b(file);
                    arrayList.add(okVar3);
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    HashMap h = h(ikVar2, b2);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ok okVar4 = (ok) arrayList.get(i2);
                        long[] jArr = (long[]) h.get(okVar4.a);
                        if (jArr == null) {
                            throw c();
                        }
                        e(ikVar2, b2, okVar4, jArr, new File(k3, okVar4.b));
                    }
                } catch (hk unused) {
                    k = k(ikVar2, b2.b, 0L, -1L);
                    try {
                        int responseCode = k.getResponseCode();
                        if (responseCode != 200) {
                            throw g(responseCode);
                        }
                        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(k.getInputStream(), 262144));
                        int i3 = 0;
                        while (i3 < arrayList.size()) {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList.size()) {
                                    ok okVar5 = (ok) arrayList.get(i4);
                                    if (okVar5.a.equals(nextEntry.getName())) {
                                        r(ikVar2, zipInputStream, new File(k3, okVar5.b), okVar5.c, okVar5.e);
                                        i3++;
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (i3 < arrayList.size()) {
                            throw c();
                        }
                        k.disconnect();
                    } catch (Throwable th) {
                        k.disconnect();
                        throw th;
                    }
                }
            }
            rk.a(k3, d2);
        }
        if (f) {
            return;
        }
        File c2 = rk.c(kkVar);
        File k4 = rk.k(c2);
        rk.e(k4);
        for (lk lkVar2 : kkVar.f) {
            File file2 = new File(k4, lkVar2.d);
            long j7 = lkVar2.a;
            if (file2.length() == j7) {
                a(ikVar2, j7);
            } else {
                File i5 = rk.i(kkVar.a, lkVar2.d);
                long length = i5.isFile() ? i5.length() : 0L;
                if (length > j7) {
                    rk.b(i5);
                    length = 0;
                }
                if (length < j7) {
                    HttpURLConnection k5 = k(ikVar2, lkVar2.c, length, -1L);
                    try {
                        int responseCode2 = k5.getResponseCode();
                        boolean z = responseCode2 == 206 && length > 0;
                        if (!z) {
                            if (responseCode2 != 200) {
                                throw g(responseCode2);
                            }
                            length = 0;
                        }
                        a(ikVar2, length);
                        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(k5.getInputStream(), 262144);
                             FileOutputStream fileOutputStream = new FileOutputStream(i5, z)) {
                            byte[] bArr = new byte[262144];
                            long j8 = j7 - length;
                            while (j8 > 0) {
                                if (ikVar2.b) {
                                    throw new ek();
                                }
                                int read = bufferedInputStream.read(bArr, 0, (int) Math.min(262144L, j8));
                                if (read < 0) {
                                    throw new EOFException();
                                }
                                fileOutputStream.write(bArr, 0, read);
                                j8 -= read;
                                a(ikVar2, read);
                            }
                        }
                        k5.disconnect();
                    } catch (Throwable th2) {
                        k5.disconnect();
                        throw th2;
                    }
                } else {
                    a(ikVar2, length);
                }
                if (!((String) lkVar2.e).equals(n(ikVar2, i5))) {
                    rk.b(i5);
                    throw c();
                } else if (!i5.renameTo(file2)) {
                    za.e(i5, "rename ");
                    return;
                }
            }
        }
        rk.a(k4, c2);
    }

    public static void j() {
        AndroidUtilities.cancelRunOnUIThread(e);
        ArrayList arrayList = new ArrayList(d);
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                ((Runnable) arrayList.get(i)).run();
            } catch (Throwable th) {
                FileLog.e(th, false);
            }
        }
    }

    public static HttpURLConnection k(ik ikVar, String str, long j, long j2) throws IOException {
        if (ikVar.b) {
            throw new ek();
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        if (j > 0 || j2 >= 0) {
            httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-" + (j2 >= 0 ? String.valueOf(j2) : ""));
        }
        ikVar.d = httpURLConnection;
        if (!ikVar.b) {
            return httpURLConnection;
        }
        httpURLConnection.disconnect();
        throw new ek();
    }

    public static synchronized DispatchQueue l() {
        DispatchQueue dispatchQueue;
        synchronized (jk.class) {
            dispatchQueue = a;
            if (dispatchQueue == null) {
                dispatchQueue = new DispatchQueue("opexgramAsrLoad");
                a = dispatchQueue;
            }
        }
        return dispatchQueue;
    }

    public static byte[] m(ik ikVar, String str, long j, long j2) throws IOException {
        HttpURLConnection k = k(ikVar, str, j, j2);
        try {
            int responseCode = k.getResponseCode();
            if (responseCode == 200) {
                throw new hk();
            }
            if (responseCode != 206) {
                throw g(responseCode);
            }
            int i = (int) ((j2 - j) + 1);
            byte[] bArr = new byte[i];
            try (BufferedInputStream bufferedInputStream = new BufferedInputStream(k.getInputStream(), 262144)) {
                int i2 = 0;
                while (i2 < i) {
                    int read = bufferedInputStream.read(bArr, i2, i - i2);
                    if (read < 0) {
                        throw new EOFException();
                    }
                    i2 += read;
                }
            }
            k.disconnect();
            return bArr;
        } catch (Throwable th) {
            k.disconnect();
            throw th;
        }
    }

    public static String n(ik ikVar, File file) throws IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e2) {
            throw new IOException(e2);
        }
        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            byte[] bArr = new byte[262144];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                } else if (ikVar.b) {
                    throw new ek();
                } else {
                    messageDigest.update(bArr, 0, read);
                }
            }
        }
        return f(messageDigest.digest());
    }

    public static int o(mk mkVar) {
        if (mkVar != null) {
            ik ikVar = (ik) b.get(mkVar.f.a);
            if (ikVar != null) {
                return ikVar.c ? 2 : 1;
            }
            if (rk.f(mkVar.f) && rk.g(pk.b())) {
                return 3;
            }
        }
        return 0;
    }

    public static int p(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static long q(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static void r(ik ikVar, FilterInputStream filterInputStream, File file, long j, String str) throws IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e2) {
            throw new IOException(e2);
        }
        try (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
            byte[] bArr = new byte[262144];
            while (j > 0) {
                if (ikVar.b) {
                    throw new ek();
                }
                int read = filterInputStream.read(bArr, 0, (int) Math.min(262144L, j));
                if (read < 0) {
                    throw new EOFException();
                }
                fileOutputStream.write(bArr, 0, read);
                messageDigest.update(bArr, 0, read);
                j -= read;
                a(ikVar, read);
            }
        }
        if (str.equals(f(messageDigest.digest()))) {
            return;
        }
        rk.b(file);
        throw c();
    }

    public static void q(mk mkVar) {
        b(mkVar);
    }

    public static void r(mk mkVar) {
        b(mkVar);
        kk kkVar = mkVar.f;
        c.remove(kkVar.a);
        rk.a.put(rk.c(kkVar).getAbsolutePath(), Boolean.FALSE);
        x94.b().postRunnable(new e74(mkVar, (byte) 3));
        j();
        l().postRunnable(new p(kkVar, mkVar));
    }
}

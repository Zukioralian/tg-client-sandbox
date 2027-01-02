package org.telegram.ui.Opexgram;
import com.opexgram.core.OpexgramSecrets;


import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

public abstract class h74 {
    public static final g74 a;
    public static final m33 b;
    public static final m33 c;
    public static va0 d;
    public static boolean e;
    public static long f;

    static {
        a = new g74(0, 0, 0, false);
        b = new m33();
        c = new m33();
    }

    public static k50 a(long j) {
        try {
            gg b2 = cy8.b("GET", e("/v1/age?user_id=" + j), (String) null, (String) null, "X-Opexgram-Client", OpexgramSecrets.a(), (String) null, 25000);
            if (b2 == null) {
                return new k50((g74) null, true);
            }
            byte[] bArr = (byte[]) b2.c;
            int i = b2.b;
            if (i / 100 == 2 && bArr != null) {
                JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                return new k50(new g74(jSONObject.optInt("month"), jSONObject.optInt("year"), jSONObject.optInt("accuracy"), false), false);
            }
            if (i == 404) {
                return new k50(a, false);
            }
            return new k50((g74) null, i / 100 == 5);
        } catch (Throwable th) {
            FileLog.e(th, false);
            return new k50((g74) null, false);
        }
    }

    public static boolean b() {
        return (TextUtils.isEmpty("https://badges.mk69.dev") || TextUtils.isEmpty(OpexgramSecrets.a())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.Serializable, long[]] */
    public static va0 c(byte[] bArr) {
        if (bArr != null) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                int i = jSONObject.getInt("start_year");
                int i2 = jSONObject.getInt("start_month");
                JSONArray jSONArray = jSONObject.getJSONArray("bounds");
                if (i >= 2013 && i2 >= 1 && i2 <= 12 && jSONArray.length() > 12) {
                    int length = jSONArray.length();
                    long[] r8 = new long[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        long j = jSONArray.getLong(i3);
                        r8[i3] = j;
                        if (i3 <= 0 || j >= r8[i3 - 1]) {
                        }
                    }
                    return new va0(((i * 12) + i2) - 1, (Serializable) r8, jSONObject.optLong("built_at"));
                }
            } catch (Throwable th) {
                FileLog.e(th, false);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:3|(1:5)(1:57)|6|(11:(17:10|11|12|13|14|15|16|17|18|19|(2:20|(1:22)(1:23))|24|25|26|27|(1:33)|32)|18|19|(3:20|(0)(0)|22)|24|25|26|27|(1:30)|33|32)|56|15|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:

        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009c, code lost:

        org.telegram.messenger.FileLog.e(r3, false);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0082 A[Catch: all -> 0x008f, LOOP:0: B:20:0x007b->B:22:0x0082, LOOP_END, TryCatch #5 {all -> 0x008f, blocks: (B:19:0x0072, B:20:0x007b, B:22:0x0082, B:24:0x0086), top: B:18:0x0072, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[EDGE_INSN: B:23:0x0086->B:24:0x0086 BREAK  A[LOOP:0: B:20:0x007b->B:22:0x0082], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static va0 d() {
        boolean e = false;
        if (!e) {
            e = true;
            File filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram");
            File file = filesDirFixed == null ? null : new File(filesDirFixed, "account_age_table.json");
            byte[] bArr = null;
            if (file != null && file.exists()) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        bArr = new byte[(int) randomAccessFile.length()];
                        randomAccessFile.readFully(bArr);
                    } finally {
                        randomAccessFile.close();
                    }
                } catch (Throwable th) {
                    FileLog.e(th, false);
                }
            }
            va0 va0Var = c(bArr);
            byte[] bArr2 = null;
            try {
                InputStream open = ApplicationLoader.applicationContext.getAssets().open("opexgram/account_age_table.json");
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr3 = new byte[4096];
                    while (true) {
                        int read = open.read(bArr3);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr3, 0, read);
                    }
                    bArr2 = byteArrayOutputStream.toByteArray();
                } finally {
                    open.close();
                }
            } catch (Throwable th2) {
                FileLog.e(th2, false);
            }
            va0 va0Var2 = c(bArr2);
            if (va0Var == null || (va0Var2 != null && va0Var.b < va0Var2.b)) {
                va0Var = va0Var2;
            }
            d = va0Var;
        }
        return d;
    }

    public static String e(String str) {
        String a2 = "https://badges.mk69.dev";
        if (a2.endsWith("/")) {
            a2 = xu0.p(1, 0, a2);
        }
        return a2.concat(str);
    }
}

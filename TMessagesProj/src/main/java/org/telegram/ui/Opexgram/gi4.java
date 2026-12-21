package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.audioinfo.AudioInfo;

public abstract class gi4 {
    public static long a;
    public static String b;

    public static void a(fi4 fi4Var, hr2 hr2Var, b43 b43Var, int i) {
        if (hr2Var == null) {
            return;
        }
        AndroidUtilities.runOnUIThread(new yv2(fi4Var, hr2Var, b43Var, i));
    }

    public static String b(b43 b43Var) {
        boolean a2 = b43Var.a();
        String str = b43Var.c;
        List list = b43Var.a;
        if (!a2) {
            return x93.l(nv1.n(str), -206074551604776L);
        }
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((a43) list.get(i2)).b > 0) {
                i++;
            }
        }
        StringBuilder n = nv1.n(str);
        n.append(", ");
        n.append(list.size());
        n.append(" timed lines");
        n.append(i > 0 ? ", " + i + " with stated ends" : "");
        return n.toString();
    }

    public static fi4 c(MessageObject messageObject, hr2 hr2Var) {
        fi4 fi4Var = new fi4();
        gf f = f(messageObject);
        if (f == null) {
            AndroidUtilities.runOnUIThread(new e74(hr2Var, (byte) 13));
            return fi4Var;
        }
        Utilities.externalNetworkQueue.postRunnable(new b04((Object) f, (Object) fi4Var, (Object) hr2Var, (byte) 22));
        return fi4Var;
    }

    public static void d(gf gfVar, String str, long j) {
        Locale locale = Locale.US;
        String a2 = "opexgram lyrics: \"%s\" / \"%s\" (%ds) -> %s in %d ms";
        String str2 = (String) gfVar.b;
        String str3 = (String) gfVar.c;
        if (TextUtils.isEmpty(str3)) {
            str3 = (String) gfVar.d;
        }
        FileLog.d(String.format(locale, a2, str2, str3, Integer.valueOf(gfVar.a), str, Long.valueOf(SystemClock.elapsedRealtime() - j)));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:91|(2:93|(16:95|96|97|98|99|100|(5:102|(4:196|197|105|106)|104|105|106)(2:200|(1:202)(1:203))|107|108|109|(1:111)(2:174|(2:176|(1:193)(3:180|181|(1:183)(2:184|(1:186)(2:187|(1:189))))))|112|(2:114|(1:1))(2:138|(2:172|173)(1:(2:141|(2:145|146)(3:143|144|137))))|135|136|137)(1:226))(1:233)|227|228|(1:231)|232|96|97|98|99|100|(0)(0)|107|108|109|(0)(0)|112|(0)(0)|135|136|137) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x05c9, code lost:

        d43.b((java.lang.String) r33.f, (c43) r12.c);
        r6 = new java.lang.StringBuilder("lrclib hit on candidate ");
        r6.append(r8 + 1);
        r6.append("/");
        r6.append(r14.size());
        r6.append(" \"");
        x93.w(-205722364286504L, r9.a, r6);
        x93.w(-205748134090280L, r9.b, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x061e, code lost:

        if (r9.d == false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0620, code lost:

        r7 = -205756724024872L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0630, code lost:

        r6.append(li7.a(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0639, code lost:

        if (((c43) r12.c).i == false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x063b, code lost:

        r7 = -205803968665128L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x064b, code lost:

        r6.append(li7.a(r7));
        r6.append(" -> ");
        r6.append(b(r0));
        d(r33, r6.toString(), r4);
        a(r34, r35, r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x066c, code lost:

        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0645, code lost:

        r7 = -205838328403496L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x062a, code lost:

        r7 = -205799673697832L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x068d, code lost:

        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0539, code lost:

        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x053e, code lost:

        org.telegram.messenger.FileLog.e(r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0541, code lost:

        if (r6 != null) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0546, code lost:

        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0543, code lost:

        r6.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0699, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x069a, code lost:

        if (r6 != null) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x069f, code lost:

        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x069c, code lost:

        r6.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x053b, code lost:

        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x053c, code lost:

        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04ec A[Catch: all -> 0x0539, TRY_LEAVE, TryCatch #8 {all -> 0x0539, blocks: (B:100:0x047a, B:102:0x04ec, B:106:0x0518, B:200:0x051c, B:202:0x0521, B:203:0x0529), top: B:99:0x047a }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x051c A[Catch: all -> 0x0539, TryCatch #8 {all -> 0x0539, blocks: (B:100:0x047a, B:102:0x04ec, B:106:0x0518, B:200:0x051c, B:202:0x0521, B:203:0x0529), top: B:99:0x047a }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03ab A[LOOP:0: B:77:0x03a4->B:79:0x03ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(gf gfVar, fi4 fi4Var, hr2 hr2Var) {
        c43 c43Var;
        File file;
        AudioInfo audioInfo;
        c43 c43Var2;
        b43 a2;
        int i;
        int i2;
        boolean z;
        int i3;
        String str;
        int i4;
        String str2;
        String e;
        String str3;
        int i5;
        long j;
        String str4;
        String sb;
        n0 n0Var;
        byte b2;
        int responseCode;
        int max;
        String str5;
        String str6;
        RandomAccessFile randomAccessFile;
        JSONObject jSONObject;
        if (fi4Var != null && fi4Var.a) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File a3 = d43.a((String) gfVar.f);
        if (a3 != null && a3.exists()) {
            try {
                randomAccessFile = new RandomAccessFile(a3, "r");
                try {
                    byte[] bArr = new byte[(int) randomAccessFile.length()];
                    randomAccessFile.readFully(bArr);
                    jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                } finally {
                }
            } catch (Throwable th) {
                FileLog.e(th, false);
                a3.delete();
            }
            if (jSONObject.optInt("v") != 4) {
                a3.delete();
            } else {
                long optLong = jSONObject.optLong("miss");
                if (optLong <= 0) {
                    long optLong2 = jSONObject.optLong("weak");
                    if (optLong2 <= 0 || System.currentTimeMillis() - optLong2 <= 86400000) {
                        a3.setLastModified(System.currentTimeMillis());
                        c43 c43Var3 = new c43(jSONObject.optString("synced"), jSONObject.optString("file"), jSONObject.optString("plain"), jSONObject.optString("source"), jSONObject.optString("artist"), jSONObject.optString("track"), jSONObject.optInt("duration"), false, false);
                        randomAccessFile.close();
                        c43Var = c43Var3;
                        if (c43Var != null) {
                        }
                    } else {
                        a3.delete();
                    }
                } else if (System.currentTimeMillis() - optLong > 604800000) {
                    a3.delete();
                } else {
                    c43Var = new c43(null, null, null, null, null, null, 0, true, false);
                    randomAccessFile.close();
                    if (c43Var != null) {
                        b43 a4 = c43Var.a();
                        if (a4 == null) {
                            str6 = "cached miss";
                        } else {
                            str6 = "cache hit (" + b(a4) + ")";
                        }
                        d(gfVar, str6, elapsedRealtime);
                        a(fi4Var, hr2Var, a4, a4 == null ? 1 : 0);
                        return;
                    }
                    String str7 = (String) gfVar.e;
                    int i6 = gfVar.a;
                    if (!TextUtils.isEmpty(str7)) {
                        try {
                            file = new File(str7);
                        } catch (Throwable th2) {
                            FileLog.e(th2, false);
                        }
                        if (file.exists() && file.length() != 0 && file.length() <= 209715200 && (audioInfo = AudioInfo.getAudioInfo(file)) != null) {
                            String lyrics = audioInfo.getLyrics();
                            if (!TextUtils.isEmpty(lyrics) && !TextUtils.isEmpty(lyrics.trim())) {
                                ArrayList a5 = hu8.a(lyrics);
                                c43Var2 = new c43(a5 != null ? lyrics : "", "", a5 != null ? "" : lyrics.trim(), "id3", audioInfo.getArtist(), audioInfo.getTitle(), i6, false, false);
                                a2 = c43Var2 != null ? null : c43Var2.a();
                                if (a2 == null && a2.a()) {
                                    d43.b((String) gfVar.f, c43Var2);
                                    d(gfVar, "id3 -> ".concat(b(a2)), elapsedRealtime);
                                    a(fi4Var, hr2Var, a2, 0);
                                    return;
                                }
                                if (SystemClock.elapsedRealtime() < a) {
                                    String str8 = (String) gfVar.b;
                                    String str9 = (String) gfVar.c;
                                    String str10 = (String) gfVar.d;
                                    int i7 = gfVar.a;
                                    String[] strArr = g43.a;
                                    ArrayList arrayList = new ArrayList();
                                    HashSet hashSet = new HashSet();
                                    String e2 = g43.e(str8);
                                    String e3 = g43.e(str9);
                                    if (e2.isEmpty()) {
                                        str = e3;
                                        i4 = 1;
                                    } else {
                                        if (e3.length() > e2.length()) {
                                            str = e3;
                                            if (e3.regionMatches(true, 0, e2, 0, e2.length())) {
                                                String trim = str.substring(e2.length()).trim();
                                                int i8 = 0;
                                                while (true) {
                                                    if (i8 >= trim.length()) {
                                                        i4 = 1;
                                                        break;
                                                    }
                                                    i4 = 1;
                                                    if (trim.charAt(i8) != '-' && trim.charAt(i8) != 8211 && trim.charAt(i8) != 8212 && trim.charAt(i8) != ':') {
                                                        break;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                                String trim2 = trim.substring(i8).trim();
                                                if (!trim2.isEmpty()) {
                                                    str5 = trim2;
                                                    if (!str5.equals(str)) {
                                                        g43.a(arrayList, hashSet, e2, str5, i7, false);
                                                    }
                                                }
                                                str5 = str;
                                                if (!str5.equals(str)) {
                                                }
                                            }
                                        } else {
                                            str = e3;
                                        }
                                        i4 = 1;
                                        str5 = str;
                                        if (!str5.equals(str)) {
                                        }
                                    }
                                    g43.a(arrayList, hashSet, e2, str, i7, false);
                                    String[] f = g43.f(str);
                                    if (f != null) {
                                        g43.a(arrayList, hashSet, f[0], f[i4], i7, false);
                                        if (!e2.isEmpty()) {
                                            str2 = e2;
                                            g43.a(arrayList, hashSet, str2, f[i4], i7, false);
                                            e = g43.e(g43.g(str10));
                                            if (!e.isEmpty()) {
                                                String[] f2 = g43.f(e);
                                                if (f2 != null) {
                                                    g43.a(arrayList, hashSet, f2[0], f2[i4], i7, false);
                                                } else if (str.isEmpty() && !str2.isEmpty()) {
                                                    str3 = e;
                                                    g43.a(arrayList, hashSet, str2, str3, i7, false);
                                                    if (!arrayList.isEmpty()) {
                                                        f43 f43Var = (f43) arrayList.get(0);
                                                        g43.a(arrayList, hashSet, f43Var.a, f43Var.b, i7, true);
                                                    } else if (!str.isEmpty()) {
                                                        g43.a(arrayList, hashSet, "", str, i7, true);
                                                    } else if (!str3.isEmpty()) {
                                                        g43.a(arrayList, hashSet, "", str3, i7, true);
                                                    }
                                                    while (arrayList.size() > 5) {
                                                        nv1.s(i4, arrayList);
                                                    }
                                                    z = false;
                                                    i5 = 0;
                                                    while (true) {
                                                        if (i5 >= arrayList.size()) {
                                                            i = 2;
                                                            i2 = 1;
                                                            break;
                                                        }
                                                        if (fi4Var != null && fi4Var.a) {
                                                            return;
                                                        }
                                                        if (SystemClock.elapsedRealtime() - elapsedRealtime > 20000) {
                                                            z = true;
                                                            i = 2;
                                                            i2 = 1;
                                                            break;
                                                        }
                                                        f43 f43Var2 = (f43) arrayList.get(i5);
                                                        int i9 = x33.a;
                                                        w33 w33Var = w33.d;
                                                        StringBuilder sb2 = new StringBuilder("https://lrclib.net");
                                                        boolean z2 = f43Var2.d;
                                                        int i10 = f43Var2.c;
                                                        String str11 = f43Var2.b;
                                                        boolean z3 = z;
                                                        String str12 = f43Var2.a;
                                                        if (!z2) {
                                                            j = -201977152804392L;
                                                        } else if (TextUtils.isEmpty(str12)) {
                                                            sb2.append("/api/search?q=");
                                                            sb2.append(nu8.a(str11));
                                                            sb = sb2.toString();
                                                            str4 = str12;
                                                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb).openConnection();
                                                            httpURLConnection.setRequestMethod("GET");
                                                            httpURLConnection.setConnectTimeout(8000);
                                                            httpURLConnection.setReadTimeout(12000);
                                                            httpURLConnection.setRequestProperty("Accept", "application/json");
                                                            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                                                            httpURLConnection.setRequestProperty("User-Agent", "Opexgram/" + BuildVars.BUILD_VERSION_STRING + " (https://t.me/opexgram)");
                                                            responseCode = httpURLConnection.getResponseCode();
                                                            if (responseCode != 429) {
                                                                String headerField = httpURLConnection.getHeaderField("Retry-After");
                                                                if (!TextUtils.isEmpty(headerField)) {
                                                                    try {
                                                                        max = Math.max(0, Math.min(3600, Integer.parseInt(headerField.trim())));
                                                                    } catch (Throwable unused) {
                                                                    }
                                                                    n0Var = new n0(responseCode, max, null);
                                                                }
                                                                max = 0;
                                                                n0Var = new n0(responseCode, max, null);
                                                            } else {
                                                                n0Var = responseCode / 100 != 2 ? new n0(responseCode, 0, null) : new n0(responseCode, 0, nu8.b(httpURLConnection));
                                                            }
                                                            httpURLConnection.disconnect();
                                                            if (n0Var == null) {
                                                                w33Var = new w33(3, null, 0);
                                                            } else {
                                                                String str13 = n0Var.c;
                                                                int i11 = n0Var.a;
                                                                if (i11 != 404) {
                                                                    if (i11 / 100 != 2 || TextUtils.isEmpty(str13)) {
                                                                        w33Var = new w33(3, null, n0Var.b);
                                                                    } else {
                                                                        try {
                                                                            if (f43Var2.d) {
                                                                                JSONArray jSONArray = new JSONArray(str13);
                                                                                JSONObject b3 = x33.b(jSONArray, f43Var2, true);
                                                                                if (b3 != null) {
                                                                                    w33Var = x33.c(b3, true, TextUtils.isEmpty(str4));
                                                                                } else {
                                                                                    JSONObject b4 = x33.b(jSONArray, f43Var2, false);
                                                                                    if (b4 != null) {
                                                                                        w33Var = x33.c(b4, false, true);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                w33Var = x33.c(new JSONObject(str13), true, false);
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            FileLog.e(th3, false);
                                                                            w33Var = new w33(3, null, 0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            b2 = w33Var.b;
                                                            if (b2 == 0) {
                                                                b43 a6 = ((c43) w33Var.c).a();
                                                                if (a6 != null && (a2 == null || (!((c43) w33Var.c).i && a6.a()))) {
                                                                    break;
                                                                }
                                                            } else {
                                                                i = 2;
                                                                i2 = 1;
                                                                if (b2 == 2) {
                                                                    z = z3;
                                                                    r10 = 1;
                                                                    break;
                                                                } else if (b2 == 3) {
                                                                    if (w33Var.a > 0) {
                                                                        a = (w33Var.a * 1000) + SystemClock.elapsedRealtime();
                                                                        z = true;
                                                                        break;
                                                                    } else {
                                                                        z = true;
                                                                        i5++;
                                                                        r10 = 0;
                                                                    }
                                                                }
                                                            }
                                                            z = z3;
                                                            i5++;
                                                            r10 = 0;
                                                        } else {
                                                            j = -201925613196840L;
                                                        }
                                                        str4 = str12;
                                                        sb2.append(li7.a(j));
                                                        sb2.append("?artist_name=");
                                                        sb2.append(nu8.a(str4));
                                                        sb2.append("&track_name=");
                                                        sb2.append(nu8.a(str11));
                                                        if (!z2 && i10 > 0) {
                                                            sb2.append("&duration=");
                                                            sb2.append(i10);
                                                        }
                                                        sb = sb2.toString();
                                                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(sb).openConnection();
                                                        httpURLConnection2.setRequestMethod("GET");
                                                        httpURLConnection2.setConnectTimeout(8000);
                                                        httpURLConnection2.setReadTimeout(12000);
                                                        httpURLConnection2.setRequestProperty("Accept", "application/json");
                                                        httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                                                        httpURLConnection2.setRequestProperty("User-Agent", "Opexgram/" + BuildVars.BUILD_VERSION_STRING + " (https://t.me/opexgram)");
                                                        responseCode = httpURLConnection2.getResponseCode();
                                                        if (responseCode != 429) {
                                                        }
                                                        httpURLConnection2.disconnect();
                                                        if (n0Var == null) {
                                                        }
                                                        b2 = w33Var.b;
                                                        if (b2 == 0) {
                                                        }
                                                        z = z3;
                                                        i5++;
                                                        r10 = 0;
                                                    }
                                                    i3 = r10;
                                                }
                                            }
                                            str3 = e;
                                            if (!arrayList.isEmpty()) {
                                            }
                                            while (arrayList.size() > 5) {
                                            }
                                            z = false;
                                            i5 = 0;
                                            while (true) {
                                                if (i5 >= arrayList.size()) {
                                                }
                                                i5++;
                                                r10 = 0;
                                            }
                                            i3 = r10;
                                        }
                                    }
                                    str2 = e2;
                                    e = g43.e(g43.g(str10));
                                    if (!e.isEmpty()) {
                                    }
                                    str3 = e;
                                    if (!arrayList.isEmpty()) {
                                    }
                                    while (arrayList.size() > 5) {
                                    }
                                    z = false;
                                    i5 = 0;
                                    while (true) {
                                        if (i5 >= arrayList.size()) {
                                        }
                                        i5++;
                                        r10 = 0;
                                    }
                                    i3 = r10;
                                } else {
                                    i = 2;
                                    i2 = 1;
                                    z = true;
                                    i3 = 0;
                                }
                                if (fi4Var == null && fi4Var.a) {
                                    return;
                                }
                                if (a2 == null) {
                                    d43.b((String) gfVar.f, c43Var2);
                                    d(gfVar, "id3 fallback -> ".concat(b(a2)), elapsedRealtime);
                                    a(fi4Var, hr2Var, a2, 0);
                                    return;
                                } else {
                                    if (!z || i3 != 0) {
                                        d43.b((String) gfVar.f, new c43(null, null, null, null, null, null, 0, true, false));
                                    }
                                    d(gfVar, li7.a((z && i3 == 0) ? -205937112651304L : -206031601931816L), elapsedRealtime);
                                    a(fi4Var, hr2Var, null, (z && i3 == 0) ? i : i2);
                                    return;
                                }
                            }
                        }
                    }
                    c43Var2 = null;
                    if (c43Var2 != null) {
                    }
                    if (a2 == null) {
                    }
                    if (SystemClock.elapsedRealtime() < a) {
                    }
                    if (fi4Var == null) {
                    }
                    if (a2 == null) {
                    }
                }
            }
            randomAccessFile.close();
        }
        c43Var = null;
        if (c43Var != null) {
        }
    }

    public static gf f(MessageObject messageObject) {
        String str;
        String str2;
        String str3 = null;
        if (messageObject.isMusic()) {
            String musicAuthor = messageObject.getMusicAuthor(false);
            if (musicAuthor == null) {
                musicAuthor = "";
            }
            String str4 = musicAuthor;
            String musicTitle = messageObject.getMusicTitle(false);
            if (musicTitle == null) {
                musicTitle = "";
            }
            String str5 = musicTitle;
            String documentFileName = FileLoader.getDocumentFileName(messageObject.getDocument());
            if (documentFileName == null) {
                documentFileName = "";
            }
            String str6 = documentFileName;
            if (!TextUtils.isEmpty(str5) || !TextUtils.isEmpty(str6)) {
                int round = (int) Math.round(messageObject.getDuration());
                try {
                    str2 = messageObject.messageOwner.attachPath;
                } catch (Throwable th) {
                    FileLog.e(th, false);
                }
                if (!TextUtils.isEmpty(str2) && new File(str2).exists()) {
                    str = str2;
                    return new gf(str4, str5, str6, round, str);
                }
                File pathToMessage = FileLoader.getInstance(messageObject.currentAccount).getPathToMessage(messageObject.messageOwner);
                if (pathToMessage != null && pathToMessage.exists()) {
                    str3 = pathToMessage.getAbsolutePath();
                }
                str = str3;
                return new gf(str4, str5, str6, round, str);
            }
        }
        return null;
    }
}

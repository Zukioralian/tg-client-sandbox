package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

public final class jl3 extends x2 {
    public static final Parcelable.Creator<jl3> CREATOR;
    public q6 E;
    public cv6 F;
    public ce3 G;
    public xe3 H;
    public boolean I;
    public MediaInfo a;
    public long b;
    public int c;
    public double d;
    public int e;
    public int f;
    public long h;
    public long l;
    public double n;
    public boolean p;
    public long[] r;
    public int s;
    public int t;
    public String v;
    public JSONObject w;
    public int x;
    public boolean z;
    public final ArrayList y = new ArrayList();
    public final SparseArray J = new SparseArray();

    static {
        vy8.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new vp7((byte) 16);
    }

    public jl3(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, q6 q6Var, cv6 cv6Var, ce3 ce3Var, xe3 xe3Var) {
        this.a = mediaInfo;
        this.b = j;
        this.c = i;
        this.d = d;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.l = j3;
        this.n = d2;
        this.p = z;
        this.r = jArr;
        this.s = i4;
        this.t = i5;
        this.v = str;
        if (str != null) {
            try {
                this.w = new JSONObject(this.v);
            } catch (JSONException unused) {
                this.w = null;
                this.v = null;
            }
        } else {
            this.w = null;
        }
        this.x = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            c(arrayList);
        }
        this.z = z2;
        this.E = q6Var;
        this.F = cv6Var;
        this.G = ce3Var;
        this.H = xe3Var;
        boolean z3 = false;
        if (xe3Var != null && xe3Var.p) {
            z3 = true;
        }
        this.I = z3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x023b, code lost:

        if (r13 != 3) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x023e, code lost:

        if (r3 != 2) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0241, code lost:

        if (r2 == 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x01ac, code lost:

        if (r2 != null) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0385 A[Catch: JSONException -> 0x0390, TryCatch #5 {JSONException -> 0x0390, blocks: (B:133:0x035f, B:135:0x0385, B:136:0x0386), top: B:132:0x035f }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0453 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i, JSONObject jSONObject) {
        JSONObject jSONObject2;
        long j;
        int i2;
        double d;
        JSONArray jSONArray;
        long[] jArr;
        int optInt;
        int optInt2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        MediaInfo mediaInfo;
        int i8;
        JSONObject optJSONObject;
        q6 q6Var;
        q6 q6Var2;
        JSONObject optJSONObject2;
        int i9;
        int i10;
        cv6 cv6Var;
        cv6 cv6Var2;
        int i11;
        int i12;
        ce3 ce3Var;
        int i13;
        String a;
        String str;
        String str2;
        int i14;
        we3 we3Var;
        ArrayList arrayList;
        int i15;
        boolean optBoolean;
        ArrayList arrayList2;
        String str3;
        int i16;
        String str4;
        int i17;
        JSONArray optJSONArray;
        ArrayList arrayList3;
        JSONArray optJSONArray2;
        ArrayList arrayList4;
        String str5;
        MediaInfo mediaInfo2;
        long optLong;
        int i18;
        JSONObject optJSONObject3 = jSONObject.optJSONObject("extendedStatus");
        if (optJSONObject3 != null) {
            try {
                ArrayList arrayList5 = new ArrayList();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    arrayList5.add(keys.next());
                }
                jSONObject2 = new JSONObject(jSONObject, (String[]) arrayList5.toArray(new String[0]));
                Iterator<String> keys2 = optJSONObject3.keys();
                while (keys2.hasNext()) {
                    String next = keys2.next();
                    jSONObject2.put(next, optJSONObject3.get(next));
                }
                jSONObject2.remove("extendedStatus");
            } catch (JSONException unused) {
            }
            j = jSONObject2.getLong("mediaSessionId");
            int i19 = 1;
            if (j == this.b) {
                this.b = j;
                i2 = 1;
            } else {
                i2 = 0;
            }
            int i20 = 2;
            if (jSONObject2.has("playerState")) {
                String string = jSONObject2.getString("playerState");
                int i21 = string.equals("IDLE") ? 1 : string.equals("PLAYING") ? 2 : string.equals("PAUSED") ? 3 : string.equals("BUFFERING") ? 4 : string.equals("LOADING") ? 5 : 0;
                if (i21 != this.e) {
                    this.e = i21;
                    i2 |= 2;
                }
                if (i21 == 1 && jSONObject2.has("idleReason")) {
                    String string2 = jSONObject2.getString("idleReason");
                    int i22 = string2.equals("CANCELLED") ? 2 : string2.equals("INTERRUPTED") ? 3 : string2.equals("FINISHED") ? 1 : string2.equals("ERROR") ? 4 : 0;
                    if (i22 != this.f) {
                        this.f = i22;
                        i2 |= 2;
                    }
                }
            }
            if (jSONObject2.has("playbackRate")) {
                double d2 = jSONObject2.getDouble("playbackRate");
                if (this.d != d2) {
                    this.d = d2;
                    i2 |= 2;
                }
            }
            if (jSONObject2.has("currentTime")) {
                double d3 = jSONObject2.getDouble("currentTime");
                Pattern pattern = ua0.a;
                long j2 = (long) (d3 * 1000.0d);
                if (j2 != this.h) {
                    this.h = j2;
                    i2 |= 2;
                }
                i2 |= ConnectionsManager.RequestFlagNeedQuickAck;
            }
            if (jSONObject2.has("supportedMediaCommands")) {
                long j3 = jSONObject2.getLong("supportedMediaCommands");
                if (j3 != this.l) {
                    this.l = j3;
                    i2 |= 2;
                }
            }
            if (jSONObject2.has("volume") || i != 0) {
                d = 1000.0d;
            } else {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("volume");
                double d4 = jSONObject3.getDouble("level");
                d = 1000.0d;
                if (d4 != this.n) {
                    this.n = d4;
                    i2 |= 2;
                }
                boolean z = jSONObject3.getBoolean("muted");
                if (z != this.p) {
                    this.p = z;
                    i2 |= 2;
                }
            }
            jSONArray = !jSONObject2.has("activeTrackIds") ? jSONObject2.getJSONArray("activeTrackIds") : null;
            Pattern pattern2 = ua0.a;
            if (jSONArray != null) {
                jArr = null;
            } else {
                jArr = new long[jSONArray.length()];
                for (int i23 = 0; i23 < jSONArray.length(); i23++) {
                    jArr[i23] = jSONArray.getLong(i23);
                }
            }
            long[] jArr2 = this.r;
            if (jArr == null) {
                if (jArr2 != null) {
                    if (jArr2.length == jArr.length) {
                        for (int i24 = 0; i24 < jArr.length; i24++) {
                            if (this.r[i24] == jArr[i24]) {
                            }
                        }
                    }
                }
                this.r = jArr;
                i2 |= 2;
                break;
            }
            if (jSONObject2.has("customData")) {
                this.w = jSONObject2.getJSONObject("customData");
                this.v = null;
                i2 |= 2;
            }
            if (jSONObject2.has("media")) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject("media");
                MediaInfo mediaInfo3 = new MediaInfo(jSONObject4);
                MediaInfo mediaInfo4 = this.a;
                if (mediaInfo4 == null || !mediaInfo4.equals(mediaInfo3)) {
                    this.a = mediaInfo3;
                    i2 |= 2;
                }
                if (jSONObject4.has("metadata")) {
                    i2 |= 4;
                }
            }
            if (jSONObject2.has("currentItemId") && this.c != (i18 = jSONObject2.getInt("currentItemId"))) {
                this.c = i18;
                i2 |= 2;
            }
            optInt = jSONObject2.optInt("preloadedItemId", 0);
            if (this.t != optInt) {
                this.t = optInt;
                i2 |= 16;
            }
            optInt2 = jSONObject2.optInt("loadingItemId", 0);
            i3 = this.s;
            if (i3 == optInt2) {
                this.s = optInt2;
                i2 |= 2;
            } else {
                optInt2 = i3;
            }
            MediaInfo mediaInfo5 = this.a;
            int i25 = mediaInfo5 != null ? -1 : mediaInfo5.b;
            i4 = this.e;
            int i26 = this.f;
            SparseArray sparseArray = this.J;
            ArrayList arrayList6 = this.y;
            double d5 = d;
            if (i4 == 1) {
                if (i26 != 1) {
                    if (i26 != 2) {
                    }
                    this.c = 0;
                    this.s = 0;
                    this.t = 0;
                    if (arrayList6.isEmpty()) {
                        i6 = 1;
                        i7 = 2;
                        i8 = i2;
                        optJSONObject = jSONObject2.optJSONObject("breakStatus");
                        Parcelable.Creator<q6> creator = q6.CREATOR;
                        long j4 = -1;
                        if (optJSONObject != null) {
                            long j5 = optJSONObject.getLong("currentBreakTime");
                            Pattern pattern3 = ua0.a;
                            long j6 = j5 * 1000;
                            long j7 = optJSONObject.getLong("currentBreakClipTime") * 1000;
                            String a2 = ua0.a("breakId", optJSONObject);
                            String a3 = ua0.a("breakClipId", optJSONObject);
                            optLong = optJSONObject.optLong("whenSkippable", -1L);
                            if (optLong != -1) {
                            }
                            q6Var = new q6(j6, j7, a2, a3, optLong);
                            q6Var2 = this.E;
                            if (q6Var2 != null) {
                            }
                            optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                            y03 y03Var = cv6.d;
                            if (optJSONObject2 != null) {
                            }
                            cv6Var = null;
                            cv6Var2 = this.F;
                            if (cv6Var2 != null) {
                            }
                            if (jSONObject2.has("breakInfo")) {
                            }
                            if (jSONObject2.has("queueData")) {
                            }
                            i12 = i11;
                            if (jSONObject2.has("liveSeekableRange")) {
                            }
                            return i12;
                        }
                        q6Var = null;
                        q6Var2 = this.E;
                        if (q6Var2 != null) {
                        }
                        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                        y03 y03Var2 = cv6.d;
                        if (optJSONObject2 != null) {
                        }
                        cv6Var = null;
                        cv6Var2 = this.F;
                        if (cv6Var2 != null) {
                        }
                        if (jSONObject2.has("breakInfo")) {
                        }
                        if (jSONObject2.has("queueData")) {
                        }
                        i12 = i11;
                        if (jSONObject2.has("liveSeekableRange")) {
                        }
                        return i12;
                    }
                    this.x = 0;
                    arrayList6.clear();
                    sparseArray.clear();
                    i8 = i2 | 8;
                    i6 = 1;
                    i7 = 2;
                    optJSONObject = jSONObject2.optJSONObject("breakStatus");
                    Parcelable.Creator<q6> creator2 = q6.CREATOR;
                    long j42 = -1;
                    if (optJSONObject != null && optJSONObject.has("currentBreakTime") && optJSONObject.has("currentBreakClipTime")) {
                        try {
                            long j52 = optJSONObject.getLong("currentBreakTime");
                            Pattern pattern32 = ua0.a;
                            long j62 = j52 * 1000;
                            long j72 = optJSONObject.getLong("currentBreakClipTime") * 1000;
                            String a22 = ua0.a("breakId", optJSONObject);
                            String a32 = ua0.a("breakClipId", optJSONObject);
                            optLong = optJSONObject.optLong("whenSkippable", -1L);
                            if (optLong != -1) {
                                optLong *= 1000;
                            }
                            q6Var = new q6(j62, j72, a22, a32, optLong);
                        } catch (JSONException e) {
                            y03 y03Var3 = q6.f;
                            Log.e(y03Var3.a, y03Var3.d("Error while creating an AdBreakClipInfo from JSON", new Object[0]), e);
                        }
                        q6Var2 = this.E;
                        if (q6Var2 != null ? !q6Var2.equals(q6Var) : q6Var != null) {
                            this.z = (q6Var != null || (q6Var.c == null && q6Var.d == null)) ? 0 : i6;
                            this.E = q6Var;
                            i8 |= 32;
                        }
                        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                        y03 y03Var22 = cv6.d;
                        if (optJSONObject2 != null) {
                            try {
                                String string3 = optJSONObject2.getString("hdrType");
                                int hashCode = string3.hashCode();
                                if (hashCode == 3218) {
                                    if (string3.equals("dv")) {
                                        i9 = i6;
                                        i10 = 3;
                                        cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                    }
                                    i9 = i6;
                                    Object[] objArr = new Object[i9];
                                    objArr[0] = string3;
                                    y03Var22.b("Unknown HDR type: %s", objArr);
                                    i10 = 0;
                                    cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                } else if (hashCode == 103158) {
                                    if (string3.equals("hdr")) {
                                        i9 = i6;
                                        i10 = 4;
                                        cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                    }
                                    i9 = i6;
                                    Object[] objArr2 = new Object[i9];
                                    objArr2[0] = string3;
                                    y03Var22.b("Unknown HDR type: %s", objArr2);
                                    i10 = 0;
                                    cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                } else if (hashCode != 113729) {
                                    try {
                                        if (hashCode == 99136405 && string3.equals("hdr10")) {
                                            i10 = i7;
                                            i9 = i6;
                                            cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                        }
                                        Object[] objArr22 = new Object[i9];
                                        objArr22[0] = string3;
                                        y03Var22.b("Unknown HDR type: %s", objArr22);
                                        i10 = 0;
                                        cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                    } catch (JSONException e2) {
                                        e = e2;
                                        y03Var22.a(e, "Error while creating a VideoInfo instance from JSON", new Object[0]);
                                        cv6Var = null;
                                        cv6Var2 = this.F;
                                        if (cv6Var2 != null) {
                                        }
                                        if (jSONObject2.has("breakInfo")) {
                                        }
                                        if (jSONObject2.has("queueData")) {
                                        }
                                        i12 = i11;
                                        if (jSONObject2.has("liveSeekableRange")) {
                                        }
                                        return i12;
                                    }
                                    i9 = i6;
                                } else {
                                    if (string3.equals("sdr")) {
                                        i10 = i6;
                                        i9 = i10;
                                        cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                    }
                                    i9 = i6;
                                    Object[] objArr222 = new Object[i9];
                                    objArr222[0] = string3;
                                    y03Var22.b("Unknown HDR type: %s", objArr222);
                                    i10 = 0;
                                    cv6Var = new cv6(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i10);
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                i9 = i6;
                            }
                            cv6Var2 = this.F;
                            if (cv6Var2 != null ? !cv6Var2.equals(cv6Var) : cv6Var != null) {
                                this.F = cv6Var;
                                i8 |= 64;
                            }
                            if (jSONObject2.has("breakInfo") && (mediaInfo2 = this.a) != null) {
                                mediaInfo2.c(jSONObject2.getJSONObject("breakInfo"));
                                i8 |= 2;
                            }
                            if (jSONObject2.has("queueData")) {
                                JSONObject jSONObject5 = jSONObject2.getJSONObject("queueData");
                                if (jSONObject5 == null) {
                                    i11 = i8;
                                    arrayList2 = null;
                                    we3Var = null;
                                    str4 = null;
                                    optBoolean = false;
                                    str3 = null;
                                    i16 = 0;
                                    i15 = 0;
                                    a = null;
                                    i14 = 0;
                                } else {
                                    String a4 = ua0.a("id", jSONObject5);
                                    String a5 = ua0.a("entity", jSONObject5);
                                    String optString = jSONObject5.optString("queueType");
                                    switch (optString.hashCode()) {
                                        case -1803151310:
                                            if (optString.equals("PODCAST_SERIES")) {
                                                i13 = 5;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case -1758903120:
                                            if (optString.equals("RADIO_STATION")) {
                                                i13 = 4;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case -1632865838:
                                            if (optString.equals("PLAYLIST")) {
                                                i13 = i7;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case -1319760993:
                                            if (optString.equals("AUDIOBOOK")) {
                                                i13 = 3;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case -1088524588:
                                            if (optString.equals("TV_SERIES")) {
                                                i13 = 6;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case 62359119:
                                            if (optString.equals("ALBUM")) {
                                                i13 = i9;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case 73549584:
                                            if (optString.equals("MOVIE")) {
                                                i13 = 9;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case 393100598:
                                            if (optString.equals("VIDEO_PLAYLIST")) {
                                                i13 = 7;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        case 902303413:
                                            if (optString.equals("LIVE_TV")) {
                                                i13 = 8;
                                                break;
                                            }
                                            i13 = 0;
                                            break;
                                        default:
                                            i13 = 0;
                                            break;
                                    }
                                    a = ua0.a("name", jSONObject5);
                                    JSONObject optJSONObject4 = jSONObject5.has("containerMetadata") ? jSONObject5.optJSONObject("containerMetadata") : null;
                                    if (optJSONObject4 != null) {
                                        String optString2 = optJSONObject4.optString("containerType", "");
                                        int hashCode2 = optString2.hashCode();
                                        if (hashCode2 != 6924225) {
                                            if (hashCode2 == 828666841) {
                                                optString2.equals("GENERIC_CONTAINER");
                                            }
                                        } else if (optString2.equals("AUDIOBOOK_CONTAINER")) {
                                            i17 = 1;
                                            String a6 = ua0.a("title", optJSONObject4);
                                            optJSONArray = optJSONObject4.optJSONArray("sections");
                                            if (optJSONArray == null) {
                                                arrayList3 = new ArrayList();
                                                i11 = i8;
                                                int i27 = 0;
                                                while (i27 < optJSONArray.length()) {
                                                    JSONObject optJSONObject5 = optJSONArray.optJSONObject(i27);
                                                    int i28 = i27;
                                                    if (optJSONObject5 != null) {
                                                        str5 = a4;
                                                        ge3 ge3Var = new ge3(0);
                                                        ge3Var.e(optJSONObject5);
                                                        arrayList3.add(ge3Var);
                                                    } else {
                                                        str5 = a4;
                                                    }
                                                    i27 = i28 + 1;
                                                    a4 = str5;
                                                }
                                            } else {
                                                i11 = i8;
                                                arrayList3 = null;
                                            }
                                            str = a4;
                                            optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                            if (optJSONArray2 == null) {
                                                arrayList4 = new ArrayList();
                                                se7.c(arrayList4, optJSONArray2);
                                            } else {
                                                arrayList4 = null;
                                            }
                                            str2 = a5;
                                            i14 = i13;
                                            double optDouble = optJSONObject4.optDouble("containerDuration", 0.0d);
                                            we3Var = new we3();
                                            we3Var.a = i17;
                                            we3Var.b = a6;
                                            we3Var.c = arrayList3;
                                            we3Var.d = arrayList4;
                                            we3Var.e = optDouble;
                                        }
                                        i17 = 0;
                                        String a62 = ua0.a("title", optJSONObject4);
                                        optJSONArray = optJSONObject4.optJSONArray("sections");
                                        if (optJSONArray == null) {
                                        }
                                        str = a4;
                                        optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                        if (optJSONArray2 == null) {
                                        }
                                        str2 = a5;
                                        i14 = i13;
                                        double optDouble2 = optJSONObject4.optDouble("containerDuration", 0.0d);
                                        we3Var = new we3();
                                        we3Var.a = i17;
                                        we3Var.b = a62;
                                        we3Var.c = arrayList3;
                                        we3Var.d = arrayList4;
                                        we3Var.e = optDouble2;
                                    } else {
                                        i11 = i8;
                                        str = a4;
                                        str2 = a5;
                                        i14 = i13;
                                        we3Var = null;
                                    }
                                    Integer a7 = iv8.a(jSONObject5.optString("repeatMode"));
                                    int intValue = a7 != null ? a7.intValue() : 0;
                                    JSONArray optJSONArray3 = jSONObject5.optJSONArray("items");
                                    if (optJSONArray3 != null) {
                                        arrayList = new ArrayList();
                                        for (int i29 = 0; i29 < optJSONArray3.length(); i29++) {
                                            JSONObject optJSONObject6 = optJSONArray3.optJSONObject(i29);
                                            if (optJSONObject6 != null) {
                                                try {
                                                    arrayList.add(new ye3(optJSONObject6));
                                                } catch (JSONException unused2) {
                                                }
                                            }
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    int optInt3 = jSONObject5.optInt("startIndex", 0);
                                    long optDouble3 = jSONObject5.has("startTime") ? (long) (jSONObject5.optDouble("startTime", -1L) * d5) : -1L;
                                    i15 = optInt3;
                                    int i30 = intValue;
                                    optBoolean = jSONObject5.optBoolean("shuffle");
                                    arrayList2 = arrayList;
                                    j42 = optDouble3;
                                    str3 = str2;
                                    i16 = i30;
                                    str4 = str;
                                }
                                xe3 xe3Var = new xe3();
                                xe3Var.a = str4;
                                xe3Var.b = str3;
                                xe3Var.c = i14;
                                xe3Var.d = a;
                                xe3Var.e = we3Var;
                                xe3Var.f = i16;
                                xe3Var.h = arrayList2;
                                xe3Var.l = i15;
                                xe3Var.n = j42;
                                xe3Var.p = optBoolean;
                                this.H = xe3Var;
                                if (this.I != optBoolean) {
                                    this.I = optBoolean;
                                    i12 = i11 | 8;
                                    if (jSONObject2.has("liveSeekableRange")) {
                                        if (this.G != null) {
                                            i12 |= 2;
                                        }
                                        this.G = null;
                                    } else {
                                        i12 |= 2;
                                        JSONObject optJSONObject7 = jSONObject2.optJSONObject("liveSeekableRange");
                                        Parcelable.Creator<ce3> creator3 = ce3.CREATOR;
                                        if (optJSONObject7 != null && optJSONObject7.has("start") && optJSONObject7.has("end")) {
                                            try {
                                                double d6 = optJSONObject7.getDouble("start");
                                                Pattern pattern4 = ua0.a;
                                                ce3Var = new ce3((long) (d6 * d5), (long) (optJSONObject7.getDouble("end") * d5), optJSONObject7.optBoolean("isMovingWindow"), optJSONObject7.optBoolean("isLiveDone"));
                                            } catch (JSONException unused3) {
                                                y03 y03Var4 = ce3.e;
                                                Log.e(y03Var4.a, y03Var4.d("Ignoring Malformed MediaLiveSeekableRange: ".concat(optJSONObject7.toString()), new Object[0]));
                                            }
                                            this.G = ce3Var;
                                        }
                                        ce3Var = null;
                                        this.G = ce3Var;
                                    }
                                    return i12;
                                }
                            } else {
                                i11 = i8;
                            }
                            i12 = i11;
                            if (jSONObject2.has("liveSeekableRange")) {
                            }
                            return i12;
                        }
                        i9 = i6;
                        cv6Var = null;
                        cv6Var2 = this.F;
                        if (cv6Var2 != null) {
                            this.F = cv6Var;
                            i8 |= 64;
                        } else {
                            this.F = cv6Var;
                            i8 |= 64;
                        }
                        if (jSONObject2.has("breakInfo")) {
                            mediaInfo2.c(jSONObject2.getJSONObject("breakInfo"));
                            i8 |= 2;
                        }
                        if (jSONObject2.has("queueData")) {
                        }
                        i12 = i11;
                        if (jSONObject2.has("liveSeekableRange")) {
                        }
                        return i12;
                    }
                    q6Var = null;
                    q6Var2 = this.E;
                    if (q6Var2 != null) {
                        this.z = (q6Var != null || (q6Var.c == null && q6Var.d == null)) ? 0 : i6;
                        this.E = q6Var;
                        i8 |= 32;
                    } else {
                        this.z = (q6Var != null || (q6Var.c == null && q6Var.d == null)) ? 0 : i6;
                        this.E = q6Var;
                        i8 |= 32;
                    }
                    optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                    y03 y03Var222 = cv6.d;
                    if (optJSONObject2 != null) {
                    }
                    cv6Var = null;
                    cv6Var2 = this.F;
                    if (cv6Var2 != null) {
                    }
                    if (jSONObject2.has("breakInfo")) {
                    }
                    if (jSONObject2.has("queueData")) {
                    }
                    i12 = i11;
                    if (jSONObject2.has("liveSeekableRange")) {
                    }
                    return i12;
                }
            }
            if (jSONObject2.has("repeatMode")) {
                Integer a8 = iv8.a(jSONObject2.getString("repeatMode"));
                int intValue2 = a8 == null ? this.x : a8.intValue();
                if (this.x != intValue2) {
                    this.x = intValue2;
                    i5 = 1;
                    if (jSONObject2.has("items")) {
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("items");
                        int length = jSONArray2.length();
                        SparseArray sparseArray2 = new SparseArray();
                        int i31 = 0;
                        while (true) {
                            i7 = i20;
                            if (i31 >= length) {
                                break;
                            }
                            sparseArray2.put(i31, Integer.valueOf(jSONArray2.getJSONObject(i31).getInt("itemId")));
                            i31++;
                            i20 = i7;
                        }
                        ArrayList arrayList7 = new ArrayList();
                        int i32 = 0;
                        while (i32 < length) {
                            Integer num = (Integer) sparseArray2.get(i32);
                            int i33 = i19;
                            JSONObject jSONObject6 = jSONArray2.getJSONObject(i32);
                            Integer num2 = (Integer) sparseArray.get(num.intValue());
                            ye3 ye3Var = num2 == null ? null : (ye3) arrayList6.get(num2.intValue());
                            if (ye3Var != null) {
                                i5 |= ye3Var.b(jSONObject6) ? 1 : 0;
                                arrayList7.add(ye3Var);
                                if (i32 == ((Integer) sparseArray.get(num.intValue())).intValue()) {
                                    i32++;
                                    i19 = i33;
                                }
                            } else if (num.intValue() != this.c || (mediaInfo = this.a) == null) {
                                arrayList7.add(new ye3(jSONObject6));
                            } else {
                                ye3 g = new zd7(mediaInfo).g();
                                g.b(jSONObject6);
                                arrayList7.add(g);
                            }
                            i5 = i33;
                            i32++;
                            i19 = i33;
                        }
                        i6 = i19;
                        i5 |= (arrayList6.size() != length ? 0 : i6) ^ 1;
                        c(arrayList7);
                    } else {
                        i6 = 1;
                        i7 = 2;
                    }
                    if (i5 != 0) {
                        i2 |= 8;
                    }
                    i8 = i2;
                    optJSONObject = jSONObject2.optJSONObject("breakStatus");
                    Parcelable.Creator<q6> creator22 = q6.CREATOR;
                    long j422 = -1;
                    if (optJSONObject != null) {
                    }
                    q6Var = null;
                    q6Var2 = this.E;
                    if (q6Var2 != null) {
                    }
                    optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                    y03 y03Var2222 = cv6.d;
                    if (optJSONObject2 != null) {
                    }
                    cv6Var = null;
                    cv6Var2 = this.F;
                    if (cv6Var2 != null) {
                    }
                    if (jSONObject2.has("breakInfo")) {
                    }
                    if (jSONObject2.has("queueData")) {
                    }
                    i12 = i11;
                    if (jSONObject2.has("liveSeekableRange")) {
                    }
                    return i12;
                }
            }
            i5 = 0;
            if (jSONObject2.has("items")) {
            }
            if (i5 != 0) {
            }
            i8 = i2;
            optJSONObject = jSONObject2.optJSONObject("breakStatus");
            Parcelable.Creator<q6> creator222 = q6.CREATOR;
            long j4222 = -1;
            if (optJSONObject != null) {
            }
            q6Var = null;
            q6Var2 = this.E;
            if (q6Var2 != null) {
            }
            optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
            y03 y03Var22222 = cv6.d;
            if (optJSONObject2 != null) {
            }
            cv6Var = null;
            cv6Var2 = this.F;
            if (cv6Var2 != null) {
            }
            if (jSONObject2.has("breakInfo")) {
            }
            if (jSONObject2.has("queueData")) {
            }
            i12 = i11;
            if (jSONObject2.has("liveSeekableRange")) {
            }
            return i12;
        }
        jSONObject2 = jSONObject;
        j = jSONObject2.getLong("mediaSessionId");
        int i192 = 1;
        if (j == this.b) {
        }
        int i202 = 2;
        if (jSONObject2.has("playerState")) {
        }
        if (jSONObject2.has("playbackRate")) {
        }
        if (jSONObject2.has("currentTime")) {
        }
        if (jSONObject2.has("supportedMediaCommands")) {
        }
        if (jSONObject2.has("volume")) {
        }
        d = 1000.0d;
        if (!jSONObject2.has("activeTrackIds")) {
        }
        Pattern pattern22 = ua0.a;
        if (jSONArray != null) {
        }
        long[] jArr22 = this.r;
        if (jArr == null) {
        }
        if (jSONObject2.has("customData")) {
        }
        if (jSONObject2.has("media")) {
        }
        if (jSONObject2.has("currentItemId")) {
            this.c = i18;
            i2 |= 2;
        }
        optInt = jSONObject2.optInt("preloadedItemId", 0);
        if (this.t != optInt) {
        }
        optInt2 = jSONObject2.optInt("loadingItemId", 0);
        i3 = this.s;
        if (i3 == optInt2) {
        }
        MediaInfo mediaInfo52 = this.a;
        if (mediaInfo52 != null) {
        }
        i4 = this.e;
        int i262 = this.f;
        SparseArray sparseArray3 = this.J;
        ArrayList arrayList62 = this.y;
        double d52 = d;
        if (i4 == 1) {
        }
        if (jSONObject2.has("repeatMode")) {
        }
        i5 = 0;
        if (jSONObject2.has("items")) {
        }
        if (i5 != 0) {
        }
        i8 = i2;
        optJSONObject = jSONObject2.optJSONObject("breakStatus");
        Parcelable.Creator<q6> creator2222 = q6.CREATOR;
        long j42222 = -1;
        if (optJSONObject != null) {
        }
        q6Var = null;
        q6Var2 = this.E;
        if (q6Var2 != null) {
        }
        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
        y03 y03Var222222 = cv6.d;
        if (optJSONObject2 != null) {
        }
        cv6Var = null;
        cv6Var2 = this.F;
        if (cv6Var2 != null) {
        }
        if (jSONObject2.has("breakInfo")) {
        }
        if (jSONObject2.has("queueData")) {
        }
        i12 = i11;
        if (jSONObject2.has("liveSeekableRange")) {
        }
        return i12;
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.y;
        arrayList2.clear();
        SparseArray sparseArray = this.J;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ye3 ye3Var = (ye3) arrayList.get(i);
            arrayList2.add(ye3Var);
            sparseArray.put(ye3Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof jl3) {
                jl3 jl3Var = (jl3) obj;
                if ((this.w == null) != (jl3Var.w == null) || this.b != jl3Var.b || this.c != jl3Var.c || this.d != jl3Var.d || this.e != jl3Var.e || this.f != jl3Var.f || this.h != jl3Var.h || this.n != jl3Var.n || this.p != jl3Var.p || this.s != jl3Var.s || this.t != jl3Var.t || this.x != jl3Var.x || !Arrays.equals(this.r, jl3Var.r) || !ua0.d(Long.valueOf(this.l), Long.valueOf(jl3Var.l)) || !ua0.d(this.y, jl3Var.y) || !ua0.d(this.a, jl3Var.a) || (((jSONObject = this.w) != null && (jSONObject2 = jl3Var.w) != null && !zp2.a(jSONObject, jSONObject2)) || this.z != jl3Var.z || !ua0.d(this.E, jl3Var.E) || !ua0.d(this.F, jl3Var.F) || !ua0.d(this.G, jl3Var.G) || !rx8.a(this.H, jl3Var.H) || this.I != jl3Var.I)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.l), Double.valueOf(this.n), Boolean.valueOf(this.p), Integer.valueOf(Arrays.hashCode(this.r)), Integer.valueOf(this.s), Integer.valueOf(this.t), String.valueOf(this.w), Integer.valueOf(this.x), this.y, Boolean.valueOf(this.z), this.E, this.F, this.G, this.H});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.w;
        this.v = jSONObject == null ? null : jSONObject.toString();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        long j = this.b;
        d09.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        d09.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        d09.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.l;
        d09.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.n;
        d09.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.j(parcel, 12, this.r);
        int i5 = this.s;
        d09.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.t;
        d09.q(parcel, 14, 4);
        parcel.writeInt(i6);
        d09.l(parcel, 15, this.v);
        int i7 = this.x;
        d09.q(parcel, 16, 4);
        parcel.writeInt(i7);
        d09.p(parcel, 17, this.y);
        boolean z2 = this.z;
        d09.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        d09.k(parcel, 19, this.E, i);
        d09.k(parcel, 20, this.F, i);
        d09.k(parcel, 21, this.G, i);
        d09.k(parcel, 22, this.H, i);
        d09.s(parcel, r);
    }
}

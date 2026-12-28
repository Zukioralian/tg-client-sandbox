package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;

public final class zf2 implements xr4 {
    public final wf2 a;
    public final sf2 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern h = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern l = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern n = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern p = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    public static final Pattern r = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern s = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern t = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern v = Pattern.compile("MIME=\"(.+?)\"");
    public static final Pattern w = Pattern.compile("CACHED=\"(.+?)\"");
    public static final Pattern x = Pattern.compile("DOCID=\"(.+?)\"");
    public static final Pattern y = Pattern.compile("DOCFILENAME=\"(.+?)\"");
    public static final Pattern z = Pattern.compile("ACCOUNT=\"(.+?)\"");
    public static final Pattern E = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern F = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern G = Pattern.compile("SCORE=([\\d\\.]+)\\b");
    public static final Pattern H = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");
    public static final Pattern I = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");
    public static final Pattern J = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");
    public static final Pattern K = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");
    public static final Pattern L = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern M = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern N = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern O = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern R = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern S = a("CAN-SKIP-DATERANGES");
    public static final Pattern T = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern U = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern V = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern W = a("CAN-BLOCK-RELOAD");
    public static final Pattern X = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern Y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern Z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern a0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern b0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern c0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern e0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern f0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern g0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern h0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern i0 = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern j0 = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern k0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern l0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern m0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern n0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern o0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern p0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern q0 = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");
    public static final Pattern r0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern s0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern t0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern u0 = a("AUTOSELECT");
    public static final Pattern v0 = a("DEFAULT");
    public static final Pattern w0 = a("FORCED");
    public static final Pattern x0 = a("INDEPENDENT");
    public static final Pattern y0 = a("GAP");
    public static final Pattern z0 = a("PRECISE");
    public static final Pattern A0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern B0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern C0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern D0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern E0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern F0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern G0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern H0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern I0 = a("END-ON-NEXT");
    public static final Pattern J0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern K0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern L0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern M0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern N0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern O0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern P0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern Q0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern R0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern S0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern T0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern U0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern V0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern W0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public zf2(wf2 wf2Var, sf2 sf2Var) {
        this.a = wf2Var;
        this.b = sf2Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static bl1 b(String str, al1[] al1VarArr) {
        al1[] al1VarArr2 = new al1[al1VarArr.length];
        for (int i = 0; i < al1VarArr.length; i++) {
            al1 al1Var = al1VarArr[i];
            al1VarArr2[i] = new al1(al1Var.b, al1Var.c, al1Var.d, null);
        }
        return new bl1(str, true, al1VarArr2);
    }

    public static al1 c(String str, String str2, HashMap hashMap, s32 s32Var) {
        String k = k(str, j0, "1", hashMap, s32Var);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = k0;
        if (equals) {
            String l2 = l(str, pattern, hashMap, s32Var);
            return new al1(u60.e, null, "video/mp4", Base64.decode(l2.substring(l2.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = u60.e;
            String str3 = et6.a;
            return new al1(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(k)) {
            return null;
        }
        String l3 = l(str, pattern, hashMap, s32Var);
        byte[] decode = Base64.decode(l3.substring(l3.indexOf(44)), 0);
        UUID uuid2 = u60.f;
        return new al1(uuid2, null, "video/mp4", lz8.a(uuid2, null, decode));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0a14, code lost:

        if (r5.equals(r13) == false) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x09fa, code lost:

        if (r13.equals("POINT") == false) goto L349;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0ba8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x1196  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x1199 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sf2 d(wf2 wf2Var, sf2 sf2Var, di diVar, Uri uri, s32 s32Var) throws IOException {
        HashMap hashMap;
        Iterator it;
        mf2 mf2Var;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        int i;
        String str2;
        int i2;
        long j;
        int i3;
        nf2 nf2Var;
        String str3;
        long j2;
        String str4;
        HashMap hashMap2;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList2;
        String str5;
        TreeMap treeMap;
        ArrayList arrayList3;
        String str6;
        bl1 bl1Var;
        bl1 bl1Var2;
        String str7;
        int i4;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long j3;
        String str9;
        int i5;
        bl1 bl1Var3;
        String k;
        String str10;
        String str11;
        Matcher a;
        String str12;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        char c2;
        ArrayList arrayList10;
        Matcher matcher;
        boolean z2;
        ArrayList arrayList11;
        kf2 kf2Var;
        int i6;
        char c3;
        String str13;
        long j4;
        bl1 bl1Var4;
        bl1 bl1Var5;
        wf2 wf2Var2 = wf2Var;
        sf2 sf2Var2 = sf2Var;
        String uri2 = uri.toString();
        boolean z3 = wf2Var2.c;
        pf2 pf2Var = sf2Var2 != null ? sf2Var2.x : null;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        rf2 rf2Var = new rf2(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, false);
        TreeMap treeMap2 = new TreeMap();
        String str14 = "";
        int i7 = 0;
        String str15 = "";
        pf2 pf2Var2 = pf2Var;
        long j5 = -1;
        boolean z4 = z3;
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        long j8 = -9223372036854775807L;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z8 = false;
        int i12 = 1;
        bl1 bl1Var6 = null;
        bl1 bl1Var7 = null;
        String str16 = null;
        String str17 = null;
        nf2 nf2Var2 = null;
        String str18 = null;
        while (true) {
            int i13 = i8;
            String str19 = "POINT";
            rf2 rf2Var2 = rf2Var;
            if (!diVar.I()) {
                ArrayList arrayList16 = arrayList12;
                ArrayList arrayList17 = arrayList13;
                ArrayList arrayList18 = arrayList14;
                ArrayList arrayList19 = arrayList15;
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                nf2 nf2Var3 = nf2Var2;
                HashMap hashMap5 = new HashMap();
                int i14 = i7;
                while (i14 < arrayList18.size()) {
                    ArrayList arrayList20 = arrayList18;
                    of2 of2Var = (of2) arrayList20.get(i14);
                    long j17 = of2Var.b;
                    if (j17 == -1) {
                        j17 = (j9 + arrayList16.size()) - (arrayList17.isEmpty() ? 1L : 0L);
                    }
                    int i15 = of2Var.c;
                    if (i15 == -1 && j6 != -9223372036854775807L) {
                        i15 = (arrayList17.isEmpty() ? ((pf2) is8.b(arrayList16)).t : arrayList17).size() - 1;
                    }
                    Uri uri3 = of2Var.a;
                    hashMap5.put(uri3, new of2(uri3, j17, i15));
                    i14++;
                    arrayList18 = arrayList20;
                }
                if (nf2Var3 != null) {
                    arrayList17.add(nf2Var3);
                }
                ArrayList arrayList21 = new ArrayList();
                Iterator it2 = linkedHashMap4.values().iterator();
                while (it2.hasNext()) {
                    lf2 lf2Var = (lf2) it2.next();
                    Uri uri4 = lf2Var.d;
                    Uri uri5 = lf2Var.c;
                    if (uri4 != null ? uri5 == null : uri5 != null) {
                        long j18 = lf2Var.e;
                        if (j18 != -9223372036854775807L) {
                            String str20 = lf2Var.a;
                            long j19 = lf2Var.f;
                            hashMap = hashMap5;
                            it = it2;
                            long j20 = lf2Var.g;
                            long j21 = lf2Var.h;
                            ArrayList arrayList22 = lf2Var.i;
                            boolean z9 = lf2Var.j;
                            long j22 = lf2Var.k;
                            long j23 = lf2Var.l;
                            ArrayList arrayList23 = lf2Var.m;
                            ArrayList arrayList24 = lf2Var.n;
                            ArrayList arrayList25 = new ArrayList(lf2Var.b.values());
                            Boolean bool = lf2Var.o;
                            boolean z10 = bool == null || bool.booleanValue();
                            String str21 = lf2Var.p;
                            String str22 = str21 != null ? str21 : "POINT";
                            String str23 = lf2Var.q;
                            mf2Var = new mf2(str20, uri5, uri4, j18, j19, j20, j21, arrayList22, z9, j22, j23, arrayList23, arrayList24, arrayList25, z10, str22, str23 != null ? str23 : "HIGHLIGHT", lf2Var.r, lf2Var.s, lf2Var.t);
                            if (mf2Var == null) {
                                arrayList21.add(mf2Var);
                            }
                            it2 = it;
                            hashMap5 = hashMap;
                        }
                    }
                    hashMap = hashMap5;
                    it = it2;
                    mf2Var = null;
                    if (mf2Var == null) {
                    }
                    it2 = it;
                    hashMap5 = hashMap;
                }
                HashMap hashMap6 = hashMap5;
                if (j11 == 0 && sf2Var != null && sf2Var.p) {
                    j11 = sf2Var.h;
                }
                return new sf2(i11, uri.toString(), arrayList19, j7, z6, j11, z5, i9, j9, i12, j8, j6, z4, z7, j11 != 0, bl1Var6, arrayList16, arrayList17, rf2Var2, hashMap6, arrayList21, pf2Var2);
            }
            String P2 = diVar.P();
            HashMap hashMap7 = hashMap4;
            if (P2.startsWith("#EXT")) {
                arrayList15.add(P2);
            }
            if (P2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String l2 = l(P2, Q, hashMap3, s32Var);
                if ("VOD".equals(l2)) {
                    i11 = 1;
                } else if ("EVENT".equals(l2)) {
                    i11 = 2;
                }
                i8 = i13;
                rf2Var = rf2Var2;
            } else if (P2.equals("#EXT-X-I-FRAMES-ONLY")) {
                i8 = i13;
                rf2Var = rf2Var2;
                hashMap4 = hashMap7;
                z8 = true;
            } else {
                if (P2.startsWith("#EXT-X-START")) {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    long parseDouble = (long) (Double.parseDouble(l(P2, c0, Collections.EMPTY_MAP, s32Var)) * 1000000.0d);
                    z6 = f(P2, z0, s32Var);
                    j7 = parseDouble;
                } else {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    if (P2.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double g = g(P2, R, -9.223372036854776E18d, s32Var);
                        long j24 = g == -9.223372036854776E18d ? -9223372036854775807L : (long) (g * 1000000.0d);
                        boolean f2 = f(P2, S, s32Var);
                        double g2 = g(P2, U, -9.223372036854776E18d, s32Var);
                        long j25 = g2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g2 * 1000000.0d);
                        double g3 = g(P2, V, -9.223372036854776E18d, s32Var);
                        arrayList15 = arrayList;
                        i8 = i13;
                        hashMap4 = hashMap7;
                        linkedHashMap3 = linkedHashMap;
                        rf2Var = new rf2(j24, j25, g3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g3 * 1000000.0d), f2, f(P2, W, s32Var));
                    } else if (P2.startsWith("#EXT-X-PART-INF")) {
                        j6 = (long) (Double.parseDouble(l(P2, O, Collections.EMPTY_MAP, s32Var)) * 1000000.0d);
                    } else {
                        boolean startsWith = P2.startsWith("#EXT-X-MAP");
                        Pattern pattern = e0;
                        Pattern pattern2 = k0;
                        if (startsWith) {
                            String l3 = l(P2, pattern2, hashMap3, s32Var);
                            String k2 = k(P2, pattern, null, hashMap3, s32Var);
                            if (k2 != null) {
                                String str24 = et6.a;
                                String[] split = k2.split("@", -1);
                                j5 = Long.parseLong(split[i7]);
                                if (split.length > 1) {
                                    j13 = Long.parseLong(split[1]);
                                }
                            }
                            long j26 = j5;
                            long j27 = j26 == -1 ? 0L : j13;
                            if (str16 != null && str17 == null) {
                                throw wr4.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            pf2 pf2Var3 = new pf2(l3, j27, j26, str16, str17);
                            String str25 = str17;
                            if (j26 != -1) {
                                j27 += j26;
                            }
                            j13 = j27;
                            pf2Var2 = pf2Var3;
                            i8 = i13;
                            j5 = -1;
                            rf2Var = rf2Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str25;
                        } else {
                            String str26 = str17;
                            ArrayList arrayList26 = arrayList13;
                            ArrayList arrayList27 = arrayList14;
                            if (P2.startsWith("#EXT-X-TARGETDURATION")) {
                                j8 = Integer.parseInt(l(P2, L, Collections.EMPTY_MAP, s32Var)) * 1000000;
                            } else if (P2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j12 = Long.parseLong(l(P2, X, Collections.EMPTY_MAP, s32Var));
                                i8 = i13;
                                j9 = j12;
                                rf2Var = rf2Var2;
                                hashMap4 = hashMap7;
                                linkedHashMap3 = linkedHashMap;
                                arrayList15 = arrayList;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                arrayList13 = arrayList26;
                            } else if (P2.startsWith("#EXT-X-VERSION")) {
                                i12 = Integer.parseInt(l(P2, P, Collections.EMPTY_MAP, s32Var));
                            } else {
                                if (P2.startsWith("#EXT-X-DEFINE")) {
                                    String k3 = k(P2, p0, null, hashMap3, s32Var);
                                    String k4 = k(P2, q0, null, hashMap3, s32Var);
                                    if (k3 != null) {
                                        n(hashMap3, k3);
                                        hashMap3.put(k3, l(P2, A0, hashMap3, s32Var));
                                    } else if (k4 != null) {
                                        n(hashMap3, k4);
                                        String queryParameter = uri.getQueryParameter(k4);
                                        if (queryParameter == null) {
                                            throw wr4.b("QUERYPARAM \"" + k4 + "\" not found in playlist URI", null);
                                        }
                                        hashMap3.put(k4, queryParameter);
                                    } else {
                                        String l4 = l(P2, B0, hashMap3, s32Var);
                                        n(hashMap3, l4);
                                        String str27 = (String) wf2Var2.l.get(l4);
                                        if (str27 != null) {
                                            hashMap3.put(l4, str27);
                                        }
                                    }
                                    str = str16;
                                    i = i13;
                                    str2 = str14;
                                    i2 = i7;
                                    j = j5;
                                    i3 = i10;
                                    nf2Var = nf2Var2;
                                    str3 = str18;
                                    j2 = j15;
                                    str4 = str15;
                                    hashMap2 = hashMap7;
                                    linkedHashMap2 = linkedHashMap;
                                    arrayList2 = arrayList26;
                                    str5 = uri2;
                                    treeMap = treeMap2;
                                } else if (P2.startsWith("#EXTINF")) {
                                    j15 = new BigDecimal(l(P2, Y, Collections.EMPTY_MAP, s32Var)).multiply(new BigDecimal(1000000L)).longValue();
                                    str15 = k(P2, Z, str14, hashMap3, s32Var);
                                } else if (P2.startsWith("#EXT-X-SKIP")) {
                                    int parseInt = Integer.parseInt(l(P2, T, Collections.EMPTY_MAP, s32Var));
                                    wy8.p(sf2Var2 != null && arrayList12.isEmpty());
                                    String str28 = et6.a;
                                    long j28 = sf2Var2.k;
                                    sj2 sj2Var = sf2Var2.r;
                                    int i16 = (int) (j9 - j28);
                                    int i17 = parseInt + i16;
                                    if (i16 >= 0 && i17 <= sj2Var.size()) {
                                        long j29 = j14;
                                        str17 = str26;
                                        while (i16 < i17) {
                                            pf2 pf2Var4 = (pf2) sj2Var.get(i16);
                                            if (j9 != sf2Var2.k) {
                                                int i18 = (sf2Var2.j - i9) + pf2Var4.d;
                                                sj2 sj2Var2 = pf2Var4.t;
                                                ArrayList arrayList28 = new ArrayList();
                                                int i19 = i7;
                                                long j30 = j29;
                                                while (i19 < sj2Var2.size()) {
                                                    nf2 nf2Var4 = (nf2) sj2Var2.get(i19);
                                                    arrayList28.add(new nf2(nf2Var4.a, nf2Var4.b, nf2Var4.c, i18, j30, nf2Var4.f, nf2Var4.h, nf2Var4.l, nf2Var4.n, nf2Var4.p, nf2Var4.r, nf2Var4.s, nf2Var4.t));
                                                    j30 += nf2Var4.c;
                                                    i19++;
                                                    str14 = str14;
                                                }
                                                str6 = str14;
                                                pf2Var4 = new pf2(pf2Var4.a, pf2Var4.b, pf2Var4.s, pf2Var4.c, i18, j29, pf2Var4.f, pf2Var4.h, pf2Var4.l, pf2Var4.n, pf2Var4.p, pf2Var4.r, arrayList28);
                                            } else {
                                                str6 = str14;
                                            }
                                            arrayList12.add(pf2Var4);
                                            long j31 = pf2Var4.c;
                                            String str29 = pf2Var4.l;
                                            j29 += j31;
                                            long j32 = pf2Var4.p;
                                            if (j32 != -1) {
                                                j13 = pf2Var4.n + j32;
                                            }
                                            int i20 = pf2Var4.d;
                                            pf2 pf2Var5 = pf2Var4.b;
                                            bl1 bl1Var8 = pf2Var4.f;
                                            String str30 = pf2Var4.h;
                                            if (str29 == null || !str29.equals(Long.toHexString(j12))) {
                                                str17 = str29;
                                            }
                                            j12++;
                                            i16++;
                                            i13 = i20;
                                            pf2Var2 = pf2Var5;
                                            str16 = str30;
                                            bl1Var7 = bl1Var8;
                                            j10 = j29;
                                            str14 = str6;
                                        }
                                        wf2Var2 = wf2Var;
                                        i8 = i13;
                                        rf2Var = rf2Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        arrayList14 = arrayList27;
                                        arrayList13 = arrayList26;
                                        j14 = j29;
                                    }
                                } else {
                                    str2 = str14;
                                    if (P2.startsWith("#EXT-X-KEY")) {
                                        String l5 = l(P2, h0, hashMap3, s32Var);
                                        String k5 = k(P2, i0, "identity", hashMap3, s32Var);
                                        if ("NONE".equals(l5)) {
                                            treeMap2.clear();
                                            bl1Var7 = null;
                                            str16 = null;
                                            str17 = null;
                                        } else {
                                            String k6 = k(P2, l0, null, hashMap3, s32Var);
                                            if (!"identity".equals(k5)) {
                                                String str31 = str18;
                                                if (str31 == null) {
                                                    str18 = ("SAMPLE-AES-CENC".equals(l5) || "SAMPLE-AES-CTR".equals(l5)) ? "cenc" : "cbcs";
                                                } else {
                                                    str18 = str31;
                                                }
                                                al1 c4 = c(P2, k5, hashMap3, s32Var);
                                                if (c4 != null) {
                                                    treeMap2.put(k5, c4);
                                                    str17 = k6;
                                                    bl1Var7 = null;
                                                    str16 = null;
                                                }
                                            } else if ("AES-128".equals(l5)) {
                                                str16 = l(P2, pattern2, hashMap3, s32Var);
                                                str17 = k6;
                                            }
                                            str17 = k6;
                                            str16 = null;
                                        }
                                        wf2Var2 = wf2Var;
                                        i8 = i13;
                                        rf2Var = rf2Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                    } else {
                                        String str32 = str18;
                                        if (P2.startsWith("#EXT-X-BYTERANGE")) {
                                            String l6 = l(P2, d0, hashMap3, s32Var);
                                            String str33 = et6.a;
                                            String[] split2 = l6.split("@", -1);
                                            j5 = Long.parseLong(split2[i7]);
                                            if (split2.length > 1) {
                                                j13 = Long.parseLong(split2[1]);
                                            }
                                        } else if (P2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i9 = Integer.parseInt(P2.substring(P2.indexOf(58) + 1));
                                            wf2Var2 = wf2Var;
                                            str18 = str32;
                                            i8 = i13;
                                            rf2Var = rf2Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                            arrayList14 = arrayList27;
                                            arrayList13 = arrayList26;
                                            str14 = str2;
                                            z5 = true;
                                        } else if (P2.equals("#EXT-X-DISCONTINUITY")) {
                                            i8 = i13 + 1;
                                            wf2Var2 = wf2Var;
                                            str18 = str32;
                                            rf2Var = rf2Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                        } else {
                                            if (P2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j11 == 0) {
                                                    j11 = et6.T(et6.W(P2.substring(P2.indexOf(58) + 1))) - j14;
                                                }
                                            } else if (P2.equals("#EXT-X-GAP")) {
                                                wf2Var2 = wf2Var;
                                                str18 = str32;
                                                i8 = i13;
                                                rf2Var = rf2Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                i10 = 1;
                                            } else if (P2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                wf2Var2 = wf2Var;
                                                str18 = str32;
                                                i8 = i13;
                                                rf2Var = rf2Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z4 = true;
                                            } else if (P2.equals("#EXT-X-ENDLIST")) {
                                                wf2Var2 = wf2Var;
                                                str18 = str32;
                                                i8 = i13;
                                                rf2Var = rf2Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z7 = true;
                                            } else if (P2.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                arrayList27.add(new of2(Uri.parse(k39.c(uri2, l(P2, pattern2, hashMap3, s32Var))), i(P2, a0, s32Var), h(P2, b0, s32Var)));
                                            } else if (P2.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                nf2 nf2Var5 = nf2Var2;
                                                if (nf2Var5 == null && "PART".equals(l(P2, n0, hashMap3, s32Var))) {
                                                    bl1 bl1Var9 = bl1Var7;
                                                    String l7 = l(P2, pattern2, hashMap3, s32Var);
                                                    long i21 = i(P2, f0, s32Var);
                                                    long i22 = i(P2, g0, s32Var);
                                                    String hexString = str16 == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                    if (bl1Var9 != null || treeMap2.isEmpty()) {
                                                        bl1Var = bl1Var9;
                                                    } else {
                                                        al1[] al1VarArr = (al1[]) treeMap2.values().toArray(new al1[i7]);
                                                        bl1 bl1Var10 = new bl1(str32, true, al1VarArr);
                                                        if (bl1Var6 == null) {
                                                            bl1Var2 = b(str32, al1VarArr);
                                                            bl1Var = bl1Var10;
                                                            if (i21 == -1 && i22 == -1) {
                                                                str7 = str16;
                                                                i4 = i13;
                                                                nf2Var2 = nf2Var5;
                                                            } else {
                                                                if (i21 == -1) {
                                                                    i21 = 0;
                                                                }
                                                                long j33 = j10;
                                                                nf2 nf2Var6 = new nf2(l7, pf2Var2, 0L, i13, j33, bl1Var, str16, hexString, i21, i22, false, false, true);
                                                                j10 = j33;
                                                                str7 = str16;
                                                                i4 = i13;
                                                                nf2Var2 = nf2Var6;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            bl1Var6 = bl1Var2;
                                                            bl1Var7 = bl1Var;
                                                            i8 = i4;
                                                            str16 = str7;
                                                            rf2Var = rf2Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            arrayList13 = arrayList26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            wf2Var2 = wf2Var;
                                                        } else {
                                                            bl1Var = bl1Var10;
                                                        }
                                                    }
                                                    bl1Var2 = bl1Var6;
                                                    if (i21 == -1) {
                                                    }
                                                    if (i21 == -1) {
                                                    }
                                                    long j332 = j10;
                                                    nf2 nf2Var62 = new nf2(l7, pf2Var2, 0L, i13, j332, bl1Var, str16, hexString, i21, i22, false, false, true);
                                                    j10 = j332;
                                                    str7 = str16;
                                                    i4 = i13;
                                                    nf2Var2 = nf2Var62;
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    bl1Var6 = bl1Var2;
                                                    bl1Var7 = bl1Var;
                                                    i8 = i4;
                                                    str16 = str7;
                                                    rf2Var = rf2Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    arrayList13 = arrayList26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    wf2Var2 = wf2Var;
                                                } else {
                                                    str = str16;
                                                    i = i13;
                                                    arrayList27 = arrayList27;
                                                    str5 = uri2;
                                                    nf2Var = nf2Var5;
                                                    str3 = str32;
                                                    treeMap = treeMap2;
                                                    i2 = i7;
                                                    j = j5;
                                                    i3 = i10;
                                                    j2 = j15;
                                                    str4 = str15;
                                                    hashMap2 = hashMap7;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList2 = arrayList26;
                                                }
                                            } else {
                                                str = str16;
                                                i = i13;
                                                bl1 bl1Var11 = bl1Var7;
                                                nf2 nf2Var7 = nf2Var2;
                                                if (P2.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                    String l8 = l(P2, pattern2, hashMap3, s32Var);
                                                    long parseDouble2 = (long) (Double.parseDouble(l(P2, M, Collections.EMPTY_MAP, s32Var)) * 1000000.0d);
                                                    boolean f3 = f(P2, x0, s32Var) | (z4 && arrayList26.isEmpty());
                                                    boolean f4 = f(P2, y0, s32Var);
                                                    String k7 = k(P2, pattern, null, hashMap3, s32Var);
                                                    if (k7 != null) {
                                                        String str34 = et6.a;
                                                        String[] split3 = k7.split("@", -1);
                                                        j4 = Long.parseLong(split3[0]);
                                                        str13 = uri2;
                                                        if (split3.length > 1) {
                                                            j16 = Long.parseLong(split3[1]);
                                                        }
                                                    } else {
                                                        str13 = uri2;
                                                        j4 = -1;
                                                    }
                                                    if (j4 == -1) {
                                                        j16 = 0;
                                                    }
                                                    if (bl1Var11 != null || treeMap2.isEmpty()) {
                                                        bl1Var4 = bl1Var11;
                                                    } else {
                                                        al1[] al1VarArr2 = (al1[]) treeMap2.values().toArray(new al1[0]);
                                                        bl1 bl1Var12 = new bl1(str32, true, al1VarArr2);
                                                        if (bl1Var6 == null) {
                                                            bl1Var5 = b(str32, al1VarArr2);
                                                            bl1Var4 = bl1Var12;
                                                            long j34 = j10;
                                                            arrayList26.add(new nf2(l8, pf2Var2, parseDouble2, i, j34, bl1Var4, str, hexString2, j16, j4, f4, f3, false));
                                                            j10 = j34 + parseDouble2;
                                                            if (j4 != -1) {
                                                                j16 += j4;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            bl1Var6 = bl1Var5;
                                                            arrayList13 = arrayList26;
                                                            bl1Var7 = bl1Var4;
                                                            i8 = i;
                                                            str16 = str;
                                                            uri2 = str13;
                                                            rf2Var = rf2Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            wf2Var2 = wf2Var;
                                                            nf2Var2 = nf2Var7;
                                                        } else {
                                                            bl1Var4 = bl1Var12;
                                                        }
                                                    }
                                                    bl1Var5 = bl1Var6;
                                                    long j342 = j10;
                                                    arrayList26.add(new nf2(l8, pf2Var2, parseDouble2, i, j342, bl1Var4, str, hexString2, j16, j4, f4, f3, false));
                                                    j10 = j342 + parseDouble2;
                                                    if (j4 != -1) {
                                                    }
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    bl1Var6 = bl1Var5;
                                                    arrayList13 = arrayList26;
                                                    bl1Var7 = bl1Var4;
                                                    i8 = i;
                                                    str16 = str;
                                                    uri2 = str13;
                                                    rf2Var = rf2Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    wf2Var2 = wf2Var;
                                                    nf2Var2 = nf2Var7;
                                                } else {
                                                    str5 = uri2;
                                                    if (P2.startsWith("#EXT-X-DATERANGE")) {
                                                        if (k(P2, D0, str2, hashMap3, s32Var).equals("com.apple.hls.interstitial")) {
                                                            String l9 = l(P2, C0, hashMap3, s32Var);
                                                            String k8 = k(P2, J0, null, hashMap3, s32Var);
                                                            Uri parse = k8 != null ? Uri.parse(k8) : null;
                                                            arrayList4 = arrayList26;
                                                            String k9 = k(P2, K0, null, hashMap3, s32Var);
                                                            Uri parse2 = k9 != null ? Uri.parse(k9) : null;
                                                            bl1Var7 = bl1Var11;
                                                            String k10 = k(P2, E0, null, hashMap3, s32Var);
                                                            long T2 = k10 != null ? et6.T(et6.W(k10)) : -9223372036854775807L;
                                                            String k11 = k(P2, G0, null, hashMap3, s32Var);
                                                            long T3 = k11 != null ? et6.T(et6.W(k11)) : -9223372036854775807L;
                                                            ArrayList arrayList29 = new ArrayList();
                                                            str2 = str2;
                                                            String k12 = k(P2, F0, null, hashMap3, s32Var);
                                                            if (k12 != null) {
                                                                String str35 = et6.a;
                                                                treeMap = treeMap2;
                                                                String[] split4 = k12.split(",", -1);
                                                                int length = split4.length;
                                                                int i23 = 0;
                                                                while (i23 < length) {
                                                                    int i24 = i23;
                                                                    String trim = split4[i23].trim();
                                                                    trim.getClass();
                                                                    switch (trim.hashCode()) {
                                                                        case 79491:
                                                                            i6 = length;
                                                                            if (trim.equals("PRE")) {
                                                                                c3 = 0;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2430593:
                                                                            i6 = length;
                                                                            if (trim.equals("ONCE")) {
                                                                                c3 = 1;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2461856:
                                                                            i6 = length;
                                                                            if (trim.equals("POST")) {
                                                                                c3 = 2;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        default:
                                                                            i6 = length;
                                                                            c3 = 65535;
                                                                            break;
                                                                    }
                                                                    switch (c3) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                            arrayList29.add(trim);
                                                                            break;
                                                                    }
                                                                    i23 = i24 + 1;
                                                                    length = i6;
                                                                }
                                                            } else {
                                                                treeMap = treeMap2;
                                                            }
                                                            arrayList27 = arrayList27;
                                                            double g4 = g(P2, N, -1.0d, s32Var);
                                                            long j35 = g4 >= 0.0d ? (long) (g4 * 1000000.0d) : -9223372036854775807L;
                                                            nf2 nf2Var8 = nf2Var7;
                                                            double g5 = g(P2, H0, -1.0d, s32Var);
                                                            long j36 = g5 >= 0.0d ? (long) (g5 * 1000000.0d) : -9223372036854775807L;
                                                            boolean f5 = f(P2, I0, s32Var);
                                                            double g6 = g(P2, L0, Double.MIN_VALUE, s32Var);
                                                            long j37 = g6 != Double.MIN_VALUE ? (long) (g6 * 1000000.0d) : -9223372036854775807L;
                                                            double g7 = g(P2, M0, -1.0d, s32Var);
                                                            long j38 = g7 >= 0.0d ? (long) (g7 * 1000000.0d) : -9223372036854775807L;
                                                            ArrayList arrayList30 = new ArrayList();
                                                            String k13 = k(P2, N0, null, hashMap3, s32Var);
                                                            if (k13 != null) {
                                                                String str36 = et6.a;
                                                                String[] split5 = k13.split(",", -1);
                                                                int length2 = split5.length;
                                                                str8 = str32;
                                                                int i25 = 0;
                                                                while (i25 < length2) {
                                                                    int i26 = i25;
                                                                    String trim2 = split5[i25].trim();
                                                                    trim2.getClass();
                                                                    String[] strArr = split5;
                                                                    if (trim2.equals("IN") || trim2.equals("OUT")) {
                                                                        arrayList30.add(trim2);
                                                                    }
                                                                    i25 = i26 + 1;
                                                                    split5 = strArr;
                                                                }
                                                            } else {
                                                                str8 = str32;
                                                            }
                                                            ArrayList arrayList31 = new ArrayList();
                                                            String k14 = k(P2, O0, null, hashMap3, s32Var);
                                                            if (k14 != null) {
                                                                String str37 = et6.a;
                                                                String[] split6 = k14.split(",", -1);
                                                                int length3 = split6.length;
                                                                int i27 = 0;
                                                                while (i27 < length3) {
                                                                    String[] strArr2 = split6;
                                                                    String trim3 = split6[i27].trim();
                                                                    trim3.getClass();
                                                                    int i28 = length3;
                                                                    if (trim3.equals("JUMP") || trim3.equals("SKIP")) {
                                                                        arrayList31.add(trim3);
                                                                    }
                                                                    i27++;
                                                                    length3 = i28;
                                                                    split6 = strArr2;
                                                                }
                                                            }
                                                            String flagValue = k(P2, P0, null, hashMap3, s32Var);
                                                            Boolean valueOf = flagValue != null ? Boolean.valueOf(!flagValue.equals("NO")) : null;
                                                            String k15 = k(P2, Q0, null, hashMap3, s32Var);
                                                            if (k15 != null) {
                                                                if (k15.equals("RANGE")) {
                                                                    str19 = "RANGE";
                                                                }
                                                                k = k(P2, R0, null, hashMap3, s32Var);
                                                                if (k != null) {
                                                                    str10 = "PRIMARY";
                                                                    if (!k.equals("PRIMARY")) {
                                                                        str10 = "HIGHLIGHT";
                                                                    }
                                                                    double g8 = g(P2, S0, -1.0d, s32Var);
                                                                    long j39 = g8 >= 0.0d ? (long) (g8 * 1000000.0d) : -9223372036854775807L;
                                                                    str11 = str19;
                                                                    double g9 = g(P2, T0, -1.0d, s32Var);
                                                                    long j40 = g9 >= 0.0d ? (long) (g9 * 1000000.0d) : -9223372036854775807L;
                                                                    String k16 = k(P2, U0, null, hashMap3, s32Var);
                                                                    ArrayList arrayList32 = new ArrayList();
                                                                    String substring = P2.substring(17);
                                                                    int i29 = s32.b;
                                                                    a = s32Var.a(W0, substring);
                                                                    while (true) {
                                                                        str12 = str11;
                                                                        if (a.find()) {
                                                                            String group = a.group();
                                                                            group.getClass();
                                                                            nf2 nf2Var9 = nf2Var8;
                                                                            switch (group.hashCode()) {
                                                                                case -2136701954:
                                                                                    if (group.equals("X-SNAP=")) {
                                                                                        c2 = 0;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -1843050726:
                                                                                    if (group.equals("X-CONTENT-MAY-VARY=")) {
                                                                                        c2 = 1;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -148960310:
                                                                                    if (group.equals("X-PLAYOUT-LIMIT=")) {
                                                                                        c2 = 2;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -36345757:
                                                                                    if (group.equals("X-TIMELINE-STYLE=")) {
                                                                                        c2 = 3;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 397239341:
                                                                                    if (group.equals("X-ASSET-LIST=")) {
                                                                                        c2 = 4;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 850193465:
                                                                                    if (group.equals("X-TIMELINE-OCCUPIES=")) {
                                                                                        c2 = 5;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1065650400:
                                                                                    if (group.equals("X-SKIP-CONTROL-DURATION=")) {
                                                                                        c2 = 6;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1274498945:
                                                                                    if (group.equals("X-SKIP-CONTROL-OFFSET=")) {
                                                                                        c2 = 7;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1472528844:
                                                                                    if (group.equals("X-RESTRICT=")) {
                                                                                        c2 = '\b';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1748487807:
                                                                                    if (group.equals("X-RESUME-OFFSET=")) {
                                                                                        c2 = '\t';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1814205923:
                                                                                    if (group.equals("X-ASSET-URI=")) {
                                                                                        c2 = '\n';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 2080546752:
                                                                                    if (group.equals("X-SKIP-CONTROL-LABEL-ID=")) {
                                                                                        c2 = 11;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                default:
                                                                                    c2 = 65535;
                                                                                    break;
                                                                            }
                                                                            switch (c2) {
                                                                                case 0:
                                                                                case 1:
                                                                                case 2:
                                                                                case 3:
                                                                                case 4:
                                                                                case 5:
                                                                                case 6:
                                                                                case 7:
                                                                                case '\b':
                                                                                case '\t':
                                                                                case '\n':
                                                                                case 11:
                                                                                    arrayList10 = arrayList29;
                                                                                    matcher = a;
                                                                                    z2 = f5;
                                                                                    arrayList11 = arrayList12;
                                                                                    break;
                                                                                default:
                                                                                    matcher = a;
                                                                                    String p2 = xu0.p(1, 0, group);
                                                                                    String concat = p2.concat("=");
                                                                                    int length4 = concat.length() + substring.indexOf(concat);
                                                                                    z2 = f5;
                                                                                    String substring2 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                                    if (substring2.startsWith("\"")) {
                                                                                        kf2Var = new kf2(0, p2, l(substring, Pattern.compile(p2.concat("=\"((?:.|\f)+?)\"")), hashMap3, s32Var));
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                    } else if (substring2.equals("0x") || substring2.equals("0X")) {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        kf2Var = new kf2(1, p2, l(substring, Pattern.compile(p2.concat("=(0[xX][A-F0-9]+)")), hashMap3, s32Var));
                                                                                    } else {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        kf2Var = new kf2(p2, Double.parseDouble(l(substring, Pattern.compile(p2.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP, s32Var)));
                                                                                    }
                                                                                    arrayList32.add(kf2Var);
                                                                                    break;
                                                                            }
                                                                            arrayList12 = arrayList11;
                                                                            str11 = str12;
                                                                            a = matcher;
                                                                            f5 = z2;
                                                                            arrayList29 = arrayList10;
                                                                            nf2Var8 = nf2Var9;
                                                                        } else {
                                                                            ArrayList arrayList33 = arrayList29;
                                                                            nf2Var = nf2Var8;
                                                                            boolean z11 = f5;
                                                                            linkedHashMap2 = linkedHashMap;
                                                                            ArrayList arrayList34 = arrayList12;
                                                                            lf2 lf2Var2 = linkedHashMap2.containsKey(l9) ? (lf2) linkedHashMap2.get(l9) : new lf2(l9);
                                                                            if (parse == null) {
                                                                                lf2Var2.getClass();
                                                                            } else {
                                                                                Uri uri6 = lf2Var2.c;
                                                                                if (uri6 != null) {
                                                                                    wy8.i(uri6.equals(parse), "Can't change assetUri from %s to %s", lf2Var2.c, parse);
                                                                                }
                                                                                lf2Var2.c = parse;
                                                                            }
                                                                            if (parse2 != null) {
                                                                                Uri uri7 = lf2Var2.d;
                                                                                if (uri7 != null) {
                                                                                    wy8.i(uri7.equals(parse2), "Can't change assetListUri from %s to %s", lf2Var2.d, parse2);
                                                                                }
                                                                                lf2Var2.d = parse2;
                                                                            }
                                                                            if (T2 != -9223372036854775807L) {
                                                                                long j41 = lf2Var2.e;
                                                                                if (j41 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change startDateUnixUs from %s to %s", j41, T2, j41 == T2);
                                                                                }
                                                                                lf2Var2.e = T2;
                                                                            }
                                                                            if (T3 != -9223372036854775807L) {
                                                                                long j42 = lf2Var2.f;
                                                                                if (j42 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change endDateUnixUs from %s to %s", j42, T3, j42 == T3);
                                                                                }
                                                                                lf2Var2.f = T3;
                                                                            }
                                                                            if (j35 != -9223372036854775807L) {
                                                                                long j43 = lf2Var2.g;
                                                                                if (j43 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change durationUs from %s to %s", j43, j35, j43 == j35);
                                                                                }
                                                                                lf2Var2.g = j35;
                                                                            }
                                                                            if (j36 != -9223372036854775807L) {
                                                                                long j44 = lf2Var2.h;
                                                                                if (j44 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change plannedDurationUs from %s to %s", j44, j36, j44 == j36);
                                                                                }
                                                                                lf2Var2.h = j36;
                                                                            }
                                                                            if (arrayList33.isEmpty()) {
                                                                                arrayList5 = arrayList34;
                                                                            } else {
                                                                                if (lf2Var2.i.isEmpty()) {
                                                                                    arrayList5 = arrayList34;
                                                                                    arrayList6 = arrayList33;
                                                                                } else {
                                                                                    arrayList6 = arrayList33;
                                                                                    boolean equals = lf2Var2.i.equals(arrayList6);
                                                                                    StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                                                    ArrayList arrayList35 = lf2Var2.i;
                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                    Iterator it3 = arrayList35.iterator();
                                                                                    if (it3.hasNext()) {
                                                                                        arrayList5 = arrayList34;
                                                                                        Object next = it3.next();
                                                                                        while (true) {
                                                                                            sb2.append((CharSequence) next);
                                                                                            if (it3.hasNext()) {
                                                                                                sb2.append((CharSequence) ", ");
                                                                                                next = it3.next();
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        arrayList5 = arrayList34;
                                                                                    }
                                                                                    sb.append(sb2.toString());
                                                                                    sb.append(" to ");
                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                    Iterator it4 = arrayList6.iterator();
                                                                                    if (it4.hasNext()) {
                                                                                        Object next2 = it4.next();
                                                                                        while (true) {
                                                                                            sb3.append((CharSequence) next2);
                                                                                            if (it4.hasNext()) {
                                                                                                sb3.append((CharSequence) ", ");
                                                                                                next2 = it4.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb.append(sb3.toString());
                                                                                    wy8.f(sb.toString(), equals);
                                                                                }
                                                                                lf2Var2.i = arrayList6;
                                                                            }
                                                                            if (z11) {
                                                                                lf2Var2.j = true;
                                                                            }
                                                                            if (j37 != -9223372036854775807L) {
                                                                                long j45 = lf2Var2.k;
                                                                                if (j45 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change resumeOffsetUs from %s to %s", j45, j37, j45 == j37);
                                                                                }
                                                                                lf2Var2.k = j37;
                                                                            }
                                                                            if (j38 != -9223372036854775807L) {
                                                                                long j46 = lf2Var2.l;
                                                                                if (j46 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change playoutLimitUs from %s to %s", j46, j38, j46 == j38);
                                                                                }
                                                                                lf2Var2.l = j38;
                                                                            }
                                                                            if (!arrayList30.isEmpty()) {
                                                                                if (lf2Var2.m.isEmpty()) {
                                                                                    arrayList9 = arrayList30;
                                                                                } else {
                                                                                    arrayList9 = arrayList30;
                                                                                    boolean equals2 = lf2Var2.m.equals(arrayList9);
                                                                                    StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                                                    ArrayList arrayList36 = lf2Var2.m;
                                                                                    StringBuilder sb5 = new StringBuilder();
                                                                                    Iterator it5 = arrayList36.iterator();
                                                                                    if (it5.hasNext()) {
                                                                                        Object next3 = it5.next();
                                                                                        while (true) {
                                                                                            sb5.append((CharSequence) next3);
                                                                                            if (it5.hasNext()) {
                                                                                                sb5.append((CharSequence) ", ");
                                                                                                next3 = it5.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb5.toString());
                                                                                    sb4.append(" to ");
                                                                                    StringBuilder sb6 = new StringBuilder();
                                                                                    Iterator it6 = arrayList9.iterator();
                                                                                    if (it6.hasNext()) {
                                                                                        Object next4 = it6.next();
                                                                                        while (true) {
                                                                                            sb6.append((CharSequence) next4);
                                                                                            if (it6.hasNext()) {
                                                                                                sb6.append((CharSequence) ", ");
                                                                                                next4 = it6.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb6.toString());
                                                                                    wy8.f(sb4.toString(), equals2);
                                                                                }
                                                                                lf2Var2.m = arrayList9;
                                                                            }
                                                                            if (!arrayList31.isEmpty()) {
                                                                                if (lf2Var2.n.isEmpty()) {
                                                                                    arrayList8 = arrayList31;
                                                                                } else {
                                                                                    arrayList8 = arrayList31;
                                                                                    boolean equals3 = lf2Var2.n.equals(arrayList8);
                                                                                    StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                                                    ArrayList arrayList37 = lf2Var2.n;
                                                                                    StringBuilder sb8 = new StringBuilder();
                                                                                    Iterator it7 = arrayList37.iterator();
                                                                                    if (it7.hasNext()) {
                                                                                        Object next5 = it7.next();
                                                                                        while (true) {
                                                                                            sb8.append((CharSequence) next5);
                                                                                            if (it7.hasNext()) {
                                                                                                sb8.append((CharSequence) ", ");
                                                                                                next5 = it7.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb8.toString());
                                                                                    sb7.append(" to ");
                                                                                    StringBuilder sb9 = new StringBuilder();
                                                                                    Iterator it8 = arrayList8.iterator();
                                                                                    if (it8.hasNext()) {
                                                                                        while (true) {
                                                                                            sb9.append((CharSequence) it8.next());
                                                                                            if (it8.hasNext()) {
                                                                                                sb9.append((CharSequence) ", ");
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb9.toString());
                                                                                    wy8.f(sb7.toString(), equals3);
                                                                                }
                                                                                lf2Var2.n = arrayList8;
                                                                            }
                                                                            HashMap hashMap8 = lf2Var2.b;
                                                                            if (!arrayList32.isEmpty()) {
                                                                                int i30 = 0;
                                                                                while (i30 < arrayList32.size()) {
                                                                                    kf2 kf2Var2 = (kf2) arrayList32.get(i30);
                                                                                    String str38 = kf2Var2.a;
                                                                                    kf2 kf2Var3 = (kf2) hashMap8.get(str38);
                                                                                    if (kf2Var3 != null) {
                                                                                        boolean equals4 = kf2Var3.equals(kf2Var2);
                                                                                        arrayList7 = arrayList32;
                                                                                        Object[] objArr = {str38, kf2Var3.d, Double.valueOf(kf2Var3.c), kf2Var2.d, Double.valueOf(kf2Var2.c)};
                                                                                        if (!equals4) {
                                                                                            bq2.j(e19.a("Can't change %s from %s %s to %s %s", objArr));
                                                                                            return null;
                                                                                        }
                                                                                    } else {
                                                                                        arrayList7 = arrayList32;
                                                                                    }
                                                                                    hashMap8.put(str38, kf2Var2);
                                                                                    i30++;
                                                                                    arrayList32 = arrayList7;
                                                                                }
                                                                            }
                                                                            if (valueOf != null) {
                                                                                Boolean bool2 = lf2Var2.o;
                                                                                if (bool2 != null) {
                                                                                    wy8.i(bool2.equals(valueOf), "Can't change contentMayVary from %s to %s", lf2Var2.o, valueOf);
                                                                                }
                                                                                lf2Var2.o = valueOf;
                                                                            }
                                                                            if (str12 != null) {
                                                                                String str39 = lf2Var2.p;
                                                                                if (str39 != null) {
                                                                                    wy8.i(str39.equals(str12), "Can't change timelineOccupies from %s to %s", lf2Var2.p, str12);
                                                                                }
                                                                                lf2Var2.p = str12;
                                                                            }
                                                                            if (str10 != null) {
                                                                                String str40 = lf2Var2.q;
                                                                                if (str40 != null) {
                                                                                    wy8.i(str40.equals(str10), "Can't change timelineStyle from %s to %s", lf2Var2.q, str10);
                                                                                }
                                                                                lf2Var2.q = str10;
                                                                            }
                                                                            if (j39 != -9223372036854775807L) {
                                                                                long j47 = lf2Var2.r;
                                                                                if (j47 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change skipControlOffsetUs from %s to %s", j47, j39, j47 == j39);
                                                                                }
                                                                                lf2Var2.r = j39;
                                                                            }
                                                                            if (j40 != -9223372036854775807L) {
                                                                                long j48 = lf2Var2.s;
                                                                                if (j48 != -9223372036854775807L) {
                                                                                    wy8.e("Can't change skipControlDurationUs from %s to %s", j48, j40, j48 == j40);
                                                                                }
                                                                                lf2Var2.s = j40;
                                                                            }
                                                                            if (k16 != null) {
                                                                                String str41 = lf2Var2.t;
                                                                                if (str41 != null) {
                                                                                    wy8.i(str41.equals(k16), "Can't change skipControlLabelId from %s to %s", lf2Var2.t, k16);
                                                                                }
                                                                                lf2Var2.t = k16;
                                                                            }
                                                                            linkedHashMap2.put(l9, lf2Var2);
                                                                            str3 = str8;
                                                                            j = j5;
                                                                            i3 = i10;
                                                                            j2 = j15;
                                                                            str4 = str15;
                                                                            hashMap2 = hashMap7;
                                                                            arrayList3 = arrayList5;
                                                                            arrayList2 = arrayList4;
                                                                            i2 = 0;
                                                                            wf2Var2 = wf2Var;
                                                                            linkedHashMap3 = linkedHashMap2;
                                                                            arrayList13 = arrayList2;
                                                                            i7 = i2;
                                                                            arrayList12 = arrayList3;
                                                                            str15 = str4;
                                                                            j15 = j2;
                                                                            i8 = i;
                                                                            str16 = str;
                                                                            i10 = i3;
                                                                            uri2 = str5;
                                                                            treeMap2 = treeMap;
                                                                            rf2Var = rf2Var2;
                                                                            str17 = str26;
                                                                            arrayList14 = arrayList27;
                                                                            nf2Var2 = nf2Var;
                                                                            sf2Var2 = sf2Var;
                                                                            hashMap4 = hashMap2;
                                                                            str18 = str3;
                                                                            j5 = j;
                                                                            arrayList15 = arrayList;
                                                                            str14 = str2;
                                                                        }
                                                                    }
                                                                }
                                                                str10 = null;
                                                                double g82 = g(P2, S0, -1.0d, s32Var);
                                                                if (g82 >= 0.0d) {
                                                                }
                                                                str11 = str19;
                                                                double g92 = g(P2, T0, -1.0d, s32Var);
                                                                if (g92 >= 0.0d) {
                                                                }
                                                                String k162 = k(P2, U0, null, hashMap3, s32Var);
                                                                ArrayList arrayList322 = new ArrayList();
                                                                String substring3 = P2.substring(17);
                                                                int i292 = s32.b;
                                                                a = s32Var.a(W0, substring3);
                                                                while (true) {
                                                                    str12 = str11;
                                                                    if (a.find()) {
                                                                    }
                                                                    arrayList12 = arrayList11;
                                                                    str11 = str12;
                                                                    a = matcher;
                                                                    f5 = z2;
                                                                    arrayList29 = arrayList10;
                                                                    nf2Var8 = nf2Var9;
                                                                }
                                                            }
                                                            str19 = null;
                                                            k = k(P2, R0, null, hashMap3, s32Var);
                                                            if (k != null) {
                                                            }
                                                            str10 = null;
                                                            double g822 = g(P2, S0, -1.0d, s32Var);
                                                            if (g822 >= 0.0d) {
                                                            }
                                                            str11 = str19;
                                                            double g922 = g(P2, T0, -1.0d, s32Var);
                                                            if (g922 >= 0.0d) {
                                                            }
                                                            String k1622 = k(P2, U0, null, hashMap3, s32Var);
                                                            ArrayList arrayList3222 = new ArrayList();
                                                            String substring32 = P2.substring(17);
                                                            int i2922 = s32.b;
                                                            a = s32Var.a(W0, substring32);
                                                            while (true) {
                                                                str12 = str11;
                                                                if (a.find()) {
                                                                }
                                                                arrayList12 = arrayList11;
                                                                str11 = str12;
                                                                a = matcher;
                                                                f5 = z2;
                                                                arrayList29 = arrayList10;
                                                                nf2Var8 = nf2Var9;
                                                            }
                                                        } else {
                                                            str2 = str2;
                                                        }
                                                    }
                                                    arrayList27 = arrayList27;
                                                    nf2Var = nf2Var7;
                                                    str8 = str32;
                                                    arrayList4 = arrayList26;
                                                    bl1Var7 = bl1Var11;
                                                    treeMap = treeMap2;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList5 = arrayList12;
                                                    if (P2.startsWith("#")) {
                                                        str3 = str8;
                                                        j = j5;
                                                        i3 = i10;
                                                        j2 = j15;
                                                        str4 = str15;
                                                        hashMap2 = hashMap7;
                                                        arrayList3 = arrayList5;
                                                        arrayList2 = arrayList4;
                                                        i2 = 0;
                                                        wf2Var2 = wf2Var;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        arrayList13 = arrayList2;
                                                        i7 = i2;
                                                        arrayList12 = arrayList3;
                                                        str15 = str4;
                                                        j15 = j2;
                                                        i8 = i;
                                                        str16 = str;
                                                        i10 = i3;
                                                        uri2 = str5;
                                                        treeMap2 = treeMap;
                                                        rf2Var = rf2Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        nf2Var2 = nf2Var;
                                                        sf2Var2 = sf2Var;
                                                        hashMap4 = hashMap2;
                                                        str18 = str3;
                                                        j5 = j;
                                                        arrayList15 = arrayList;
                                                        str14 = str2;
                                                    } else {
                                                        String hexString3 = str == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                        long j49 = j12 + 1;
                                                        String m = m(P2, hashMap3, s32Var);
                                                        pf2 pf2Var6 = (pf2) hashMap7.get(m);
                                                        if (j5 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z8 && pf2Var2 == null && pf2Var6 == null) {
                                                                pf2Var6 = new pf2(m, 0L, j13, null, null);
                                                                hashMap7.put(m, pf2Var6);
                                                            }
                                                            j3 = j13;
                                                        }
                                                        if (bl1Var7 != null || treeMap.isEmpty()) {
                                                            str9 = str8;
                                                            i5 = 0;
                                                            bl1Var3 = bl1Var7;
                                                        } else {
                                                            i5 = 0;
                                                            al1[] al1VarArr3 = (al1[]) treeMap.values().toArray(new al1[0]);
                                                            str9 = str8;
                                                            bl1 bl1Var13 = new bl1(str9, true, al1VarArr3);
                                                            if (bl1Var6 == null) {
                                                                bl1Var6 = b(str9, al1VarArr3);
                                                            }
                                                            bl1Var3 = bl1Var13;
                                                        }
                                                        String str42 = hexString3;
                                                        long j50 = j5;
                                                        long j51 = j14;
                                                        long j52 = j15;
                                                        arrayList5.add(new pf2(m, pf2Var2 != null ? pf2Var2 : pf2Var6, str15, j52, i, j51, bl1Var3, str, str42, j3, j50, i10 != 0, arrayList4));
                                                        long j53 = j51 + j52;
                                                        ArrayList arrayList38 = new ArrayList();
                                                        if (j5 != -1) {
                                                            j3 += j50;
                                                        }
                                                        j13 = j3;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        j12 = j49;
                                                        hashMap4 = hashMap7;
                                                        j14 = j53;
                                                        i7 = i5;
                                                        i10 = i7;
                                                        i8 = i;
                                                        bl1Var7 = bl1Var3;
                                                        str16 = str;
                                                        uri2 = str5;
                                                        j5 = -1;
                                                        j15 = 0;
                                                        rf2Var = rf2Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        nf2Var2 = nf2Var;
                                                        str14 = str2;
                                                        str15 = str14;
                                                        sf2Var2 = sf2Var;
                                                        arrayList13 = arrayList38;
                                                        j10 = j14;
                                                        arrayList12 = arrayList5;
                                                        treeMap2 = treeMap;
                                                        wf2Var2 = wf2Var;
                                                        str18 = str9;
                                                        arrayList15 = arrayList;
                                                    }
                                                }
                                            }
                                            str = str16;
                                            i = i13;
                                            str3 = str32;
                                            treeMap = treeMap2;
                                            i2 = i7;
                                            j = j5;
                                            i3 = i10;
                                            nf2Var = nf2Var2;
                                            j2 = j15;
                                            str4 = str15;
                                            hashMap2 = hashMap7;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList2 = arrayList26;
                                            str5 = uri2;
                                        }
                                        wf2Var2 = wf2Var;
                                        str18 = str32;
                                        i8 = i13;
                                        rf2Var = rf2Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        str17 = str26;
                                    }
                                    arrayList14 = arrayList27;
                                    arrayList13 = arrayList26;
                                    str14 = str2;
                                }
                                arrayList3 = arrayList12;
                                wf2Var2 = wf2Var;
                                linkedHashMap3 = linkedHashMap2;
                                arrayList13 = arrayList2;
                                i7 = i2;
                                arrayList12 = arrayList3;
                                str15 = str4;
                                j15 = j2;
                                i8 = i;
                                str16 = str;
                                i10 = i3;
                                uri2 = str5;
                                treeMap2 = treeMap;
                                rf2Var = rf2Var2;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                nf2Var2 = nf2Var;
                                sf2Var2 = sf2Var;
                                hashMap4 = hashMap2;
                                str18 = str3;
                                j5 = j;
                                arrayList15 = arrayList;
                                str14 = str2;
                            }
                            i8 = i13;
                            rf2Var = rf2Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str26;
                            arrayList14 = arrayList27;
                            arrayList13 = arrayList26;
                        }
                    }
                }
                i8 = i13;
                rf2Var = rf2Var2;
                linkedHashMap3 = linkedHashMap;
                arrayList15 = arrayList;
            }
            hashMap4 = hashMap7;
        }
        throw new yf2();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(31:52|(1:54)(1:147)|55|(2:57|(26:59|60|(1:143)(7:77|(1:79)|80|(1:82)(4:127|(2:128|(3:130|(1:138)(4:132|(1:134)|135|136)|137)(1:139))|140|(3:142|(1:85)(1:126)|86))|83|(0)(0)|86)|87|(2:89|(0))(1:125)|124|92|(1:94)(1:123)|95|96|(1:98)|99|(1:101)(2:117|(1:119)(3:120|121|122))|102|103|104|105|106|107|108|109|(1:111)|112|14|15|16)(1:144))(1:146)|145|60|(0)|143|87|(0)(0)|124|92|(0)(0)|95|96|(0)|99|(0)(0)|102|103|104|105|106|107|108|109|(0)|112|14|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c5, code lost:

        if (r6 > 0) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02eb  */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wf2 e(di diVar, Uri uri, s32 s32Var) {
        int i;
        int i2;
        char c2;
        ArrayList arrayList;
        ArrayList arrayList2;
        vf2 vf2Var;
        String str;
        int parseInt;
        String str2;
        vf2 vf2Var2;
        String str3;
        vf2 vf2Var3;
        HashMap hashMap;
        HashSet hashSet;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i4;
        String str4;
        String str5;
        String w2;
        xv0 xv0Var;
        String k;
        String str6;
        int i5;
        int i6;
        Uri d2;
        ArrayList arrayList8;
        HashMap hashMap2;
        ArrayList arrayList9;
        xv0 xv0Var2;
        String sb;
        String uri2 = uri.toString();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        pr1 pr1Var = null;
        while (true) {
            boolean I2 = diVar.I();
            Pattern pattern = k0;
            ArrayList arrayList18 = arrayList14;
            Pattern pattern2 = p0;
            boolean z4 = z2;
            boolean z5 = z3;
            if (!I2) {
                ArrayList arrayList19 = arrayList10;
                HashMap hashMap5 = hashMap3;
                ArrayList arrayList20 = arrayList15;
                ArrayList arrayList21 = arrayList17;
                ArrayList arrayList22 = arrayList11;
                ArrayList arrayList23 = arrayList12;
                ArrayList arrayList24 = arrayList13;
                ArrayList arrayList25 = arrayList16;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet2 = new HashSet();
                int i7 = 0;
                while (i7 < arrayList19.size()) {
                    vf2 vf2Var4 = (vf2) arrayList19.get(i7);
                    Uri uri3 = vf2Var4.a;
                    t02 t02Var = vf2Var4.b;
                    if (hashSet2.add(uri3)) {
                        wy8.p(t02Var.m == null);
                        ArrayList arrayList27 = (ArrayList) hashMap5.get(vf2Var4.a);
                        arrayList27.getClass();
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                        tu3 tu3Var = new tu3(new lg2(null, null, arrayList27));
                        s02 a = t02Var.a();
                        a.l = tu3Var;
                        arrayList26.add(new vf2(vf2Var4.a, new t02(a), vf2Var4.c, vf2Var4.d, vf2Var4.e, vf2Var4.f, vf2Var4.g, vf2Var4.h));
                    } else {
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                    }
                    i7++;
                    hashSet2 = hashSet;
                    hashMap5 = hashMap;
                }
                int i8 = 0;
                ArrayList arrayList28 = null;
                t02 t02Var2 = null;
                while (i8 < arrayList20.size()) {
                    ArrayList arrayList29 = arrayList20;
                    String str7 = (String) arrayList29.get(i8);
                    String l2 = l(str7, r0, hashMap4, s32Var);
                    String l3 = l(str7, pattern2, hashMap4, s32Var);
                    ArrayList arrayList30 = arrayList28;
                    ArrayList arrayList31 = arrayList26;
                    String k2 = k(str7, K, null, hashMap4, s32Var);
                    s02 s02Var = new s02();
                    s02Var.a = x93.j(l2, ":", l3);
                    s02Var.b = l3;
                    s02Var.r = ev3.n("application/x-mpegURL");
                    boolean f2 = f(str7, v0, s32Var);
                    int r29 = f2 ? 1 : 0;
                    if (f(str7, w0, s32Var)) {
                        r29 = (f2 ? 1 : 0) | 2;
                    }
                    s02Var.e = f(str7, u0, s32Var) ? r29 | 4 : r29;
                    t02 t02Var3 = t02Var2;
                    String k3 = k(str7, s0, null, hashMap4, s32Var);
                    if (TextUtils.isEmpty(k3)) {
                        i2 = i8;
                        i = 0;
                    } else {
                        String str8 = et6.a;
                        String[] split = k3.split(",", -1);
                        i = et6.l(split, "public.accessibility.describes-video") ? t90.AUDIO_CONTENT_BUFFER_SIZE : 0;
                        i2 = i8;
                        if (et6.l(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i |= 4096;
                        }
                        if (et6.l(split, "public.accessibility.describes-music-and-sound")) {
                            i |= ConnectionsManager.RequestFlagDoNotWaitFloodWait;
                        }
                        if (et6.l(split, "public.easy-to-read")) {
                            i |= 8192;
                        }
                    }
                    s02Var.f = i;
                    s02Var.d = k(str7, o0, null, hashMap4, s32Var);
                    String k4 = k(str7, pattern, null, hashMap4, s32Var);
                    Uri d3 = k4 == null ? null : k39.d(uri2, k4);
                    String str9 = uri2;
                    tu3 tu3Var2 = new tu3(new lg2(l2, l3, Collections.EMPTY_LIST));
                    String l4 = l(str7, m0, hashMap4, s32Var);
                    switch (l4.hashCode()) {
                        case -959297733:
                            if (l4.equals("SUBTITLES")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -333210994:
                            if (l4.equals("CLOSED-CAPTIONS")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 62628790:
                            if (l4.equals("AUDIO")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 81665115:
                            if (l4.equals("VIDEO")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            arrayList2 = arrayList23;
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList19.size()) {
                                    vf2Var = (vf2) arrayList19.get(i9);
                                    if (!l2.equals(vf2Var.e)) {
                                        i9++;
                                    }
                                } else {
                                    vf2Var = null;
                                }
                            }
                            if (vf2Var != null) {
                                String w3 = et6.w(3, vf2Var.b.l);
                                s02Var.k = w3;
                                str = ev3.d(w3);
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "text/vtt";
                            }
                            s02Var.s = ev3.n(str);
                            s02Var.l = tu3Var2;
                            if (d3 != null) {
                                arrayList = arrayList24;
                                arrayList.add(new uf2(d3, new t02(s02Var), l2, l3, k2));
                            } else {
                                arrayList = arrayList24;
                                ak7.f("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList28 = arrayList30;
                            t02Var2 = t02Var3;
                            break;
                        case 1:
                            arrayList2 = arrayList23;
                            String l5 = l(str7, t0, hashMap4, s32Var);
                            if (l5.startsWith("CC")) {
                                parseInt = Integer.parseInt(l5.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(l5.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList32 = arrayList30 == null ? new ArrayList() : arrayList30;
                            s02Var.s = ev3.n(str2);
                            s02Var.S = parseInt;
                            arrayList32.add(new t02(s02Var));
                            arrayList28 = arrayList32;
                            arrayList = arrayList24;
                            t02Var2 = t02Var3;
                            break;
                        case 2:
                            ArrayList arrayList33 = arrayList22;
                            int i10 = 0;
                            while (true) {
                                if (i10 < arrayList19.size()) {
                                    vf2Var2 = (vf2) arrayList19.get(i10);
                                    if (!l2.equals(vf2Var2.d)) {
                                        i10++;
                                    }
                                } else {
                                    vf2Var2 = null;
                                }
                            }
                            if (vf2Var2 != null) {
                                String w4 = et6.w(1, vf2Var2.b.l);
                                s02Var.k = w4;
                                str3 = ev3.d(w4);
                            } else {
                                str3 = null;
                            }
                            arrayList22 = arrayList33;
                            String k5 = k(str7, n, null, hashMap4, s32Var);
                            if (k5 != null) {
                                String str10 = et6.a;
                                s02Var.M = Integer.parseInt(k5.split("/", 2)[0]);
                                if ("audio/eac3".equals(str3) && k5.endsWith("/JOC")) {
                                    s02Var.k = "ec+3";
                                    str3 = "audio/eac3-joc";
                                }
                            }
                            int h2 = h(str7, p, s32Var);
                            if (h2 != -1) {
                                s02Var.O = h2;
                            }
                            s02Var.s = ev3.n(str3);
                            if (d3 == null) {
                                arrayList2 = arrayList23;
                                if (vf2Var2 != null) {
                                    t02 t02Var4 = new t02(s02Var);
                                    arrayList28 = arrayList30;
                                    t02Var2 = t02Var4;
                                    arrayList = arrayList24;
                                    break;
                                }
                            } else {
                                s02Var.l = tu3Var2;
                                arrayList2 = arrayList23;
                                arrayList2.add(new uf2(d3, new t02(s02Var), l2, l3, k2));
                            }
                            arrayList = arrayList24;
                            arrayList28 = arrayList30;
                            t02Var2 = t02Var3;
                            break;
                        case 3:
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList19.size()) {
                                    vf2Var3 = (vf2) arrayList19.get(i11);
                                    if (!l2.equals(vf2Var3.c)) {
                                        i11++;
                                    }
                                } else {
                                    vf2Var3 = null;
                                }
                            }
                            if (vf2Var3 != null) {
                                t02 t02Var5 = vf2Var3.b;
                                String w5 = et6.w(2, t02Var5.l);
                                s02Var.k = w5;
                                s02Var.s = ev3.n(ev3.d(w5));
                                s02Var.z = t02Var5.A;
                                s02Var.A = t02Var5.B;
                                s02Var.a(t02Var5.F);
                            }
                            if (d3 != null) {
                                s02Var.l = tu3Var2;
                                arrayList22.add(new uf2(d3, new t02(s02Var), l2, l3, k2));
                            }
                        default:
                            arrayList = arrayList24;
                            arrayList2 = arrayList23;
                            arrayList28 = arrayList30;
                            t02Var2 = t02Var3;
                            break;
                    }
                    i8 = i2 + 1;
                    arrayList23 = arrayList2;
                    arrayList20 = arrayList29;
                    arrayList24 = arrayList;
                    arrayList26 = arrayList31;
                    uri2 = str9;
                }
                return new wf2(uri.toString(), arrayList21, arrayList26, arrayList22, arrayList23, arrayList24, arrayList18, t02Var2, z4 ? Collections.EMPTY_LIST : arrayList28, z5, hashMap4, arrayList25, pr1Var);
            }
            String P2 = diVar.P();
            ArrayList arrayList34 = arrayList13;
            if (P2.startsWith("#EXT")) {
                arrayList17.add(P2);
            }
            boolean startsWith = P2.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList35 = arrayList17;
            if (P2.startsWith("#EXT-X-DEFINE")) {
                String k6 = k(P2, pattern2, null, hashMap4, s32Var);
                if (k6 != null) {
                    n(hashMap4, k6);
                    hashMap4.put(k6, l(P2, A0, hashMap4, s32Var));
                } else {
                    String l6 = l(P2, q0, hashMap4, s32Var);
                    n(hashMap4, l6);
                    String queryParameter = uri.getQueryParameter(l6);
                    if (queryParameter == null) {
                        throw wr4.b("QUERYPARAM \"" + l6 + "\" not found in playlist URI", null);
                    }
                    hashMap4.put(l6, queryParameter);
                }
            } else if (P2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                ArrayList arrayList36 = arrayList10;
                hashMap2 = hashMap3;
                arrayList8 = arrayList36;
                arrayList6 = arrayList15;
                arrayList5 = arrayList11;
                arrayList4 = arrayList12;
                arrayList3 = arrayList16;
                z2 = z4;
                z3 = true;
                HashMap hashMap6 = hashMap2;
                arrayList10 = arrayList8;
                hashMap3 = hashMap6;
                arrayList14 = arrayList18;
                arrayList13 = arrayList34;
                arrayList17 = arrayList35;
                arrayList16 = arrayList3;
                arrayList12 = arrayList4;
                arrayList11 = arrayList5;
                arrayList15 = arrayList6;
            } else if (P2.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(P2);
            } else if (P2.startsWith("#EXT-X-SESSION-KEY")) {
                al1 c3 = c(P2, k(P2, i0, "identity", hashMap4, s32Var), hashMap4, s32Var);
                if (c3 != null) {
                    String l7 = l(P2, h0, hashMap4, s32Var);
                    arrayList16.add(new bl1(("SAMPLE-AES-CENC".equals(l7) || "SAMPLE-AES-CTR".equals(l7)) ? "cenc" : "cbcs", true, c3));
                }
            } else {
                boolean startsWith2 = P2.startsWith("#EXT-X-CONTENT-STEERING");
                Pattern pattern3 = I;
                if (startsWith2) {
                    if (pr1Var != null) {
                        throw wr4.b("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist", null);
                    }
                    ArrayList arrayList37 = arrayList10;
                    hashMap2 = hashMap3;
                    arrayList8 = arrayList37;
                    arrayList6 = arrayList15;
                    arrayList5 = arrayList11;
                    arrayList4 = arrayList12;
                    pr1Var = new pr1(k39.d(uri2, l(P2, H, hashMap4, s32Var)), k(P2, pattern3, null, hashMap4, s32Var), (byte) 11);
                    arrayList3 = arrayList16;
                    z2 = z4;
                    z3 = z5;
                    HashMap hashMap62 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap62;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                } else if (P2.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z4 | P2.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        z4 = contains;
                        i3 = 16384;
                    } else {
                        z4 = contains;
                        i3 = 0;
                    }
                    arrayList3 = arrayList16;
                    int parseInt2 = Integer.parseInt(l(P2, l, Collections.EMPTY_MAP, s32Var));
                    int h3 = h(P2, c, s32Var);
                    arrayList4 = arrayList12;
                    arrayList5 = arrayList11;
                    String k7 = k(P2, r, null, hashMap4, s32Var);
                    arrayList6 = arrayList15;
                    String k8 = k(P2, s, null, hashMap4, s32Var);
                    HashMap hashMap7 = hashMap3;
                    String k9 = k(P2, t, null, hashMap4, s32Var);
                    if (k9 != null) {
                        String str11 = et6.a;
                        String[] split2 = k9.split(",", 2)[0].split("/", -1);
                        str4 = split2[0];
                        if (split2.length > 1) {
                            str5 = split2[1];
                            arrayList7 = arrayList10;
                            i4 = 2;
                            w2 = et6.w(i4, k8);
                            if (ev3.j(w2, str4) || (str4 != null && (k7 == null || str5 == null || ((k7.equals("PQ") && !str5.equals("db1p")) || ((k7.equals("SDR") && !str5.equals("db2g")) || (k7.equals("HLG") && !str5.startsWith("db4"))))))) {
                                xv0Var = null;
                            } else {
                                xv0 x2 = et6.x(k8, str4, str5);
                                if (str4 == null) {
                                    str4 = w2;
                                }
                                String[] e02 = et6.e0(k8);
                                if (e02.length == 0) {
                                    xv0Var2 = x2;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = e02.length;
                                    int i12 = 0;
                                    while (true) {
                                        xv0Var2 = x2;
                                        if (i12 >= length) {
                                            break;
                                        }
                                        String str12 = e02[i12];
                                        String[] strArr = e02;
                                        int i13 = length;
                                        if (2 != ev3.h(ev3.d(str12))) {
                                            if (sb2.length() > 0) {
                                                sb2.append(",");
                                            }
                                            sb2.append(str12);
                                        }
                                        i12++;
                                        x2 = xv0Var2;
                                        length = i13;
                                        e02 = strArr;
                                    }
                                    if (sb2.length() > 0) {
                                        sb = sb2.toString();
                                        k8 = sb == null ? nv1.l(str4, ",", sb) : str4;
                                        xv0Var = xv0Var2;
                                    }
                                }
                                sb = null;
                                if (sb == null) {
                                }
                                xv0Var = xv0Var2;
                            }
                            boolean equals = TextUtils.equals(k(P2, w, null, hashMap4, s32Var), "true");
                            String k10 = k(P2, v, null, hashMap4, s32Var);
                            String k11 = k(P2, x, null, hashMap4, s32Var);
                            String k12 = k(P2, y, null, hashMap4, s32Var);
                            String k13 = k(P2, z, null, hashMap4, s32Var);
                            k = k(P2, E, null, hashMap4, s32Var);
                            if (k == null) {
                                str6 = k11;
                                String[] split3 = k.split("x", -1);
                                i6 = Integer.parseInt(split3[0]);
                                i5 = Integer.parseInt(split3[1]);
                                if (i6 > 0) {
                                }
                            } else {
                                str6 = k11;
                            }
                            i5 = -1;
                            i6 = -1;
                            String k14 = k(P2, F, null, hashMap4, s32Var);
                            float parseFloat = k14 == null ? Float.parseFloat(k14) : -1.0f;
                            String k15 = k(P2, G, null, hashMap4, s32Var);
                            float parseFloat2 = k15 != null ? Float.parseFloat(k15) : -1.0f;
                            String k16 = k(P2, pattern3, null, hashMap4, s32Var);
                            String k17 = k(P2, d, null, hashMap4, s32Var);
                            String k18 = k(P2, e, null, hashMap4, s32Var);
                            String k19 = k(P2, f, null, hashMap4, s32Var);
                            String k20 = k(P2, h, null, hashMap4, s32Var);
                            String k21 = k(P2, J, null, hashMap4, s32Var);
                            if (!startsWith) {
                                d2 = k39.d(uri2, l(P2, pattern, hashMap4, s32Var));
                            } else {
                                if (!diVar.I()) {
                                    throw wr4.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                d2 = k39.d(uri2, m(diVar.P(), hashMap4, s32Var));
                            }
                            Uri uri4 = d2;
                            s02 s02Var2 = new s02();
                            s02Var2.a = Integer.toString(arrayList7.size());
                            s02Var2.r = ev3.n("application/x-mpegURL");
                            s02Var2.k = k8;
                            s02Var2.i = h3;
                            s02Var2.j = parseInt2;
                            s02Var2.z = i6;
                            s02Var2.A = i5;
                            s02Var2.a(parseFloat);
                            s02Var2.g = parseFloat2;
                            s02Var2.f = i3;
                            s02Var2.K = xv0Var;
                            s02Var2.n = equals;
                            s02Var2.s = ev3.n(k10);
                            s02Var2.o = Long.parseLong(str6);
                            s02Var2.p = k12;
                            s02Var2.q = Integer.parseInt(k13);
                            arrayList8 = arrayList7;
                            arrayList8.add(new vf2(uri4, new t02(s02Var2), k17, k18, k19, k20, k16, k21));
                            hashMap2 = hashMap7;
                            arrayList9 = (ArrayList) hashMap2.get(uri4);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                hashMap2.put(uri4, arrayList9);
                            }
                            arrayList9.add(new kg2(h3, k17, parseInt2, k18, k19, k20));
                            z2 = z4;
                            z3 = z5;
                            HashMap hashMap622 = hashMap2;
                            arrayList10 = arrayList8;
                            hashMap3 = hashMap622;
                            arrayList14 = arrayList18;
                            arrayList13 = arrayList34;
                            arrayList17 = arrayList35;
                            arrayList16 = arrayList3;
                            arrayList12 = arrayList4;
                            arrayList11 = arrayList5;
                            arrayList15 = arrayList6;
                        } else {
                            arrayList7 = arrayList10;
                            i4 = 2;
                        }
                    } else {
                        arrayList7 = arrayList10;
                        i4 = 2;
                        str4 = null;
                    }
                    str5 = null;
                    w2 = et6.w(i4, k8);
                    if (ev3.j(w2, str4)) {
                    }
                    xv0Var = null;
                    boolean equals2 = TextUtils.equals(k(P2, w, null, hashMap4, s32Var), "true");
                    String k102 = k(P2, v, null, hashMap4, s32Var);
                    String k112 = k(P2, x, null, hashMap4, s32Var);
                    String k122 = k(P2, y, null, hashMap4, s32Var);
                    String k132 = k(P2, z, null, hashMap4, s32Var);
                    k = k(P2, E, null, hashMap4, s32Var);
                    if (k == null) {
                    }
                    i5 = -1;
                    i6 = -1;
                    String k142 = k(P2, F, null, hashMap4, s32Var);
                    if (k142 == null) {
                    }
                    String k152 = k(P2, G, null, hashMap4, s32Var);
                    float parseFloat22 = k152 != null ? Float.parseFloat(k152) : -1.0f;
                    String k162 = k(P2, pattern3, null, hashMap4, s32Var);
                    String k172 = k(P2, d, null, hashMap4, s32Var);
                    String k182 = k(P2, e, null, hashMap4, s32Var);
                    String k192 = k(P2, f, null, hashMap4, s32Var);
                    String k202 = k(P2, h, null, hashMap4, s32Var);
                    String k212 = k(P2, J, null, hashMap4, s32Var);
                    if (!startsWith) {
                    }
                    Uri uri42 = d2;
                    s02 s02Var22 = new s02();
                    s02Var22.a = Integer.toString(arrayList7.size());
                    s02Var22.r = ev3.n("application/x-mpegURL");
                    s02Var22.k = k8;
                    s02Var22.i = h3;
                    s02Var22.j = parseInt2;
                    s02Var22.z = i6;
                    s02Var22.A = i5;
                    s02Var22.a(parseFloat);
                    s02Var22.g = parseFloat22;
                    s02Var22.f = i3;
                    s02Var22.K = xv0Var;
                    s02Var22.n = equals2;
                    s02Var22.s = ev3.n(k102);
                    s02Var22.o = Long.parseLong(str6);
                    s02Var22.p = k122;
                    s02Var22.q = Integer.parseInt(k132);
                    arrayList8 = arrayList7;
                    arrayList8.add(new vf2(uri42, new t02(s02Var22), k172, k182, k192, k202, k162, k212));
                    hashMap2 = hashMap7;
                    arrayList9 = (ArrayList) hashMap2.get(uri42);
                    if (arrayList9 == null) {
                    }
                    arrayList9.add(new kg2(h3, k172, parseInt2, k182, k192, k202));
                    z2 = z4;
                    z3 = z5;
                    HashMap hashMap6222 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap6222;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                }
            }
            ArrayList arrayList38 = arrayList10;
            hashMap2 = hashMap3;
            arrayList8 = arrayList38;
            arrayList6 = arrayList15;
            arrayList5 = arrayList11;
            arrayList4 = arrayList12;
            arrayList3 = arrayList16;
            z2 = z4;
            z3 = z5;
            HashMap hashMap62222 = hashMap2;
            arrayList10 = arrayList8;
            hashMap3 = hashMap62222;
            arrayList14 = arrayList18;
            arrayList13 = arrayList34;
            arrayList17 = arrayList35;
            arrayList16 = arrayList3;
            arrayList12 = arrayList4;
            arrayList11 = arrayList5;
            arrayList15 = arrayList6;
        }
    }

    public static boolean f(String str, Pattern pattern, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(pattern, str);
        if (a.find()) {
            return "YES".equals(a.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d2, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(pattern, str);
        if (!a.find()) {
            return d2;
        }
        String group = a.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static int h(String str, Pattern pattern, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(pattern, str);
        if (!a.find()) {
            return -1;
        }
        String group = a.group(1);
        group.getClass();
        return Integer.parseInt(group);
    }

    public static long i(String str, Pattern pattern, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(pattern, str);
        if (!a.find()) {
            return -1L;
        }
        String group = a.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String k(String str, Pattern pattern, String str2, Map map, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(pattern, str);
        if (a.find()) {
            str2 = a.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map, s32Var);
    }

    public static String l(String str, Pattern pattern, Map map, s32 s32Var) {
        String k = k(str, pattern, null, map, s32Var);
        if (k != null) {
            return k;
        }
        throw wr4.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String m(String str, Map map, s32 s32Var) {
        int i = s32.b;
        Matcher a = s32Var.a(V0, str);
        StringBuffer stringBuffer = new StringBuffer();
        while (a.find()) {
            String group = a.group(1);
            if (map.containsKey(group)) {
                a.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        a.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void n(HashMap hashMap, String str) {
        if (hashMap.containsKey(str)) {
            throw wr4.b("duplicate variable name \"" + str + "\"", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071 A[Catch: all -> 0x0108, LOOP:0: B:12:0x0071->B:37:0x0071, LOOP_START, TryCatch #3 {all -> 0x0108, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:55:0x0089, B:19:0x009b, B:21:0x00a3, B:23:0x00ab, B:25:0x00b3, B:27:0x00bb, B:29:0x00c3, B:31:0x00cb, B:33:0x00d3, B:35:0x00db, B:39:0x00df, B:71:0x0101, B:72:0x0107, B:76:0x0039, B:78:0x003f, B:83:0x0048, B:85:0x0050, B:89:0x0059, B:91:0x005f, B:93:0x0065, B:95:0x006a), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101 A[Catch: all -> 0x0108, TRY_ENTER, TryCatch #3 {all -> 0x0108, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:55:0x0089, B:19:0x009b, B:21:0x00a3, B:23:0x00ab, B:25:0x00b3, B:27:0x00bb, B:29:0x00c3, B:31:0x00cb, B:33:0x00d3, B:35:0x00db, B:39:0x00df, B:71:0x0101, B:72:0x0107, B:76:0x0039, B:78:0x003f, B:83:0x0048, B:85:0x0050, B:89:0x0059, B:91:0x005f, B:93:0x0065, B:95:0x006a), top: B:2:0x0019 }] */
    @Override // xr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Uri uri, w81 w81Var) throws IOException {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(w81Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        s32 s32Var = new s32(16, 0.75f, true, (byte) 1);
        try {
            int read = bufferedReader.read();
            boolean z2 = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z2) {
                    throw wr4.b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                        throw wr4.b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (trim.startsWith("#EXT-X-STREAM-INF")) {
                            arrayDeque.add(trim);
                            wf2 e2 = e(new di(arrayDeque, bufferedReader), uri, s32Var);
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                            return e2;
                        }
                        if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(trim);
                    }
                }
                arrayDeque.add(trim);
                sf2 d2 = d(this.a, this.b, new di(arrayDeque, bufferedReader), uri, s32Var);
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                return d2;
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i = 0;
            while (true) {
                if (i >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !et6.P(read)) {
                        read = bufferedReader.read();
                    }
                    z2 = et6.P(read);
                } else {
                    if (read != "#EXTM3U".charAt(i)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i++;
                }
            }
            if (z2) {
            }
        } finally {
            String str = et6.a;
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
        }
    }
}

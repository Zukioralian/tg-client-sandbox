package org.telegram.ui.Opexgram;
import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public abstract class b93 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((s83) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(s83.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new e40(new bq2((byte) 27), (byte) 5));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((s83) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((s83) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(t02 t02Var) {
        cv0 d;
        boolean z;
        String str = t02Var.t;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (d = dv0.d(t02Var)) != null && (z = d.c)) {
            wy8.p(z);
            int i = d.a;
            if (i == 16 || i == 256) {
                return "video/hevc";
            }
            if (i == 512) {
                return "video/avc";
            }
            if (i == 1024) {
                xv0 xv0Var = t02Var.L;
                if (xv0Var != null && xv0Var.c == 6 && xv0Var.b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        synchronized (b93.class) {
            x83 x83Var = new x83(str, z, z2);
            HashMap hashMap = a;
            List list = (List) hashMap.get(x83Var);
            if (list != null) {
                return list;
            }
            ArrayList f = f(x83Var, new k50(z, z2, str.equals("video/mv-hevc")));
            if (z && f.isEmpty() && Build.VERSION.SDK_INT == 23) {
                f = f(x83Var, new kf9((byte) 19));
                if (!f.isEmpty()) {
                    ak7.f("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((s83) f.get(0)).a);
                }
            }
            a(str, f);
            sj2 q = sj2.q(f);
            hashMap.put(x83Var, q);
            return q;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:

        if (r3 != r11) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0068, code lost:

        if (r11 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0059, code lost:

        if (r17 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe A[Catch: Exception -> 0x0148, TRY_ENTER, TryCatch #2 {Exception -> 0x0148, blocks: (B:3:0x000a, B:5:0x001f, B:7:0x0029, B:11:0x011d, B:12:0x002f, B:14:0x003f, B:42:0x00f6, B:45:0x00fe, B:47:0x0104, B:50:0x0125, B:51:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(x83 x83Var, z83 z83Var) {
        Exception e = null;
        boolean z;
        String str;
        int i;
        boolean j;
        boolean z2;
        x83 x83Var2 = x83Var;
        boolean z3 = x83Var2.b;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = x83Var2.a;
            int i2 = z83Var.i();
            boolean k = z83Var.k();
            int i3 = 0;
            while (i3 < i2) {
                MediaCodecInfo a2 = z83Var.a(i3);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 29 || !a2.isAlias()) {
                    String name = a2.getName();
                    if (h(a2, name, k, str2)) {
                        int i5 = i3;
                        String d = d(a2, name, str2);
                        if (d != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = a2.getCapabilitiesForType(d);
                                boolean e = z83Var.e("tunneled-playback", d, capabilitiesForType);
                                boolean f = z83Var.f("tunneled-playback", capabilitiesForType);
                                if (!x83Var2.c) {
                                    if (!f) {
                                        boolean e2 = z83Var.e("secure-playback", d, capabilitiesForType);
                                        boolean f2 = z83Var.f("secure-playback", capabilitiesForType);
                                        if (!z3) {
                                            if (!f2) {
                                                boolean i6 = i(a2, str2);
                                                z = k;
                                                try {
                                                    j = j(a2, str2);
                                                    if (i4 >= 29) {
                                                        z2 = a2.isVendor();
                                                    } else {
                                                        String c = qv7.c(a2.getName());
                                                        z2 = (c.startsWith("omx.google.") || c.startsWith("c2.android.") || c.startsWith("c2.google.")) ? false : true;
                                                    }
                                                    if (!z) {
                                                        if (z3) {
                                                            boolean z4 = z2;
                                                            i = i5;
                                                            if (e2) {
                                                                str = name;
                                                                try {
                                                                    arrayList.add(s83.i(name + ".secure", str2, d, capabilitiesForType, i6, j, z4, true));
                                                                    break;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    if (Build.VERSION.SDK_INT != 23) {
                                                                    }
                                                                    ak7.c("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                                    throw e;
                                                                }
                                                            }
                                                            continue;
                                                        }
                                                    }
                                                    i = i5;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str = name;
                                                    i = i5;
                                                    if (Build.VERSION.SDK_INT != 23 || arrayList.isEmpty()) {
                                                        ak7.c("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                        throw e;
                                                    }
                                                    ak7.c("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                    i3 = i + 1;
                                                    x83Var2 = x83Var;
                                                    k = z;
                                                }
                                                try {
                                                    arrayList.add(s83.i(name, str2, d, capabilitiesForType, i6, j, z2, false));
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    str = name;
                                                    if (Build.VERSION.SDK_INT != 23) {
                                                    }
                                                    ak7.c("MediaCodecUtil", "Failed to query codec " + str + " (" + d + ")");
                                                    throw e;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                z = k;
                                str = name;
                            }
                            i3 = i + 1;
                            x83Var2 = x83Var;
                            k = z;
                        }
                        z = k;
                        i = i5;
                        i3 = i + 1;
                        x83Var2 = x83Var;
                        k = z;
                    }
                }
                z = k;
                i = i3;
                i3 = i + 1;
                x83Var2 = x83Var;
                k = z;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new y83("Failed to query underlying media codecs", e7);
        }
    }

    public static gb5 g(w83 w83Var, t02 t02Var, boolean z, boolean z2) {
        List c;
        List c2 = w83Var.c(t02Var.t, z, z2);
        String c3 = c(t02Var);
        if (c3 == null) {
            qj2 qj2Var = sj2.b;
            c = gb5.e;
        } else {
            c = w83Var.c(c3, z, z2);
        }
        pj2 p = sj2.p();
        p.d(c2);
        p.d(c);
        return p.f();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z && str.endsWith(".secure")) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        return (i == 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !j(mediaCodecInfo, str);
    }

    public static boolean j(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (ev3.i(str)) {
            return true;
        }
        String c = qv7.c(mediaCodecInfo.getName());
        if (c.startsWith("arc.")) {
            return false;
        }
        if (c.startsWith("omx.google.") || c.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((c.startsWith("omx.sec.") && c.contains(".sw.")) || c.equals("omx.qcom.video.decoder.hevcswvdec") || c.startsWith("c2.android.") || c.startsWith("c2.google.")) {
            return true;
        }
        return (c.startsWith("omx.") || c.startsWith("c2.")) ? false : true;
    }
}

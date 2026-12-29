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

    public static synchronized List e(String str, boolean z, boolean z2) throws y83 {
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

    public static ArrayList f(x83 x83Var, z83 z83Var) throws y83 {
        boolean secureDecoderRequired = x83Var.b;
        try {
            ArrayList<s83> decoderInfos = new ArrayList<>();
            String mimeType = x83Var.a;
            int codecCount = z83Var.i();
            boolean secureDecodersExplicit = z83Var.k();
            for (int codecIndex = 0; codecIndex < codecCount; codecIndex++) {
                MediaCodecInfo codecInfo = z83Var.a(codecIndex);
                int sdkVersion = Build.VERSION.SDK_INT;
                if (sdkVersion >= 29 && codecInfo.isAlias()) {
                    continue;
                }
                String codecName = codecInfo.getName();
                if (!h(codecInfo, codecName, secureDecodersExplicit, mimeType)) {
                    continue;
                }
                String codecMimeType = d(codecInfo, codecName, mimeType);
                if (codecMimeType == null) {
                    continue;
                }
                try {
                    MediaCodecInfo.CodecCapabilities capabilities = codecInfo.getCapabilitiesForType(codecMimeType);
                    boolean tunnelingSupported = z83Var.e("tunneled-playback", codecMimeType, capabilities);
                    boolean tunnelingRequired = z83Var.f("tunneled-playback", capabilities);
                    if (x83Var.c ? !tunnelingSupported : tunnelingRequired) {
                        continue;
                    }
                    boolean secureSupported = z83Var.e("secure-playback", codecMimeType, capabilities);
                    boolean secureRequired = z83Var.f("secure-playback", capabilities);
                    if (secureDecoderRequired ? !secureSupported : secureRequired) {
                        continue;
                    }
                    boolean hardwareAccelerated = i(codecInfo, mimeType);
                    boolean softwareOnly = j(codecInfo, mimeType);
                    boolean vendor;
                    if (sdkVersion >= 29) {
                        vendor = codecInfo.isVendor();
                    } else {
                        String normalizedName = qv7.c(codecInfo.getName());
                        vendor = !(normalizedName.startsWith("omx.google.") || normalizedName.startsWith("c2.android.") || normalizedName.startsWith("c2.google."));
                    }
                    if (secureDecodersExplicit && secureDecoderRequired != secureSupported) {
                        continue;
                    }
                    if (!secureDecodersExplicit && secureDecoderRequired) {
                        decoderInfos.add(s83.i(codecName + ".secure", mimeType, codecMimeType, capabilities, hardwareAccelerated, softwareOnly, vendor, true));
                        return decoderInfos;
                    }
                    decoderInfos.add(s83.i(codecName, mimeType, codecMimeType, capabilities, hardwareAccelerated, softwareOnly, vendor, false));
                } catch (Exception codecException) {
                    if (Build.VERSION.SDK_INT != 23 || decoderInfos.isEmpty()) {
                        ak7.c("MediaCodecUtil", "Failed to query codec " + codecName + " (" + codecMimeType + ")");
                        throw codecException;
                    }
                    ak7.c("MediaCodecUtil", "Skipping codec " + codecName + " (failed to query capabilities)");
                }
            }
            return decoderInfos;
        } catch (Exception exception) {
            throw new y83("Failed to query underlying media codecs", exception);
        }
    }

    public static gb5 g(w83 w83Var, t02 t02Var, boolean z, boolean z2) throws y83 {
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

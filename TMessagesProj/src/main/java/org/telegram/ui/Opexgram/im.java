package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioDescriptor;
import android.media.AudioProfile;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.List;

public final class im {
    public static final gb5 e;
    public static final im f;
    public static final gb5 g;
    public static final wj2 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final sj2 c;
    public final sj2 d;

    static {
        gb5 u = sj2.u(12);
        e = u;
        f = new im(sj2.u(hm.d), u, gb5.e);
        Object[] objArr = {2, 5, 6};
        mx8.a(3, objArr);
        g = sj2.o(3, objArr);
        gg ggVar = new gg(4);
        ggVar.u(5, 6);
        ggVar.u(17, 6);
        ggVar.u(7, 6);
        ggVar.u(30, 10);
        ggVar.u(18, 6);
        ggVar.u(6, 8);
        ggVar.u(8, 8);
        ggVar.u(14, 8);
        h = ggVar.c(true);
    }

    private static final int[][] SADB_MASKS = {
            {0xC, 0x20, 0x10, 0xC0, 0x400, 0x300, 0, 0xC000000},
            {0x14000, 0x2000, 0x8000, 0x1800, 0x2000000, 0x40000, 0x1800, 0x300000},
            {0xA0000, 0x800000, 0x1400000}
    };

    private static sj2 a(AudioDeviceInfo device) {
        TreeSet<Integer> masks = new TreeSet<>(Comparator.comparingInt(Integer::bitCount).reversed());
        for (AudioProfile profile : device.getAudioProfiles()) {
            if (profile.getEncapsulationType() == 1 || !et6.N(profile.getFormat())) {
                continue;
            }
            for (int mask : profile.getChannelMasks()) {
                masks.add(mask);
            }
        }
        return sj2.q(masks);
    }

    private static sj2 b(AudioDeviceInfo device) {
        int type = device.getType();
        if (gj8.a(type)) {
            return e;
        }
        if (type == 1) {
            return sj2.u(4);
        }
        if (type == 2) {
            if (Build.VERSION.SDK_INT >= 36) {
                int speakerMask = device.getSpeakerLayoutChannelMask();
                if (speakerMask != 0 && speakerMask != 1) {
                    return sj2.u(speakerMask);
                }
            }
            ak7.f("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
            return e;
        }

        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 31 && (type == 10 || type == 29 || type == 11 || type == 12 || type == 22)) {
            sj2 profileMasks = a(device);
            if (!profileMasks.isEmpty()) {
                return profileMasks;
            }
            if (type == 11 || type == 12 || type == 22) {
                return e;
            }
            List<AudioDescriptor> descriptors = device.getAudioDescriptors();
            if (type == 29 && sdk >= 34 && descriptors != null) {
                ArrayList<Integer> masks = new ArrayList<>();
                for (AudioDescriptor descriptor : descriptors) {
                    if (descriptor.getStandard() != 2) {
                        continue;
                    }
                    byte[] sadb = descriptor.getDescriptor();
                    if (sadb.length != 3) {
                        ak7.f("AudioDescriptorUtil", "Invalid SADB length: " + sadb.length);
                        continue;
                    }
                    int mask = 0;
                    for (int i = 0; i < sadb.length; i++) {
                        int[] bits = SADB_MASKS[i];
                        for (int bit = 0; bit < bits.length; bit++) {
                            if ((sadb[i] & (1 << bit)) != 0) {
                                mask |= bits[bit];
                            }
                        }
                    }
                    masks.add(mask);
                }
                if (!masks.isEmpty()) {
                    masks.sort(new mm((byte) 0));
                    return sj2.q(masks);
                }
            }
            sj2 descriptorMasks = om.c(descriptors);
            if (!descriptorMasks.isEmpty()) {
                return descriptorMasks;
            }
            return e;
        }
        return e;
    }

    public im(gb5 gb5Var, sj2 sj2Var, List list) {
        for (int i = 0; i < gb5Var.d; i++) {
            hm hmVar = (hm) gb5Var.get(i);
            this.a.put(hmVar.a, hmVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((hm) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = sj2.q(sj2Var);
        this.d = sj2.q(list);
    }

    public static gb5 a(int i, int[] iArr) {
        pj2 p = sj2.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new hm(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:

        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static im b(Context context, Intent intent, fm fmVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager c = vm.c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? l3.c(c, fmVar) : null;
        }
        sj2 b = audioDeviceInfo != null ? b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (et6.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return l3.b(c, fmVar, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? c.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (gj8.a(audioDeviceInfo2.getType())) {
                return new im(sj2.u(hm.d), b, list);
            }
        }
        dk2 dk2Var = new dk2(4);
        dk2Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (et6.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            gb5 f2 = fi.f(fmVar);
            f2.getClass();
            dk2Var.d(f2);
            return new im(a(10, wr8.e(dk2Var.g())), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            gb5 gb5Var = g;
            gb5Var.getClass();
            dk2Var.d(gb5Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new im(a(10, wr8.e(dk2Var.g())), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = wr8.a(intArrayExtra);
            a.getClass();
            dk2Var.d(a);
        }
        return new im(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), wr8.e(dk2Var.g())), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:

        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(fm fmVar, t02 t02Var) {
        String str = t02Var.t;
        int i = t02Var.O;
        int i2 = t02Var.N;
        str.getClass();
        int c = ev3.c(str, t02Var.l);
        Integer valueOf = Integer.valueOf(c);
        wj2 wj2Var = h;
        if (!wj2Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !et6.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !et6.k(sparseArray, 8)) || (c == 30 && !et6.k(sparseArray, 30))) {
            c = 7;
        }
        if (!et6.k(sparseArray, c)) {
            return null;
        }
        hm hmVar = (hm) sparseArray.get(c);
        hmVar.getClass();
        int i4 = hmVar.b;
        ek2 ek2Var = hmVar.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = t02Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = hmVar.a;
            if (ek2Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = fi.h(i6, i5, fmVar);
                } else {
                    Object obj = wj2Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!t02Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                hm hmVar2 = hm.d;
                if (ek2Var != null) {
                    int t = i != -1 ? i : et6.t(i2);
                    if (t != 0) {
                        z = ek2Var.contains(Integer.valueOf(t));
                    }
                } else if (i2 <= i4) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
            } else if (i2 > 10) {
                return null;
            }
            i4 = i2;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 <= 28) {
            if (i4 == 7) {
                i3 = 8;
            } else if (i4 != 3) {
                if (i4 != 4) {
                }
            }
            HashSet hashSet = ae3.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = et6.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = ae3.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = et6.t(i3);
        if (i != 0) {
        }

        return null;
}

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im)) {
            return false;
        }
        im imVar = (im) obj;
        return et6.m(this.a, imVar.a) && this.b == imVar.b && Objects.equals(this.c, imVar.c) && Objects.equals(this.d, imVar.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((et6.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

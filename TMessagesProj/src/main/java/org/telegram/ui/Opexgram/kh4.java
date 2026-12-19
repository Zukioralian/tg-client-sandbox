package org.telegram.ui.Opexgram;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.AndroidUtilities;

public abstract class kh4 {
    public static final AudioAttributes a = new AudioAttributes.Builder().setUsage(13).setContentType(4).build();
    public static final HashMap b = new HashMap();
    public static Boolean c;
    public static long d;
    public static long e;
    public static long f;

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003b, code lost:

        r3 = android.os.VibrationEffect.startComposition();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:

        if (r4 >= r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0042, code lost:

        r3.addPrimitive(r1[r4], java.lang.Math.max(0.05f, java.lang.Math.min(1.0f, r10.c[r4] * r11)), r10.d[r4]);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:

        r9.vibrate(r3.compose(), kh4.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:

        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Vibrator vibrator, wd2 wd2Var, float f2) {
        int[] iArr = wd2Var.b;
        if (iArr.length != 0) {
            int length = iArr.length;
            int[] iArr2 = new int[length];
            int i = 0;
            while (true) {
                int[] iArr3 = wd2Var.b;
                int i2 = 1;
                if (i < iArr3.length) {
                    int i3 = iArr3[i];
                    if (!f(vibrator, i3)) {
                        if (i3 != 2 && i3 != 4) {
                            i2 = (i3 == 6 || i3 == 8) ? 7 : -1;
                        }
                        i3 = (i2 < 0 || !f(vibrator, i2)) ? -1 : i2;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    iArr2[i] = i3;
                    i++;
                } else {
                    try {
                        break;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(View view, String str) {
        mh4 k = nh4.k();
        boolean z = false;
        if (k.b) {
            if (SystemClock.elapsedRealtime() < f) {
                return true;
            }
            LinkedHashMap linkedHashMap = nh4.b;
            lh4 lh4Var = (lh4) linkedHashMap.get(str);
            wd2 wd2Var = lh4Var == null ? wd2.n : k.d[lh4Var.f];
            if (wd2Var != null) {
                if (!wd2Var.a()) {
                    float f2 = k.c;
                    lh4 lh4Var2 = (lh4) linkedHashMap.get(str);
                    if (lh4Var2 != null && k.e[lh4Var2.f]) {
                        z = true;
                    }
                    d(view, wd2Var, f2, z);
                }
                return true;
            }
        }
        return false;
    }

    public static void c(View view, String str) {
        mh4 k = nh4.k();
        if (!k.b || SystemClock.elapsedRealtime() < f) {
            return;
        }
        LinkedHashMap linkedHashMap = nh4.b;
        lh4 lh4Var = (lh4) linkedHashMap.get(str);
        wd2 wd2Var = lh4Var == null ? wd2.n : k.d[lh4Var.f];
        if (wd2Var == null || wd2Var.a()) {
            return;
        }
        float f2 = k.c;
        lh4 lh4Var2 = (lh4) linkedHashMap.get(str);
        d(view, wd2Var, f2, lh4Var2 != null && k.e[lh4Var2.f]);
    }

    public static void d(View view, wd2 wd2Var, float f2, boolean z) {
        int i;
        if (wd2Var != null) {
            int i2 = wd2Var.l;
            int[] iArr = wd2Var.h;
            long[] jArr = wd2Var.f;
            if (wd2Var.a() || f2 <= 0.0f) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - d >= (z ? 32L : 24L)) {
                d = elapsedRealtime;
                try {
                    try {
                        Vibrator vibrator = AndroidUtilities.getVibrator();
                        if (vibrator == null || !vibrator.hasVibrator()) {
                            if (view == null || i2 < 0) {
                                return;
                            }
                            view.performHapticFeedback(i2, 2);
                            return;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 < 30 || !a(vibrator, wd2Var, f2)) {
                            AudioAttributes audioAttributes = a;
                            if (i3 >= 26) {
                                Boolean bool = c;
                                if (bool == null) {
                                    try {
                                        bool = Boolean.valueOf(vibrator.hasAmplitudeControl());
                                        c = bool;
                                    } catch (Throwable unused) {
                                        bool = Boolean.FALSE;
                                        c = bool;
                                    }
                                }
                                if (bool.booleanValue() && jArr.length > 0) {
                                    int length = iArr.length;
                                    int[] iArr2 = new int[length];
                                    for (int i4 = 0; i4 < length; i4++) {
                                        int i5 = iArr[i4];
                                        iArr2[i4] = i5 <= 0 ? 0 : Math.max(1, Math.min(255, Math.round(i5 * f2)));
                                    }
                                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, iArr2, -1), audioAttributes);
                                    return;
                                }
                                if (Build.VERSION.SDK_INT >= 29 && (i = wd2Var.e) >= 0) {
                                    vibrator.vibrate(VibrationEffect.createPredefined(i), audioAttributes);
                                    return;
                                } else if (jArr.length > 0) {
                                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1), audioAttributes);
                                    return;
                                }
                            }
                            if (jArr.length > 0) {
                                vibrator.vibrate(jArr, -1, audioAttributes);
                            } else {
                                if (view == null || i2 < 0) {
                                    return;
                                }
                                view.performHapticFeedback(i2, 2);
                            }
                        }
                    } catch (Throwable unused2) {
                        if (view == null || i2 < 0) {
                            return;
                        }
                        view.performHapticFeedback(i2, 2);
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public static void e(View view, wd2 wd2Var) {
        f = 0L;
        if (wd2Var != null && !wd2Var.a()) {
            d = 0L;
            d(view, wd2Var, nh4.k().c, false);
        }
        f = SystemClock.elapsedRealtime() + 250;
    }

    public static boolean f(Vibrator vibrator, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Boolean bool = (Boolean) hashMap.get(valueOf);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            z = vibrator.areAllPrimitivesSupported(i);
        } catch (Throwable unused) {
            z = false;
        }
        hashMap.put(Integer.valueOf(i), Boolean.valueOf(z));
        return z;
    }
}

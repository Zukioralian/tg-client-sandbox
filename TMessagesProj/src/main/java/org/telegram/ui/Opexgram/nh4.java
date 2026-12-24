package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

public abstract class nh4 {
    public static final int[] a;
    public static final LinkedHashMap<String, lh4> b;
    public static final AtomicLong c;
    public static SharedPreferences d;
    public static SharedPreferences.Editor e;
    public static volatile boolean f;
    public static volatile mh4 g;
    public static boolean h;
    public static int i;
    public static final boolean[] j;
    public static final wd2[] k;
    public static final tf4 l;

    static {
        a = new int[]{0, 50, 100, 160};
        LinkedHashMap<String, lh4> linkedHashMap = new LinkedHashMap<>();
        b = linkedHashMap;
        String a2 = "send_message";
        int i2 = R.string.OpexgramHapticSendMessage;
        wd2 wd2Var = wd2.t;
        e(a2, 0, i2, wd2Var, false);
        e("send_media", 0, R.string.OpexgramHapticSendMedia, wd2Var, false);
        String a3 = "attach_pick";
        int i3 = R.string.OpexgramHapticAttachPick;
        wd2 wd2Var2 = wd2.p;
        e(a3, 0, i3, wd2Var2, false);
        String a4 = "record_start";
        int i4 = R.string.OpexgramHapticRecordStart;
        wd2 wd2Var3 = wd2.v;
        e(a4, 0, i4, wd2Var3, false);
        String a5 = "record_lock";
        int i5 = R.string.OpexgramHapticRecordLock;
        wd2 wd2Var4 = wd2.x;
        e(a5, 0, i5, wd2Var4, false);
        String a6 = "record_cancel";
        int i6 = R.string.OpexgramHapticRecordCancel;
        wd2 wd2Var5 = wd2.F;
        e(a6, 0, i6, wd2Var5, false);
        String a7 = "record_mode";
        int i7 = R.string.OpexgramHapticRecordMode;
        wd2 wd2Var6 = wd2.r;
        e(a7, 0, i7, wd2Var6, false);
        e("text_limit", 0, R.string.OpexgramHapticTextLimit, wd2Var5, false);
        String a8 = "message_incoming";
        int i8 = R.string.OpexgramHapticMessageIncoming;
        wd2 wd2Var7 = wd2.s;
        e(a8, 1, i8, wd2Var7, false);
        e("reaction_set", 1, R.string.OpexgramHapticReactionSet, wd2Var3, false);
        e("select_message", 1, R.string.OpexgramHapticSelectMessage, wd2Var2, false);
        e("message_action", 1, R.string.OpexgramHapticMessageAction, wd2Var, false);
        e("swipe_reply", 1, R.string.OpexgramHapticSwipeReply, wd2Var3, false);
        e("tab_switch", 2, R.string.OpexgramHapticTabSwitch, wd2Var6, false);
        e("list_edge", 2, R.string.OpexgramHapticListEdge, wd2Var7, false);
        e("fast_scroll", 2, R.string.OpexgramHapticFastScroll, wd2Var2, true);
        e("pull_archive", 2, R.string.OpexgramHapticPullArchive, wd2Var3, false);
        e("back_gesture", 2, R.string.OpexgramHapticBackGesture, wd2Var6, false);
        e("account_switch", 2, R.string.OpexgramHapticAccountSwitch, wd2Var4, false);
        String a9 = "toggle_on";
        int i9 = R.string.OpexgramHapticToggleOn;
        wd2 wd2Var8 = wd2.y;
        e(a9, 3, i9, wd2Var8, false);
        String a10 = "toggle_off";
        int i10 = R.string.OpexgramHapticToggleOff;
        wd2 wd2Var9 = wd2.z;
        e(a10, 3, i10, wd2Var9, false);
        e("checkbox", 3, R.string.OpexgramHapticCheckbox, wd2Var6, false);
        e("slider_step", 3, R.string.OpexgramHapticSliderStep, wd2Var2, true);
        e("slider_edge", 3, R.string.OpexgramHapticSliderEdge, wd2Var6, false);
        e("menu_select", 3, R.string.OpexgramHapticMenuSelect, wd2Var, false);
        e("player_toggle", 4, R.string.OpexgramHapticPlayerToggle, wd2Var, false);
        e("player_track", 4, R.string.OpexgramHapticPlayerTrack, wd2Var6, false);
        e("player_seek", 4, R.string.OpexgramHapticPlayerSeek, wd2Var2, true);
        e("player_speed", 4, R.string.OpexgramHapticPlayerSpeed, wd2Var6, false);
        e("photo_swipe", 4, R.string.OpexgramHapticPhotoSwipe, wd2Var7, false);
        e("photo_dismiss", 4, R.string.OpexgramHapticPhotoDismiss, wd2Var6, false);
        e("zoom_edge", 4, R.string.OpexgramHapticZoomEdge, wd2Var7, true);
        e("camera_shutter", 4, R.string.OpexgramHapticCameraShutter, wd2.w, false);
        String a11 = "success";
        int i11 = R.string.OpexgramHapticSuccess;
        wd2 wd2Var10 = wd2.E;
        e(a11, 5, i11, wd2Var10, false);
        e("error", 5, R.string.OpexgramHapticError, wd2.G, false);
        e("call_connected", 5, R.string.OpexgramHapticCallConnected, wd2Var10, false);
        e("call_ended", 5, R.string.OpexgramHapticCallEnded, wd2Var9, false);
        e("ai_answer", 5, R.string.OpexgramHapticAiAnswer, wd2Var8, false);
        c = new AtomicLong(1L);
        h = true;
        i = 100;
        j = new boolean[linkedHashMap.size()];
        k = new wd2[linkedHashMap.size()];
        l = new tf4((byte) 7);
        for (lh4 lh4Var : linkedHashMap.values()) {
            boolean[] zArr = j;
            int i12 = lh4Var.f;
            zArr[i12] = true;
            k[i12] = lh4Var.d;
        }
    }

    public static void a() {
        c.incrementAndGet();
        tf4 tf4Var = l;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, 250L);
    }

    public static synchronized SharedPreferences.Editor b() {
        SharedPreferences.Editor editor;
        synchronized (nh4.class) {
            editor = e;
            if (editor == null) {
                editor = g().edit();
                e = editor;
            }
        }
        return editor;
    }

    public static wd2 c(String str) {
        lh4 lh4Var = (lh4) b.get(str);
        if (lh4Var == null) {
            return wd2.n;
        }
        d();
        return k[lh4Var.f];
    }

    public static void d() {
        if (f) {
            return;
        }
        synchronized (nh4.class) {
            if (f) {
                return;
            }
            try {
                SharedPreferences g2 = g();
                h = g2.getBoolean("enabled", true);
                i = Math.max(10, Math.min(200, g2.getInt("strength", 100)));
                for (lh4 lh4Var : b.values()) {
                    j[lh4Var.f] = g2.getBoolean("on_" + lh4Var.a, true);
                    wd2[] wd2VarArr = k;
                    int i2 = lh4Var.f;
                    String string = g2.getString("fx_" + lh4Var.a, null);
                    wd2 wd2Var = lh4Var.d;
                    if (string != null && !string.isEmpty()) {
                        wd2[] values = wd2.values();
                        int length = values.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                wd2 wd2Var2 = values[i3];
                                if (wd2Var2.name().equals(string)) {
                                    wd2Var = wd2Var2;
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    wd2VarArr[i2] = wd2Var;
                }
                f = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static void e(String str, int i2, int i3, wd2 wd2Var, boolean z) {
        LinkedHashMap<String, lh4> linkedHashMap = b;
        linkedHashMap.put(str, new lh4(str, i2, i3, wd2Var, z, linkedHashMap.size()));
    }

    public static synchronized void f() {
        synchronized (nh4.class) {
            AndroidUtilities.cancelRunOnUIThread(l);
            SharedPreferences.Editor editor = e;
            if (editor != null) {
                editor.apply();
                e = null;
            }
        }
    }

    public static synchronized SharedPreferences g() {
        SharedPreferences sharedPreferences;
        synchronized (nh4.class) {
            sharedPreferences = d;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_haptics", 0);
                d = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void h() {
        Exception e = null;
        d();
        synchronized (nh4.class) {
            h = true;
            i = 100;
            for (lh4 lh4Var : b.values()) {
                boolean[] zArr = j;
                int i2 = lh4Var.f;
                zArr[i2] = true;
                k[i2] = lh4Var.d;
            }
            e = null;
        }
        try {
            g().edit().clear().apply();
        } catch (Throwable unused) {
        }
        c.incrementAndGet();
    }

    public static void i(boolean z) {
        d();
        if (h == z) {
            return;
        }
        h = z;
        b().putBoolean("enabled", z);
        a();
    }

    public static void j(String str, boolean z) {
        lh4 lh4Var = (lh4) b.get(str);
        if (lh4Var != null) {
            d();
            int i2 = lh4Var.f;
            boolean[] zArr = j;
            if (zArr[i2] == z) {
                return;
            }
            zArr[i2] = z;
            b().putBoolean("on_".concat(str), z);
            a();
        }
    }

    public static mh4 k() {
        long j2 = c.get();
        mh4 mh4Var = g;
        if (mh4Var != null && mh4Var.a == j2) {
            return mh4Var;
        }
        mh4 mh4Var2 = new mh4(j2);
        g = mh4Var2;
        return mh4Var2;
    }
}

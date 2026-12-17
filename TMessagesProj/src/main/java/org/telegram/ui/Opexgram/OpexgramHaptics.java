package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.HapticFeedbackConstants;
import android.view.View;

import org.telegram.messenger.ApplicationLoader;

public final class OpexgramHaptics {

    private static SharedPreferences prefs;
    private static boolean enabled = true;
    private static int intensity = 100;
    private static boolean loaded = false;

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_haptics", 0);
        }
        return prefs;
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            SharedPreferences p = getPrefs();
            enabled = p.getBoolean("enabled", true);
            intensity = Math.max(10, Math.min(200, p.getInt("intensity", 100)));
        } catch (Throwable ignore) {
        }
    }

    public static synchronized boolean isEnabled() {
        ensureLoaded();
        return enabled;
    }

    public static synchronized void setEnabled(boolean value) {
        ensureLoaded();
        enabled = value;
        getPrefs().edit().putBoolean("enabled", value).apply();
    }

    public static synchronized int getIntensity() {
        ensureLoaded();
        return intensity;
    }

    public static synchronized void setIntensity(int value) {
        ensureLoaded();
        intensity = Math.max(10, Math.min(200, value));
        getPrefs().edit().putInt("intensity", intensity).apply();
    }

    public static void perform(View view, OpexgramHapticEffect effect) {
        if (!isEnabled() || effect == null || effect.isNone()) {
            return;
        }
        try {
            Context context = view != null ? view.getContext() : ApplicationLoader.applicationContext;
            Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
            if (vibrator != null && vibrator.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && effect.primitives.length > 0) {
                    VibrationEffect.Composition comp = VibrationEffect.startComposition();
                    float mult = getIntensity() / 100f;
                    for (int i = 0; i < effect.primitives.length; i++) {
                        float scale = Math.max(0.05f, Math.min(1f, effect.scales[i] * mult));
                        comp.addPrimitive(effect.primitives[i], scale, effect.delays[i]);
                    }
                    vibrator.vibrate(comp.compose());
                    return;
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && effect.timings.length > 0) {
                    int[] amps = new int[effect.amplitudes.length];
                    float mult = getIntensity() / 100f;
                    for (int i = 0; i < amps.length; i++) {
                        amps[i] = effect.amplitudes[i] == 0 ? 0 : Math.max(1, Math.min(255, Math.round(effect.amplitudes[i] * mult)));
                    }
                    vibrator.vibrate(VibrationEffect.createWaveform(effect.timings, amps, -1));
                    return;
                }
            }
            if (view != null && effect.fallbackConstant >= 0) {
                view.performHapticFeedback(effect.fallbackConstant, HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING);
            }
        } catch (Throwable ignore) {
        }
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;

public enum OpexgramHapticEffect {
    NONE(R.string.OpexgramHapticEffectNone, new int[0], new float[0], new int[0], -1, new long[0], new int[0], -1),
    SELECTION(R.string.OpexgramHapticEffectSelection, new int[]{7}, new float[]{0.3f}, new int[]{0}, 2, new long[]{2}, new int[]{60}, 9),
    TICK(R.string.OpexgramHapticEffectTick, new int[]{7}, new float[]{0.55f}, new int[]{0}, 2, new long[]{7}, new int[]{95}, 3),
    SOFT(R.string.OpexgramHapticEffectSoft, new int[]{8}, new float[]{0.65f}, new int[]{0}, 2, new long[]{12}, new int[]{110}, 3),
    CLICK(R.string.OpexgramHapticEffectClick, new int[]{1}, new float[]{0.6f}, new int[]{0}, 0, new long[]{7}, new int[]{150}, 3),
    RIGID(R.string.OpexgramHapticEffectRigid, new int[]{1}, new float[]{0.95f}, new int[]{0}, 0, new long[]{3}, new int[]{225}, 3),
    HEAVY(R.string.OpexgramHapticEffectHeavy, new int[]{2}, new float[]{1.0f}, new int[]{0}, 5, new long[]{9}, new int[]{255}, 0),
    DOUBLE(R.string.OpexgramHapticEffectDouble, new int[]{1, 1}, new float[]{0.6f, 0.6f}, new int[]{0, 70}, 1, new long[]{7, 60, 7}, new int[]{150, 0, 150}, 3),
    RISE(R.string.OpexgramHapticEffectRise, new int[]{4}, new float[]{0.6f}, new int[]{0}, 0, new long[]{10, 10, 10, 12}, new int[]{60, 110, 175, 235}, 3),
    FALL(R.string.OpexgramHapticEffectFall, new int[]{6}, new float[]{0.6f}, new int[]{0}, 2, new long[]{12, 10, 10, 10}, new int[]{235, 175, 110, 60}, 3),
    SUCCESS(R.string.OpexgramHapticEffectSuccess, new int[]{4, 1}, new float[]{0.4f, 0.75f}, new int[]{0, 0}, 0, new long[]{14, 65, 14}, new int[]{175, 0, 255}, 3),
    WARNING(R.string.OpexgramHapticEffectWarning, new int[]{1, 7}, new float[]{0.8f, 0.5f}, new int[]{0, 80}, 1, new long[]{14, 64, 14}, new int[]{225, 0, 175}, 0),
    ERROR(R.string.OpexgramHapticEffectError, new int[]{1, 1, 1}, new float[]{0.75f, 0.75f, 1.0f}, new int[]{0, 60, 60}, 1, new long[]{14, 48, 14, 48, 20}, new int[]{200, 0, 200, 0, 255}, 0);

    public final int titleRes;
    public final int[] primitives;
    public final float[] scales;
    public final int[] delays;
    public final int prebakedEffect;
    public final long[] timings;
    public final int[] amplitudes;
    public final int fallbackConstant;

    OpexgramHapticEffect(int titleRes, int[] primitives, float[] scales, int[] delays, int prebakedEffect, long[] timings, int[] amplitudes, int fallbackConstant) {
        this.titleRes = titleRes;
        this.primitives = primitives;
        this.scales = scales;
        this.delays = delays;
        this.prebakedEffect = prebakedEffect;
        this.timings = timings;
        this.amplitudes = amplitudes;
        this.fallbackConstant = fallbackConstant;
    }

    public boolean isNone() {
        return this == NONE;
    }
}

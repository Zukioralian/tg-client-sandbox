package org.telegram.messenger;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/**
 * Shape helpers used by the Opexgram unified rounding feature.
 * Mirrors the original {@code eh5} helper class.
 */
public final class OpexgramShapes {

    private static final ThreadLocal<RectF> rectTmp = ThreadLocal.withInitial(RectF::new);

    private OpexgramShapes() {
    }

    /** Whether the avatar category currently has a non-default rounding value. Mirrors {@code eh5.c}. */
    public static boolean isAvatarRounded() {
        OpexgramRounding.load();
        return OpexgramRounding.isEnabled()
            && OpexgramRounding.getCategoryValue(OpexgramRounding.CATEGORY_AVATARS)
                < OpexgramRounding.getMaxValue();
    }

    /** Rounded radius for a circle of the given pixel radius (avatar category). */
    public static float roundCircleRadius(float radiusPx) {
        return OpexgramRounding.apply(radiusPx, OpexgramRounding.CATEGORY_AVATARS);
    }

    /**
     * Adds either a full circle or a rounded square to the path, depending on
     * the rounding radius. Mirrors {@code eh5.a}.
     */
    public static void pathCircle(Path path, float cx, float cy, float radius, float roundedRadius) {
        if (roundedRadius >= radius) {
            path.addCircle(cx, cy, radius, Path.Direction.CW);
            return;
        }
        RectF rect = rectTmp.get();
        rect.set(cx - radius, cy - radius, cx + radius, cy + radius);
        path.addRoundRect(rect, roundedRadius, roundedRadius, Path.Direction.CW);
    }

    /**
     * Draws a circle whose outline is rounded by the unified rounding setting.
     * Mirrors {@code eh5.d}.
     */
    public static void drawCircle(Canvas canvas, float cx, float cy, float radius, Paint paint) {
        final float roundedRadius = roundCircleRadius(radius);
        if (roundedRadius >= radius) {
            canvas.drawCircle(cx, cy, radius, paint);
            return;
        }
        RectF rect = rectTmp.get();
        rect.set(cx - radius, cy - radius, cx + radius, cy + radius);
        canvas.drawRoundRect(rect, roundedRadius, roundedRadius, paint);
    }

    /** Default input panel corner radius in dp (category: input). Mirrors {@code eh5.e}. */
    public static float inputRadiusDp() {
        return OpexgramRounding.apply(AndroidUtilities.dpf2(22), OpexgramRounding.CATEGORY_INPUT) / AndroidUtilities.density;
    }

    /** Sheet corner radius in pixels. Mirrors {@code eh5.g}. */
    public static int sheetRadiusPx() {
        OpexgramRounding.load();
        if (!OpexgramRounding.isEnabled()) {
            return AndroidUtilities.dp(10);
        }
        return OpexgramRounding.apply(AndroidUtilities.dp(22), OpexgramRounding.CATEGORY_SHEETS);
    }

    /** Returns the default radius unless rounding is enabled. Mirrors {@code eh5.f}. */
    public static int radiusPx(int defaultPx) {
        OpexgramRounding.load();
        if (!OpexgramRounding.isEnabled()) {
            return defaultPx;
        }
        return sheetRadiusPx();
    }

    /** Sheet corner radius in dp. Mirrors {@code eh5.h}. */
    public static float sheetRadiusDp(float defaultDp) {
        OpexgramRounding.load();
        if (!OpexgramRounding.isEnabled()) {
            return defaultDp;
        }
        return sheetRadiusPx() / AndroidUtilities.density;
    }
}

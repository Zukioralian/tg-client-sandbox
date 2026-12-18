package org.telegram.ui.Opexgram;

import android.graphics.Color;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundColorProvider;

/** Port of s43.java: tints the glass background by the chat box contrast setting. */
public final class OpexgramGlassColorProvider implements BlurredBackgroundColorProvider {

    public final BlurredBackgroundColorProvider a;
    public final Theme.ResourcesProvider b;

    public OpexgramGlassColorProvider(BlurredBackgroundColorProvider provider, Theme.ResourcesProvider resourcesProvider) {
        this.a = provider;
        this.b = resourcesProvider;
    }

    @Override
    public int getBackgroundColor() {
        int backgroundColor = a.getBackgroundColor();
        int color = Theme.getColor(Theme.key_glass_defaultIcon, b);
        float factor = (OpexgramChatBox.getContrast() / 100.0f) * 0.25f;
        return blendARGB(factor, backgroundColor, setAlpha(color, Color.alpha(backgroundColor)));
    }

    @Override
    public int getOutlineColor() {
        return a.getOutlineColor();
    }

    @Override
    public int getOutlineShadowColor() {
        return a.getOutlineShadowColor();
    }

    @Override
    public float getOutlineWidth() {
        return a.getOutlineWidth();
    }

    @Override
    public int getShadowColor() {
        return a.getShadowColor();
    }

    @Override
    public float getShadowDyOverride() {
        return a.getShadowDyOverride();
    }

    @Override
    public float getShadowRadiusOverride() {
        return a.getShadowRadiusOverride();
    }

    @Override
    public int getStrokeColorBottom() {
        return a.getStrokeColorBottom();
    }

    @Override
    public int getStrokeColorTop() {
        return a.getStrokeColorTop();
    }

    /** Port of cw0.o(color, alpha): replaces the alpha component. */
    public static int setAlpha(int color, int alpha) {
        return (color & 0x00ffffff) | ((alpha & 0xff) << 24);
    }

    /** Port of cw0.f(factor, color1, color2): ARGB interpolation. */
    public static int blendARGB(float factor, int color1, int color2) {
        float f = 1.0f - factor;
        int a = (int) ((Color.alpha(color1) * f) + (Color.alpha(color2) * factor));
        int r = (int) ((Color.red(color1) * f) + (Color.red(color2) * factor));
        int g = (int) ((Color.green(color1) * f) + (Color.green(color2) * factor));
        int b = (int) ((Color.blue(color1) * f) + (Color.blue(color2) * factor));
        return Color.argb(a, r, g, b);
    }
}

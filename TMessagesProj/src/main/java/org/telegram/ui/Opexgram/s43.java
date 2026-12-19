package org.telegram.ui.Opexgram;

import android.graphics.Color;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundColorProvider;

public final class s43 implements BlurredBackgroundColorProvider {
    public final BlurredBackgroundColorProvider a;
    public final Theme.ResourcesProvider b;

    public s43(BlurredBackgroundColorProvider blurredBackgroundColorProvider, Theme.ResourcesProvider resourcesProvider) {
        this.a = blurredBackgroundColorProvider;
        this.b = resourcesProvider;
    }

    @Override
    public int getBackgroundColor() {
        int i = this.a.getBackgroundColor();
        int i2 = Theme.getColor(Theme.key_glass_defaultIcon, this.b);
        xe4.d();
        return cw0.f((xe4.g / 100.0f) * 0.25f, i, cw0.o(i2, Color.alpha(i)));
    }

    @Override
    public int getOutlineColor() {
        return this.a.getOutlineColor();
    }

    @Override
    public int getOutlineShadowColor() {
        return this.a.getOutlineShadowColor();
    }

    @Override
    public float getOutlineWidth() {
        return this.a.getOutlineWidth();
    }

    @Override
    public int getShadowColor() {
        return this.a.getShadowColor();
    }

    @Override
    public float getShadowDyOverride() {
        return this.a.getShadowDyOverride();
    }

    @Override
    public float getShadowRadiusOverride() {
        return this.a.getShadowRadiusOverride();
    }

    @Override
    public int getStrokeColorBottom() {
        return this.a.getStrokeColorBottom();
    }

    @Override
    public int getStrokeColorTop() {
        return this.a.getStrokeColorTop();
    }
}

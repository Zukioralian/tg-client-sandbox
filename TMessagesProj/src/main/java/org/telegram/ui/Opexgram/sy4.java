package org.telegram.ui.Opexgram;
import android.graphics.Color;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;

public final class sy4 extends BlurredBackgroundProviderBuilder {
    public final /* synthetic */ Theme.ResourcesProvider a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy4(Theme.ResourcesProvider resourcesProvider, Theme.ResourcesProvider resourcesProvider2) {
        super(resourcesProvider);
        this.a = resourcesProvider2;
    }

    public final int getOutlineColor() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        if (Theme.isCompactMode(resourcesProvider)) {
            return Theme.getColor(Theme.key_chat_compact_glassOutline, resourcesProvider);
        }
        return 0;
    }

    public final int getOutlineShadowColor() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        if (Theme.isCompactMode(resourcesProvider)) {
            return Theme.getColor(Theme.key_chat_compact_glassHairline, resourcesProvider);
        }
        return 0;
    }

    public final float getOutlineWidth() {
        if (Theme.isCompactMode(this.a)) {
            return AndroidUtilities.dpf2(0.6f);
        }
        return 0.0f;
    }

    public final int getShadowColor() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        return Theme.isCompactMode(resourcesProvider) ? Theme.getColor(Theme.key_chat_compact_glassShadow, resourcesProvider) : super.getShadowColor();
    }

    public final float getShadowDy() {
        return Theme.isCompactMode(this.a) ? AndroidUtilities.dpf2(1.0f) : super.getShadowDy();
    }

    public final float getShadowDyOverride() {
        if (Theme.isCompactMode(this.a)) {
            return AndroidUtilities.dpf2(1.0f);
        }
        return -1.0f;
    }

    public final float getShadowRadius() {
        return Theme.isCompactMode(this.a) ? AndroidUtilities.dpf2(2.25f) : super.getShadowRadius();
    }

    public final float getShadowRadiusOverride() {
        if (Theme.isCompactMode(this.a)) {
            return AndroidUtilities.dpf2(2.25f);
        }
        return -1.0f;
    }

    public final int getStrokeColorBottom() {
        int strokeColorBottom = super.getStrokeColorBottom();
        Theme.ResourcesProvider resourcesProvider = this.a;
        if (!Theme.isCompactMode(resourcesProvider) || Color.alpha(Theme.getColor(Theme.key_chat_compact_glassOutline, resourcesProvider)) == 0) {
            return strokeColorBottom;
        }
        return 0;
    }

    public final int getStrokeColorTop() {
        int strokeColorTop = super.getStrokeColorTop();
        Theme.ResourcesProvider resourcesProvider = this.a;
        if (!Theme.isCompactMode(resourcesProvider) || Color.alpha(Theme.getColor(Theme.key_chat_compact_glassOutline, resourcesProvider)) == 0) {
            return strokeColorTop;
        }
        return 0;
    }
}

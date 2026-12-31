package org.telegram.ui.ActionBar;

import org.telegram.ui.Opexgram.fk7;
import org.telegram.ui.Opexgram.gw3;
import org.telegram.ui.Opexgram.y43;

public final class MonetTheme {
    private static final String[][] PREVIEW = {
            {"n1_50", "n1_10", "a1_600"},
            {"n1_900", "n1_800", "a1_200"},
            {"mBlack", "n1_800", "a1_200"}
    };
    private MonetTheme() {
    }

    public static boolean isMonetTheme(Theme.ThemeInfo theme) {
        return theme != null && isMonetAsset(theme.assetName);
    }

    public static int currentVariant() {
        Theme.ThemeInfo theme = Theme.getActiveTheme();
        return isMonetTheme(theme) ? variantOf(theme.assetName) : -1;
    }

    public static void updatePreviewColors(Theme.ThemeInfo theme) {
        if (!isMonetTheme(theme)) {
            return;
        }
        String[] preview = PREVIEW[variantOf(theme.assetName)];
        y43 palette = fk7.a;
        theme.setPreviewBackgroundColor(gw3.d(preview[0], palette));
        theme.setPreviewInColor(gw3.d(preview[1], palette));
        theme.setPreviewOutColor(gw3.d(preview[2], palette));
    }

    private static int variantOf(String assetName) {
        if ("monet_black.attheme".equals(assetName)) {
            return 2;
        }
        return "monet_dark.attheme".equals(assetName) ? 1 : 0;
    }

    private static boolean isMonetAsset(String assetName) {
        return "monet_light.attheme".equals(assetName)
                || "monet_dark.attheme".equals(assetName)
                || "monet_black.attheme".equals(assetName);
    }
}

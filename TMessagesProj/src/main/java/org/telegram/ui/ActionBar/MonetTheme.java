package org.telegram.ui.ActionBar;

public final class MonetTheme {
    private MonetTheme() {
    }

    public static boolean isMonetTheme(Theme.ThemeInfo theme) {
        return theme != null && isMonetAsset(theme.assetName);
    }

    public static int currentVariant() {
        Theme.ThemeInfo theme = Theme.getActiveTheme();
        if (theme == null || !isMonetAsset(theme.assetName)) {
            return -1;
        }
        if ("monet_black.attheme".equals(theme.assetName)) {
            return 2;
        }
        return "monet_dark.attheme".equals(theme.assetName) ? 1 : 0;
    }

    private static boolean isMonetAsset(String assetName) {
        return "monet_light.attheme".equals(assetName)
                || "monet_dark.attheme".equals(assetName)
                || "monet_black.attheme".equals(assetName);
    }
}

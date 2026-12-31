package org.telegram.ui.ActionBar;

import org.telegram.messenger.R;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.SparseArray;
import org.telegram.ui.Opexgram.fk7;
import org.telegram.ui.Opexgram.gw3;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SvgHelper;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

/* loaded from: classes3.dex */
public abstract class MonetAccentHelper {
    private static final int[] ACCENT_IDS = {91, 90, 89};
    private static Bitmap fallbackPatternBitmap;
    private static int fallbackPatternHeight;
    private static int fallbackPatternWidth;

    public static void appendAccentOptions(Theme.ThemeInfo themeInfo) {
        if (themeInfo == null || themeInfo.themeAccentsMap == null || themeInfo.themeAccents == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr = ACCENT_IDS;
            if (i >= iArr.length) {
                return;
            }
            ensureAccent(themeInfo, iArr[i], i);
            i++;
        }
    }

    private static long changeWallpaperColor(Theme.ThemeInfo themeInfo, int i, long j) {
        if (j == 0 || j == 4294967296L) {
            return 0L;
        }
        int i2 = themeInfo.accentBaseColor;
        if (i == 0 || i2 == 0 || i == i2) {
            return j;
        }
        float[] baseHsv = new float[3];
        float[] accentHsv = new float[3];
        Color.colorToHSV(i2, baseHsv);
        Color.colorToHSV(i, accentHsv);
        int i3 = (int) j;
        return Theme.changeColorAccent(baseHsv, accentHsv, i3, themeInfo.isDark(), i3);
    }

    public static int countLeadingMonetAccents(ArrayList<Theme.ThemeAccent> arrayList) {
        if (arrayList == null) {
            return 0;
        }
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size && isMonetAccent(arrayList.get(i2)); i2++) {
            i++;
        }
        return i;
    }

    public static MotionBackgroundDrawable createFallbackPatternDrawable(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7) {
        MotionBackgroundDrawable motionBackgroundDrawable;
        if (i2 == 0) {
            motionBackgroundDrawable = new MotionBackgroundDrawable(i, i, i, i, i5, z);
        } else {
            motionBackgroundDrawable = (i3 == 0 && i4 == 0) ? new MotionBackgroundDrawable(i, i2, i, i2, i5, z) : new MotionBackgroundDrawable(i, i2, i3, i4, i5, z);
        }
        motionBackgroundDrawable.setPhase(i7);
        motionBackgroundDrawable.setPatternBitmap(i6, getFallbackPatternBitmap());
        motionBackgroundDrawable.setPatternColorFilter(motionBackgroundDrawable.getPatternColor());
        return motionBackgroundDrawable;
    }

    private static void ensureAccent(Theme.ThemeInfo themeInfo, int i, int i2) {
        Theme.ThemeAccent themeAccent = themeInfo.themeAccentsMap.get(i);
        if (themeAccent == null) {
            themeAccent = new Theme.ThemeAccent();
            themeAccent.id = i;
            themeAccent.parentTheme = themeInfo;
            themeInfo.themeAccentsMap.put(i, themeAccent);
            themeInfo.themeAccents.add(themeAccent);
            themeInfo.defaultAccentCount++;
        }
        fillAccentValues(themeInfo, themeAccent, i2, false);
    }

    private static boolean fillAccentValues(Theme.ThemeInfo themeInfo, Theme.ThemeAccent themeAccent, int i, boolean z) {
        boolean isDark = themeInfo.isDark();
        Pattern pattern = gw3.a;
        int a = fk7.a(i, isDark ? 80 : 40);
        Theme.ThemeAccent sourceAccent = getSourceAccent(themeInfo, themeAccent.id);
        themeAccent.accentColor = a;
        themeAccent.accentColor2 = 0;
        themeAccent.myMessagesAccentColor = a;
        themeAccent.myMessagesGradientAccentColor1 = 0;
        themeAccent.myMessagesGradientAccentColor2 = 0;
        themeAccent.myMessagesGradientAccentColor3 = 0;
        themeAccent.myMessagesAnimated = false;
        fillWallpaperValues(themeInfo, themeAccent, sourceAccent, a);
        if (sourceAccent != null && !TextUtils.isEmpty(sourceAccent.patternSlug)) {
            themeAccent.patternSlug = sourceAccent.patternSlug;
            themeAccent.patternIntensity = sourceAccent.patternIntensity;
            themeAccent.patternMotion = sourceAccent.patternMotion;
        } else if (themeInfo.firstAccentIsDefault) {
            themeAccent.patternSlug = "__monet_default_pattern__";
            themeAccent.patternIntensity = 0.34f;
            themeAccent.patternMotion = false;
        } else {
            themeAccent.patternSlug = "";
            themeAccent.patternIntensity = 0.0f;
            themeAccent.patternMotion = false;
        }
        return z && hasRemotePatternWallpaper(themeAccent);
    }

    private static void fillWallpaperValues(Theme.ThemeInfo themeInfo, Theme.ThemeAccent themeAccent, Theme.ThemeAccent themeAccent2, int i) {
        if (themeAccent2 == null || !hasWallpaperColors(themeAccent2)) {
            themeAccent.backgroundOverrideColor = 0L;
            themeAccent.backgroundGradientOverrideColor1 = 0L;
            themeAccent.backgroundGradientOverrideColor2 = 0L;
            themeAccent.backgroundGradientOverrideColor3 = 0L;
            themeAccent.backgroundRotation = 45;
            return;
        }
        themeAccent.backgroundOverrideColor = changeWallpaperColor(themeInfo, i, themeAccent2.backgroundOverrideColor);
        themeAccent.backgroundGradientOverrideColor1 = changeWallpaperColor(themeInfo, i, themeAccent2.backgroundGradientOverrideColor1);
        themeAccent.backgroundGradientOverrideColor2 = changeWallpaperColor(themeInfo, i, themeAccent2.backgroundGradientOverrideColor2);
        themeAccent.backgroundGradientOverrideColor3 = changeWallpaperColor(themeInfo, i, themeAccent2.backgroundGradientOverrideColor3);
        themeAccent.backgroundRotation = themeAccent2.backgroundRotation;
    }

    private static Bitmap getFallbackPatternBitmap() {
        Bitmap bitmap;
        Point point = AndroidUtilities.displaySize;
        int max = Math.max(1, Math.min(point.x, point.y));
        Point point2 = AndroidUtilities.displaySize;
        int max2 = Math.max(1, Math.max(point2.x, point2.y));
        synchronized (MonetAccentHelper.class) {
            Bitmap bitmap2 = fallbackPatternBitmap;
            if (bitmap2 == null || bitmap2.isRecycled() || fallbackPatternWidth != max || fallbackPatternHeight != max2) {
                fallbackPatternBitmap = SvgHelper.getBitmap(R.raw.default_pattern, max, max2, -16777216);
                fallbackPatternWidth = max;
                fallbackPatternHeight = max2;
            }
            bitmap = fallbackPatternBitmap;
        }
        return bitmap;
    }

    private static Theme.ThemeAccent getSourceAccent(Theme.ThemeInfo themeInfo, int i) {
        SparseArray<Theme.ThemeAccent> sparseArray = themeInfo.themeAccentsMap;
        if (sparseArray != null && themeInfo.themeAccents != null) {
            Theme.ThemeAccent themeAccent = sparseArray.get(themeInfo.firstAccentIsDefault ? Theme.DEFALT_THEME_ACCENT_ID : 0);
            if (themeAccent != null && themeAccent.id != i) {
                return themeAccent;
            }
            int size = themeInfo.themeAccents.size();
            for (int i2 = 0; i2 < size; i2++) {
                Theme.ThemeAccent themeAccent2 = themeInfo.themeAccents.get(i2);
                if (!isMonetAccent(themeAccent2) && themeAccent2.id != i) {
                    return themeAccent2;
                }
            }
        }
        return null;
    }

    public static boolean hasRemotePatternWallpaper(Theme.ThemeAccent themeAccent) {
        return (themeAccent == null || TextUtils.isEmpty(themeAccent.patternSlug) || isFallbackPattern(themeAccent)) ? false : true;
    }

    private static boolean hasWallpaperColors(Theme.ThemeAccent themeAccent) {
        return (themeAccent.backgroundOverrideColor == 0 && themeAccent.backgroundGradientOverrideColor1 == 0 && themeAccent.backgroundGradientOverrideColor2 == 0 && themeAccent.backgroundGradientOverrideColor3 == 0) ? false : true;
    }

    public static boolean isFallbackPattern(Theme.ThemeAccent themeAccent) {
        return themeAccent != null && "__monet_default_pattern__".equals(themeAccent.patternSlug);
    }

    public static boolean isMonetAccent(Theme.ThemeAccent themeAccent) {
        if (themeAccent == null) {
            return false;
        }
        for (int i : ACCENT_IDS) {
            if (themeAccent.id == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean refresh(Theme.ThemeInfo themeInfo) {
        if (themeInfo == null) {
            return false;
        }
        boolean refreshAccents = refreshAccents(themeInfo);
        MonetTheme.updatePreviewColors(themeInfo);
        return refreshAccents;
    }

    private static boolean refreshAccents(Theme.ThemeInfo themeInfo) {
        int i = 0;
        if (themeInfo.themeAccentsMap == null) {
            return false;
        }
        boolean z = false;
        while (true) {
            int[] iArr = ACCENT_IDS;
            if (i >= iArr.length) {
                return z;
            }
            Theme.ThemeAccent themeAccent = themeInfo.themeAccentsMap.get(iArr[i]);
            if (themeAccent != null) {
                z |= fillAccentValues(themeInfo, themeAccent, i, true);
            }
            i++;
        }
    }
}

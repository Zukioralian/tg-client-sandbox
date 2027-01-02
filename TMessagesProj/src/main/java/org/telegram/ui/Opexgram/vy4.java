package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.utils.glass.source.GlassSourceBitmap;

public abstract class vy4 {
    public static GlassSourceBitmap a;
    public static Bitmap b;
    public static long c;
    public static final tf4 d = new tf4((byte) 22);

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ty4 a(View view, uy4 uy4Var, Theme.ResourcesProvider resourcesProvider) {
        GlassSourceBitmap glassSourceBitmap = null;
        int i;
        int i2;
        Bitmap bitmap;
        int i3 = 0;
        char c2 = !SharedConfig.popupGlass ? (char) 0 : (LiteMode.isEnabled(262144) || LiteMode.isEnabled(256)) ? (char) 2 : (char) 1;
        if (c2 != 0) {
            if (!AndroidUtilities.makingGlobalBlurBitmap) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (a == null || (bitmap = b) == null || bitmap.isRecycled() || elapsedRealtime - c >= 250) {
                    Bitmap[] bitmapArr = new Bitmap[1];
                    AndroidUtilities.makeGlobalBlurBitmap(new kc4(bitmapArr, (byte) 13), 15.0f);
                    if (bitmapArr[0] != null) {
                        GlassSourceBitmap glassSourceBitmap2 = new GlassSourceBitmap();
                        glassSourceBitmap2.setBitmap(bitmapArr[0]);
                        Matrix matrix = new Matrix();
                        matrix.setScale(15.0f, 15.0f);
                        glassSourceBitmap2.setMatrix(matrix);
                        a = glassSourceBitmap2;
                        b = bitmapArr[0];
                        c = elapsedRealtime;
                        tf4 tf4Var = d;
                        AndroidUtilities.cancelRunOnUIThread(tf4Var);
                        AndroidUtilities.runOnUIThread(tf4Var, 250L);
                        glassSourceBitmap = glassSourceBitmap2;
                    }
                } else {
                    glassSourceBitmap = a;
                }
                if (glassSourceBitmap != null) {
                    BlurredBackgroundDrawable blurredBackgroundDrawable = new BlurredBackgroundDrawable(glassSourceBitmap);
                    boolean z = c2 == 2;
                    BlurredBackgroundProviderBuilder backgroundColor = new sy4(resourcesProvider, resourcesProvider).setBackgroundColor(new f60((byte) 10, uy4Var, z));
                    int i4 = -1;
                    if (z) {
                        i = 553648127;
                        i2 = -1;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    BlurredBackgroundProviderBuilder strokeColorTop = backgroundColor.setStrokeColorTop(i2, i);
                    if (z) {
                        i3 = 352321535;
                    } else {
                        i4 = 0;
                    }
                    blurredBackgroundDrawable.setColorProvider(strokeColorTop.setStrokeColorBottom(i4, i3).setStrokeWidth(AndroidUtilities.dpf2(0.55f), AndroidUtilities.dpf2(0.55f)).setShadowColor(372454195, 536870912).setShadowLayer(AndroidUtilities.dpf2(8.0f), 0.0f, AndroidUtilities.dpf2(2.3333333f)).build());
                    blurredBackgroundDrawable.setRadius(eh5.g());
                    blurredBackgroundDrawable.setPadding(AndroidUtilities.dp(8.0f));
                    blurredBackgroundDrawable.setHasPadding(true);
                    return new ty4(view, blurredBackgroundDrawable, uy4Var);
                }
            }
            glassSourceBitmap = null;
            if (glassSourceBitmap != null) {
            }
        }
        return null;
    }

    public static boolean b() {
        if (!SharedConfig.popupGlass) {
            return false;
        }
        if (LiteMode.isEnabled(262144)) {
            return true;
        }
        LiteMode.isEnabled(256);
        return true;
    }

    public static void c(ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout, Theme.ResourcesProvider resourcesProvider) {
        if (actionBarPopupWindowLayout == null || actionBarPopupWindowLayout.getStockBackgroundDrawable() == null || actionBarPopupWindowLayout.hasOwnBackground() || actionBarPopupWindowLayout.isOnGlass()) {
            return;
        }
        ty4 a2 = a(actionBarPopupWindowLayout, new gs4((Object) actionBarPopupWindowLayout, (byte) 11), resourcesProvider);
        actionBarPopupWindowLayout.setGlassBackground(a2);
        int multAlpha = Theme.multAlpha(Theme.getColor(Theme.key_actionBarDefaultSubmenuItem, resourcesProvider), 0.06f);
        for (int i = 0; i < actionBarPopupWindowLayout.getItemsCount(); i++) {
            View itemAt = actionBarPopupWindowLayout.getItemAt(i);
            if (itemAt instanceof ActionBarPopupWindow.GapView) {
                ((ActionBarPopupWindow.GapView) itemAt).setOnGlass(a2 != null, multAlpha);
            }
        }
    }

    public static void d(View view) {
        if (view == null || !b()) {
            return;
        }
        if (view instanceof ActionBarPopupWindow.ActionBarPopupWindowLayout) {
            ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = (ActionBarPopupWindow.ActionBarPopupWindowLayout) view;
            c(actionBarPopupWindowLayout, actionBarPopupWindowLayout.getResourcesProvider());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                d(viewGroup.getChildAt(i));
            }
        }
    }

    public static void e(View view) {
        if (view != null) {
            if (view instanceof ActionBarPopupWindow.ActionBarPopupWindowLayout) {
                ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = (ActionBarPopupWindow.ActionBarPopupWindowLayout) view;
                if (actionBarPopupWindowLayout.isOnGlass()) {
                    actionBarPopupWindowLayout.setGlassBackground(null);
                    for (int i = 0; i < actionBarPopupWindowLayout.getItemsCount(); i++) {
                        View itemAt = actionBarPopupWindowLayout.getItemAt(i);
                        if (itemAt instanceof ActionBarPopupWindow.GapView) {
                            ((ActionBarPopupWindow.GapView) itemAt).setOnGlass(false, 0);
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    e(viewGroup.getChildAt(i2));
                }
            }
        }
    }
}

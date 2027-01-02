package org.telegram.ui.Opexgram;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public abstract /* synthetic */ class of4 {
    public static int A(float f, int i, int i2) {
        return Math.max(i2, i - AndroidUtilities.dp(f));
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int C(float f, int i, int i2) {
        return Math.min(i2, i - AndroidUtilities.dp(f));
    }

    public static float D(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) * f3);
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | ConnectionsManager.RequestFlagNeedQuickAck | i4;
    }

    public static boolean b(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static float d(RectF rectF, float f, float f2) {
        return (rectF.height() * f) + f2;
    }

    public static float e(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int f(float f, int i, int i2) {
        return (AndroidUtilities.dp(f) * i) + i2;
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static int h(int i, int i2, int i3, long j) {
        return uf4.b(uf4.j(i, decode(j)), i2, i3);
    }

    public static SharedPreferences.Editor i(int i) {
        return MessagesController.getInstance(i).getMainSettings().edit();
    }

    public static SharedPreferences j(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Bundle k(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        return bundle;
    }

    public static Bundle l(long j, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(str, j);
        return bundle;
    }

    public static LinearLayout m(Context context, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static TextView n(Context context, int i, float f) {
        TextView textView = new TextView(context);
        textView.setTextSize(i, f);
        return textView;
    }

    public static TextView o(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static String p(int i, HashMap hashMap, String str, long j) {
        hashMap.put(str, Integer.valueOf(i));
        return decode(j);
    }

    public static ButtonWithCounterView q(Context context, Theme.ResourcesProvider resourcesProvider) {
        return new ButtonWithCounterView(context, resourcesProvider).setRound();
    }

    public static void r(int i, AlertDialog.Builder builder, AlertDialog.OnButtonClickListener onButtonClickListener) {
        builder.setNegativeButton(LocaleController.getString(i), onButtonClickListener).show();
    }

    public static void s(Canvas canvas, float f, float f2, float f3, float f4) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static /* synthetic */ void t(Object obj) {
        try {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            w1.j((ExecutorService) obj);
            return;
        }
        if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) obj).release();
            return;
        }
        if (obj instanceof MediaDrm) {
            ((MediaDrm) obj).release();
            return;
        }
        if (obj instanceof DrmManagerClient) {
            ((DrmManagerClient) obj).release();
        } else if (obj instanceof ContentProviderClient) {
            ((ContentProviderClient) obj).release();
        } else {
            eu4.f();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void u(String str, StringBuilder sb) {
        sb.append(str);
        FileLog.d(sb.toString());
    }

    public static void v(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static void w(BulletinFactory bulletinFactory, int i) {
        bulletinFactory.createCopyBulletin(LocaleController.getString(i)).show();
    }

    public static boolean x(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static /* synthetic */ boolean y(TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument) {
        return tL_inputMediaUploadedDocument != null;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f / f2));
    }

    private static String decode(long j) {
        if (j == -139949235115560L) return "main_tabs_radius";
        if (j == -140292832499240L) return "slider_style";
        if (j == -143273539802664L) return "sticker_size";
        if (j == -145103195870760L) return "folder_swipe_motion";
        if (j == -143462518363688L) return "folder_tabs_style";
        if (j == -143385208952360L) return "gif_size";
        if (j == -140198343218728L) return "menu_style";
        if (j == -140095264003624L) return "section_gap";
        if (j == -144355871561256L) return "predictive_back_motion";
        if (j == -143617137186344L) return "delete_effect";
        if (j == -146305786713640L) return "selection_speed";
        return "";
    }
}

package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import java.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.SimpleTextView;
import org.telegram.ui.ArticleViewer;
import org.telegram.utils.server.config.ConfigInt;
import org.telegram.utils.server.config.ConfigRegistry;
import org.webrtc.TextureBufferImpl;

public abstract /* synthetic */ class yz4 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138};

    public static float A(float f, float f2, float f3, float f4) {
        return (f * f2 * f3) + f4;
    }

    public static int B(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(f) + i, i2);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) / f4;
    }

    public static int D(float f, int i, int i2) {
        return i2 - (AndroidUtilities.dp(f) + i);
    }

    public static /* synthetic */ int E(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] F(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static int a(ArticleViewer.IBlock iBlock) {
        int boundLeft = iBlock.getBoundLeft();
        int boundRight = iBlock.getBoundRight();
        if (boundLeft < 0 || boundRight < 0 || boundRight < boundLeft) {
            return -1;
        }
        return boundRight - boundLeft;
    }

    public static TextureBufferImpl b(TextureBufferImpl textureBufferImpl, boolean z, int i) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (z) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preRotate(i);
        matrix.preTranslate(-0.5f, -0.5f);
        return textureBufferImpl.applyTransformMatrix(matrix, textureBufferImpl.getWidth(), textureBufferImpl.getHeight());
    }

    public static /* synthetic */ boolean c(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static int d(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    public static float e(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) / f4;
    }

    public static int f(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - AndroidUtilities.dp(f), i2);
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static String h(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String i(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String j(String str, String str2) {
        return str + str2;
    }

    public static StringBuilder k(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder l(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static HashMap n(Class cls, fl flVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, flVar);
        return hashMap;
    }

    public static Map o(HashMap hashMap) {
        return DesugarCollections.unmodifiableMap(new HashMap(hashMap));
    }

    public static ConfigInt p(ConfigInt.Builder builder, int i, int i2, int i3, ConfigRegistry configRegistry) {
        return builder.defaultValue(i).range(i2, i3).build(configRegistry);
    }

    public static void q(float f, int i, SimpleTextView simpleTextView, int i2) {
        simpleTextView.measure(i2, View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(f), i));
    }

    public static void r(float f, ValueAnimator valueAnimator) {
        valueAnimator.setInterpolator(new OvershootInterpolator(f));
    }

    public static void s(int i, TextView textView, int i2, float f) {
        textView.setText(LocaleController.getString(i));
        textView.setTextSize(i2, f);
    }

    public static void t(int i, String str, String str2) {
        ak7.f(str2, str + i);
    }

    public static void u(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(Integer.valueOf(i), str);
        hashMap.put(Integer.valueOf(i2), str2);
    }

    public static void v(int i, Object[] objArr, TextView textView) {
        textView.setText(AndroidUtilities.replaceTags(LocaleController.formatString(i, objArr)));
    }

    public static void w(TextView textView, int i) {
        textView.setText(LocaleController.getString(i).toUpperCase());
    }

    public static void x(TextView textView, int i, float f) {
        textView.setTypeface(AndroidUtilities.bold());
        textView.setTextSize(i, f);
    }

    public static void y(StringBuilder sb, long j) {
        sb.append(j);
        FileLog.d(sb.toString());
    }

    public static /* synthetic */ boolean z(Object obj) {
        return obj != null;
    }
}

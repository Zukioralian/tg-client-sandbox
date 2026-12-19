package org.telegram.ui.Opexgram;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;

public abstract /* synthetic */ class nv1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(ItemOptions.ScrimView scrimView, boolean z) {
        ((View) scrimView).setVisibility(z ? 4 : 0);
    }

    public static float b(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static int c(float f, int i, int i2) {
        return AndroidUtilities.dp(f) + i + i2;
    }

    public static int d(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(Integer.valueOf(i));
        return i2 + i3;
    }

    public static int e(Random random, int i) {
        return Math.abs(random.nextInt() % i);
    }

    public static hy5 f(float f, float f2, float f3) {
        hy5 hy5Var = new hy5(f);
        hy5Var.b(f2);
        hy5Var.a(f3);
        return hy5Var;
    }

    public static Bundle g(int i, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        bundle.putInt(str2, i);
        return bundle;
    }

    public static Object h(int i, ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - i);
    }

    public static String i(int i, int i2, String str) {
        return i + str + i2;
    }

    public static String j(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static StringBuilder n(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder o(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static /* synthetic */ void p() {
    }

    public static void q(float f, float f2, int i, Paint paint) {
        paint.setColor(Theme.multAlpha(i, f * f2));
    }

    public static void r(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(UItem.asFlicker(i, i2).setSpanCount(i3));
    }

    public static void s(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void t(TextView textView, int i) {
        textView.setText(AndroidUtilities.replaceTags(LocaleController.getString(i)));
    }

    public static float u(float f, float f2, float f3, float f4) {
        return Math.min(f4, (f / f2) + f3);
    }

    public static int v(float f, int i, int i2) {
        return (i - AndroidUtilities.dp(f)) / i2;
    }

    public static float w(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static float x(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }
}

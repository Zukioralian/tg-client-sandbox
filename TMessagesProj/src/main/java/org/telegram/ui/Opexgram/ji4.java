package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

import java.util.Arrays;

public final class ji4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new ji4());
    }

    public static void a(ki4 ki4Var, UItem uItem, UniversalRecyclerView universalRecyclerView) {
        if (universalRecyclerView != null) {
            ki4Var.f(universalRecyclerView);
        }
        ki4Var.setTitle(uItem.text);
        String[] strArr = uItem.texts;
        int[] iArr = (int[]) uItem.object;
        int i = uItem.intValue;
        boolean z = uItem.checked;
        ki4Var.V = uItem.intCallback;
        boolean z2 = Arrays.equals(ki4Var.w, strArr) && Arrays.equals(ki4Var.x, iArr);
        if (!z2) {
            int length = strArr.length;
            ki4Var.x = iArr;
            ki4Var.n = new Drawable[length];
            for (int i2 = 0; i2 < length; i2++) {
                if (iArr != null && i2 < iArr.length && iArr[i2] != 0) {
                    ki4Var.n[i2] = ki4Var.getContext().getDrawable(iArr[i2]).mutate();
                }
            }
            ki4Var.w = strArr;
            ki4Var.y = new CharSequence[length];
            ki4Var.z = new float[length];
            ki4Var.E = new boolean[length];
            ki4Var.F = new float[length];
            ki4Var.G = new float[length];
            ki4Var.H = new float[length];
            ki4Var.I = new AnimatedFloat[length];
            ki4Var.J = new g53[length];
            ki4Var.K = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                ki4Var.I[i3] = new AnimatedFloat(ki4Var, 0L, 320L, CubicBezierInterpolator.EASE_OUT_QUINT);
                ki4Var.J[i3] = new g53();
                ki4Var.J[i3].e(0.0f);
            }
            ki4Var.O = -1;
            ki4Var.P = 0L;
            ki4Var.Q = 0;
            ki4Var.a();
        }
        boolean z3 = ki4Var.M && z2 && ki4Var.L == z;
        ki4Var.L = z;
        ki4Var.N = i;
        ki4Var.M = true;
        if (!z3) {
            for (int i4 = 0; i4 < ki4Var.I.length; i4++) {
                ki4Var.I[i4].set(ki4Var.e(i4) ? 1.0f : 0.0f, true);
            }
        }
        ki4Var.invalidate();
    }

    public static boolean b(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id
                && uItem.intValue == uItem2.intValue
                && TextUtils.equals(uItem.text, uItem2.text)
                && Arrays.equals(uItem.texts, uItem2.texts)
                && Arrays.equals((int[]) uItem.object, (int[]) uItem2.object);
    }

    @Override
    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        a((ki4) view, uItem, universalRecyclerView);
    }

    @Override
    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return b(uItem, uItem2);
    }

    @Override
    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new ki4(context, resourcesProvider);
    }

    @Override
    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    @Override
    public final boolean isClickable() {
        return false;
    }
}

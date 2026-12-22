package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider;

public final class r67 implements View.OnApplyWindowInsetsListener {
    public final WindowAnimatedInsetsProvider a;
    public l77 b;

    public r67(ViewGroup viewGroup, WindowAnimatedInsetsProvider windowAnimatedInsetsProvider) {
        l77 l77Var;
        this.a = windowAnimatedInsetsProvider;
        WeakHashMap weakHashMap = mw6.a;
        l77 a = fw6.a(viewGroup);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            l77Var = (i >= 34 ? new a77(a) : i >= 30 ? new z67(a) : i >= 29 ? new y67(a) : new x67(a)).b();
        } else {
            l77Var = null;
        }
        this.b = l77Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = l77.h(view, windowInsets);
            return view.getTag(2131296688) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        l77 h = l77.h(view, windowInsets);
        i77 i77Var = h.a;
        l77 l77Var = this.b;
        if (l77Var == null) {
            WeakHashMap weakHashMap = mw6.a;
            l77Var = fw6.a(view);
            this.b = l77Var;
        }
        if (l77Var == null) {
            this.b = h;
            if (view.getTag(2131296688) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            p67 i = s67.i(view);
            if (i == null || !Objects.equals(i.mDispachedInsets, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                l77 l77Var2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    ml2 f = i77Var.f(i2);
                    ml2 f2 = l77Var2.a.f(i2);
                    int i3 = f.a;
                    int i4 = f.d;
                    int i5 = f.c;
                    int i6 = f.b;
                    int i7 = f2.a;
                    int i8 = f2.d;
                    int i9 = f2.c;
                    int i10 = f2.b;
                    if (i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8) {
                        iArr = iArr2;
                        z = true;
                    } else {
                        iArr = iArr2;
                        z = false;
                    }
                    if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                        if (z) {
                            iArr[0] = iArr[0] | i2;
                        } else {
                            iArr3[0] = iArr3[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr;
                }
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(2131296688) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    l77 l77Var3 = this.b;
                    w67 w67Var = new w67(i13, (i13 & 8) != 0 ? 160L : 250L, (i11 & 8) != 0 ? s67.e : (i12 & 8) != 0 ? s67.f : (i11 & 519) != 0 ? s67.g : (i12 & 519) != 0 ? s67.h : null);
                    w67Var.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(w67Var.a.a());
                    ml2 f3 = i77Var.f(i13);
                    ml2 f4 = l77Var3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    o67 o67Var = new o67(ml2.b(min, min2, min3, Math.min(i18, i19)), ml2.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)));
                    s67.f(view, w67Var, h, false);
                    duration.addUpdateListener(new q67(w67Var, h, l77Var3, i13, view));
                    duration.addListener(new g52(w67Var, view, (byte) 2));
                    a74.a(view, new ka0(view, w67Var, o67Var, duration, (byte) 1));
                    this.b = h;
                    if (view.getTag(2131296688) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(2131296688) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}

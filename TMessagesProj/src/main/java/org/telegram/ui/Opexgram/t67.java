package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;

import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider;

public final class t67 extends WindowInsetsAnimation.Callback {
    public final WindowAnimatedInsetsProvider a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public t67(WindowAnimatedInsetsProvider windowAnimatedInsetsProvider) {
        super(windowAnimatedInsetsProvider.getDispatchMode());
        this.d = new HashMap();
        this.a = windowAnimatedInsetsProvider;
    }

    public final w67 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        w67 w67Var = (w67) hashMap.get(windowInsetsAnimation);
        if (w67Var == null) {
            w67Var = new w67(0, 0L, null);
            if (Build.VERSION.SDK_INT >= 30) {
                w67Var.a = new u67(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, w67Var);
        }
        return w67Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onEnd(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.onPrepare(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation b = f67.b(list.get(size));
            w67 a = a(b);
            a.a.d(b.getFraction());
            this.c.add(a);
        }
        return this.a.onProgress(l77.h(null, windowInsets), this.b).g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        o67 onStart = this.a.onStart(a(windowInsetsAnimation), new o67(bounds));
        onStart.getClass();
        yd1.d();
        return yd1.a(onStart.a.d(), onStart.b.d());
    }
}

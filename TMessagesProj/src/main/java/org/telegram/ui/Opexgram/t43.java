package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;

public final class t43 {
    public static final ArrayList h = new ArrayList();
    public static int i = 32;
    public static int j = -1;
    public final BlurredBackgroundDrawable a;
    public final Rect b = new Rect();
    public float c = -1.0f;
    public float d = -1.0f;
    public float e = -1.0f;
    public float f = -1.0f;
    public int g = -1;

    public t43(BlurredBackgroundDrawable blurredBackgroundDrawable) {
        this.a = blurredBackgroundDrawable;
    }

    public static void a() {
        xe4.d();
        int i2 = xe4.g;
        if (i2 != j) {
            j = i2;
            i = 32;
            ArrayList arrayList = h;
            int size = arrayList.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                WeakReference weakReference = (WeakReference) arrayList.get(i4);
                BlurredBackgroundDrawable blurredBackgroundDrawable = (BlurredBackgroundDrawable) weakReference.get();
                if (blurredBackgroundDrawable != null) {
                    blurredBackgroundDrawable.updateColors();
                    arrayList.set(i3, weakReference);
                    i3++;
                }
            }
            for (int i5 = size - 1; i5 >= i3; i5--) {
                arrayList.remove(i5);
            }
        }
    }

    public static t43 b(BlurredBackgroundDrawableViewFactory blurredBackgroundDrawableViewFactory, s43 s43Var, View view) {
        if (blurredBackgroundDrawableViewFactory == null || s43Var == null || view == null) {
            return null;
        }
        BlurredBackgroundDrawable create = blurredBackgroundDrawableViewFactory.create(view, s43Var);
        d(create);
        return new t43(create);
    }

    public static void d(BlurredBackgroundDrawable blurredBackgroundDrawable) {
        if (blurredBackgroundDrawable != null) {
            int i2 = i - 1;
            i = i2;
            ArrayList arrayList = h;
            if (i2 <= 0) {
                i = 32;
                int size = arrayList.size();
                if (size != 0) {
                    IdentityHashMap identityHashMap = new IdentityHashMap(size);
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        WeakReference weakReference = (WeakReference) arrayList.get(i4);
                        BlurredBackgroundDrawable blurredBackgroundDrawable2 = (BlurredBackgroundDrawable) weakReference.get();
                        if (blurredBackgroundDrawable2 != null && identityHashMap.put(blurredBackgroundDrawable2, Boolean.TRUE) == null) {
                            arrayList.set(i3, weakReference);
                            i3++;
                        }
                    }
                    for (int i5 = size - 1; i5 >= i3; i5--) {
                        arrayList.remove(i5);
                    }
                }
            }
            arrayList.add(new WeakReference(blurredBackgroundDrawable));
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.graphics.drawable.Drawable, org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable, org.telegram.utils.glass.GlassDrawable] */
    public final void c(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, float f5) {
        int min;
        if (rectF.isEmpty() || (min = (int) (Math.min(1.0f, Math.max(0.0f, f5)) * 255.0f)) <= 0) {
            return;
        }
        Rect rect = this.b;
        rectF.round(rect);
        BlurredBackgroundDrawable r3 = this.a;
        r3.setBounds(rect);
        if (this.c != f || this.d != f2 || this.e != f3 || this.f != f4) {
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
            r3.setRadius(f, f2, f3, f4);
        }
        if (this.g != min) {
            this.g = min;
            r3.setAlpha(min);
        }
        r3.draw(canvas);
    }
}

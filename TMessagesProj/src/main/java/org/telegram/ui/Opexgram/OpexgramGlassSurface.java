package org.telegram.ui.Opexgram;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;

/** Port of t43.java: wrapper around a BlurredBackgroundDrawable. */
public final class OpexgramGlassSurface {

    public static final ArrayList<WeakReference<BlurredBackgroundDrawable>> h = new ArrayList<>();
    public static int i = 32;
    public static int j = -1;

    public final BlurredBackgroundDrawable a;
    public final Rect b = new Rect();
    public float c = -1.0f;
    public float d = -1.0f;
    public float e = -1.0f;
    public float f = -1.0f;
    public int g = -1;

    public OpexgramGlassSurface(BlurredBackgroundDrawable drawable) {
        this.a = drawable;
    }

    /** Port of t43.a(): refresh the colors of all registered glass drawables. */
    public static void updateAllColors() {
        int contrast = OpexgramChatBox.getContrast();
        if (contrast != j) {
            j = contrast;
            i = 32;
            ArrayList<WeakReference<BlurredBackgroundDrawable>> list = h;
            int size = list.size();
            int write = 0;
            for (int read = 0; read < size; read++) {
                WeakReference<BlurredBackgroundDrawable> ref = list.get(read);
                BlurredBackgroundDrawable drawable = ref.get();
                if (drawable != null) {
                    drawable.updateColors();
                    list.set(write++, ref);
                }
            }
            for (int read = size - 1; read >= write; read--) {
                list.remove(read);
            }
        }
    }

    /** Port of t43.b(factory, provider, view). */
    public static OpexgramGlassSurface create(BlurredBackgroundDrawableViewFactory factory, OpexgramGlassColorProvider provider, View view) {
        if (factory == null || provider == null || view == null) {
            return null;
        }
        BlurredBackgroundDrawable drawable = factory.create(view, provider);
        register(drawable);
        return new OpexgramGlassSurface(drawable);
    }

    /** Port of t43.d(drawable). */
    public static void register(BlurredBackgroundDrawable drawable) {
        if (drawable == null) {
            return;
        }
        int count = --i;
        if (count <= 0) {
            i = 32;
            ArrayList<WeakReference<BlurredBackgroundDrawable>> list = h;
            int size = list.size();
            if (size != 0) {
                IdentityHashMap<BlurredBackgroundDrawable, Boolean> seen = new IdentityHashMap<>(size);
                int write = 0;
                for (int read = 0; read < size; read++) {
                    WeakReference<BlurredBackgroundDrawable> ref = list.get(read);
                    BlurredBackgroundDrawable existing = ref.get();
                    if (existing != null && seen.put(existing, Boolean.TRUE) == null) {
                        list.set(write++, ref);
                    }
                }
                for (int read = size - 1; read >= write; read--) {
                    list.remove(read);
                }
            }
        }
        h.add(new WeakReference<>(drawable));
    }

    /** Port of t43.c(canvas, rectF, r1, r2, r3, r4, alpha). */
    public void draw(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, float f5) {
        if (rectF.isEmpty()) {
            return;
        }
        int alpha = (int) (Math.min(1.0f, Math.max(0.0f, f5)) * 255.0f);
        if (alpha <= 0) {
            return;
        }
        rectF.round(b);
        BlurredBackgroundDrawable drawable = a;
        drawable.setBounds(b);
        if (c != f || d != f2 || e != f3 || this.f != f4) {
            c = f;
            d = f2;
            e = f3;
            this.f = f4;
            drawable.setRadius(f, f2, f3, f4);
        }
        if (g != alpha) {
            g = alpha;
            drawable.setAlpha(alpha);
        }
        drawable.draw(canvas);
    }
}

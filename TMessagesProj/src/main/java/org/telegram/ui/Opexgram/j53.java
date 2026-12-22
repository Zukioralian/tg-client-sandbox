package org.telegram.ui.Opexgram;

import org.telegram.messenger.AndroidUtilities;

public class j53 implements vj4 {
    public final /* synthetic */ byte a;
    public Object b;

    public j53(Object obj, byte b) {
        this.b = obj;
        this.a = b;
    }

    public j53(byte b) {
        this.a = b;
    }

    public final Object f(j42 callback, qb6 continuation) {
        return ((z81) this.b).f(new nz4(callback, null, (byte) 0), continuation);
    }

    public final void n(int i) {
        zj4 p0 = (zj4) this.b;
        if (p0.listView == null) {
            return;
        }
        float v1 = p0.d == p0.c ? 1.0f : (i - p0.c) / (float) (p0.d - p0.c);
        p0.listView.setTranslationY(AndroidUtilities.lerp(p0.e, p0.f, v1));
        if (i != p0.d) {
            return;
        }
        if (p0.listView.getPaddingTop() != p0.d) {
            float ty = p0.listView.getTranslationY();
            p0.listView.setPadding(0, p0.d, 0, 0);
            p0.f(-Math.round(ty));
        }
        p0.listView.setTranslationY(0.0f);
    }

    public final void o(int i, int i2) {
        zj4 p0 = (zj4) this.b;
        if (p0.listView == null) {
            return;
        }
        int min = Math.min(i, i2);
        float ty = p0.listView.getTranslationY();
        if (p0.listView.getPaddingTop() != min) {
            p0.listView.setPadding(0, min, 0, 0);
        }
        int f = p0.f(Math.round((i - min) - ty));
        p0.c = i;
        p0.d = i2;
        float e = ty - f;
        p0.e = e;
        p0.f = i2 - min;
        p0.listView.setTranslationY(e);
    }
}

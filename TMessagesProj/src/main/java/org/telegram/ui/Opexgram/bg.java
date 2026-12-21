package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

public final class bg {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static bg c;
    public ce5 a;

    public static synchronized bg a() {
        bg bgVar;
        synchronized (bg.class) {
            if (c == null) {
                c();
            }
            bgVar = c;
        }
        return bgVar;
    }

    public static synchronized void c() {
        synchronized (bg.class) {
            if (c == null) {
                bg bgVar = new bg();
                c = bgVar;
                bgVar.a = ce5.d();
                ce5 ce5Var = c.a;
                ag agVar = new ag();
                agVar.a = new int[]{2131230862, 2131230860, 2131230786};
                agVar.b = new int[]{2131230810, 2131230845, 2131230817, 2131230812, 2131230813, 2131230816, 2131230815};
                agVar.c = new int[]{2131230859, 2131230861, 2131230803, 2131230855, 2131230856, 2131230857, 2131230858};
                agVar.d = new int[]{2131230835, 2131230801, 2131230834};
                agVar.e = new int[]{2131230853, 2131230863};
                agVar.f = new int[]{2131230789, 2131230795, 2131230790, 2131230796};
                ce5Var.l(agVar);
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.f(context, i);
    }
}

package org.telegram.ui.Opexgram;

import android.os.Build;

import org.telegram.messenger.LocaleController;

import java.util.ArrayList;

public final class mk {
    public static final mk[] g = new mk[0];

    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final kk f;

    public mk(String a, String b, int e, kk f, boolean d) {
        this.a = a;
        this.b = b;
        this.e = e;
        this.f = f;
        this.d = d;
        this.c = f.b;
    }

    public static ArrayList<mk> a() {
        ArrayList<mk> list = new ArrayList<>(g.length);
        for (mk item : g) {
            if (pk.b() != null) {
                if (!"ja".equals(item.b) || Build.VERSION.SDK_INT >= 29) {
                    list.add(item);
                }
            }
        }
        return list;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        ArrayList<mk> list = a();
        for (int i = 0; i < list.size(); i++) {
            mk item = list.get(i);
            if (item.f == this.f) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(LocaleController.getString(item.e));
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return LocaleController.getString(this.e);
    }
}

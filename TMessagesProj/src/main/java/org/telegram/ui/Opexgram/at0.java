package org.telegram.ui.Opexgram;

import android.content.ComponentName;

public final class at0 implements Comparable {
    public final qu5 a;
    public final ComponentName b;

    public at0(qu5 shortcut, ComponentName component) {
        this.a = shortcut;
        this.b = component;
    }

    @Override
    public final int compareTo(Object value) {
        at0 other = (at0) value;
        return this.a.m - other.a.m;
    }
}

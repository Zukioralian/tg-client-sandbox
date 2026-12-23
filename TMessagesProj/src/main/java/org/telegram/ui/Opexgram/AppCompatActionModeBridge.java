package org.telegram.ui.Opexgram;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.view.ActionMode;

/** AndroidX's close button and presenter operate on the original recovered action mode. */
final class AppCompatActionModeBridge extends ActionMode {
    private final v5 source;
    private final AppCompatMenuBridge menu;

    AppCompatActionModeBridge(v5 source) {
        this.source = source;
        menu = AppCompatMenuBridge.obtain(source.d());
    }

    @Override public void finish() { source.b(); }
    @Override public void invalidate() { source.h(); }
    @Override public Menu getMenu() { return menu; }
    @Override public MenuInflater getMenuInflater() { return source.e(); }
    @Override public View getCustomView() { return source.c(); }
    @Override public CharSequence getTitle() { return source.g(); }
    @Override public CharSequence getSubtitle() { return source.f(); }
    @Override public void setTitle(CharSequence title) { source.o(title); }
    @Override public void setTitle(int title) { source.n(title); }
    @Override public void setSubtitle(CharSequence subtitle) { source.m(subtitle); }
    @Override public void setSubtitle(int subtitle) { source.l(subtitle); }
    @Override public void setCustomView(View view) { source.k(view); }
    @Override public boolean isTitleOptional() { return source.j(); }
    @Override public void setTitleOptionalHint(boolean optional) { source.p(optional); }
    @Override public boolean getTitleOptionalHint() { return source.b; }
    @Override public void setTag(Object tag) { source.a = tag; }
    @Override public Object getTag() { return source.a; }
}

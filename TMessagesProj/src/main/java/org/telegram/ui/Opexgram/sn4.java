package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.HashMap;

public final class sn4 extends UniversalFragment {
    public static final int b = "opexgram_icon_colors_mode".hashCode();
    public static final int c = "opexgram_icon_colors_source".hashCode();
    public static final int d = "opexgram_icon_colors_custom".hashCode();

    public final HashMap<Integer, String> a = new HashMap<>();

    public static String i() {
        vh4.a();
        int mode = vh4.c;
        if (mode == 1) {
            return LocaleController.getString(R.string.OpexgramIconColorsAccent);
        }
        if (mode == 2) {
            return LocaleController.getString(R.string.OpexgramIconColorsHarmonize);
        }
        return LocaleController.getString(R.string.OpexgramIconColorsDefault);
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        ActionBarMenu menu = actionBar.createMenu();
        ActionBarMenuItem menuItem = menu.addItem(0, R.drawable.ic_ab_other);
        menuItem.addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramSettingsMenuReset));
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                } else if (id == 1) {
                    un4.h();
                    vh4.b();
                    h();
                }
            }
        });
        listView.setSections();
        listView.listenReorder((sectionId, items) -> {
            int section = -sectionId - 1;
            ArrayList<String> keys = new ArrayList<>();
            for (UItem item : items) {
                String key = a.get(item.id);
                if (key != null) {
                    keys.add(key);
                }
            }
            un4.g(section, keys);
        });
        listView.allowReorder(true);
        return view;
    }

    public final void f(ItemOptions options, int current, int value, int titleRes) {
        options.addChecked(current == value, LocaleController.getString(titleRes), () -> {
            vh4.c(value);
            h();
        });
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramIconColorsHeader)));
        items.add(UItem.asButton(b, LocaleController.getString(R.string.OpexgramIconColorsMode), i()));

        vh4.a();
        if (vh4.c != 0) {
            String modeText = LocaleController.getString(R.string.OpexgramIconColorsSource);
            vh4.a();
            int source = vh4.d;
            String sourceText;
            if (source == 1) {
                sourceText = LocaleController.getString(R.string.OpexgramIconColorsSourceTheme);
            } else if (source == 2) {
                sourceText = LocaleController.getString(R.string.OpexgramIconColorsSourceCustom);
            } else {
                sourceText = LocaleController.getString(R.string.OpexgramIconColorsSourceMonet);
            }
            items.add(UItem.asButton(c, modeText, sourceText));

            vh4.a();
            if (vh4.d == 2) {
                UItem colorItem = UItem.ofFactory(kf4.class);
                colorItem.id = d;
                colorItem.text = LocaleController.getString(R.string.OpexgramIconColorsCustomColor);
                vh4.a();
                colorItem.intValue = vh4.e;
                items.add(colorItem);
            }
        }
        items.add(UItem.asShadow(null));

        j(items, adapter, 0, R.string.OpexgramSettingsMenuSectionMain, null);
        j(items, adapter, 1, R.string.OpexgramSettingsMenuSectionFeatures, null);
        j(items, adapter, 2, R.string.OpexgramSettingsMenuSectionHelp, LocaleController.getString(R.string.OpexgramSettingsMenuInfo));
    }

    public final void g(ItemOptions options, int current, int value, int titleRes) {
        options.addChecked(current == value, LocaleController.getString(titleRes), () -> {
            vh4.d(value);
            h();
        });
    }

    @Override
    protected CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramSettingsMenu);
    }

    public final void h() {
        uh4.e();
        if (listView != null) {
            listView.adapter.update(true);
            listView.adapter.notifyDataSetChanged();
        }
        INavigationLayout layout = getParentLayout();
        if (layout != null) {
            layout.rebuildAllFragmentViews(false, false);
        }
    }

    public final void j(ArrayList<UItem> items, UniversalAdapter adapter, int section, int headerRes, String infoText) {
        items.add(UItem.asHeader(LocaleController.getString(headerRes)));
        adapter.reorderSectionStart();
        ArrayList<tn4> list = un4.c(section);
        for (int i = 0; i < list.size(); i++) {
            tn4 entry = list.get(i);
            String key = entry.a;
            a.put(key.hashCode(), key);
            items.add(pj4.a(
                    key.hashCode(),
                    LocaleController.getString(entry.c),
                    entry.d,
                    entry.e,
                    entry.f,
                    un4.f(key)
            ));
        }
        adapter.reorderSectionEnd();
        items.add(UItem.asShadow(-section - 1, infoText));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == b) {
            if (getContext() != null && listView != null) {
                vh4.a();
                int mode = vh4.c;
                ItemOptions options = ItemOptions.makeOptions(this, listView, view);
                f(options, mode, 0, R.string.OpexgramIconColorsDefault);
                f(options, mode, 1, R.string.OpexgramIconColorsAccent);
                f(options, mode, 2, R.string.OpexgramIconColorsHarmonize);
                options.show();
            }
            return;
        }
        if (id == c) {
            if (getContext() != null && listView != null) {
                vh4.a();
                int source = vh4.d;
                ItemOptions options = ItemOptions.makeOptions(this, listView, view);
                g(options, source, 0, R.string.OpexgramIconColorsSourceMonet);
                g(options, source, 1, R.string.OpexgramIconColorsSourceTheme);
                g(options, source, 2, R.string.OpexgramIconColorsSourceCustom);
                options.show();
            }
            return;
        }
        if (id == d) {
            vh4.a();
            nf4.a(this, vh4.e, color -> {
                vh4.e(color);
                h();
            });
            return;
        }
        String key = a.get(id);
        if (key != null) {
            boolean wasEnabled = un4.f(key);
            boolean nowEnabled = !wasEnabled;
            synchronized (un4.class) {
                un4.b();
                if (un4.a.containsKey(key)) {
                    boolean changed = !wasEnabled ? un4.e.remove(key) : un4.e.add(key);
                    if (changed) {
                        un4.i();
                    }
                }
            }
            item.checked = nowEnabled;
            if (view instanceof qj4) {
                ((qj4) view).setChecked(nowEnabled);
            }
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (listView != null) {
            listView.adapter.update(true);
        }
    }
}

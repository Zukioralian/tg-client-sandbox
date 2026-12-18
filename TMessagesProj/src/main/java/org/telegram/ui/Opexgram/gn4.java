package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.Components.IconBackgroundColors;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.SettingsActivity;

import java.util.ArrayList;
import java.util.Locale;

/** Root Opexgram settings screen: header nut, categories, links and version. */
public final class gn4 extends UniversalFragment {
    public fn4 a;
    public ActionBarMenuItem b;
    public String c;

    public static UItem g(int id, IconBackgroundColors colors, int iconResId, int titleCategory) {
        return SettingsActivity.SettingCell.Factory.of(id, colors.top, colors.bottom, iconResId, LocaleController.getString(we4.v(titleCategory)));
    }

    public static String h() {
        try {
            PackageInfo packageInfo = ApplicationLoader.applicationContext.getPackageManager().getPackageInfo(ApplicationLoader.applicationContext.getPackageName(), 0);
            return String.format(Locale.US, "%s (%d)", packageInfo.versionName, packageInfo.versionCode / 10);
        } catch (Exception e) {
            FileLog.e(e);
            return "";
        }
    }

    @Override
    public View createView(Context context) {
        this.a = new fn4(context, getResourceProvider());
        View view = super.createView(context);
        this.listView.setSections();
        this.b = this.actionBar.createMenu()
                .addItem(1, R.drawable.outline_header_search)
                .setIsSearchField(true)
                .setActionBarMenuItemSearchListener(new ActionBarMenuItem.ActionBarMenuItemSearchListener() {
                    @Override
                    public void onSearchCollapse() {
                        f(null);
                    }

                    @Override
                    public void onTextChanged(EditText editText) {
                        f(editText.getText().toString());
                    }
                });
        this.b.setSearchFieldHint(LocaleController.getString(R.string.Search));
        this.b.setContentDescription(LocaleController.getString(R.string.Search));
        return view;
    }

    public void f(String str) {
        String trimmed = str == null || TextUtils.isEmpty(str.trim()) ? null : str.trim();
        if (TextUtils.equals(trimmed, this.c)) {
            return;
        }
        this.c = trimmed;
        if (this.listView != null) {
            this.listView.adapter.update(true);
            this.listView.scrollToPosition(0);
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        ArrayList<UItem> all = new ArrayList<>();
        all.add(UItem.asCustomShadow(this.a, 253));
        addHeader(all, R.string.OpexgramCategories);
        all.add(g(1, IconBackgroundColors.BLUE, R.drawable.filled_profile_settings, 5));
        all.add(g(2, IconBackgroundColors.PURPLE, R.drawable.opexgram_settings_appearance, 1));
        all.add(g(4, IconBackgroundColors.GREEN, R.drawable.settings_chat, 3));
        all.add(g(5, IconBackgroundColors.ORANGE, R.drawable.filled_widget_music, 4));
        all.add(g(7, IconBackgroundColors.BLUE_DEEP, R.drawable.opexgram_settings_ai, 6));
        all.add(g(8, IconBackgroundColors.GRAY, R.drawable.settings_features, 7));
        all.add(UItem.asShadow(null));
        addHeader(all, R.string.OpexgramLinks);
        all.add(UItem.asSettingsCell(10, R.drawable.msg_channel, LocaleController.getString(R.string.OpexgramChannel), LocaleController.getString(R.string.OpexgramChannelValue)));
        all.add(UItem.asSettingsCell(11, R.drawable.msg_download, LocaleController.getString(R.string.OpexgramBetaChannel), LocaleController.getString(R.string.OpexgramBetaChannelValue)));
        all.add(UItem.asSettingsCell(12, R.drawable.msg_discussion, LocaleController.getString(R.string.OpexgramForum), LocaleController.getString(R.string.OpexgramForumValue)));
        all.add(UItem.asSettingsCell(9, R.drawable.msg_openprofile, LocaleController.getString(R.string.OpexgramDeveloper), LocaleController.getString(R.string.OpexgramDeveloperValue)));
        all.add(UItem.asCenterShadow(LocaleController.formatString(R.string.OpexgramVersion, h())));

        if (this.c == null) {
            items.addAll(all);
            return;
        }
        String filter = this.c.toLowerCase(Locale.ROOT);
        for (UItem item : all) {
            if (item.text == null && item.subtext == null && item.textValue == null) {
                continue;
            }
            String title = item.text == null ? "" : item.text.toString().toLowerCase(Locale.ROOT);
            String subtitle = item.subtext == null ? "" : item.subtext.toString().toLowerCase(Locale.ROOT);
            String value = item.textValue == null ? "" : item.textValue.toString().toLowerCase(Locale.ROOT);
            if (title.contains(filter) || subtitle.contains(filter) || value.contains(filter)) {
                items.add(item);
            }
        }
        if (items.isEmpty()) {
            items.add(UItem.asCenterShadow(LocaleController.getString(R.string.NoResult)));
        }
    }

    private static void addHeader(ArrayList<UItem> items, int resId) {
        items.add(UItem.asHeader(LocaleController.getString(resId)));
    }

    @Override
    protected CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramSettings);
    }

    @Override
    public boolean onBackPressed(boolean invoked) {
        if (this.actionBar != null && this.actionBar.isSearchFieldVisible()) {
            if (invoked) {
                this.actionBar.closeSearchField();
            }
            return false;
        }
        return super.onBackPressed(invoked);
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        int urlRes = 0;
        switch (item.id) {
            case 9:
                urlRes = R.string.OpexgramDeveloperUrl;
                break;
            case 10:
                urlRes = R.string.OpexgramChannelUrl;
                break;
            case 11:
                urlRes = R.string.OpexgramBetaChannelUrl;
                break;
            case 12:
                urlRes = R.string.OpexgramForumUrl;
                break;
        }
        if (urlRes != 0) {
            Browser.openUrl(getContext(), LocaleController.getString(urlRes));
            return;
        }
        int category = 5;
        if (item.id == 1) {
            category = 5;
        } else if (item.id == 2 || item.id == 5) {
            category = 1;
        } else if (item.id == 4) {
            category = 3;
        } else if (item.id == 7) {
            category = 6;
        } else if (item.id == 8) {
            category = 7;
        } else {
            category = -1;
        }
        if (category >= 0) {
            presentFragment(new we4(category));
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        if (this.a != null) {
            this.a.setPaused(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        if (this.a != null) {
            this.a.setPaused(false);
        }
    }
}

package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.SettingsSearchCell;
import org.telegram.ui.Components.IconBackgroundColors;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SettingsActivity;

import java.util.ArrayList;
import java.util.Locale;

/** Root Opexgram settings screen: header nut, categories, links and version. */
public final class gn4 extends UniversalFragment {
    public fn4 a;
    public ActionBarMenuItem b;
    public String c;
    public final ArrayList<nn4> d = new ArrayList<>();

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
        this.b = this.getActionBar().createMenu()
                .addItem(1, R.drawable.outline_header_search)
                .setIsSearchField(true)
                .setActionBarMenuItemSearchListener(new en4(this));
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
        this.d.clear();
        if (this.c != null) {
            ArrayList<nn4> matches = new ArrayList<>();
            if (!TextUtils.isEmpty(this.c)) {
                String[] tokens = this.c.trim().toLowerCase(Locale.ROOT).split("\\s+");
                ArrayList<nn4> all = pn4.a();
                for (int i = 0; i < all.size(); i++) {
                    nn4 item = all.get(i);
                    if (item.f) {
                        continue;
                    }
                    String title = item.b.toLowerCase(Locale.ROOT);
                    String subtitle = item.c == null ? null : item.c.toLowerCase(Locale.ROOT);
                    boolean ok = true;
                    for (int j = 0; j < tokens.length; j++) {
                        String token = tokens[j];
                        if (!token.isEmpty() && pn4.d(title, token) < 0 && (subtitle == null || pn4.d(subtitle, token) < 0)) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        matches.add(item);
                    }
                }
            }
            this.d.addAll(matches);
        }
        if (this.listView != null) {
            this.listView.adapter.update(true);
            this.listView.scrollToPosition(0);
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (this.c != null) {
            ArrayList<nn4> results = this.d;
            if (results.isEmpty()) {
                items.add(UItem.asCenterShadow(LocaleController.getString(R.string.NoResult)));
                return;
            }
            int highlightColor = getThemedColor(Theme.key_windowBackgroundWhiteBlueText4);
            for (int i = 0; i < results.size(); i++) {
                nn4 item = results.get(i);
                CharSequence title;
                if (TextUtils.isEmpty(this.c)) {
                    title = item.b;
                } else {
                    SpannableStringBuilder sb = new SpannableStringBuilder(item.b);
                    String lowerTitle = item.b.toLowerCase(Locale.ROOT);
                    String[] tokens = this.c.trim().toLowerCase(Locale.ROOT).split("\\s+");
                    for (String token : tokens) {
                        if (token.isEmpty()) {
                            continue;
                        }
                        int idx = pn4.d(lowerTitle, token);
                        if (idx >= 0) {
                            sb.setSpan(new ForegroundColorSpan(highlightColor), idx, idx + token.length(), 33);
                        }
                    }
                    title = sb;
                }
                items.add(SettingsSearchCell.Factory.of(title, vn4.b(this, item)));
            }
            return;
        }
        items.add(UItem.asCustomShadow(this.a, 253));
        addHeader(items, R.string.OpexgramCategories);
        items.add(g(1, IconBackgroundColors.BLUE, R.drawable.filled_profile_settings, 5));
        items.add(g(2, IconBackgroundColors.PURPLE, R.drawable.opexgram_settings_appearance, 1));
        items.add(g(4, IconBackgroundColors.GREEN, R.drawable.settings_chat, 3));
        items.add(g(5, IconBackgroundColors.ORANGE, R.drawable.filled_widget_music, 4));
        items.add(g(7, IconBackgroundColors.BLUE_DEEP, R.drawable.opexgram_settings_ai, 6));
        items.add(g(8, IconBackgroundColors.GRAY, R.drawable.settings_features, 7));
        items.add(UItem.asShadow(null));
        addHeader(items, R.string.OpexgramLinks);
        items.add(UItem.asSettingsCell(10, R.drawable.msg_channel, LocaleController.getString(R.string.OpexgramChannel), LocaleController.getString(R.string.OpexgramChannelValue)));
        items.add(UItem.asSettingsCell(11, R.drawable.msg_download, LocaleController.getString(R.string.OpexgramBetaChannel), LocaleController.getString(R.string.OpexgramBetaChannelValue)));
        items.add(UItem.asSettingsCell(12, R.drawable.msg_discussion, LocaleController.getString(R.string.OpexgramForum), LocaleController.getString(R.string.OpexgramForumValue)));
        items.add(UItem.asSettingsCell(9, R.drawable.msg_openprofile, LocaleController.getString(R.string.OpexgramDeveloper), LocaleController.getString(R.string.OpexgramDeveloperValue)));
        items.add(UItem.asCenterShadow(LocaleController.formatString(R.string.OpexgramVersion, h())));
    }

    private static void addHeader(ArrayList<UItem> items, int resId) {
        items.add(UItem.asHeader(LocaleController.getString(resId)));
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramSettings);
    }

    @Override
    public boolean onBackPressed(boolean invoked) {
        if (this.actionBar != null && this.getActionBar().isSearchFieldVisible()) {
            if (invoked) {
                this.getActionBar().closeSearchField();
            }
            return false;
        }
        return super.onBackPressed(invoked);
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        if (item.object instanceof ProfileActivity.SearchAdapter.SearchResult) {
            ((ProfileActivity.SearchAdapter.SearchResult) item.object).open(getParentLayout());
            return;
        }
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
            category = 5;
        } else {
            category = -1;
        }
        if (category >= 0) {
            presentFragment(new we4(category));
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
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

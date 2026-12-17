package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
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

/** Root Opexgram settings screen with categories, links and the version footer. */
public class OpexgramSettingsFragment extends UniversalFragment {

    private static final int ID_CATEGORY_GENERAL = 1;
    private static final int ID_CATEGORY_APPEARANCE = 2;
    private static final int ID_CATEGORY_CHATS = 4;
    private static final int ID_CATEGORY_MEDIA = 5;
    private static final int ID_CATEGORY_AI = 7;
    private static final int ID_CATEGORY_OTHER = 8;

    private static final int ID_DEVELOPER = 9;
    private static final int ID_CHANNEL = 10;
    private static final int ID_BETA_CHANNEL = 11;
    private static final int ID_FORUM = 12;

    private ActionBarMenuItem searchItem;
    private String query;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        if (actionBar != null) {
            searchItem = actionBar.createMenu()
                .addItem(1, R.drawable.outline_header_search)
                .setIsSearchField(true)
                .setActionBarMenuItemSearchListener(new ActionBarMenuItem.ActionBarMenuItemSearchListener() {
                    @Override
                    public void onSearchExpand() {
                        if (actionBar != null) {
                            actionBar.setAllowOverlayTitle(false);
                        }
                    }

                    @Override
                    public void onSearchCollapse() {
                        query = null;
                        if (listView != null && listView.adapter != null) {
                            listView.adapter.update(true);
                        }
                        if (actionBar != null) {
                            actionBar.setAllowOverlayTitle(true);
                        }
                    }

                    @Override
                    public void onTextChanged(EditText editText) {
                        query = editText.getText().toString();
                        if (listView != null && listView.adapter != null) {
                            listView.adapter.update(true);
                        }
                    }
                });
            searchItem.setSearchFieldHint(getString(R.string.Search));
            searchItem.setContentDescription(getString(R.string.Search));
        }
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramSettings);
    }

    @Override
    public boolean onBackPressed(boolean invoked) {
        if (actionBar != null && actionBar.isSearchFieldVisible()) {
            if (invoked) {
                actionBar.closeSearchField();
            }
            return false;
        }
        return super.onBackPressed(invoked);
    }

    private static String getVersionString() {
        try {
            Context context = ApplicationLoader.applicationContext;
            PackageInfo info = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return String.format(Locale.US, "%s (%d)", info.versionName, info.versionCode / 10);
        } catch (Exception e) {
            FileLog.e(e);
            return "";
        }
    }

    private static UItem categoryItem(int id, IconBackgroundColors colors, int iconResId, int titleResId) {
        return SettingsActivity.SettingCell.Factory.of(
            id, colors.top, colors.bottom, iconResId, getString(titleResId)
        );
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        final String filter = query == null ? null : query.trim().toLowerCase(Locale.ROOT);
        final boolean searching = !TextUtils.isEmpty(filter);

        final ArrayList<UItem> all = new ArrayList<>();
        all.add(UItem.asHeader(getString(R.string.OpexgramCategories)));
        all.add(categoryItem(ID_CATEGORY_GENERAL, IconBackgroundColors.BLUE, R.drawable.filled_profile_settings, R.string.OpexgramCategoryGeneral));
        all.add(categoryItem(ID_CATEGORY_APPEARANCE, IconBackgroundColors.PURPLE, R.drawable.opexgram_settings_appearance, R.string.OpexgramCategoryAppearance));
        all.add(categoryItem(ID_CATEGORY_CHATS, IconBackgroundColors.GREEN, R.drawable.settings_chat, R.string.OpexgramCategoryChats));
        all.add(categoryItem(ID_CATEGORY_MEDIA, IconBackgroundColors.ORANGE, R.drawable.filled_widget_music, R.string.OpexgramCategoryMedia));
        all.add(categoryItem(ID_CATEGORY_AI, IconBackgroundColors.BLUE_DEEP, R.drawable.opexgram_settings_ai, R.string.OpexgramCategoryAi));
        all.add(categoryItem(ID_CATEGORY_OTHER, IconBackgroundColors.GRAY, R.drawable.settings_features, R.string.OpexgramOther));
        all.add(UItem.asShadow(null));
        all.add(UItem.asHeader(getString(R.string.OpexgramLinks)));
        all.add(UItem.asSettingsCell(ID_CHANNEL, R.drawable.msg_channel, getString(R.string.OpexgramChannel), getString(R.string.OpexgramChannelValue)));
        all.add(UItem.asSettingsCell(ID_BETA_CHANNEL, R.drawable.msg_download, getString(R.string.OpexgramBetaChannel), getString(R.string.OpexgramBetaChannelValue)));
        all.add(UItem.asSettingsCell(ID_FORUM, R.drawable.msg_discussion, getString(R.string.OpexgramForum), getString(R.string.OpexgramForumValue)));
        all.add(UItem.asSettingsCell(ID_DEVELOPER, R.drawable.msg_openprofile, getString(R.string.OpexgramDeveloper), getString(R.string.OpexgramDeveloperValue)));
        all.add(UItem.asCenterShadow(formatString(R.string.OpexgramVersion, getVersionString())));

        if (!searching) {
            items.addAll(all);
            return;
        }
        for (UItem item : all) {
            if (item.text == null && item.subtext == null && item.textValue == null) {
                continue;
            }
            final String title = item.text == null ? "" : item.text.toString().toLowerCase(Locale.ROOT);
            final String subtitle = item.subtext == null ? "" : item.subtext.toString().toLowerCase(Locale.ROOT);
            final String value = item.textValue == null ? "" : item.textValue.toString().toLowerCase(Locale.ROOT);
            if (title.contains(filter) || subtitle.contains(filter) || value.contains(filter)) {
                items.add(item);
            }
        }
    }

    private void openUrl(int resId) {
        Context context = getContext();
        if (context != null) {
            Browser.openUrl(context, getString(resId));
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
            case ID_CATEGORY_GENERAL:
                presentFragment(new OpexgramCategoryFragment(5));
                break;
            case ID_CATEGORY_APPEARANCE:
                presentFragment(new OpexgramCategoryFragment(1));
                break;
            case ID_CATEGORY_CHATS:
                presentFragment(new OpexgramCategoryFragment(3));
                break;
            case ID_CATEGORY_MEDIA:
                presentFragment(new OpexgramCategoryFragment(4));
                break;
            case ID_CATEGORY_AI:
                presentFragment(new OpexgramCategoryFragment(6));
                break;
            case ID_CATEGORY_OTHER:
                presentFragment(new OpexgramCategoryFragment(7));
                break;
            case ID_DEVELOPER:
                openUrl(R.string.OpexgramDeveloperUrl);
                break;
            case ID_CHANNEL:
                openUrl(R.string.OpexgramChannelUrl);
                break;
            case ID_BETA_CHANNEL:
                openUrl(R.string.OpexgramBetaChannelUrl);
                break;
            case ID_FORUM:
                openUrl(R.string.OpexgramForumUrl);
                break;
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

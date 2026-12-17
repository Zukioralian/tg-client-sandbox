package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.OpexgramSettings;
import org.telegram.messenger.R;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.ThanosEffect;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.UsersSelectActivity;

import java.util.ArrayList;

/** A single Opexgram settings category. */
public class OpexgramCategoryFragment extends UniversalFragment {

    public static final int CATEGORY_APPEARANCE = 1;
    public static final int CATEGORY_CHATS = 3;
    public static final int CATEGORY_MEDIA = 4;
    public static final int CATEGORY_GENERAL = 5;
    public static final int CATEGORY_AI = 6;
    public static final int CATEGORY_OTHER = 7;

    private static final int ID_ROUNDING = 1;
    private static final int ID_DELETE_MY_MESSAGES = 0x62;
    private static final int ID_DELETE_EFFECT = 0x70;
    private static final int ID_SWIPE_ACTIONS = 0x71;
    private static final int ID_HAPTICS = 0x72;
    private static final int ID_DOUBLE_TAP = 0x73;
    private static final int ID_BADGES = 0x74;
    private static final int ID_QUICK_REACTIONS = 0x75;
    private static final int ID_FOCUS_MODE = 0x76;
    private static final int ID_BACKUP_EXPORT = 0x77;
    private static final int ID_BACKUP_IMPORT = 0x78;
    private static final int ID_QUOTE = 0x79;

    private final int category;

    public OpexgramCategoryFragment(int category) {
        this.category = category;
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        switch (category) {
            case CATEGORY_CHATS:
                return getString(R.string.OpexgramCategoryChats);
            case CATEGORY_MEDIA:
                return getString(R.string.OpexgramCategoryMedia);
            case CATEGORY_GENERAL:
                return getString(R.string.OpexgramCategoryGeneral);
            case CATEGORY_AI:
                return getString(R.string.OpexgramCategoryAi);
            case CATEGORY_OTHER:
                return getString(R.string.OpexgramOther);
            case CATEGORY_APPEARANCE:
            default:
                return getString(R.string.OpexgramCategoryAppearance);
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (category == CATEGORY_APPEARANCE) {
            items.add(UItem.asButton(ID_ROUNDING, R.drawable.media_crop, getString(R.string.OpexgramRounding)));
            items.add(UItem.asCheck(ID_BADGES, getString(R.string.OpexgramBadges)).setChecked(OpexgramBadges.isEnabled()));
            items.add(UItem.asShadow(getString(R.string.OpexgramBadgesInfo)));
        } else if (category == CATEGORY_CHATS) {
            items.add(UItem.asButton(ID_DELETE_MY_MESSAGES, R.drawable.msg_chats_remove, getString(R.string.OpexgramDeleteMyMessages)).red());
            items.add(UItem.asShadow(getString(R.string.OpexgramDeleteMyMessagesInfo)));

            int style = OpexgramSettings.getDeleteEffect();
            String effectValue = getString(OpexgramDeleteEffect.STYLE_RES_IDS[OpexgramDeleteEffect.isValidStyle(style) ? style : 0]);
            UItem effectItem = UItem.asButton(ID_DELETE_EFFECT, R.drawable.msg_delete, getString(R.string.OpexgramDeleteEffect), effectValue);
            effectItem.setEnabled(ThanosEffect.supports() && !LiteMode.isEnabled(0x10000));
            items.add(effectItem);
            items.add(UItem.asShadow(getString(R.string.OpexgramDeleteEffectInfo)));

            items.add(UItem.asButton(ID_SWIPE_ACTIONS, R.drawable.menu_reply, getString(R.string.OpexgramSwipeActions)));
            items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsInfo)));

            items.add(UItem.asButton(ID_DOUBLE_TAP, R.drawable.msg_reactions2, getString(R.string.OpexgramDoubleTap)));
            items.add(UItem.asShadow(getString(R.string.OpexgramDoubleTapInfo)));

            items.add(UItem.asCheck(ID_QUICK_REACTIONS, getString(R.string.OpexgramQuickReactions)).setChecked(OpexgramQuickReactions.isEnabled()));
            items.add(UItem.asCheck(ID_FOCUS_MODE, getString(R.string.OpexgramFocusMode)).setChecked(OpexgramFocusMode.isEnabled()));
            items.add(UItem.asButton(ID_QUOTE, R.drawable.msg_quote, getString(R.string.OpexgramQuote)));
            items.add(UItem.asShadow(null));
        } else if (category == CATEGORY_GENERAL) {
            items.add(UItem.asButton(ID_HAPTICS, R.drawable.msg_settings, getString(R.string.OpexgramHaptics)));
            items.add(UItem.asShadow(getString(R.string.OpexgramHapticsInfo)));

            items.add(UItem.asButton(ID_BACKUP_EXPORT, R.drawable.msg_copy, getString(R.string.OpexgramBackupExport)));
            items.add(UItem.asButton(ID_BACKUP_IMPORT, R.drawable.msg_download, getString(R.string.OpexgramBackupImport)));
            items.add(UItem.asShadow(null));
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_ROUNDING) {
            presentFragment(new RoundingSettingsFragment());
        } else if (item.id == ID_DELETE_MY_MESSAGES) {
            UsersSelectActivity activity = new UsersSelectActivity(false, new ArrayList<>(), 0);
            activity.noChatTypes = true;
            activity.setDelegate((ids, flags) -> {
                ArrayList<Long> filtered = new ArrayList<>();
                for (int i = 0; i < ids.size(); i++) {
                    long dialogId = ids.get(i);
                    if (dialogId != 0 && !DialogObject.isEncryptedDialog(dialogId)) {
                        filtered.add(dialogId);
                    }
                }
                if (!filtered.isEmpty()) {
                    DeleteMyMessages.start(this, filtered);
                }
            });
            presentFragment(activity);
        } else if (item.id == ID_DELETE_EFFECT) {
            if (!ThanosEffect.supports() || LiteMode.isEnabled(0x10000)) {
                BulletinFactory.of(this).createSimpleBulletin(R.raw.chats_infotip, getString(R.string.OpexgramDeleteEffectOff)).show();
                return;
            }
            int currentStyle = OpexgramSettings.getDeleteEffect();
            ItemOptions options = ItemOptions.makeOptions(this, view);
            for (int i = 0; i < OpexgramDeleteEffect.STYLES.length; i++) {
                final int style = OpexgramDeleteEffect.STYLES[i];
                options.addChecked(currentStyle == style, getString(OpexgramDeleteEffect.STYLE_RES_IDS[i]), () -> {
                    OpexgramSettings.setDeleteEffect(style);
                    if (listView != null && listView.adapter != null) {
                        listView.adapter.update(true);
                    }
                });
            }
            options.show();
        } else if (item.id == ID_SWIPE_ACTIONS) {
            presentFragment(new SwipeActionsSettingsFragment());
        } else if (item.id == ID_DOUBLE_TAP) {
            presentFragment(new DoubleTapSettingsFragment());
        } else if (item.id == ID_HAPTICS) {
            presentFragment(new HapticsSettingsFragment());
        } else if (item.id == ID_BADGES) {
            OpexgramBadges.setEnabled(!OpexgramBadges.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_QUICK_REACTIONS) {
            OpexgramQuickReactions.setEnabled(!OpexgramQuickReactions.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_FOCUS_MODE) {
            OpexgramFocusMode.setEnabled(!OpexgramFocusMode.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_QUOTE) {
            presentFragment(new QuoteSettingsFragment());
        } else if (item.id == ID_BACKUP_EXPORT) {
            String json = OpexgramBackup.exportJson();
            if (json != null) {
                org.telegram.messenger.AndroidUtilities.addToClipboard(json);
                BulletinFactory.of(this).createSimpleBulletin(R.raw.copy, getString(R.string.OpexgramBackupExported)).show();
            }
        } else if (item.id == ID_BACKUP_IMPORT) {
            android.content.ClipboardManager cm = (android.content.ClipboardManager) getParentActivity().getSystemService(Context.CLIPBOARD_SERVICE);
            CharSequence clip = cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0 ? cm.getPrimaryClip().getItemAt(0).getText() : null;
            if (clip != null && OpexgramBackup.importJson(clip.toString())) {
                BulletinFactory.of(this).createSimpleBulletin(R.raw.ic_save_to_gallery, getString(R.string.OpexgramBackupImported)).show();
            } else {
                BulletinFactory.of(this).createErrorBulletin(getString(R.string.OpexgramBackupInvalid)).show();
            }
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

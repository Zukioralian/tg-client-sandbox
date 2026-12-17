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
            items.add(UItem.asShadow(null));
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
        } else if (category == CATEGORY_GENERAL) {
            items.add(UItem.asButton(ID_HAPTICS, R.drawable.msg_settings, getString(R.string.OpexgramHaptics)));
            items.add(UItem.asShadow(getString(R.string.OpexgramHapticsInfo)));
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
        } else if (item.id == ID_HAPTICS) {
            presentFragment(new HapticsSettingsFragment());
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

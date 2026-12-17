package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class QuoteSettingsFragment extends UniversalFragment {

    private static final int ID_SELECTION_BUTTON = 1;
    private static final int ID_HIDE_NAME = 2;
    private static final int ID_HIDE_AVATAR = 3;
    private static final int ID_HIDE_MEDIA = 4;
    private static final int ID_HIDE_REACTIONS = 5;
    private static final int ID_HIDE_TIME = 6;
    private static final int ID_HIDE_STATUS = 7;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramQuote);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        OpexgramQuotePrefs.ensureLoaded();
        items.add(UItem.asCheck(ID_SELECTION_BUTTON, getString(R.string.OpexgramQuoteSelectionButton))
                .setChecked(OpexgramQuotePrefs.selectionButton));
        items.add(UItem.asShadow(getString(R.string.OpexgramQuoteInfo)));

        items.add(UItem.asCheck(ID_HIDE_NAME, getString(R.string.OpexgramQuoteHideName))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_NAME) != 0));
        items.add(UItem.asCheck(ID_HIDE_AVATAR, getString(R.string.OpexgramQuoteHideAvatar))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_AVATAR) != 0));
        items.add(UItem.asCheck(ID_HIDE_MEDIA, getString(R.string.OpexgramQuoteHideMedia))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_MEDIA) != 0));
        items.add(UItem.asCheck(ID_HIDE_REACTIONS, getString(R.string.OpexgramQuoteHideReactions))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_REACTIONS) != 0));
        items.add(UItem.asCheck(ID_HIDE_TIME, getString(R.string.OpexgramQuoteHideTime))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_TIME) != 0));
        items.add(UItem.asCheck(ID_HIDE_STATUS, getString(R.string.OpexgramQuoteHideStatus))
                .setChecked((OpexgramQuotePrefs.hidden & OpexgramQuotePrefs.HIDE_STATUS) != 0));
        items.add(UItem.asShadow(null));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_SELECTION_BUTTON) {
            OpexgramQuotePrefs.setSelectionButton(!OpexgramQuotePrefs.selectionButton);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_NAME) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_NAME);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_AVATAR) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_AVATAR);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_MEDIA) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_MEDIA);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_REACTIONS) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_REACTIONS);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_TIME) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_TIME);
            listView.adapter.update(true);
        } else if (item.id == ID_HIDE_STATUS) {
            OpexgramQuotePrefs.toggleHidden(OpexgramQuotePrefs.HIDE_STATUS);
            listView.adapter.update(true);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

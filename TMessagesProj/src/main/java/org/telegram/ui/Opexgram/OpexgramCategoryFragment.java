package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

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
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_ROUNDING) {
            presentFragment(new RoundingSettingsFragment());
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;

/** Opexgram settings category screen. */
public final class we4 extends OpexgramCategoryFragment {

    public we4(int category) {
        super(category);
    }

    public static int v(int category) {
        switch (category) {
            case 3:
                return R.string.OpexgramCategoryChats;
            case 4:
                return R.string.OpexgramCategoryMedia;
            case 5:
                return R.string.OpexgramCategoryGeneral;
            case 6:
                return R.string.OpexgramCategoryAi;
            case 7:
                return R.string.OpexgramOther;
            case 1:
            default:
                return R.string.OpexgramCategoryAppearance;
        }
    }
}

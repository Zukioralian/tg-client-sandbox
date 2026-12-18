package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class rl4 extends UniversalFragment {
    public static final int[] a = {
            R.string.OpexgramQuoteBackgroundChat,
            R.string.OpexgramQuoteBackgroundTransparent,
            R.string.OpexgramQuoteBackgroundColor
    };
    public static final int[] b = {
            R.string.OpexgramQuoteMaskBlur,
            R.string.OpexgramQuoteMaskPixels,
            R.string.OpexgramQuoteMaskSpoiler,
            R.string.OpexgramQuoteMaskFill
    };
    public static final int[] c = {
            R.string.OpexgramQuoteButtonHeader,
            R.string.OpexgramQuoteButtonBottom
    };

    public static UItem f(int i, int i2, int i3) {
        UItem asCheck = UItem.asCheck(i, LocaleController.getString(i2));
        ql4.c();
        return asCheck.setChecked((ql4.g & i3) != 0);
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramQuoteLook)));
        String string = LocaleController.getString(R.string.OpexgramQuoteBackground);
        ql4.c();
        arrayList.add(UItem.asButton(1, string, LocaleController.getString(a[ql4.e])));
        ql4.c();
        if (ql4.e == 2) {
            String string2 = LocaleController.getString(R.string.OpexgramQuoteBackgroundColorPick);
            ql4.c();
            int i = ql4.f;
            int i2 = kf4.a;
            UItem ofFactory = UItem.ofFactory(kf4.class);
            ofFactory.id = 2;
            ofFactory.text = string2;
            ofFactory.intValue = i;
            arrayList.add(ofFactory);
        }
        String string3 = LocaleController.getString(R.string.OpexgramQuoteSelectionButton);
        ql4.c();
        arrayList.add(UItem.asButton(3, string3, LocaleController.getString(c[ql4.i ? 1 : 0])));
        arrayList.add(UItem.asShadow(-1, LocaleController.getString(R.string.OpexgramQuoteLookInfo)));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramQuoteHideHeader)));
        arrayList.add(f(4, R.string.OpexgramQuoteTime, 16));
        arrayList.add(f(5, R.string.OpexgramQuoteStatus, 32));
        arrayList.add(f(6, R.string.OpexgramQuoteReactions, 8));
        arrayList.add(f(7, R.string.OpexgramQuoteMedia, 4));
        arrayList.add(UItem.asShadow(-2, null));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramQuoteAnonymity)));
        arrayList.add(f(8, R.string.OpexgramQuoteHideNames, 1));
        arrayList.add(f(9, R.string.OpexgramQuoteHideAvatars, 2));
        String string4 = LocaleController.getString(R.string.OpexgramQuoteMask);
        ql4.c();
        arrayList.add(UItem.asButton(10, string4, LocaleController.getString(b[ql4.h])));
        arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.OpexgramQuoteAnonymityInfo)));
    }

    public final void g(View view, int[] iArr, int i, be4 be4Var) {
        if (getContext() != null && this.listView != null && view != null) {
            ItemOptions makeOptions = kh5.b(this, this.listView, view);
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int i3 = i2;
                makeOptions.addChecked(i == i2, LocaleController.getString(iArr[i2]), () -> {
                    be4Var.onClick(i3);
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                });
            }
            makeOptions.show();
        }
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramQuotes);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        int i3 = 4;
        if (i2 == 1) {
            ql4.c();
            g(view, a, ql4.e, new be4((byte) 4));
        } else if (i2 == 2) {
            ql4.c();
            nf4.a(this, ql4.f, new yj(this, (byte) 12));
        } else if (i2 == 3) {
            ql4.c();
            g(view, c, ql4.i ? 1 : 0, new be4((byte) 5));
        } else if (i2 == 10) {
            ql4.c();
            g(view, b, ql4.h, new be4((byte) 6));
        } else {
            switch (i2) {
                case 4:
                    i3 = 16;
                    break;
                case 5:
                    i3 = 32;
                    break;
                case 6:
                    i3 = 8;
                    break;
                case 7:
                    break;
                case 8:
                    i3 = 1;
                    break;
                case 9:
                    i3 = 2;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            if (i3 != 0) {
                ql4.f(i3);
                if (view instanceof TextCheckCell) {
                    ql4.c();
                    ((TextCheckCell) view).setChecked((ql4.g & i3) != 0);
                }
            }
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}

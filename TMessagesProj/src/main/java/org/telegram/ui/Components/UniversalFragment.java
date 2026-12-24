package org.telegram.ui.Components;

import static org.telegram.messenger.LocaleController.formatPluralString;
import static org.telegram.messenger.LocaleController.getString;
import org.telegram.messenger.LocaleController;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import androidx.recyclerview.widget.LinearLayoutManager;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AdjustPanLayoutHelper;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Opexgram.bd4;
import org.telegram.ui.Opexgram.fc4;
import org.telegram.ui.Opexgram.hc4;
import org.telegram.ui.Opexgram.lc4;
import org.telegram.ui.Opexgram.li7;
import org.telegram.ui.Opexgram.od4;
import org.telegram.ui.Opexgram.pb4;
import org.telegram.ui.Opexgram.sc4;
import org.telegram.ui.Opexgram.xx3;
import org.telegram.ui.Stars.StarsController;

import java.util.ArrayList;

public abstract class UniversalFragment extends BaseFragment {

    public UniversalRecyclerView listView;
    protected FrameLayout contentView;

    @Override
    public View createView(Context context) {
        final ActionBar.ActionBarMenuOnItemClick onItemClick = new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        };
        if (simpleActionBar != null) {
            simpleActionBar.setBackButtonDrawable(new BackDrawable(false));
            simpleActionBar.setTitle(getTitle());
            simpleActionBar.setActionBarMenuOnItemClick(onItemClick);
        } else {
            actionBar.setBackButtonDrawable(new BackDrawable(false));
            actionBar.setAllowOverlayTitle(true);
            actionBar.setTitle(getTitle());
            actionBar.setActionBarMenuOnItemClick(onItemClick);
        }

        contentView = new SizeNotifierFrameLayout(context) {
            @Override
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                super.onMeasure(
                    MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(widthMeasureSpec), MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(heightMeasureSpec), MeasureSpec.EXACTLY)
                );
            }
        };
        if (!useSimpleActionBar()) {
            // simple screens: the sectioned list draws the screen background itself
            ThemeBind.backgroundColor(contentView, Theme.key_windowBackgroundGray);
        }

        listView = new UniversalRecyclerView(this, this::fillItems, this::onClick, this::onLongClick) {
            @Override
            protected void onMeasure(int widthSpec, int heightSpec) {
//                applyScrolledPosition();
                super.onMeasure(widthSpec, heightSpec);
            }

            @Override
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                super.onLayout(changed, l, t, r, b);
                savedScrollPosition = -1;
            }
        };
        contentView.addView(listView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        return fragmentView = contentView;
    }

    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotBusiness);
    }
    protected abstract void fillItems(ArrayList<UItem> items, UniversalAdapter adapter);

    public void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 == 4) {
            presentFragment(new hc4());
            return;
        }
        if (i2 == 9) {
            bd4 bd4Var = new bd4();
            bd4Var.d = li7.a(-223293075494440L);
            bd4Var.e = li7.a(-223297370461736L);
            presentFragment(bd4Var);
            return;
        }
        if (i2 == 10) {
            presentFragment(new sc4());
            return;
        }
        if (i2 == 11) {
            presentFragment(new pb4(false));
            return;
        }
        if (i2 == 12) {
            presentFragment(new pb4(true));
            return;
        }
        if (i2 == 13) {
            presentFragment(new od4());
            return;
        }
        if (i2 == 5) {
            lc4 lc4Var = new lc4();
            lc4Var.a = new ArrayList();
            presentFragment(lc4Var);
        } else {
            if (i2 == 14) {
                presentFragment(new fc4());
                return;
            }
            if (i2 == 6) {
                StarsController.getInstance(this.currentAccount).loadStarGifts();
                Bundle bundle = new Bundle();
                bundle.putBoolean(li7.a(-223512118826536L), true);
                bundle.putBoolean(li7.a(-223559363466792L), false);
                bundle.putBoolean(li7.a(-223619493008936L), false);
                bundle.putInt(li7.a(-223696802420264L), 4);
                DialogsActivity dialogsActivity = new DialogsActivity(bundle);
                dialogsActivity.setDelegate(new xx3(this, (byte) 15));
                presentFragment(dialogsActivity);
            }
        }
    }

    public boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    private int savedScrollPosition = -1;
    private int savedScrollOffset;

    public void saveScrollPosition() {
        if (listView != null && listView.getChildCount() > 0) {
            View view = null;
            int position = -1;
            int top = Integer.MAX_VALUE;
            for (int i = 0; i < listView.getChildCount(); i++) {
                int childPosition = listView.getChildAdapterPosition(listView.getChildAt(i));
                View child = listView.getChildAt(i);
                if (childPosition != RecyclerListView.NO_POSITION && child.getTop() < top) {
                    view = child;
                    position = childPosition;
                    top = child.getTop();
                }
            }
            if (view != null) {
                savedScrollPosition = position;
                savedScrollOffset = view.getTop();
                if (savedScrollPosition == 0 && savedScrollOffset > AndroidUtilities.dp(88)) {
                    savedScrollOffset = AndroidUtilities.dp(88);
                }
                listView.layoutManager.scrollToPositionWithOffset(position, view.getTop() - listView.getPaddingTop());
            }
        }
    }

    public void applyScrolledPosition() {
        if (savedScrollPosition >= 0) {
            listView.layoutManager.scrollToPositionWithOffset(savedScrollPosition, savedScrollOffset - listView.getPaddingTop());
        }
    }
}

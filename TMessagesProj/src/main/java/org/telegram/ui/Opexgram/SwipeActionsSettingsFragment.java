package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class SwipeActionsSettingsFragment extends UniversalFragment {

    private static final int ID_ENABLE = 1;
    private static final int ID_COMPACT = 2;
    private static final int ID_RESET = 3;
    private static final int ID_ACTION_BASE = 100;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramSwipeActions);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asCheck(ID_ENABLE, getString(R.string.OpexgramSwipeActionsEnable))
                .setChecked(OpexgramSwipeActions.isEnabled()));
        items.add(UItem.asCheck(ID_COMPACT, getString(R.string.OpexgramSwipeActionsCompact))
                .setChecked(OpexgramSwipeActions.isCompact()));
        items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsInfo)));

        items.add(UItem.asHeader(getString(R.string.OpexgramSwipeActionsList)));
        ArrayList<OpexgramSwipeActions.Action> actions = OpexgramSwipeActions.getOrderedActions();
        for (int i = 0; i < actions.size(); i++) {
            OpexgramSwipeActions.Action action = actions.get(i);
            items.add(UItem.asCheck(ID_ACTION_BASE + i, getString(action.titleRes))
                    .setChecked(OpexgramSwipeActions.isActionEnabled(action.id)));
        }
        items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsListInfo)));

        items.add(UItem.asButton(ID_RESET, R.drawable.msg_reset, getString(R.string.OpexgramSwipeActionsReset)).red());
        items.add(UItem.asShadow(null));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_ENABLE) {
            OpexgramSwipeActions.setEnabled(!OpexgramSwipeActions.isEnabled());
            listView.adapter.update(true);
        } else if (item.id == ID_COMPACT) {
            OpexgramSwipeActions.toggleCompact();
            listView.adapter.update(true);
        } else if (item.id == ID_RESET) {
            new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                    .setTitle(getString(R.string.OpexgramSwipeActionsResetTitle))
                    .setMessage(getString(R.string.OpexgramSwipeActionsResetMessage))
                    .setPositiveButton(getString(R.string.Reset), (d, w) -> {
                        OpexgramSwipeActions.reset();
                        listView.adapter.update(true);
                    })
                    .setNegativeButton(getString(R.string.Cancel), null)
                    .show();
        } else if (item.id >= ID_ACTION_BASE) {
            ArrayList<OpexgramSwipeActions.Action> actions = OpexgramSwipeActions.getOrderedActions();
            int index = item.id - ID_ACTION_BASE;
            if (index >= 0 && index < actions.size()) {
                OpexgramSwipeActions.Action action = actions.get(index);
                OpexgramSwipeActions.setActionEnabled(action.id, !OpexgramSwipeActions.isActionEnabled(action.id));
                listView.adapter.update(true);
            }
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

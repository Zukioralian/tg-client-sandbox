package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.HashMap;

/** Port of cp4.java: swipe actions settings. */
public class SwipeActionsSettingsFragment extends UniversalFragment {

    public static final int ID_ENABLE = getString(R.string.OpexgramSwipeActionsEnable).hashCode();
    public static final int ID_COMPACT = getString(R.string.OpexgramSwipeActionsCompact).hashCode();
    public static final int ID_THRESHOLD = getString(R.string.OpexgramSwipeActionsThreshold).hashCode();

    private final HashMap<Integer, String> actionIds = new HashMap<>();
    private OpexgramSwipePreviewView preview;

    @Override
    public View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        actionBar.createMenu().addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, getString(R.string.OpexgramSwipeActionsReset));
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                } else if (id == 1) {
                    new AlertDialog.Builder(getContext(), getResourceProvider())
                            .setTitle(getString(R.string.OpexgramSwipeActionsResetTitle))
                            .setMessage(getString(R.string.OpexgramSwipeActionsResetMessage))
                            .setNegativeButton(getString(R.string.Cancel), null)
                            .setPositiveButton(getString(R.string.Reset), (dialog, which) -> {
                                OpexgramSwipeActions.reset();
                                if (listView != null) {
                                    listView.adapter.update(true);
                                }
                                f();
                            })
                            .makeRed(-1)
                            .show();
                }
            }
        });
        preview = new OpexgramSwipePreviewView(context, currentAccount, getResourceProvider());
        frameLayout.addView(preview, LayoutHelper.createFrame(-1, 180, 48));
        listView.setSections();
        listView.setClipToPadding(true);
        listView.setPadding(0, AndroidUtilities.dp(180.0f), 0, 0);
        listView.listenReorder((position, items) -> {
            ArrayList<String> ids = new ArrayList<>(items.size());
            for (UItem item : items) {
                String id = actionIds.get(item.id);
                if (id != null) {
                    ids.add(id);
                }
            }
            if (ids.isEmpty()) {
                return;
            }
            OpexgramSwipeActions.setOrder(ids);
            f();
        });
        listView.allowReorder(true);
        return frameLayout;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramSwipeActions);
    }

    protected void f() {
        if (preview != null) {
            preview.d();
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        boolean enabled = OpexgramSwipeActions.isEnabled();
        items.add(UItem.asCheck(ID_ENABLE, getString(R.string.OpexgramSwipeActionsEnable))
                .setChecked(enabled));
        if (!enabled) {
            items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsInfo)));
            return;
        }
        items.add(OpexgramSwipeSettingsHelper.SliderFactory.of(
                ID_THRESHOLD,
                getString(R.string.OpexgramSwipeActionsThreshold),
                Math.round(5.0f),
                Math.round(25.0f),
                1,
                Math.round(OpexgramSwipeActions.getThreshold() / 10.0f),
                OpexgramSwipeActions.getThreshold() != 100,
                value -> (value * 10) + "%",
                value -> {
                    int threshold = Math.max(50, Math.min(250, value * 10));
                    if (OpexgramSwipeActions.getThreshold() != threshold) {
                        OpexgramSwipeActions.setThreshold(threshold);
                    }
                    f();
                },
                () -> {
                    if (listView != null) {
                        listView.adapter.update(true);
                    }
                }));
        items.add(UItem.asCheck(ID_COMPACT, getString(R.string.OpexgramSwipeActionsCompact))
                .setChecked(OpexgramSwipeActions.isCompact()));
        items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsInfo)));
        items.add(UItem.asHeader(getString(R.string.OpexgramSwipeActionsList)));
        adapter.reorderSectionStart();
        ArrayList<OpexgramSwipeActions.Action> actions = OpexgramSwipeActions.getOrderedActions();
        for (int i = 0; i < actions.size(); i++) {
            OpexgramSwipeActions.Action action = actions.get(i);
            String id = action.id;
            actionIds.put(id.hashCode(), id);
            items.add(OpexgramSwipeSettingsHelper.CheckFactory.of(
                    id.hashCode(),
                    getString(action.titleRes),
                    action.iconRes,
                    0,
                    0,
                    OpexgramSwipeActions.isActionEnabled(id)));
        }
        adapter.reorderSectionEnd();
        items.add(UItem.asShadow(getString(R.string.OpexgramSwipeActionsListInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == ID_ENABLE) {
            OpexgramSwipeActions.setEnabled(!OpexgramSwipeActions.isEnabled());
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(OpexgramSwipeActions.isEnabled());
            }
            listView.adapter.update(true);
            f();
            return;
        }
        if (id == ID_COMPACT) {
            OpexgramSwipeActions.toggleCompact();
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(OpexgramSwipeActions.isCompact());
            }
            f();
            return;
        }
        String actionId = actionIds.get(id);
        if (actionId == null) {
            return;
        }
        boolean checked = !OpexgramSwipeActions.isActionEnabled(actionId);
        OpexgramSwipeActions.setActionEnabled(actionId, checked);
        item.checked = checked;
        if (view instanceof OpexgramSwipeSettingsHelper.CheckCell) {
            ((OpexgramSwipeSettingsHelper.CheckCell) view).setChecked(checked);
        }
        f();
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (listView != null) {
            listView.adapter.update(true);
        }
        f();
    }
}

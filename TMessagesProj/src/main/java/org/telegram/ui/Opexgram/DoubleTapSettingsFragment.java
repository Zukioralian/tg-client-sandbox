package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.R;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class DoubleTapSettingsFragment extends UniversalFragment {

    private static final int ID_INCOMING = 1;
    private static final int ID_OUTGOING = 2;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramDoubleTap);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        OpexgramDoubleTap.Action inc = OpexgramDoubleTap.ACTIONS.get(OpexgramDoubleTap.getAction(false));
        OpexgramDoubleTap.Action out = OpexgramDoubleTap.ACTIONS.get(OpexgramDoubleTap.getAction(true));
        items.add(UItem.asButton(ID_INCOMING, R.drawable.msg_reactions2, getString(R.string.OpexgramDoubleTapIncoming), inc != null ? getString(inc.titleRes) : ""));
        items.add(UItem.asButton(ID_OUTGOING, R.drawable.msg_reactions2, getString(R.string.OpexgramDoubleTapOutgoing), out != null ? getString(out.titleRes) : ""));
        items.add(UItem.asShadow(getString(R.string.OpexgramDoubleTapInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_INCOMING || item.id == ID_OUTGOING) {
            boolean outgoing = item.id == ID_OUTGOING;
            String current = OpexgramDoubleTap.getAction(outgoing);
            ItemOptions options = ItemOptions.makeOptions(this, view);
            for (OpexgramDoubleTap.Action action : OpexgramDoubleTap.ACTIONS.values()) {
                options.addChecked(current.equals(action.id), getString(action.titleRes), () -> {
                    OpexgramDoubleTap.setAction(outgoing, action.id);
                    listView.adapter.update(true);
                });
            }
            options.show();
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

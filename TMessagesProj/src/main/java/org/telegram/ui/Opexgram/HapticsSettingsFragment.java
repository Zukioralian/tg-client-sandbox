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

public class HapticsSettingsFragment extends UniversalFragment {

    private static final int ID_ENABLE = 1;
    private static final int ID_INTENSITY = 2;
    private static final int[] INTENSITY_OPTIONS = {50, 75, 100, 125, 150, 200};

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramHaptics);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asCheck(ID_ENABLE, getString(R.string.OpexgramHapticsEnable))
                .setChecked(OpexgramHaptics.isEnabled()));
        items.add(UItem.asButton(ID_INTENSITY, R.drawable.msg_settings, getString(R.string.OpexgramHapticsIntensity), OpexgramHaptics.getIntensity() + "%"));
        items.add(UItem.asShadow(getString(R.string.OpexgramHapticsInfo)));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_ENABLE) {
            OpexgramHaptics.setEnabled(!OpexgramHaptics.isEnabled());
            OpexgramHaptics.perform(view, OpexgramHapticEffect.CLICK);
            listView.adapter.update(true);
        } else if (item.id == ID_INTENSITY) {
            int current = OpexgramHaptics.getIntensity();
            ItemOptions options = ItemOptions.makeOptions(this, view);
            for (int val : INTENSITY_OPTIONS) {
                options.addChecked(current == val, val + "%", () -> {
                    OpexgramHaptics.setIntensity(val);
                    OpexgramHaptics.perform(view, OpexgramHapticEffect.CLICK);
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

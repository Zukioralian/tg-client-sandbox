package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class kj4 extends UniversalFragment {
    public static void f(View view, boolean z) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(z);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(z);
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asButtonCheck(1, LocaleController.getString(R.string.OpexgramMaterialMediaLoader), LocaleController.getString(R.string.OpexgramMaterialMediaLoaderInfo))
                .wrapSubtext()
                .setChecked(SharedConfig.md3MediaLoader));
        if (SharedConfig.md3MediaLoader) {
            arrayList.add(UItem.asShadow(-2, null));
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramShapeHeader)));
            int i = gj4.a;
            UItem ofFactory = UItem.ofFactory(gj4.class);
            ofFactory.id = 2;
            arrayList.add(ofFactory);
            arrayList.add(g(3, R.string.OpexgramMediaLoaderThickness, 2, 8, SharedConfig.md3MediaLoaderThickness, 4, SharedConfig::setMd3MediaLoaderThickness));
            arrayList.add(g(4, R.string.OpexgramMediaLoaderGap, 0, 10, SharedConfig.md3MediaLoaderGap, 4, SharedConfig::setMd3MediaLoaderGap));
            arrayList.add(UItem.asButtonCheck(5, LocaleController.getString(R.string.OpexgramMediaLoaderDot), LocaleController.getString(R.string.OpexgramMediaLoaderDotInfo))
                    .wrapSubtext()
                    .setChecked(SharedConfig.md3MediaLoaderDot));
            arrayList.add(UItem.asShadow(-3, null));
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramWaveHeader)));
            arrayList.add(UItem.asCheck(6, LocaleController.getString(R.string.OpexgramMediaLoaderWaveEnabled))
                    .setChecked(SharedConfig.md3MediaLoaderWave));
            if (SharedConfig.md3MediaLoaderWave) {
                arrayList.add(g(7, R.string.OpexgramMediaLoaderWaveHeight, 1, 6, SharedConfig.md3MediaLoaderWaveHeight, 2, SharedConfig::setMd3MediaLoaderWaveHeight));
                arrayList.add(g(8, R.string.OpexgramMediaLoaderWaveLength, 8, 40, SharedConfig.md3MediaLoaderWaveLength, 16, SharedConfig::setMd3MediaLoaderWaveLength));
                int i2 = SharedConfig.md3MediaLoaderWaveSpeed;
                arrayList.add(bo4.a(
                        9,
                        LocaleController.getString(R.string.OpexgramMaterialPlayerWaveSpeed),
                        0,
                        60,
                        1,
                        i2,
                        i2 != 24,
                        val -> val + "dp/s",
                        val -> {
                            SharedConfig.setMd3MediaLoaderWaveSpeed(val);
                            h();
                        },
                        () -> {
                            SharedConfig.setMd3MediaLoaderWaveSpeed(24);
                            h();
                            if (this.listView != null && this.listView.adapter != null) {
                                this.listView.adapter.update(true);
                            }
                        }
                ));
            }
        }
        arrayList.add(UItem.asShadow(-1, null));
    }

    public final UItem g(int i, int i2, int i3, int i4, int i5, int i6, Utilities.Callback<Integer> callback) {
        return bo4.a(
                i,
                LocaleController.getString(i2),
                i3,
                i4,
                1,
                i5,
                i5 != i6,
                val -> val + "dp",
                val -> {
                    callback.run(val);
                    h();
                },
                () -> {
                    callback.run(i6);
                    h();
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                }
        );
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramMediaLoaderHeader);
    }

    public final void h() {
        if (this.listView != null) {
            for (int i = 0; i < this.listView.getChildCount(); i++) {
                View childAt = this.listView.getChildAt(i);
                if (childAt instanceof ij4) {
                    ((ij4) childAt).e.invalidate();
                }
            }
        }
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 == 1) {
            SharedConfig.toggleMd3MediaLoader();
            f(view, SharedConfig.md3MediaLoader);
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            if (getParentLayout() != null) {
                getParentLayout().rebuildAllFragmentViews(false, false);
            }
        } else if (i2 == 6) {
            SharedConfig.toggleMd3MediaLoaderWave();
            f(view, SharedConfig.md3MediaLoaderWave);
            h();
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
        } else if (i2 == 5) {
            SharedConfig.toggleMd3MediaLoaderDot();
            f(view, SharedConfig.md3MediaLoaderDot);
            h();
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}

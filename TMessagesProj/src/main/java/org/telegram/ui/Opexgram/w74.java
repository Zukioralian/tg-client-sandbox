package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class w74 extends UniversalFragment {

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        boolean configured = p74.k();
        boolean enabled = p74.g();

        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiFeatures)));
        items.add(UItem.asButtonCheck(1, LocaleController.getString(R.string.OpexgramFeatureEnable), LocaleController.getString(R.string.OpexgramAiFactCheckEnableInfo))
                .wrapSubtext()
                .setChecked(enabled)
                .onBind(view -> {
                    if (view instanceof NotificationsCheckCell) {
                        ((NotificationsCheckCell) view).setDrawLine(false);
                    }
                    view.setAlpha(configured ? 1.0f : 0.55f);
                }));

        String webSearchTitle = LocaleController.getString(R.string.OpexgramAiWebSearch);
        int webSearchProvider = p74.s();
        String webSearchSubtitle;
        if (webSearchProvider == 1) {
            webSearchSubtitle = LocaleController.getString(R.string.OpexgramAiWebSearchGemini);
        } else if (webSearchProvider == 2) {
            webSearchSubtitle = LocaleController.getString(R.string.OpexgramAiWebSearchOpenAi);
        } else if (webSearchProvider == 3) {
            webSearchSubtitle = LocaleController.getString(R.string.OpexgramAiWebSearchOpenRouter);
        } else {
            webSearchSubtitle = LocaleController.getString(R.string.OpexgramAiWebSearchUnsupported);
        }

        items.add(UItem.asButtonCheck(2, webSearchTitle, webSearchSubtitle)
                .wrapSubtext()
                .setChecked(p74.h("web_search"))
                .onBind(view -> {
                    boolean active = configured && p74.s() != 0;
                    if (view instanceof NotificationsCheckCell) {
                        ((NotificationsCheckCell) view).setDrawLine(false);
                    }
                    view.setAlpha(active ? 1.0f : 0.55f);
                }));

        items.add(UItem.asShadow(-2, LocaleController.getString(R.string.OpexgramAiWebSearchInfo)));

        u74.i();
        int count = u74.d.size();
        if (count > 0) {
            items.add(UItem.asButton(3, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramAiFactCheckClear), String.valueOf(count)).red());
            items.add(UItem.asShadow(-3, LocaleController.getString(R.string.OpexgramAiFactCheckClearInfo)));
        }
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiFactCheckSettings);
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1) {
            if (p74.k()) {
                p74.v("fact_check", !p74.g());
                boolean checked = p74.g();
                if (view instanceof TextCheckCell) {
                    ((TextCheckCell) view).setChecked(checked);
                } else if (view instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) view).setChecked(checked);
                }
            } else {
                presentFragment(new j84());
            }
        } else if (id == 2) {
            if (p74.k()) {
                if (p74.s() != 0) {
                    p74.v("web_search", !p74.h("web_search"));
                    boolean checked = p74.h("web_search");
                    if (view instanceof TextCheckCell) {
                        ((TextCheckCell) view).setChecked(checked);
                    } else if (view instanceof NotificationsCheckCell) {
                        ((NotificationsCheckCell) view).setChecked(checked);
                    }
                } else {
                    BulletinFactory.of(this).createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.OpexgramAiWebSearchUnsupported)).show();
                }
            } else {
                presentFragment(new j84());
            }
        } else if (id == 3) {
            new AlertDialog.Builder(getContext(), getResourceProvider())
                    .setTitle(LocaleController.getString(R.string.OpexgramAiFactCheckClearTitle))
                    .setMessage(LocaleController.getString(R.string.OpexgramAiFactCheckClearMessage))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .setPositiveButton(LocaleController.getString(R.string.OpexgramClear), (dialog, which) -> {
                        u74.i();
                        u74.d.clear();
                        try {
                            u74.m().edit().remove("items").apply();
                        } catch (Throwable ignored) {
                        }
                        if (listView != null && listView.adapter != null) {
                            listView.adapter.update(true);
                        }
                    })
                    .makeRed(AlertDialog.BUTTON_POSITIVE)
                    .show();
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

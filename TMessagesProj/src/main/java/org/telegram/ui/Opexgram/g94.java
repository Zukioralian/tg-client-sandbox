package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class g94 extends UniversalFragment {

    public static void f(View view, boolean enabled) {
        if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setDrawLine(false);
        }
        view.setAlpha(enabled ? 1.0f : 0.55f);
    }

    public static void h(View view, boolean checked) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(checked);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(checked);
        }
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    public boolean g() {
        if (p74.k()) {
            return false;
        }
        presentFragment(new j84());
        return true;
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiSummarySettings);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        boolean enabled = p74.k();
        x93.s(R.string.OpexgramAiFeatures, items);
        String title = LocaleController.getString(R.string.OpexgramAiUnreadSummary);
        boolean checked = p74.K();
        items.add(UItem.asButtonCheck(1, title, LocaleController.getString(R.string.OpexgramAiUnreadSummaryInfo))
                .wrapSubtext().setChecked(checked).onBind(view -> f(view, enabled)));
        title = LocaleController.getString(R.string.OpexgramAiSelectionSummary);
        checked = p74.t();
        items.add(UItem.asButtonCheck(2, title, LocaleController.getString(R.string.OpexgramAiSelectionSummaryInfo))
                .wrapSubtext().setChecked(checked).onBind(view -> f(view, enabled)));
        title = LocaleController.getString(R.string.OpexgramAiTldr);
        checked = p74.h("tldr");
        items.add(UItem.asButtonCheck(6, title, LocaleController.getString(R.string.OpexgramAiTldrInfo))
                .wrapSubtext().setChecked(checked).onBind(view -> f(view, enabled)));
        items.add(UItem.asShadow(-1, null));
        title = LocaleController.getString(R.string.OpexgramAiPrompt);
        int label = TextUtils.isEmpty(p74.x("summary_prompt", ""))
                ? R.string.OpexgramAiPromptDefault : R.string.OpexgramAiPromptCustom;
        items.add(UItem.asButton(4, R.drawable.msg_edit, title, LocaleController.getString(label)));
        if (!TextUtils.isEmpty(p74.x("summary_prompt", ""))) {
            items.add(UItem.asButton(5, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramAiPromptReset)).red());
        }
        x93.r(R.string.OpexgramAiPromptInfo, -3, items);
    }
    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1) {
            if (!g()) {
                p74.A();
                h(view, p74.K());
            }
        } else if (id == 2) {
            if (!g()) {
                try {
                    p74.n().edit().putBoolean("selection_summary", !p74.t()).apply();
                } catch (Throwable ignored) {
                }
                h(view, p74.t());
            }
        } else if (id == 6) {
            if (!g()) {
                p74.v("tldr", !p74.h("tldr"));
                h(view, p74.h("tldr"));
            }
        } else if (id == 4) {
            Context context = getContext();
            if (context != null) {
                Theme.ResourcesProvider resourcesProvider = getResourceProvider();
                EditTextBoldCursor editText = new EditTextBoldCursor(context);
                editText.setBackground(null);
                editText.setLineColors(
                        Theme.getColor(Theme.key_dialogInputField, resourcesProvider),
                        Theme.getColor(Theme.key_dialogInputFieldActivated, resourcesProvider),
                        Theme.getColor(Theme.key_text_RedRegular, resourcesProvider)
                );
                editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
                editText.setHintColor(Theme.getColor(Theme.key_dialogTextHint, resourcesProvider));
                editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, resourcesProvider));
                editText.setCursorColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
                editText.setCursorSize(AndroidUtilities.dp(20.0f));
                editText.setCursorWidth(1.5f);
                editText.setInputType(0x24001);
                editText.setSingleLine(false);
                editText.setMinLines(5);
                editText.setMaxLines(12);
                editText.setGravity(Gravity.TOP | Gravity.LEFT);
                editText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15.0f);
                editText.setPadding(0, AndroidUtilities.dp(6.0f), 0, AndroidUtilities.dp(6.0f));

                String prompt = p74.x("summary_prompt", "");
                if (TextUtils.isEmpty(prompt)) {
                    prompt = d94.a(false);
                }
                editText.setText(prompt);
                editText.setSelection(0);

                ScrollView scrollView = new ScrollView(context);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.addView(editText, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

                FrameLayout container = new FrameLayout(context);
                container.setPadding(AndroidUtilities.dp(21.0f), 0, AndroidUtilities.dp(21.0f), 0);
                container.addView(scrollView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

                new AlertDialog.Builder(context, resourcesProvider)
                        .setTitle(LocaleController.getString(R.string.OpexgramAiPrompt))
                        .setView(container)
                        .setPositiveButton(LocaleController.getString(R.string.Save), (dialog, which) -> {
                            String trimmed = editText.getText().toString().trim();
                            if (trimmed.equals(d94.a(false))) {
                                try {
                                    p74.n().edit().remove("summary_prompt").apply();
                                } catch (Throwable ignored) {
                                }
                            } else {
                                try {
                                    p74.n().edit().putString("summary_prompt", trimmed).apply();
                                } catch (Throwable ignored) {
                                }
                            }
                            if (listView != null && listView.adapter != null) {
                                listView.adapter.update(true);
                            }
                        })
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .create()
                        .show();
            }
        } else if (id == 5) {
            new AlertDialog.Builder(getContext(), getResourceProvider())
                    .setTitle(LocaleController.getString(R.string.OpexgramAiPromptResetTitle))
                    .setMessage(LocaleController.getString(R.string.OpexgramAiPromptResetMessage))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .setPositiveButton(LocaleController.getString(R.string.Reset), (dialog, which) -> {
                        try {
                            p74.n().edit().remove("summary_prompt").apply();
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

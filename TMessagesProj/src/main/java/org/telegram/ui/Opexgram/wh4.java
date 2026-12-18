package org.telegram.ui.Opexgram;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;

/** Small text input dialog used by the AI connection screen. */
public abstract class wh4 {

    public static void a(Context context, Theme.ResourcesProvider resourcesProvider, int titleRes,
                         String value, String hint, int inputType, boolean allowPaste,
                         Utilities.Callback<String> callback) {
        if (context == null) {
            return;
        }
        EditTextBoldCursor editText = new EditTextBoldCursor(context);
        editText.setBackground(null);
        editText.setLineColors(
                Theme.getColor(Theme.key_dialogInputField, resourcesProvider),
                Theme.getColor(Theme.key_dialogInputFieldActivated, resourcesProvider),
                Theme.getColor(Theme.key_text_RedRegular, resourcesProvider)
        );
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
        int hintColor = Theme.getColor(Theme.key_dialogTextHint, resourcesProvider);
        editText.setHintColor(hintColor);
        editText.setHintTextColor(hintColor);
        editText.setCursorColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
        editText.setCursorSize(AndroidUtilities.dp(20f));
        editText.setCursorWidth(1.5f);
        editText.setInputType(inputType);
        editText.setHint(hint);
        editText.setText(value);
        editText.setSelection(editText.getText().length());
        editText.setTextSize(1, 16f);
        editText.setPadding(0, AndroidUtilities.dp(6f), 0, AndroidUtilities.dp(6f));

        FrameLayout container = new FrameLayout(context);
        container.setPadding(AndroidUtilities.dp(21f), 0, AndroidUtilities.dp(21f), 0);
        container.addView(editText, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        if (allowPaste) {
            try {
                ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
                if (clipboard != null && clipboard.hasPrimaryClip()) {
                    ClipDescription description = clipboard.getPrimaryClipDescription();
                    if (description != null && (description.hasMimeType("text/plain") || description.hasMimeType("text/html"))) {
                        TextView paste = new TextView(context);
                        paste.setText(LocaleController.getString(R.string.Paste));
                        paste.setTextSize(1, 14f);
                        paste.setTypeface(AndroidUtilities.bold());
                        paste.setTextColor(Theme.getColor(Theme.key_dialogTextBlue2, resourcesProvider));
                        paste.setPadding(AndroidUtilities.dp(10f), AndroidUtilities.dp(4f), AndroidUtilities.dp(10f), AndroidUtilities.dp(4f));
                        paste.setBackground(Theme.createSelectorDrawable(
                                Theme.getColor(Theme.key_listSelector, resourcesProvider), 7));
                        paste.setOnClickListener(v -> {
                            String text = null;
                            try {
                                ClipboardManager cm = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
                                ClipData clip = cm == null ? null : cm.getPrimaryClip();
                                if (clip != null && clip.getItemCount() != 0) {
                                    CharSequence coerced = clip.getItemAt(0).coerceToText(context);
                                    if (coerced != null) {
                                        text = coerced.toString().trim();
                                    }
                                }
                            } catch (Throwable ignored) {
                            }
                            if (!TextUtils.isEmpty(text)) {
                                editText.setText(text);
                                editText.setSelection(editText.getText().length());
                                v.setVisibility(View.GONE);
                            }
                        });
                        container.addView(paste, LayoutHelper.createFrame(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, Gravity.END | Gravity.CENTER_VERTICAL));
                        editText.setPadding(0, AndroidUtilities.dp(6f), AndroidUtilities.dp(100f), AndroidUtilities.dp(6f));
                    }
                }
            } catch (Throwable ignored) {
            }
        }

        new AlertDialog.Builder(context, resourcesProvider)
                .setTitle(LocaleController.getString(titleRes))
                .setView(container)
                .setPositiveButton(LocaleController.getString(R.string.Save), (dialog, which) -> {
                    if (callback != null) {
                        callback.run(editText.getText().toString());
                    }
                })
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .create()
                .show();
        editText.requestFocus();
        AndroidUtilities.showKeyboard(editText);
    }
}

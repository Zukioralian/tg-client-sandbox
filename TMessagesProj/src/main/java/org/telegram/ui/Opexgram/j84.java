package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.RadioButtonCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

import java.util.ArrayList;
import java.util.Locale;

/** OpexgramAiConnection settings screen. */
public final class j84 extends UniversalFragment {
    public ButtonWithCounterView a;
    public dl4 b;
    public TextView c;
    public boolean d;

    public static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return LocaleController.getString(R.string.OpexgramAiNotConfigured);
        }
        if (str.length() <= 24) {
            return str;
        }
        return str.substring(0, 11) + "…" + str.substring(str.length() - 12);
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        listView.setClipToPadding(false);
        listView.setPadding(0, 0, 0, AndroidUtilities.dp(92f));

        LinearLayout panel = new LinearLayout(context);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, getResourceProvider()));
        panel.setPadding(AndroidUtilities.dp(12f), AndroidUtilities.dp(10f), AndroidUtilities.dp(12f), AndroidUtilities.dp(12f));

        TextView status = new TextView(context);
        c = status;
        status.setTextSize(1, 13f);
        status.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, getResourceProvider()));
        status.setGravity(Gravity.CENTER);
        status.setMaxLines(2);
        status.setEllipsize(TextUtils.TruncateAt.END);
        status.setVisibility(View.GONE);
        panel.addView(status, LayoutHelper.createLinear(-1, -2, 24f, 0f, 24f, 8f));

        dl4 progress = new dl4(context, getResourceProvider());
        b = progress;
        progress.a(false, false);
        panel.addView(progress, LayoutHelper.createLinear(-1, 6, 1, 24, 0, 24, 10));

        ButtonWithCounterView button = new ButtonWithCounterView(context, getResourceProvider()).setRound();
        a = button;
        button.setText(LocaleController.getString(R.string.OpexgramAiTest), false);
        a.setOnClickListener(v -> {
            if (d) {
                return;
            }
            if (!p74.k()) {
                BulletinFactory.of(j84.this).createSimpleBulletin(
                        R.raw.error, LocaleController.getString(R.string.OpexgramAiNotConfigured)).show();
                return;
            }
            d = true;
            g();
            long started = SystemClock.elapsedRealtime();
            o74.e("You are a connection test. Answer with the single word OK.", "ping", (answer, error) -> {
                d = false;
                p74.r((int) (SystemClock.elapsedRealtime() - started), error);
                if (getContext() != null) {
                    g();
                    if (!TextUtils.isEmpty(error)) {
                        BulletinFactory.of(j84.this).createSimpleBulletin(
                                R.raw.error, LocaleController.getString(R.string.OpexgramAiTestFailed), error).show();
                    } else {
                        BulletinFactory.of(j84.this).createSimpleBulletin(
                                R.raw.contact_check, LocaleController.getString(R.string.OpexgramAiTestOk)).show();
                    }
                }
            });
        });
        panel.addView(button, LayoutHelper.createLinear(-1, 48));

        ((FrameLayout) view).addView(panel, LayoutHelper.createFrame(-1, -2, Gravity.BOTTOM));
        panel.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            int height = bottom - top;
            if (height > 0 && listView != null && listView.getPaddingBottom() != height) {
                listView.setPadding(0, 0, 0, height);
            }
        });
        i();
        return view;
    }

    public SpannableString f(int colorKey, String text) {
        SpannableString spannable = new SpannableString(text);
        spannable.setSpan(new ForegroundColorSpan(Theme.getColor(colorKey, getResourceProvider())),
                0, spannable.length(), 0);
        return spannable;
    }

    private void bindValueCell(View view, boolean keyValue) {
        if (!(view instanceof TextCell)) {
            return;
        }
        TextCell cell = (TextCell) view;
        cell.setPrioritizeTitleOverValue(false);
        cell.setSubtitle(null);
        int colorKey;
        if (keyValue && TextUtils.isEmpty(p74.a())) {
            colorKey = Theme.key_text_RedRegular;
        } else {
            colorKey = Theme.key_windowBackgroundWhiteValueText;
        }
        cell.getValueTextView().setTextColor(Theme.getColor(colorKey, getResourceProvider()));
    }

    @Override
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        int provider = p74.o();
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiProvider)));
        items.add(UItem.asRadio2(1,
                LocaleController.getString(R.string.OpexgramAiProviderOpenAi),
                LocaleController.getString(R.string.OpexgramAiProviderOpenAiInfo)).setChecked(provider == 0));
        items.add(UItem.asRadio2(8,
                LocaleController.getString(R.string.OpexgramAiProviderGemini),
                LocaleController.getString(R.string.OpexgramAiProviderGeminiInfo)).setChecked(provider == 1));
        items.add(UItem.asShadow(-4, null));
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiParams)));

        items.add(UItem.asButton(2, R.drawable.msg_link,
                LocaleController.getString(R.string.OpexgramAiEndpoint),
                h(p74.j(p74.f()))).onBind(view -> bindValueCell(view, false)));

        items.add(UItem.asButton(4, R.drawable.msg_bot,
                LocaleController.getString(R.string.OpexgramAiModel),
                h(p74.l())).onBind(view -> bindValueCell(view, false)));

        String key = p74.a();
        String keyValue;
        if (TextUtils.isEmpty(key)) {
            keyValue = LocaleController.getString(R.string.OpexgramAiNotConfigured);
        } else if (key.length() <= 4) {
            keyValue = "••••";
        } else {
            keyValue = "••••" + key.substring(key.length() - 4);
        }
        items.add(UItem.asButton(3, R.drawable.msg_secret,
                LocaleController.getString(R.string.OpexgramAiKey),
                keyValue).onBind(view -> bindValueCell(view, true)));

        if (!TextUtils.isEmpty(key)) {
            items.add(UItem.asButton(6, R.drawable.msg_reset,
                    LocaleController.getString(R.string.OpexgramAiClear)).red()
                    .onBind(view -> bindValueCell(view, false)));
        }
        items.add(UItem.asShadow(-2, LocaleController.getString(R.string.OpexgramAiDirectInfo)));
    }

    public void g() {
        i();
        if (listView == null) {
            return;
        }
        listView.adapter.update(true);
        listView.adapter.notifyDataSetChanged();
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiConnection);
    }

    public void i() {
        if (a == null) {
            return;
        }
        a.setEnabled(!d);
        b.a(d, true);
        SpannableString status;
        if (d) {
            status = f(Theme.key_windowBackgroundWhiteGrayText, LocaleController.getString(R.string.OpexgramAiTesting));
        } else if (p74.z()) {
            int ms;
            try {
                ms = p74.n().getInt("test_ms" + p74.y(p74.o()), 0);
            } catch (Throwable ignored) {
                ms = 0;
            }
            String seconds = String.format(Locale.getDefault(), "%.1f", ms / 1000f);
            status = f(Theme.key_windowBackgroundWhiteGreenText,
                    LocaleController.formatString(R.string.OpexgramAiTestAnswered, seconds));
        } else {
            String error = p74.x("test_error" + p74.y(p74.o()), "");
            status = TextUtils.isEmpty(error) ? null : f(Theme.key_text_RedRegular, error);
        }
        c.setText(status);
        c.setVisibility(status == null ? View.GONE : View.VISIBLE);
    }

    private void clearCredentials() {
        String suffix = p74.y(p74.o());
        try {
            p74.n().edit()
                    .remove("endpoint" + suffix)
                    .remove("api_key" + suffix)
                    .remove("model" + suffix)
                    .remove("transcribe_endpoint" + suffix)
                    .remove("transcribe_key" + suffix)
                    .remove("test_ok" + suffix)
                    .remove("test_ms" + suffix)
                    .remove("test_error" + suffix)
                    .apply();
        } catch (Throwable ignored) {
        }
        g();
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1 || id == 8) {
            int provider = id == 8 ? 1 : 0;
            if (provider == p74.o()) {
                return;
            }
            for (int i = 0; i < listView.getChildCount(); i++) {
                View child = listView.getChildAt(i);
                if (child instanceof RadioButtonCell) {
                    RadioButtonCell cell = (RadioButtonCell) child;
                    cell.setChecked(cell.itemId == id, true);
                }
            }
            try {
                p74.n().edit().putInt("provider", provider == 1 ? 1 : 0).apply();
            } catch (Throwable ignored) {
            }
            g();
            return;
        }
        if (id == 2) {
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiEndpoint,
                    p74.f(), p74.c(p74.o()), 17, false, value -> {
                        int provider = p74.o();
                        String v = TextUtils.isEmpty(value) ? p74.c(provider) : value.trim();
                        if (!v.equals(p74.f())) {
                            p74.e();
                        }
                        p74.p("endpoint" + p74.y(provider), v);
                        g();
                    });
            return;
        }
        if (id == 4) {
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiModel,
                    p74.l(), p74.o() == 1 ? "gemini-3.6-flash" : "gpt-4o-mini", 1, false, value -> {
                        int provider = p74.o();
                        String v;
                        if (TextUtils.isEmpty(value)) {
                            v = provider == 1 ? "gemini-3.6-flash" : "gpt-4o-mini";
                        } else {
                            v = value.trim();
                        }
                        if (!v.equals(p74.l())) {
                            p74.e();
                        }
                        p74.p("model" + p74.y(provider), v);
                        g();
                    });
            return;
        }
        if (id == 3) {
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiKey,
                    p74.a(), p74.o() == 1 ? "AIza…" : "sk-…", 0x91, true, value -> {
                        p74.u(value);
                        g();
                    });
            return;
        }
        if (id == 6) {
            new AlertDialog.Builder(getContext(), getResourceProvider())
                    .setTitle(LocaleController.getString(R.string.OpexgramAiClearTitle))
                    .setMessage(LocaleController.getString(R.string.OpexgramAiClearMessage))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .setPositiveButton(LocaleController.getString(R.string.OpexgramClear),
                            (dialog, which) -> clearCredentials())
                    .makeRed(-1)
                    .show();
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

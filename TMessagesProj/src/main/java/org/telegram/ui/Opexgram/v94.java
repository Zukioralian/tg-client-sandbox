package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.RadioButtonCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class v94 extends UniversalFragment {

    public static final int[] d = {-1, 0, 1, 2};

    public final ArrayList<mk> a = mk.a();
    public final Runnable b = this::h;
    public String c;

    public static void f(View view, boolean enabled) {
        if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setDrawLine(false);
        }
        view.setAlpha(enabled ? 1.0f : 0.55f);
    }

    public static String j(int provider) {
        if (provider == 2) {
            return LocaleController.getString(R.string.OpexgramAsrService);
        }
        if (provider == -1) {
            return LocaleController.getString(R.string.OpexgramAiVoiceServiceInherit);
        }
        return LocaleController.getString(provider == 1 ? R.string.OpexgramAiProviderGemini : R.string.OpexgramAiProviderOpenAi);
    }

    public static void k(View view, boolean checked) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(checked);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(checked);
        }
    }

    public static String l(String value) {
        if (TextUtils.isEmpty(value)) {
            return LocaleController.getString(R.string.OpexgramAiNotConfigured);
        }
        if (value.length() <= 24) {
            return value;
        }
        return value.substring(0, 11) + "…" + value.substring(value.length() - 12);
    }

    public static String m(mk model) {
        int state = jk.o(model);
        if (state == 2) {
            ik progress = model != null ? (ik) jk.b.get(model.f.a) : null;
            float p = 0f;
            if (progress != null && progress.e > 0) {
                p = Math.max(0f, Math.min(1f, (float) progress.f / (float) progress.e));
            }
            return LocaleController.formatString(R.string.OpexgramAsrLoading, Math.round(p * 100.0f));
        }
        if (state == 1) {
            return LocaleController.getString(R.string.OpexgramAsrQueued);
        }
        if (state == 3) {
            if (model != null && y94.a(model.f.a) >= 2) {
                return LocaleController.getString(R.string.OpexgramAsrBroken);
            }
            return LocaleController.formatString(R.string.OpexgramAsrReady, model.c);
        }
        String err = model != null ? (String) jk.c.get(model.f.a) : null;
        if (!TextUtils.isEmpty(err)) {
            return LocaleController.formatString(R.string.OpexgramAsrError, err);
        }
        return model.c + " · " + AndroidUtilities.formatFileSize(jk.d(model));
    }

    public static UItem n(int id, String title, boolean checked, int infoRes) {
        return UItem.asButtonCheck(id, title, LocaleController.getString(infoRes))
                .wrapSubtext()
                .setChecked(checked);
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        boolean configured = p74.B();
        boolean ownEnabled = p74.L();
        boolean asrLocal = p74.F();

        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiFeatures)));
        items.add(n(1, LocaleController.getString(R.string.OpexgramAiVoiceTranscript), ownEnabled, R.string.OpexgramAiVoiceOwnInfo)
                .onBind(view -> f(view, configured)));

        items.add(n(2, LocaleController.getString(R.string.OpexgramAiRoundTranscript), p74.h("voice_transcript_round"), R.string.OpexgramAiRoundTranscriptInfo)
                .onBind(view -> f(view, configured && ownEnabled)));

        items.add(n(7, LocaleController.getString(R.string.OpexgramAiIncomingTranscript), p74.h("voice_transcript_incoming"), R.string.OpexgramAiIncomingTranscriptInfo)
                .onBind(view -> f(view, configured)));

        items.add(n(8, LocaleController.getString(R.string.OpexgramAiVoiceQuote), p74.h("voice_transcript_quote"), R.string.OpexgramAiVoiceQuoteInfo)
                .onBind(view -> {
                    if (view instanceof NotificationsCheckCell) {
                        ((NotificationsCheckCell) view).setDrawLine(false);
                    }
                }));

        items.add(UItem.asShadow(-1, LocaleController.getString(R.string.OpexgramAiVoiceInfo)));

        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiConnection)));
        items.add(UItem.asButton(3, R.drawable.msg_voicechat, LocaleController.getString(R.string.OpexgramAiProvider), j(p74.G()))
                .onBind(view -> f(view, true)));

        if (!asrLocal) {
            items.add(UItem.asButton(4, R.drawable.msg_bot, LocaleController.getString(R.string.OpexgramAiModel), l(p74.H()))
                    .onBind(view -> f(view, true)));

            CharSequence shadowText;
            if (!p74.F() && p74.I() != 1) {
                String host = p74.j(p74.C()).toLowerCase();
                if (host.equals("openrouter.ai") || host.endsWith(".openrouter.ai")) {
                    String warn = LocaleController.formatString(R.string.OpexgramAiVoiceServiceNoSpeech, p74.j(p74.C()));
                    SpannableString ss = new SpannableString(warn);
                    ss.setSpan(new ForegroundColorSpan(Theme.getColor(Theme.key_text_RedRegular, getResourceProvider())), 0, ss.length(), 0);
                    shadowText = ss;
                } else {
                    shadowText = LocaleController.getString(R.string.OpexgramAiVoiceServiceOpenAi);
                }
            } else {
                shadowText = LocaleController.getString(p74.I() == 1 ? R.string.OpexgramAiVoiceServiceGemini : R.string.OpexgramAiVoiceServiceOpenAi);
            }

            String lastErr = p74.x("transcribe_error", "");
            if (!TextUtils.isEmpty(lastErr)) {
                SpannableStringBuilder sb = new SpannableStringBuilder(shadowText);
                sb.append("\n\n");
                String errText = LocaleController.formatString(R.string.OpexgramAiVoiceLastError, lastErr);
                SpannableString ss = new SpannableString(errText);
                ss.setSpan(new ForegroundColorSpan(Theme.getColor(Theme.key_text_RedRegular, getResourceProvider())), 0, ss.length(), 0);
                sb.append(ss);
                shadowText = sb;
            }
            items.add(UItem.asShadow(-4, shadowText));
        } else {
            mk current = x94.f();
            for (int idx = 0; idx < a.size(); idx++) {
                mk m = a.get(idx);
                UItem item = UItem.asRadio2(idx + 100, LocaleController.getString(m.e), m(m))
                        .setChecked(m == current);
                if (m.d) {
                    SpannableStringBuilder titleWithBeta = dp4.a(
                            Theme.getColor(Theme.key_color_orange),
                            LocaleController.getString(m.e),
                            LocaleController.getString(R.string.OpexgramTagBeta)
                    );
                    item.onBind(view -> {
                        if (view instanceof RadioButtonCell) {
                            ((RadioButtonCell) view).setText(titleWithBeta, m(m), m == current, false);
                        }
                    });
                }
                items.add(item);
            }
            items.add(UItem.asShadow(-5, LocaleController.getString(R.string.OpexgramAsrLocalInfo)));
        }

        int provider = p74.G();
        if (provider != -1 && provider != 2) {
            items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramAiParams)));
            items.add(UItem.asButton(5, R.drawable.msg_link, LocaleController.getString(R.string.OpexgramAiEndpoint), l(p74.j(p74.C())))
                    .onBind(view -> f(view, true)));

            String key = p74.D();
            String keyMasked;
            if (TextUtils.isEmpty(key)) {
                keyMasked = LocaleController.getString(R.string.OpexgramAiNotConfigured);
            } else {
                keyMasked = key.length() <= 4 ? "••••" : "••••" + key.substring(key.length() - 4);
                if (p74.E()) {
                    keyMasked = keyMasked + " · " + LocaleController.getString(R.string.OpexgramAiVoiceInherited);
                }
            }
            items.add(UItem.asButton(6, R.drawable.msg_secret, LocaleController.getString(R.string.OpexgramAiKey), keyMasked)
                    .onBind(view -> f(view, true)));
            items.add(UItem.asShadow(-2, null));
        }
    }

    public String g() {
        StringBuilder sb = new StringBuilder();
        for (int idx = 0; idx < a.size(); idx++) {
            mk m = a.get(idx);
            sb.append(jk.o(m)).append(':');
            sb.append(m == null ? null : jk.c.get(m.f.a)).append(';');
        }
        return sb.toString();
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiVoiceSettings);
    }

    public void h() {
        if (listView == null) {
            return;
        }
        listView.adapter.update(true);
        listView.adapter.notifyDataSetChanged();
    }

    public boolean i() {
        if (!p74.F() && !p74.k()) {
            presentFragment(new j84());
            return true;
        }
        return false;
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1) {
            if (!i()) {
                p74.v("voice_transcript", !p74.L());
                k(view, p74.L());
                h();
            }
        } else if (id == 2) {
            if (!i()) {
                p74.v("voice_transcript_round", !p74.h("voice_transcript_round"));
                k(view, p74.h("voice_transcript_round"));
            }
        } else if (id == 7) {
            if (!i()) {
                p74.v("voice_transcript_incoming", !p74.h("voice_transcript_incoming"));
                k(view, p74.h("voice_transcript_incoming"));
            }
        } else if (id == 8) {
            p74.v("voice_transcript_quote", !p74.h("voice_transcript_quote"));
            k(view, p74.h("voice_transcript_quote"));
        } else if (id == 3) {
            int current = p74.G();
            ItemOptions options = ItemOptions.makeOptions(this, view);
            for (int p : d) {
                if (p == 2 && a.isEmpty()) {
                    continue;
                }
                options.addChecked(current == p, j(p), () -> {
                    p74.M(p);
                    h();
                });
            }
            options.show();
        } else if (id >= 100 && id < a.size() + 100) {
            mk model = a.get(id - 100);
            int state = jk.o(model);
            if (state == 2 || state == 1) {
                AlertDialog dialog = new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramAsrStopTitle))
                        .setMessage(LocaleController.getString(R.string.OpexgramAsrStopText))
                        .setPositiveButton(LocaleController.getString(R.string.Stop), (d1, w) -> {
                            jk.q(model);
                            h();
                        })
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .create();
                if (showDialog(dialog) != null) {
                    dialog.redPositive();
                }
            } else if (state == 3) {
                if (model != null && y94.a(model.f.a) >= 2) {
                    AlertDialog dialog = new AlertDialog.Builder(getContext(), getResourceProvider())
                            .setTitle(LocaleController.getString(R.string.OpexgramAsrRetryTitle))
                            .setMessage(LocaleController.getString(R.string.OpexgramAsrRetryText))
                            .setPositiveButton(LocaleController.getString(R.string.OpexgramAsrRetry), (d1, w) -> {
                                x94.d(model);
                                h();
                            })
                            .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                            .create();
                    showDialog(dialog);
                } else if (model != x94.f()) {
                    x94.e(model);
                    int targetId = a.indexOf(model) + 100;
                    int maxId = a.size() + 99;
                    for (int idx = 0; idx < listView.getChildCount(); idx++) {
                        View child = listView.getChildAt(idx);
                        if (child instanceof RadioButtonCell) {
                            RadioButtonCell cell = (RadioButtonCell) child;
                            if (cell.itemId >= 100 && cell.itemId <= maxId) {
                                cell.setChecked(cell.itemId == targetId, true);
                            }
                        }
                    }
                    h();
                }
            } else {
                String size = AndroidUtilities.formatFileSize(jk.d(model));
                AlertDialog dialog = new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramAsrDownloadTitle))
                        .setMessage(LocaleController.formatString(R.string.OpexgramAsrDownloadText, model.b(), model.c, size))
                        .setPositiveButton(LocaleController.getString(R.string.OpexgramAsrDownload), (d1, w) -> {
                            x94.b(model);
                            h();
                        })
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .create();
                showDialog(dialog);
            }
        } else if (id == 4) {
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiVoiceModel, p74.H(), p74.d(p74.I()), 1, false, val -> {
                p74.N(val);
                h();
            });
        } else if (id == 5) {
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiEndpoint, p74.C(), p74.c(p74.I()), 17, false, val -> {
                p74.O(val);
                h();
            });
        } else if (id == 6) {
            String currentKey = p74.E() ? "" : p74.D();
            String hint = p74.I() == 1 ? "AIza…" : "sk-…";
            wh4.a(getContext(), getResourceProvider(), R.string.OpexgramAiKey, currentKey, hint, 0x91, true, val -> {
                p74.P(val);
                h();
            });
        }
    }

    @Override
    public boolean onFragmentCreate() {
        if (!jk.d.contains(b)) {
            jk.d.add(b);
        }
        c = g();
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        jk.d.remove(b);
        super.onFragmentDestroy();
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id >= 100 && id < a.size() + 100) {
            mk model = a.get(id - 100);
            if (jk.o(model) == 3) {
                AlertDialog dialog = new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramAsrDeleteTitle))
                        .setMessage(LocaleController.formatString(R.string.OpexgramAsrDeleteText, model.b(), model.c, AndroidUtilities.formatFileSize(model.f.a())))
                        .setPositiveButton(LocaleController.getString(R.string.Delete), (d1, w) -> jk.r(model))
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .create();
                if (showDialog(dialog) != null) {
                    dialog.redPositive();
                }
                return true;
            }
        }
        return false;
    }
}

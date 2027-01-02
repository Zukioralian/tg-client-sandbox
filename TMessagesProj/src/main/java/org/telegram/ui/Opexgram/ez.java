package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;

public final /* synthetic */ class ez implements AlertDialog.OnButtonClickListener, m01, l74 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ez(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ez(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ez(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    @Override
    public final void a(lj3 result, String error) {
        yb callback = (yb) this.c;
        String model = (String) this.d;
        MessageObject message = (MessageObject) this.e;
        if (result == null) {
            callback.a(null, error);
            return;
        }

        String answer = (String) result.c;
        ArrayList sources = (ArrayList) result.d;
        JSONObject data = null;
        int start = TextUtils.isEmpty(answer) ? -1 : answer.indexOf('{');
        if (start >= 0) {
            String json = answer.substring(start);
            try {
                Object value = new JSONTokener(json).nextValue();
                if (value instanceof JSONObject) {
                    data = (JSONObject) value;
                }
            } catch (Throwable ignored) {
            }
            // Recover individual fields from a malformed or truncated answer.
            if (data == null) {
                String verdict = u74.q(json, "verdict");
                if (verdict != null) {
                    try {
                        JSONObject recovered = new JSONObject();
                        recovered.put("verdict", verdict);
                        Matcher confidence = u74.a.matcher(json);
                        if (confidence.find()) {
                            recovered.put("confidence", Integer.parseInt(confidence.group(1)));
                        }
                        recovered.put("headline", u74.q(json, "headline"));
                        recovered.put("summary", u74.q(json, "summary"));
                        String section = u74.o(json, "details", "sources");
                        JSONArray details = new JSONArray();
                        int pos = section.indexOf('[');
                        while (pos >= 0) {
                            int quote = section.indexOf('"', pos + 1);
                            if (quote < 0) {
                                break;
                            }
                            pos = u74.h(quote + 1, section);
                            details.put(u74.s(section.substring(quote + 1, pos)));
                        }
                        recovered.put("details", details);
                        JSONArray links = new JSONArray();
                        Matcher matches = u74.b.matcher(u74.o(json, "sources", null));
                        while (matches.find()) {
                            String source = matches.group();
                            links.put(new JSONObject().put("title", u74.q(source, "title"))
                                    .put("url", u74.q(source, "url")));
                        }
                        recovered.put("sources", links);
                        data = recovered;
                    } catch (Throwable ignored) {
                        data = null;
                    }
                }
            }
        }

        t74 check = new t74();
        check.e = model;
        check.f = result.a;
        check.i = result.b;
        check.j = ConnectionsManager.getInstance(0).getCurrentTime();
        check.need_check = false;
        check.country = "";
        if (data == null) {
            check.a = 4;
            check.d = u74.g(140, answer.replace("\n", " ").trim());
            check.c = String.valueOf(u74.u(check.a));
        } else {
            String verdict = u74.t("verdict", data);
            verdict = verdict == null ? "" : verdict.trim().toLowerCase(Locale.ROOT);
            if (verdict.startsWith("true")) {
                check.a = 0;
            } else if (verdict.startsWith("mostly")) {
                check.a = 1;
            } else if (verdict.startsWith("mislead") || verdict.startsWith("mixed") || verdict.startsWith("partly")) {
                check.a = 2;
            } else if (verdict.startsWith("false")) {
                check.a = 3;
            } else {
                check.a = 4;
            }
            check.b = Math.max(0, Math.min(100, data.optInt("confidence", 0)));
            check.c = u74.e(u74.t("headline", data));
            check.d = u74.e(u74.t("summary", data));
            JSONArray details = data.optJSONArray("details");
            if (details != null) {
                for (int i = 0; i < details.length() && check.k.size() < 4; i++) {
                    String detail = details.isNull(i) ? "" : u74.e(details.optString(i, ""));
                    if (!TextUtils.isEmpty(detail)) {
                        check.k.add(detail);
                    }
                }
            }
            JSONArray links = data.optJSONArray("sources");
            if (links != null) {
                for (int i = 0; i < links.length(); i++) {
                    JSONObject source = links.optJSONObject(i);
                    if (source != null) {
                        u74.a(check.l, new z84(u74.t("title", source), u74.t("url", source)));
                    }
                }
            }
        }
        for (int i = 0; i < sources.size(); i++) {
            u74.a(check.l, (z84) sources.get(i));
        }
        while (check.l.size() > 6) {
            nv1.s(1, check.l);
        }
        u74.j(check);
        u74.b(check);
        u74.i();
        Map<String, t74> cache = u74.d;
        long dialogId = message.getDialogId();
        cache.put(u74.k(this.b, message.getId(), dialogId), check);
        while (cache.size() > 200) {
            int oldest = Integer.MAX_VALUE;
            String key = null;
            for (Map.Entry<String, t74> entry : cache.entrySet()) {
                if (entry.getValue().j <= oldest) {
                    oldest = entry.getValue().j;
                    key = entry.getKey();
                }
            }
            if (key == null) {
                break;
            }
            cache.remove(key);
        }
        u74.n();
        try {
            NotificationCenter.getInstance(this.b).postNotificationName(NotificationCenter.factCheckLoaded);
        } catch (Throwable t) {
            FileLog.e(t, false);
        }
        callback.a(check, null);
    }

    @Override
    public final void accept(Object obj) {
        gg ggVar = (gg) this.c;
        ((zk3) obj).F(ggVar.b, (uk3) ggVar.c, (my2) this.d, (de3) this.e, this.b);
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        if (this.a == 5) {
            hc4 hc4Var = (hc4) this.c;
            String command = ((EditTextBoldCursor) this.d).getText().toString();
            String desc = ((EditTextBoldCursor) this.e).getText().toString();
            ArrayList arrayList = hc4Var.a;
            if (hc4Var.e) {
                String lowerCase;
                if (command == null) {
                    lowerCase = "";
                } else {
                    lowerCase = command.trim().toLowerCase(Locale.ROOT);
                    while (lowerCase.startsWith("/")) {
                        lowerCase = lowerCase.substring(1);
                    }
                }
                String description = desc == null ? "" : desc.trim();
                if (!TextUtils.isEmpty(lowerCase) && lowerCase.length() <= 32) {
                    int i3 = 0;
                    boolean valid = true;
                    while (i3 < lowerCase.length()) {
                        char ch = lowerCase.charAt(i3);
                        if (!((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9') || ch == '_')) {
                            valid = false;
                            break;
                        }
                        i3++;
                    }
                    if (valid) {
                        if (description.length() > 256) {
                            BulletinFactory.of(hc4Var).createErrorBulletin(
                                    LocaleController.formatString(R.string.OpexgramBotDescriptionTooLong, 256)).show();
                            return;
                        }
                        int i5 = this.b;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            if (i4 != i5 && lowerCase.equals(((TLGen_BotCommand) arrayList.get(i4)).command)) {
                                w80.w(BulletinFactory.of(hc4Var), R.string.OpexgramBotCommandExists);
                                return;
                            }
                        }
                        TLGen_BotCommand_botCommand botCommand;
                        if (i5 < 0 || i5 >= arrayList.size()) {
                            botCommand = new TLGen_BotCommand_botCommand();
                            arrayList.add(botCommand);
                        } else {
                            botCommand = (TLGen_BotCommand_botCommand) arrayList.get(i5);
                        }
                        botCommand.command = lowerCase;
                        botCommand.description = description;
                        hc4Var.i();
                        return;
                    }
                }
                w80.w(BulletinFactory.of(hc4Var), R.string.OpexgramBotCommandInvalid);
            }
        }
    }
}

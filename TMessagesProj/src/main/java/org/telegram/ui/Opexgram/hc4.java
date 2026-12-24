package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ItemOptions;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class hc4 extends UniversalFragment {
    public static final int[] l = {0, 1, 2, 3};
    public final ArrayList a = new ArrayList();
    public int b = 0;
    public String c = "";
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;

    public static String j(int i) {
        if (i == 1) {
            return LocaleController.getString(R.string.OpexgramBotScopeUsers);
        }
        if (i == 2) {
            return LocaleController.getString(R.string.OpexgramBotScopeChats);
        }
        if (i == 3) {
            return LocaleController.getString(R.string.OpexgramBotScopeChatAdmins);
        }
        return LocaleController.getString(R.string.OpexgramBotScopeDefault);
    }

    @Override
    public final View createView(Context context) {
        View view = super.createView(context);
        this.listView.setSections();
        return view;
    }

    public final void f(int i) {
        if (getContext() == null) {
            return;
        }
        TLRPC.BotCommand botCommand = (i < 0 || i >= this.a.size()) ? null : (TLRPC.BotCommand) this.a.get(i);
        EditTextBoldCursor commandEdit = g(getContext(), 1, LocaleController.getString(R.string.OpexgramBotCommand), botCommand != null ? botCommand.command : null);
        EditTextBoldCursor descEdit = g(getContext(), 16385, LocaleController.getString(R.string.DescriptionPlaceholder), botCommand != null ? botCommand.description : null);

        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        int dp21 = AndroidUtilities.dp(21.0f);
        linearLayout.setPadding(dp21, 0, dp21, 0);
        linearLayout.addView(commandEdit, LayoutHelper.createLinear(-1, -2));
        linearLayout.addView(descEdit, LayoutHelper.createLinear(-1, -2, 0.0f, 12.0f, 0.0f, 0.0f));

        new AlertDialog.Builder(getContext(), getResourceProvider())
                .setTitle(LocaleController.getString(botCommand == null ? R.string.OpexgramBotCommandAdd : R.string.OpexgramBotCommandEdit))
                .setView(linearLayout)
                .setPositiveButton(LocaleController.getString(R.string.Save), new ez(this, i, commandEdit, descEdit, (byte) 5))
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .create()
                .show();
        commandEdit.requestFocus();
        AndroidUtilities.showKeyboard(commandEdit);
    }

    @Override
    public final void fillItems(ArrayList items, UniversalAdapter adapter) {
        items.add(UItem.asButton(-3, R.drawable.msg_groups, LocaleController.getString(R.string.OpexgramBotCommandsScope), j(this.b)));
        String lang = this.c;
        items.add(UItem.asButton(-4, R.drawable.msg_language, LocaleController.getString(R.string.Language), TextUtils.isEmpty(lang) ? LocaleController.getString(R.string.OpexgramBotAnyLanguage) : rc4.b(lang)));
        w80.q(R.string.OpexgramBotCommandsScopeInfo, items);
        x93.s(R.string.OpexgramBotCommandsMenu, items);
        ArrayList arrayList = this.a;
        if (!this.e) {
            x93.D(R.string.Loading, -1, items);
        } else if (arrayList.isEmpty()) {
            x93.D(R.string.OpexgramBotCommandsEmpty, -1, items);
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.BotCommand botCommand = (TLRPC.BotCommand) arrayList.get(i);
                items.add(UItem.asButton(i + 100, "/" + botCommand.command, botCommand.description).onBind(new zy((byte) 26)));
            }
        }
        if (this.e && arrayList.size() < 100) {
            items.add(UItem.asButton(-2, R.drawable.msg_add, LocaleController.getString(R.string.OpexgramBotCommandAdd)).accent());
        }
        w80.q(R.string.OpexgramBotCommandsInfo, items);
        if (this.e && !arrayList.isEmpty()) {
            items.add(UItem.asButton(-5, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramBotCommandsReset)).red());
            items.add(UItem.asShadow(null));
        }
    }

    public final EditTextBoldCursor g(Context context, int inputType, String hint, String text) {
        EditTextBoldCursor editText = new EditTextBoldCursor(context);
        editText.setBackground(null);
        editText.setLineColors(
                Theme.getColor(Theme.key_dialogInputField, getResourceProvider()),
                Theme.getColor(Theme.key_dialogInputFieldActivated, getResourceProvider()),
                Theme.getColor(Theme.key_text_RedRegular, getResourceProvider())
        );
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
        int hintColor = Theme.getColor(Theme.key_dialogTextHint, getResourceProvider());
        editText.setHintColor(hintColor);
        editText.setHintTextColor(hintColor);
        editText.setCursorColor(Theme.getColor(Theme.key_dialogInputField, getResourceProvider()));
        editText.setCursorSize(AndroidUtilities.dp(20.0f));
        editText.setCursorWidth(1.5f);
        editText.setInputType(inputType);
        editText.setSingleLine(true);
        editText.setHint(hint);
        editText.setText(text);
        editText.setSelection(editText.getText().length());
        editText.setTextSize(1, 16.0f);
        int dp6 = AndroidUtilities.dp(6.0f);
        editText.setPadding(0, dp6, 0, dp6);
        return editText;
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotCommands);
    }

    public final void h() {
        tb4 req = new tb4();
        req.a = cc4.a(this.b);
        req.b = this.c;
        this.d++;
        getConnectionsManager().sendRequest(req, new bl0(this, this.d, (byte) 4));
    }

    public final void i() {
        if (!this.e) {
            return;
        }
        if (this.f) {
            this.h = true;
            return;
        }
        this.f = true;
        this.h = false;
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        int i = this.b;
        String str = this.c;
        xb4 req = new xb4();
        req.a = cc4.a(i);
        req.b = str;
        req.c.addAll(this.a);
        getConnectionsManager().sendRequest(req, new xz(this, i, str, (byte) 11));
    }

    @Override
    public final void onClick(UItem item, View view, int position, float x, float y) {
        int i = item.id;
        if (i == -2) {
            f(-1);
            return;
        }
        if (i == -3) {
            if (this.listView != null) {
                ItemOptions options = kh5.b(this, this.listView, view);
                for (int idx = 0; idx < 4; idx++) {
                    int scope = l[idx];
                    options.addChecked(this.b == scope, j(scope), new gc4(this, scope, (byte) 2));
                }
                options.show();
            }
            return;
        }
        if (i == -4) {
            if (getContext() != null) {
                int len = rc4.a.length + 1;
                String[] codes = new String[len];
                CharSequence[] names = new CharSequence[len];
                codes[0] = "";
                names[0] = TextUtils.isEmpty("") ? LocaleController.getString(R.string.OpexgramBotAnyLanguage) : rc4.b("");
                for (int idx = 0; idx < rc4.a.length; idx++) {
                    String code = rc4.a[idx];
                    codes[idx + 1] = code;
                    names[idx + 1] = rc4.b(code);
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.Language))
                        .setItems(names, new oj(this, codes, (byte) 3));
                of4.r(R.string.Cancel, builder, null);
            }
            return;
        }
        if (i == -5) {
            if (getContext() != null) {
                new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramBotCommandsResetTitle))
                        .setMessage(LocaleController.getString(R.string.OpexgramBotCommandsResetMessage))
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .setPositiveButton(LocaleController.getString(R.string.Reset), new xx3(this, (byte) 11))
                        .makeRed(-1)
                        .show();
            }
            return;
        }
        if (i >= 100) {
            f(i - 100);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        h();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean onLongClick(UItem item, View view, int position, float x, float y) {
        int i = item.id;
        if (i < 100 || this.listView == null) {
            return false;
        }
        int idx = i - 100;
        ItemOptions options = kh5.b(this, this.listView, view);
        options.add(R.drawable.msg_edit, LocaleController.getString(R.string.Edit), new gc4(this, idx, (byte) 0));
        options.add(R.drawable.msg_delete, LocaleController.getString(R.string.Delete), true, new gc4(this, idx, (byte) 1));
        options.show();
        return true;
    }
}

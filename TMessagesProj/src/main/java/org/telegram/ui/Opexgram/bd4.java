package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class bd4 extends UniversalFragment {
    public boolean a;
    public boolean b;
    public boolean c;
    public String d;
    public String e;
    public boolean f;
    public yc4 h;
    public zc4 l;
    public ActionBarMenuItem n;

    public static String f(EditTextCell editTextCell) {
        if (editTextCell == null) {
            return "";
        }
        return editTextCell.getText().toString().trim();
    }

    @Override
    public final View createView(Context context) {
        yc4 yc4Var = new yc4(this, context, LocaleController.getString(R.string.OpexgramBotMenuText), getResourceProvider());
        this.h = yc4Var;
        yc4Var.setShowLimitWhenNear(16);
        this.h.setDivider(true);
        this.h.hideKeyboardOnEnter();
        this.h.setText(this.d);

        zc4 zc4Var = new zc4(this, context, "https://", getResourceProvider());
        this.l = zc4Var;
        zc4Var.editText.setInputType(17);
        this.l.hideKeyboardOnEnter();
        this.l.setText(this.e);

        View view = super.createView(context);
        this.listView.setSections();
        this.getActionBar().setActionBarMenuOnItemClick(new ad4(this));
        ActionBarMenuItem addItem = this.getActionBar().createMenu().addItem(1, R.drawable.ic_ab_done);
        this.n = addItem;
        addItem.setContentDescription(LocaleController.getString(R.string.Done));
        g();
        return view;
    }

    @Override
    public final void fillItems(ArrayList items, UniversalAdapter adapter) {
        if (!this.a) {
            x93.D(R.string.Loading, -1, items);
            w80.q(R.string.OpexgramBotMenuInfo, items);
            return;
        }
        items.add(UItem.asRadio(2, LocaleController.getString(R.string.OpexgramBotMenuCommands)).setChecked(!this.b));
        items.add(UItem.asRadio(3, LocaleController.getString(R.string.OpexgramBotMenuWebApp)).setChecked(this.b));
        if (this.b) {
            items.add(UItem.asShadow(null));
            x93.s(R.string.OpexgramBotMenuWebApp, items);
            items.add(UItem.asCustom(this.h));
            items.add(UItem.asCustom(this.l));
        }
        w80.q(R.string.OpexgramBotMenuInfo, items);
    }

    public final void g() {
        ActionBarMenuItem actionBarMenuItem = this.n;
        if (actionBarMenuItem != null) {
            boolean z = false;
            if (!this.f && this.a) {
                boolean z2 = this.b;
                if (z2 != this.c || (z2 && (!TextUtils.equals(this.d, f(this.h)) || !TextUtils.equals(this.e, f(this.l))))) {
                    z = true;
                }
            }
            actionBarMenuItem.setVisibility(z ? View.VISIBLE : View.GONE);
        }
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotMenuButton);
    }

    @Override
    public final void onClick(UItem item, View view, int position, float x, float y) {
        int i = item.id;
        if (i == 2 || i == 3) {
            boolean z = i == 3;
            if (this.b == z) {
                return;
            }
            this.b = z;
            if (!z) {
                AndroidUtilities.hideKeyboard(this.fragmentView);
            }
            this.listView.adapter.update(true);
            g();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TL_bots.getBotMenuButton req = new TL_bots.getBotMenuButton();
        req.user_id = new TLRPC.TL_inputUserEmpty();
        getConnectionsManager().sendRequest(req, new xc4(this, (byte) 0));
        return super.onFragmentCreate();
    }

    @Override
    public final boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}

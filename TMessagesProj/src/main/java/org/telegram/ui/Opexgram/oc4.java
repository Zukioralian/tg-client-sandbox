package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

public final class oc4 extends UniversalFragment {
    public final String a;
    public final pc4 b;
    public nc4 c;
    public nc4 d;
    public nc4 e;
    public ActionBarMenuItem f;
    public boolean h;

    public oc4(String str) {
        this.a = str;
        qc4 a = rc4.a(((BaseFragment) this).getCurrentAccount());
        pc4 pc4Var = a != null ? (pc4) a.e.get(str) : null;
        this.b = pc4Var == null ? new pc4("", "", "") : pc4Var;
    }

    public static String g(int i, String str) {
        return TextUtils.isEmpty(str) ? LocaleController.getString(i) : str.replace('\n', ' ');
    }

    public static String j(nc4 nc4Var) {
        return nc4Var == null ? "" : nc4Var.getText().toString().trim();
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final View createView(Context context) {
        pc4 pc4Var;
        qc4 a = rc4.a(((BaseFragment) this).getCurrentAccount());
        if (a == null || (pc4Var = a.d) == null) {
            pc4Var = new pc4();
        }
        String g = g(R.string.BotName, pc4Var.a);
        pc4 pc4Var2 = this.b;
        this.c = f(context, g, false, 64, pc4Var2.a);
        this.d = f(context, g(R.string.OpexgramBotShortDescription, pc4Var.b), true, 120, pc4Var2.b);
        nc4 f = f(context, g(R.string.BotInfoTitle, pc4Var.c), true, t90.AUDIO_CONTENT_BUFFER_SIZE, pc4Var2.c);
        this.e = f;
        f.setShowLimitWhenNear(ConnectionsManager.RequestFlagNeedQuickAck);
        View createView = super.createView(context);
        this.listView.setSections();
        ((BaseFragment) this).getActionBar().setActionBarMenuOnItemClick(new mc4(this));
        ActionBarMenuItem addItem = ((BaseFragment) this).getActionBar().createMenu().addItem(1, R.drawable.ic_ab_done);
        this.f = addItem;
        addItem.setContentDescription(LocaleController.getString(R.string.Done));
        k();
        return createView;
    }

    public final nc4 f(Context context, String str, boolean z, int i, String str2) {
        nc4 nc4Var = new nc4(this, context, str, z, i, getResourceProvider());
        nc4Var.setText(str2);
        if (!z) {
            nc4Var.hideKeyboardOnEnter();
        }
        return nc4Var;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        x93.s(R.string.BotName, arrayList);
        arrayList.add(UItem.asCustom(this.c));
        arrayList.add(UItem.asShadow((CharSequence) null));
        x93.s(R.string.OpexgramBotShortDescription, arrayList);
        arrayList.add(UItem.asCustom(this.d));
        w80.q(R.string.OpexgramBotAboutInfo, arrayList);
        x93.s(R.string.DescriptionPlaceholder, arrayList);
        arrayList.add(UItem.asCustom(this.e));
        w80.q(R.string.OpexgramBotLanguagesInfo, arrayList);
        qc4 a = rc4.a(((BaseFragment) this).getCurrentAccount());
        if ((a != null ? (pc4) a.e.get(this.a) : null) != null) {
            arrayList.add(UItem.asButton(2, R.drawable.msg_delete, LocaleController.getString(R.string.OpexgramBotLanguageDelete)).red());
            arrayList.add(UItem.asShadow((CharSequence) null));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final CharSequence getTitle() {
        return rc4.b(this.a);
    }

    public final void h(TLRPC.TL_error tL_error, pc4 pc4Var) {
        this.h = false;
        if (tL_error != null) {
            k();
            BulletinFactory.of(this).showForError(tL_error);
            return;
        }
        qc4 a = rc4.a(((BaseFragment) this).getCurrentAccount());
        if (a != null) {
            HashMap hashMap = a.e;
            boolean isEmpty = TextUtils.isEmpty(pc4Var.a);
            String str = this.a;
            if (isEmpty && TextUtils.isEmpty(pc4Var.b) && TextUtils.isEmpty(pc4Var.c)) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, pc4Var);
            }
        }
        finishFragment();
    }

    public final void i(boolean z) {
        if (this.h) {
            return;
        }
        pc4 pc4Var = z ? new pc4("", "", "") : new pc4(j(this.c), j(this.d), j(this.e));
        this.h = true;
        k();
        AndroidUtilities.hideKeyboard(((BaseFragment) this).fragmentView);
        getConnectionsManager().sendRequest(cc4.b(this.a, pc4Var.a, pc4Var.b, pc4Var.c), new a02(this, pc4Var, (byte) 21));
    }

    public final void k() {
        int i;
        ActionBarMenuItem actionBarMenuItem = this.f;
        if (actionBarMenuItem != null) {
            if (!this.h) {
                pc4 pc4Var = this.b;
                if (!TextUtils.equals(pc4Var.a, j(this.c)) || !TextUtils.equals(pc4Var.b, j(this.d)) || !TextUtils.equals(pc4Var.c, j(this.e))) {
                    i = 0;
                    actionBarMenuItem.setVisibility(i);
                }
            }
            i = 8;
            actionBarMenuItem.setVisibility(i);
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        if (uItem.id != 2 || getContext() == null) {
            return;
        }
        new AlertDialog.Builder(getContext(), getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramBotLanguageDeleteTitle)).setMessage(LocaleController.formatString(R.string.OpexgramBotLanguageDeleteMessage, rc4.b(this.a))).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.Delete), new xx3(this, (byte) 13)).makeRed(-1).show();
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}

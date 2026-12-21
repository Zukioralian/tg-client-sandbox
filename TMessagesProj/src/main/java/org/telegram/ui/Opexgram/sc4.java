package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class sc4 extends UniversalFragment {
    public final ArrayList a = new ArrayList();

    @Override // org.telegram.ui.Components.UniversalFragment
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        ArrayList arrayList2 = this.a;
        arrayList2.clear();
        qc4 a = rc4.a(((BaseFragment) this).currentAccount);
        if (a == null || !a.c) {
            x93.D(R.string.Loading, -1, arrayList);
        } else {
            int i = ((BaseFragment) this).currentAccount;
            ArrayList arrayList3 = new ArrayList();
            qc4 a2 = rc4.a(i);
            if (a2 != null) {
                for (String str : rc4.a) {
                    if (a2.e.containsKey(str)) {
                        arrayList3.add(str);
                    }
                }
            }
            arrayList2.addAll(arrayList3);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                String str2 = (String) arrayList2.get(i2);
                qc4 a3 = rc4.a(((BaseFragment) this).currentAccount);
                String str3 = null;
                pc4 pc4Var = a3 != null ? (pc4) a3.e.get(str2) : null;
                int i3 = i2 + 100;
                String b = rc4.b(str2);
                if (pc4Var != null) {
                    String str4 = pc4Var.a;
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str4;
                    }
                }
                arrayList.add(UItem.asButton(i3, b, str3).onBind(new zy((byte) 29)));
            }
            if (arrayList2.size() < rc4.a.length) {
                arrayList.add(UItem.asButton(-2, R.drawable.msg_add, LocaleController.getString(R.string.OpexgramBotLanguageAdd)).accent());
            }
        }
        w80.q(R.string.OpexgramBotLanguagesInfo, arrayList);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotLanguages);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        qc4 a;
        int i2 = uItem.id;
        ArrayList arrayList = this.a;
        if (i2 != -2) {
            if (i2 < 100 || i2 - 100 >= arrayList.size()) {
                return;
            }
            presentFragment(new oc4((String) arrayList.get(uItem.id - 100)));
            return;
        }
        if (getContext() != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (String str : rc4.a) {
                if (!arrayList.contains(str) && (a = rc4.a(((BaseFragment) this).currentAccount)) != null && a.c && !a.f.contains(str)) {
                    arrayList2.add(str);
                    arrayList3.add(rc4.b(str));
                }
            }
            of4.r(R.string.Cancel, new AlertDialog.Builder(getContext(), getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramBotLanguageAdd)).setItems((CharSequence[]) arrayList3.toArray(new CharSequence[0]), new oj(this, arrayList2, (byte) 4)), null);
        }
    }

    public final boolean onFragmentCreate() {
        int i = ((BaseFragment) this).currentAccount;
        e74 e74Var = new e74(this, (byte) 4);
        qc4 a = rc4.a(i);
        if (a != null) {
            a.g.add(e74Var);
            if (!a.b) {
                a.b = true;
                HashMap hashMap = new HashMap();
                String[] strArr = rc4.a;
                b04 b04Var = new b04((Object) new int[]{strArr.length + 1}, (Object) hashMap, (Object) a, (byte) 19);
                String a2 = "";
                ub4 ub4Var = new ub4();
                ub4Var.a = a2;
                ConnectionsManager.getInstance(i).sendRequest(ub4Var, new sa3(hashMap, a2, b04Var, (byte) 12));
                for (String str : strArr) {
                    ub4 ub4Var2 = new ub4();
                    ub4Var2.a = str;
                    ConnectionsManager.getInstance(i).sendRequest(ub4Var2, new sa3(hashMap, str, b04Var, (byte) 12));
                }
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    public final void onResume() {
        super.onResume();
        UniversalRecyclerView universalRecyclerView = this.listView;
        if (universalRecyclerView == null) {
            return;
        }
        universalRecyclerView.adapter.update(true);
    }
}

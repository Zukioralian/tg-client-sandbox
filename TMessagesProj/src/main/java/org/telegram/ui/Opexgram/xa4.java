package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class xa4 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db4 b;

    public /* synthetic */ xa4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    public final void run(Object obj) {
        BulletinFactory of;
        int i;
        int i2;
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                db4Var.e = false;
                if (TextUtils.isEmpty(str)) {
                    str = lb4.b.c;
                }
                if (!TextUtils.isEmpty(str)) {
                    Browser.openUrl(db4Var.getContext(), str);
                    break;
                }
                break;
            case 1:
                String str2 = (String) obj;
                db4Var.h();
                if (str2 != null) {
                    x93.t(R.string.OpexgramBadgeChangeFailed, BulletinFactory.of(db4Var), R.raw.error);
                }
                UniversalRecyclerView universalRecyclerView = db4Var.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    break;
                }
                break;
            case 2:
                String str3 = (String) obj;
                db4Var.f = false;
                if (str3 != null) {
                    db4Var.l.setText(str3);
                    db4Var.h();
                    x93.t(R.string.OpexgramBadgeTextSaved, BulletinFactory.of(db4Var), R.raw.contact_check);
                    break;
                } else {
                    BulletinFactory.of(db4Var).createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.OpexgramBadgeTextFailed)).show();
                    db4Var.updateDoneButton();
                    break;
                }
            case 3:
                if (((String) obj) == null) {
                    db4Var.h();
                    break;
                }
                break;
            case 4:
                db4Var.f((View) obj, null, false);
                break;
            case 5:
                db4Var.f((View) obj, null, false);
                break;
            case 6:
                jb4 jb4Var = (jb4) obj;
                db4Var.c = false;
                if (jb4Var == null && lb4.i()) {
                    db4Var.d = true;
                } else {
                    db4Var.a = jb4Var;
                }
                za4 za4Var = db4Var.l;
                if (za4Var != null && jb4Var != null && !((EditTextCell) za4Var).editText.isFocused()) {
                    db4Var.l.setText(jb4Var.d);
                }
                db4Var.updateDoneButton();
                UniversalRecyclerView universalRecyclerView2 = db4Var.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(true);
                    break;
                }
                break;
            case 7:
                Browser.openUrl(db4Var.getContext(), (String) obj);
                break;
            default:
                String str4 = (String) obj;
                db4Var.b = false;
                UniversalRecyclerView universalRecyclerView3 = db4Var.listView;
                if (universalRecyclerView3 != null) {
                    universalRecyclerView3.adapter.update(true);
                }
                if (str4 == null) {
                    db4Var.h();
                    of = BulletinFactory.of(db4Var);
                    i = R.raw.contact_check;
                    i2 = R.string.OpexgramBadgeLinked;
                } else {
                    of = BulletinFactory.of(db4Var);
                    i = R.raw.error;
                    i2 = R.string.OpexgramBadgeLinkFailed;
                }
                x93.t(i2, of, i);
                break;
        }
    }
}

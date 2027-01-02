package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.VoIPFragment;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;

public final /* synthetic */ class or6 implements RecyclerListView.OnItemLongClickListenerExtended, xb6, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ or6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public final Object b() {
        byte b = this.a;
        Object obj = this.c;
        bp0 bp0Var = (bp0) this.b;
        switch (b) {
            case 1:
                Iterable iterable = (Iterable) obj;
                ni5 ni5Var = (ni5) bp0Var.c;
                ni5Var.getClass();
                if (iterable.iterator().hasNext()) {
                    ni5Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(ni5.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry r2 = (Map.Entry) it.next();
                    ((ni5) bp0Var.i).e(((Integer) r2.getValue()).intValue(), r03.INVALID_PAYLOD, (String) r2.getKey());
                }
                break;
        }
        return null;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                VoIPFragment.q((VoIPFragment) obj2, (boolean[]) obj, alertDialog, i);
                break;
            case 4:
                VoIPHelper.r((Context) obj2, (File) obj, alertDialog, i);
                break;
            case 5:
                ((WalletKeysBackupFragment) obj2).opex_lambda$onClick$26((Boolean) obj, alertDialog, i);
                break;
            case 6:
                WalletKeysBackupFragment.opex_lambda$showRecoveryPhraseAlert$4((Runnable) obj2, (BottomSheet) obj, alertDialog, i);
                break;
            case 7:
                ((WalletKeysBackupFragment) obj2).opex_lambda$onClick$11((GramWallet) obj, alertDialog, i);
                break;
            default:
                Browser.openUrl((Activity) obj2, (String) obj, true, false);
                break;
        }
    }

    public final boolean onItemClick(View view, int i, float f, float f2) {
        return UniversalRecyclerView.i0((UniversalRecyclerView) this.b, (Utilities.Callback5Return) this.c, view, i, f, f2);
    }

    public final void onLongClickRelease() {
    }

    public final void onMove(float f, float f2) {
    }
}

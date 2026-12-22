package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.SpannableString;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.TableView;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;

public final class a17 implements Utilities.Callback {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final NewBottomSheet[] d;
    public final Theme.ResourcesProvider e;
    public final int f;
    public final TableView g;
    public final Utilities.Callback3 h;
    public final Context i;
    public final TextView[] j;
    public final SpannableString[] k;

    public a17(LinearLayout linearLayout, TextView textView, TextView textView2, NewBottomSheet[] newBottomSheetArr, Theme.ResourcesProvider resourcesProvider, int i, TableView tableView, Utilities.Callback3 callback3, Context context, TextView[] textViewArr, SpannableString[] spannableStringArr) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
        this.d = newBottomSheetArr;
        this.e = resourcesProvider;
        this.f = i;
        this.g = tableView;
        this.h = callback3;
        this.i = context;
        this.j = textViewArr;
        this.k = spannableStringArr;
    }

    public final void run(Object obj) {
        WalletActivity.b1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (TL_wallet.walletTransaction) obj);
    }
}

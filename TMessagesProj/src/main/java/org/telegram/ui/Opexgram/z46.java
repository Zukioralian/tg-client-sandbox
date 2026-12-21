package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BottomSheetWithRecyclerListView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Stars.StarsIntroActivity;

public final class z46 extends BottomSheetWithRecyclerListView {
    public final String a;
    public final SpannableStringBuilder b;
    public final ArrayList c;
    public UniversalAdapter d;

    public z46(Context context, int i, String str, SpannableStringBuilder spannableStringBuilder, ArrayList arrayList, Theme.ResourcesProvider resourcesProvider) {
        super(context, (BaseFragment) null, false, false, false, resourcesProvider);
        ((BottomSheet) this).currentAccount = i;
        this.a = str;
        this.b = spannableStringBuilder;
        this.c = arrayList;
        ((BottomSheetWithRecyclerListView) this).topPadding = 0.3f;
        fixNavigationBar();
        RecyclerListView recyclerListView = ((BottomSheetWithRecyclerListView) this).recyclerListView;
        int i2 = ((BottomSheet) this).backgroundPaddingLeft;
        recyclerListView.setPadding(i2, 0, i2, 0);
        ((BottomSheetWithRecyclerListView) this).recyclerListView.setOnItemClickListener(new f0(this, resourcesProvider, (byte) 20));
        ((BottomSheetWithRecyclerListView) this).actionBar.setTitle(str);
        this.d.update(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecyclerListView.SelectionAdapter createAdapter(RecyclerListView recyclerListView) {
        UniversalAdapter universalAdapter = new UniversalAdapter(recyclerListView, getContext(), ((BottomSheet) this).currentAccount, 0, true, new ld5(this, (byte) 21), ((BottomSheet) this).resourcesProvider);
        this.d = universalAdapter;
        return universalAdapter;
    }

    public final CharSequence getTitle() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void l0(int i, Theme.ResourcesProvider resourcesProvider) {
        UItem item = this.d.getItem(i - 1);
        if (item == null || !(item.object instanceof TL_stars.StarsTransaction)) {
            return;
        }
        StarsIntroActivity.showTransactionSheet(getContext(), false, 0L, ((BottomSheet) this).currentAccount, (TL_stars.StarsTransaction) item.object, resourcesProvider);
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ProfileActivity;

import java.util.ArrayList;
import java.util.Collections;

public abstract class vn4 {
    public static ProfileActivity.SearchAdapter.SearchResult[] a(BaseFragment fragment, ProfileActivity.SearchAdapter.SearchResult[] results) {
        ArrayList<nn4> items = pn4.a();
        ArrayList<ProfileActivity.SearchAdapter.SearchResult> list = new ArrayList<>(results.length + items.size());
        Collections.addAll(list, results);
        for (int i = 0; i < items.size(); i++) {
            list.add(b(fragment, items.get(i)));
        }
        return list.toArray(new ProfileActivity.SearchAdapter.SearchResult[0]);
    }

    public static ProfileActivity.SearchAdapter.SearchResult b(BaseFragment fragment, nn4 item) {
        String[] d = item.d;
        String str = (d.length > 0 && !item.b.equals(d[0])) ? d[0] : null;
        String str2 = d.length > 2 ? d[d.length - 1] : null;
        return new ProfileActivity.SearchAdapter.SearchResult(
                item.a,
                item.b,
                null,
                str,
                str2,
                item.e,
                () -> item.g.run(fragment)
        );
    }
}

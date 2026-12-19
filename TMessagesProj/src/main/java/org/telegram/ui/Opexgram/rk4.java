package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class rk4 implements Runnable {
    public final byte a;
    public final tk4 b;
    public final int c;

    public rk4(tk4 tk4Var, int i, byte b) {
        this.a = b;
        this.b = tk4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        if (this.a == 0) {
            ok4.d(this.c);
        } else {
            int i = this.c;
            if (i < 0 || i > 2) {
                i = 0;
            }
            hi4.c = i;
            try {
                SharedPreferences.Editor edit = hi4.d().edit();
                edit.putInt("mini_style", hi4.c);
                edit.apply();
            } catch (Throwable ignored) {
            }
        }
        UniversalRecyclerView universalRecyclerView = this.b.listView;
        if (universalRecyclerView != null) {
            UniversalAdapter universalAdapter = universalRecyclerView.adapter;
            universalAdapter.update(true);
        }
    }
}

package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class ue4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ue4(we4 we4Var, int i, byte b) {
        this.a = b;
        this.b = we4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                we4 we4Var = this.b;
                int i = this.c;
                SharedPreferences sharedPreferences = p74.a;
                String a = "fx_glow";
                if (i != 0 && i != 2) {
                    i = 1;
                }
                try {
                    p74.n().edit().putInt(a, i).apply();
                } catch (Throwable unused) {
                }
                we4Var.listView.adapter.update(true);
                AndroidUtilities.runOnUIThread(new dh4(fh4.b(((BaseFragment) we4Var).fragmentView, we4Var.getResourceProvider()), (byte) 0), 2600L);
                return;
            case 1:
                we4 we4Var2 = this.b;
                int i2 = this.c;
                AtomicLong atomicLong = uf4.a;
                uf4.z(uf4.b(i2, 0, 2), "folder_tabs_style");
                uf4.e();
                we4Var2.listView.adapter.update(true);
                we4Var2.m();
                return;
            case 2:
                we4 we4Var3 = this.b;
                int i3 = this.c;
                AtomicLong atomicLong2 = uf4.a;
                uf4.z(uf4.b(i3, 0, 3), "delete_effect");
                uf4.e();
                we4Var3.listView.adapter.update(true);
                return;
            case 3:
                we4 we4Var4 = this.b;
                int i4 = this.c;
                SharedPreferences sharedPreferences2 = p74.a;
                try {
                    p74.n().edit().putInt("fx_colors", i4 == 1 ? 1 : 0).apply();
                } catch (Throwable unused2) {
                }
                we4Var4.listView.adapter.update(true);
                AndroidUtilities.runOnUIThread(new dh4(fh4.b(((BaseFragment) we4Var4).fragmentView, we4Var4.getResourceProvider()), (byte) 0), 2600L);
                return;
            case 4:
                we4 we4Var5 = this.b;
                int i5 = this.c;
                SharedPreferences sharedPreferences3 = xe4.a;
                synchronized (xe4.class) {
                    xe4.d();
                    int b = xe4.b(i5, 0, 1);
                    if (xe4.f != b) {
                        xe4.f = b;
                        xe4.g().putInt("motion", b).apply();
                    }
                }
                we4Var5.listView.adapter.update(true);
                return;
            case 5:
                we4 we4Var6 = this.b;
                int i6 = this.c;
                fj4.b();
                int max = Math.max(0, Math.min(2, i6));
                if (fj4.j != max) {
                    fj4.j = max;
                    fj4.a().putInt("level", max);
                    fj4.d.incrementAndGet();
                    tf4 tf4Var = fj4.k;
                    AndroidUtilities.cancelRunOnUIThread(tf4Var);
                    AndroidUtilities.runOnUIThread(tf4Var, 250L);
                }
                we4Var6.listView.adapter.update(true);
                return;
            case 6:
                we4 we4Var7 = this.b;
                int i7 = this.c;
                if (i7 != -1) {
                    AtomicLong atomicLong3 = uf4.a;
                    uf4.z(uf4.b(i7, 0, 1), "menu_style");
                    uf4.e();
                }
                if (SharedConfig.md3Menus == (i7 == -1)) {
                    SharedConfig.toggleMd3Menus();
                }
                we4Var7.listView.adapter.update(true);
                return;
            default:
                we4 we4Var8 = this.b;
                int i8 = this.c;
                ai4.b();
                ai4.h = Math.max(0, i8);
                ai4.c().edit().putInt("grace_seconds", ai4.h).apply();
                UniversalRecyclerView universalRecyclerView = we4Var8.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    return;
                }
                return;
        }
    }
}

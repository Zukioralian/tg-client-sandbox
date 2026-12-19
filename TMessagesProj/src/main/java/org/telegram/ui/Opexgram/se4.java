package org.telegram.ui.Opexgram;
import android.app.Activity;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BetaUpdate;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.LiteModeSettingsActivity;
import org.telegram.ui.WallpapersListActivity;

public final /* synthetic */ class se4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we4 b;

    public /* synthetic */ se4(we4 we4Var, byte b) {
        this.a = b;
        this.b = we4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        we4 we4Var = this.b;
        switch (b) {
            case 0:
                we4Var.listView.adapter.update(true);
                return;
            case 1:
                we4Var.listView.adapter.update(true);
                return;
            case 2:
                uf4.e();
                we4Var.listView.adapter.update(true);
                return;
            case 3:
                uf4.e();
                if (we4Var.getParentLayout() != null) {
                    we4Var.getParentLayout().rebuildAllFragmentViews(false, false);
                }
                we4Var.listView.adapter.update(true);
                return;
            case 4:
                ai4.b();
                ai4.d = !ai4.d;
                ai4.c().edit().putBoolean("lock_archive", ai4.d).apply();
                we4Var.m();
                return;
            case 5:
                ai4.b();
                ai4.e = !ai4.e;
                ai4.c().edit().putBoolean("lock_secret", ai4.e).apply();
                we4Var.m();
                return;
            case 6:
                ai4.b();
                ai4.f = !ai4.f;
                ai4.c().edit().putBoolean("lock_saved", ai4.f).apply();
                we4Var.m();
                return;
            case 7:
                ai4.b();
                HashSet hashSet = ai4.i;
                synchronized (hashSet) {
                    hashSet.clear();
                    ai4.c().edit().remove("locked_dialogs").apply();
                }
                we4Var.m();
                UniversalRecyclerView universalRecyclerView = we4Var.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    return;
                }
                return;
            case 8:
                we4Var.presentFragment(new WallpapersListActivity(0));
                return;
            case 9:
                we4Var.n();
                return;
            case 10:
                xl4.i();
                UniversalRecyclerView universalRecyclerView2 = we4Var.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(true);
                }
                if (we4Var.e) {
                    we4Var.e = false;
                    we4Var.m();
                    NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.reloadInterface, new Object[0]);
                    return;
                }
                return;
            case 11:
                we4Var.presentFragment(new LiteModeSettingsActivity());
                return;
            case 12:
                we4Var.b = false;
                if (we4Var.getContext() != null) {
                    BetaUpdate betaUpdate = up4.h;
                    if (betaUpdate == null) {
                        x93.t(R.string.YourVersionIsLatest, BulletinFactory.of(we4Var), R.raw.chats_infotip);
                        return;
                    } else {
                        BulletinFactory.of(we4Var).createSimpleBulletin(R.raw.chats_infotip, LocaleController.formatString(R.string.OpexgramUpdateFound, betaUpdate.version), LocaleController.getString(R.string.OpexgramUpdateDownload), new se4(we4Var, (byte) 13)).setDuration(5000).show();
                        return;
                    }
                }
                return;
            case 13:
                if (we4Var.getParentActivity() == null || !up4.e(we4Var.getParentActivity(), we4Var.getResourceProvider())) {
                    return;
                }
                Activity parentActivity = we4Var.getParentActivity();
                Theme.ResourcesProvider resourceProvider = we4Var.getResourceProvider();
                File h = up4.h();
                if (parentActivity != null && h != null) {
                    z = AndroidUtilities.openForView(h, h.getName(), "application/vnd.android.package-archive", parentActivity, resourceProvider, false);
                }
                if (z) {
                    return;
                }
                up4.g();
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                uf4.e();
                we4Var.listView.adapter.update(true);
                return;
            default:
                we4Var.m();
                return;
        }
    }
}

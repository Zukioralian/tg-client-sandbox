package org.telegram.ui.Opexgram;

import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.UniversalFragment;

public final /* synthetic */ class jd4 implements Utilities.Callback {
    public final /* synthetic */ byte a;

    public /* synthetic */ jd4(byte b) {
        this.a = b;
    }

    public /* synthetic */ jd4(UniversalFragment universalFragment, byte b) {
        this.a = b;
    }

    @Override
    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof TextCell) {
                    ((TextCell) obj).setPrioritizeTitleOverValue(true);
                }
                return;
            case 1:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 2:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 3:
                int max = Math.max(10, Math.min(100, ((Integer) obj).intValue()));
                hh4.a();
                if (hh4.d != max) {
                    hh4.d = max;
                    hh4.b().edit().putInt("transparency", max).apply();
                }
                return;
            case 4:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(true);
                }
                return;
            case 5:
                int intValue = ((Integer) obj).intValue();
                uf4.z(uf4.Q(intValue), "folder_swipe_shrink");
                return;
            case 6:
                int intValue2 = ((Integer) obj).intValue();
                uf4.z(uf4.b(intValue2, 0, 2), "folder_swipe_motion");
                uf4.e();
                return;
            case 7:
                int intValue3 = ((Integer) obj).intValue();
                uf4.z(uf4.b(intValue3, 0, 1), "predictive_back_motion");
                uf4.e();
                return;
            case 8:
                int intValue4 = ((Integer) obj).intValue();
                pm4.b();
                int i = intValue4 == 1 ? 1 : 0;
                if (pm4.e != i) {
                    pm4.e = i;
                    pm4.a().putInt("edge_style", i);
                    AndroidUtilities.cancelRunOnUIThread(pm4.f);
                    AndroidUtilities.runOnUIThread(pm4.f, 250L);
                }
                return;
            case 9:
                int intValue5 = ((Integer) obj).intValue();
                if (intValue5 == 0) {
                    uf4.y("autoplay_voice", !uf4.i("autoplay_voice", true));
                    uf4.e();
                } else if (intValue5 == 1) {
                    uf4.y("autoplay_round", !uf4.i("autoplay_round", true));
                    uf4.e();
                } else {
                    uf4.y("autoplay_music", !uf4.i("autoplay_music", true));
                    uf4.e();
                }
                return;
            case 10:
                int intValue6 = ((Integer) obj).intValue();
                uf4.z(uf4.b(intValue6, 2, 8), "selection_speed");
                return;
            case 11:
                int intValue7 = ((Integer) obj).intValue();
                if (ff4.d(intValue7, "snow")) {
                    ff4.e = intValue7;
                }
                return;
            case 12:
                int intValue8 = ((Integer) obj).intValue();
                if (ff4.d(intValue8, "hat")) {
                    ff4.f = intValue8;
                }
                return;
            case 13:
                int max2 = Math.max(10, Math.min(200, ((Integer) obj).intValue() * 5));
                nh4.d();
                if (nh4.i != max2) {
                    nh4.i = max2;
                    nh4.b().putInt("strength", max2);
                    nh4.a();
                }
                return;
            case 14:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 15:
                SharedConfig.setMd3MediaLoaderThickness(((Integer) obj).intValue());
                return;
            case 16:
                SharedConfig.setMd3MediaLoaderGap(((Integer) obj).intValue());
                return;
            case 17:
                SharedConfig.setMd3MediaLoaderWaveHeight(((Integer) obj).intValue());
                return;
            case 18:
                SharedConfig.setMd3MediaLoaderWaveLength(((Integer) obj).intValue());
                return;
            case 19:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 20:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 21:
                if (obj instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) obj).setDrawLine(false);
                }
                return;
            case 22:
                ((BaseFragment) obj).presentFragment(new g94());
                return;
            case 23:
                ((BaseFragment) obj).presentFragment(new kj4());
                return;
            case 24:
                ((BaseFragment) obj).presentFragment(new gn4());
                return;
            case 25:
                ((BaseFragment) obj).presentFragment(new we4(5));
                return;
            case 26:
                ((BaseFragment) obj).presentFragment(new we4(1));
                return;
            case 27:
                ((BaseFragment) obj).presentFragment(new we4(3));
                return;
            case 28:
                ((BaseFragment) obj).presentFragment(new we4(4));
                return;
            default:
                ((BaseFragment) obj).presentFragment(new we4(6));
                return;
        }
    }
}

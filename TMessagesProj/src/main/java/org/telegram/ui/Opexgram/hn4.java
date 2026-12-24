package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;

public final /* synthetic */ class hn4 implements Utilities.Callback {
    public final /* synthetic */ byte a;

    public /* synthetic */ hn4(byte b) {
        this.a = b;
    }

    @Override
    public final void run(Object obj) {
        BaseFragment baseFragment = (BaseFragment) obj;
        switch (this.a) {
            case 0:
                baseFragment.presentFragment(new mp4());
                break;
            case 1:
                baseFragment.presentFragment(new mp4());
                break;
            case 2:
                baseFragment.presentFragment(new ol4());
                break;
            case 3:
                baseFragment.presentFragment(new j84());
                break;
            case 4:
                baseFragment.presentFragment(new ol4());
                break;
            case 5:
                zj4 zj4Var = new zj4();
                zj4Var.b = new int[]{3, 1};
                baseFragment.presentFragment(zj4Var);
                break;
            case 6:
                baseFragment.presentFragment(new zj4());
                break;
            case 7:
                baseFragment.presentFragment(new cp4());
                break;
            case 8:
                baseFragment.presentFragment(new zj4());
                break;
            case 9:
                baseFragment.presentFragment(new oi4());
                break;
            case 10:
                baseFragment.presentFragment(new sn4());
                break;
            case 11:
                baseFragment.presentFragment(new sn4());
                break;
            case 12:
                baseFragment.presentFragment(new oa4());
                break;
            case 13:
                baseFragment.presentFragment(new oa4());
                break;
            case 14:
                baseFragment.presentFragment(new w74());
                break;
            case 15:
                baseFragment.presentFragment(new eo4());
                break;
            case 16:
                baseFragment.presentFragment(new eo4());
                break;
            case 17:
                baseFragment.presentFragment(new lm4());
                break;
            case 18:
                baseFragment.presentFragment(new lm4());
                break;
            case 19:
                baseFragment.presentFragment(new jf4());
                break;
            case 20:
                baseFragment.presentFragment(new jf4());
                break;
            case 21:
                baseFragment.presentFragment(new oi4());
                break;
            case 22:
                baseFragment.presentFragment(new ah4());
                break;
            case 23:
                baseFragment.presentFragment(new db4());
                break;
            case 24:
                baseFragment.presentFragment(new db4());
                break;
            case 25:
                baseFragment.presentFragment(new v94());
                break;
            case 26:
                baseFragment.presentFragment(new qh4());
                break;
            case 27:
                baseFragment.presentFragment(new qh4());
                break;
            case 28:
                baseFragment.presentFragment(new we4(7));
                break;
            default:
                baseFragment.presentFragment(new rl4());
                break;
        }
    }
}

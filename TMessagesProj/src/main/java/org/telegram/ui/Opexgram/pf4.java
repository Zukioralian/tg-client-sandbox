package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.BaseFragment;

public abstract class pf4 {
    public static boolean a;
    public static e74 b;

    public static boolean a(BaseFragment baseFragment) {
        return baseFragment != null && !baseFragment.isFinished && !baseFragment.isRemovingFromStack() && baseFragment.getParentActivity() != null;
    }
}

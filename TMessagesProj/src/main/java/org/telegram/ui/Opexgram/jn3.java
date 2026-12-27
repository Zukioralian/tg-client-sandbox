package org.telegram.ui.Opexgram;
import java.util.List;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

public final /* synthetic */ class jn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BaseFragment b;
    public final /* synthetic */ List c;

    public /* synthetic */ jn3(BaseFragment baseFragment, List list, byte b) {
        this.a = b;
        this.b = baseFragment;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BulletinFactory bulletinFactory;
        hn3 hn3Var;
        switch (this.a) {
            case 0:
                zh4.l(new jn3(this.b, this.c, (byte) 1));
                return;
            default:
                BaseFragment baseFragment = this.b;
                List list = this.c;
                if (baseFragment.getParentActivity() != null) {
                    ln3 ln3Var = new ln3(baseFragment);
                    int currentAccount = baseFragment.getCurrentAccount();
                    synchronized (hn3.class) {
                        hn3 hn3Var2 = hn3.p;
                        byte isIdle = (hn3Var2 == null || hn3Var2.h) ? (byte) 0 : (byte) 1;
                        bulletinFactory = null;
                        if (isIdle != 0 || list == null || list.isEmpty()) {
                            hn3Var = null;
                        } else {
                            hn3Var = new hn3(currentAccount, list, ln3Var);
                            hn3.p = hn3Var;
                            hn3Var.c();
                        }
                    }
                    if (hn3Var != null) {
                        ln3Var.a(hn3Var);
                        return;
                    }
                    try {
                        bulletinFactory = (baseFragment.getParentActivity() == null || baseFragment.getFragmentView() == null) ? BulletinFactory.global() : BulletinFactory.of(baseFragment);
                    } catch (Throwable unused) {
                    }
                    if (bulletinFactory != null) {
                        w80.w(bulletinFactory, R.string.OpexgramDeleteMyMessagesBusy);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TON.GramEarningsWithdraw;

public final class mj0 implements Runnable {
    public final byte a;
    public final BaseFragment b;

    public mj0(BaseFragment baseFragment, byte b) {
        this.a = b;
        this.b = baseFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BaseFragment baseFragment = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView.h0(baseFragment);
                break;
            case 1:
                GramEarningsWithdraw.v(baseFragment);
                break;
            case 2:
                MessagesController.t2(baseFragment);
                break;
            case 3:
                baseFragment.presentFragment(PasscodeActivity.determineOpenFragment());
                break;
            case 4:
                ProfileActivity.SearchAdapter.M0(baseFragment);
                break;
            case 5:
                ProfileActivity.SearchAdapter.W1(baseFragment);
                break;
            case 6:
                ProfileActivity.SearchAdapter.T0(baseFragment);
                break;
            case 7:
                ProfileActivity.SearchAdapter.A0(baseFragment);
                break;
            case 8:
                ProfileActivity.SearchAdapter.l0(baseFragment);
                break;
            case 9:
                ProfileActivity.SearchAdapter.N1(baseFragment);
                break;
            case 10:
                ProfileActivity.SearchAdapter.S1(baseFragment);
                break;
            case 11:
                ProfileActivity.SearchAdapter.T(baseFragment);
                break;
            case 12:
                ProfileActivity.SearchAdapter.Y1(baseFragment);
                break;
            case 13:
                ProfileActivity.SearchAdapter.g1(baseFragment);
                break;
            case 14:
                ProfileActivity.SearchAdapter.q1(baseFragment);
                break;
            case 15:
                ProfileActivity.SearchAdapter.z1(baseFragment);
                break;
            case 16:
                ProfileActivity.SearchAdapter.f(baseFragment);
                break;
            case 17:
                ProfileActivity.SearchAdapter.b0(baseFragment);
                break;
            case 18:
                ProfileActivity.SearchAdapter.U(baseFragment);
                break;
            case 19:
                ProfileActivity.SearchAdapter.G(baseFragment);
                break;
            case 20:
                ProfileActivity.SearchAdapter.g0(baseFragment);
                break;
            case 21:
                ProfileActivity.SearchAdapter.E1(baseFragment);
                break;
            case 22:
                ProfileActivity.SearchAdapter.j(baseFragment);
                break;
            case 23:
                ProfileActivity.SearchAdapter.R0(baseFragment);
                break;
            case 24:
                ProfileActivity.SearchAdapter.b(baseFragment);
                break;
            case 25:
                ProfileActivity.SearchAdapter.c(baseFragment);
                break;
            case 26:
                ProfileActivity.SearchAdapter.p1(baseFragment);
                break;
            case 27:
                ProfileActivity.SearchAdapter.p0(baseFragment);
                break;
            case 28:
                ProfileActivity.SearchAdapter.o(baseFragment);
                break;
            default:
                ProfileActivity.SearchAdapter.j1(baseFragment);
                break;
        }
    }
}

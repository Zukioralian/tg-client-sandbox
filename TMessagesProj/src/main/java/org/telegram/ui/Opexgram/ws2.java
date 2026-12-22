package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.LaunchActivity;

public final class ws2 implements Runnable {
    public final LaunchActivity a;
    public final BaseFragment b;
    public final int c;
    public final TLRPC.User d;
    public final TLRPC.TL_messages_botApp e;
    public final AtomicBoolean f;
    public final String h;
    public final boolean l;
    public final boolean n;
    public final boolean p;
    public final boolean r;

    public ws2(LaunchActivity launchActivity, BaseFragment baseFragment, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = baseFragment;
        this.c = i;
        this.d = user;
        this.e = tL_messages_botApp;
        this.f = atomicBoolean;
        this.h = str;
        this.l = z;
        this.n = z2;
        this.p = z3;
        this.r = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LaunchActivity.P0(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r);
    }
}

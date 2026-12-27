package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ChatActivityEnterView;

/* loaded from: classes2.dex */
public final /* synthetic */ class tj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tj0(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivityEnterView view = b;
        switch (a) {
            case 0: ChatActivityEnterView.h(view); break;
            case 1: view.updateAiAlways(); break;
            case 2: ChatActivityEnterView.H1(view); break;
            case 3: ChatActivityEnterView.L(view); break;
            case 4: ChatActivityEnterView.Y1(view); break;
            case 5: ChatActivityEnterView.K0(view); break;
            case 6: ChatActivityEnterView.w1(view); break;
            case 7: ChatActivityEnterView.B(view); break;
            case 8: ChatActivityEnterView.P(view); break;
            case 9: ChatActivityEnterView.c0(view); break;
            case 10: ChatActivityEnterView.L1(view); break;
            case 11: ChatActivityEnterView.I(view); break;
            case 12: ChatActivityEnterView.A1(view); break;
            case 13: ChatActivityEnterView.c1(view); break;
            case 14: ChatActivityEnterView.O0(view); break;
            case 15: ChatActivityEnterView.G1(view); break;
            case 16: ChatActivityEnterView.e1(view); break;
            case 17: ChatActivityEnterView.X(view); break;
            case 18: ChatActivityEnterView.Z0(view); break;
            case 19: ChatActivityEnterView.f(view); break;
            case 20: ChatActivityEnterView.B1(view); break;
            case 21: ChatActivityEnterView.u1(view); break;
            case 22: ChatActivityEnterView.S1(view); break;
            case 23: ChatActivityEnterView.Q(view); break;
            case 24: ChatActivityEnterView.m(view); break;
            case 25: ChatActivityEnterView.S(view); break;
            case 26: ChatActivityEnterView.m0(view); break;
            case 27: ChatActivityEnterView.B7(view); break;
            default: ChatActivityEnterView.X7(view); break;
        }
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ChatActivity;

public final /* synthetic */ class rg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ rg0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatActivity chatActivity = this.b;
        switch (this.a) {
            case 0: ChatActivity.z0(chatActivity); break;
            case 1: ChatActivity.F3(chatActivity); break;
            case 2: ChatActivity.X7(chatActivity); break;
            case 3: ChatActivity.v0(chatActivity); break;
            case 4: ChatActivity.G(chatActivity); break;
            case 5: chatActivity.closeMenu(); break;
            case 6: ChatActivity.F5(chatActivity); break;
            case 7: ChatActivity.t0(chatActivity); break;
            case 8: ChatActivity.G4(chatActivity); break;
            case 9: ChatActivity.h7(chatActivity); break;
            case 10: ChatActivity.s2(chatActivity); break;
            case 11: ChatActivity.p7(chatActivity); break;
            case 12: ChatActivity.O4(chatActivity); break;
            case 13: ChatActivity.b5(chatActivity); break;
            case 14: ChatActivity.j1(chatActivity); break;
            case 15: ChatActivity.a4(chatActivity); break;
            case 16: ChatActivity.m8(chatActivity); break;
            case 17: ChatActivity.q5(chatActivity); break;
            case 18: ChatActivity.y1(chatActivity); break;
            case 19: ChatActivity.r(chatActivity); break;
            case 20: ChatActivity.S2(chatActivity); break;
            case 21: chatActivity.updateBottomOverlay(); break;
            case 22: ChatActivity.j9(chatActivity); break;
            case 23: ChatActivity.t8(chatActivity); break;
            case 24: ChatActivity.J7(chatActivity); break;
            case 25: ChatActivity.u7(chatActivity); break;
            case 26: ChatActivity.V8(chatActivity); break;
            case 27: ChatActivity.G6(chatActivity); break;
            case 28: ChatActivity.H6(chatActivity); break;
            default: ChatActivity.A1(chatActivity); break;
        }
    }
}

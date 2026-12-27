package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class rl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ rl(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.startFireworks();
                break;
            case 1:
                chatActivity.openSearchWithText("");
                break;
            case 2:
                ChatActivity.C5(chatActivity);
                break;
            case 3:
                ChatActivity.c9(chatActivity);
                break;
            case 4:
                ChatActivity.S0(chatActivity);
                break;
            case 5:
                ChatActivity.L1(chatActivity);
                break;
            case 6:
                ChatActivity.A3(chatActivity);
                break;
            case 7:
                ChatActivity.E1(chatActivity);
                break;
            case 8:
                ChatActivity.a0(chatActivity);
                break;
            case 9:
                ChatActivity.k0(chatActivity);
                break;
            case 10:
                ChatActivity.b4(chatActivity);
                break;
            case 11:
                ChatActivity.c6(chatActivity);
                break;
            case 12:
                ChatActivity.v2(chatActivity);
                break;
            case 13:
                ChatActivity.N3(chatActivity);
                break;
            case 14:
                ChatActivity.f6(chatActivity);
                break;
            case 15:
                ChatActivity.c1(chatActivity);
                break;
            case 16:
                ChatActivity.d1(chatActivity);
                break;
            case 17:
                ChatActivity.w2(chatActivity);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ChatActivity.E5(chatActivity);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ChatActivity.g8(chatActivity);
                break;
            case 20:
                ChatActivity.a6(chatActivity);
                break;
            case 21:
                ChatActivity.m9(chatActivity);
                break;
            case 22:
                chatActivity.checkSavedMessagesTagHint();
                break;
            case 23:
                ChatActivity.I1(chatActivity);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ChatActivity.H5(chatActivity);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ChatActivity.N0(chatActivity);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ChatActivity.a8(chatActivity);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ChatActivity.N2(chatActivity);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ChatActivity.z2(chatActivity);
                break;
            default:
                ChatActivity.S1(chatActivity);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MessagesController;

/* loaded from: classes.dex */
public final /* synthetic */ class fr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesController b;

    public /* synthetic */ fr3(MessagesController messagesController, byte b) {
        this.a = b;
        this.b = messagesController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MessagesController messagesController = this.b;
        switch (b) {
            case 0:
                messagesController.lambda$updateTimerProc$172();
                break;
            case 1:
                messagesController.lambda$checkPromoInfoInternal$179();
                break;
            case 2:
                messagesController.lambda$addWebBrowserException$536();
                break;
            case 3:
                messagesController.lambda$markAllTopicsAsRead$6();
                break;
            case 4:
                messagesController.lambda$toggleChannelInvitesHistory$301();
                break;
            case 5:
                messagesController.lambda$processLoadedDeleteTask$98();
                break;
            case 6:
                messagesController.lambda$toggleChannelSignatures$297();
                break;
            case 7:
                messagesController.lambda$toggleChannelForum$299();
                break;
            case 8:
                messagesController.lambda$migrateDialogs$228();
                break;
            case 9:
                messagesController.lambda$migrateDialogs$226();
                break;
            case 10:
                messagesController.lambda$markAllTopicsAsRead$5();
                break;
            case 11:
                messagesController.lambda$toggleChatJoinToSend$293();
                break;
            case 12:
                messagesController.lambda$putUsers$64();
                break;
            case 13:
                messagesController.lambda$cleanup$58();
                break;
            case 14:
                messagesController.lambda$cleanup$59();
                break;
            case 15:
                messagesController.lambda$cleanup$60();
                break;
            case 16:
                messagesController.removePromoDialog();
                break;
            case 17:
                messagesController.lambda$processUpdates$402();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                messagesController.lambda$registerForPush$341();
                break;
            default:
                messagesController.endSelfEdit();
                break;
        }
    }
}

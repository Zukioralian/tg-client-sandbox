package org.telegram.ui.Opexgram;

import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.utils.file.pkpass.PkPassLoader;

/* loaded from: classes.dex */
public final /* synthetic */ class pq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pq0(int i, long j, ng1 ng1Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = j;
        this.d = ng1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((ChatMessageCell) obj).opex_lambda$setMessageContent$6(j, i);
                break;
            case 1:
                ((LocationController) obj).opex_lambda$setProximityLocation$12(i, j);
                break;
            case 2:
                ((MediaController) obj).opex_lambda$prepareResumedRecording$21(i, j);
                break;
            case 3:
                ((MediaDataController) obj).opex_lambda$deletePeer$159(j, i);
                break;
            case 4:
                ((MessagesController) obj).opex_lambda$processUpdateArray$444(j, i);
                break;
            case 5:
                ai4.d(i, j, false);
                ((ng1) obj).run();
                break;
            case 6:
                PkPassLoader.opex_lambda$load$0(j, i, (MessageObject) obj);
                break;
            case 7:
                SendMessagesHelper.opex_lambda$finishGroup$122((AccountInstance) obj, j, i);
                break;
            case 8:
                ((SharedMediaLayout) obj).opex_lambda$openDeleteStoriesAlbumAlert$73(j, i);
                break;
            case 9:
                StarsIntroActivity.opex_lambda$showSubscriptionSheet$81((Long) obj, i, j);
                break;
            default:
                ((StoriesController) obj).opex_lambda$markStoriesAsReadFromServer$17(j, i);
                break;
        }
    }

    public /* synthetic */ pq0(long j, int i, MessageObject messageObject) {
        this.a = (byte) 6;
        this.c = j;
        this.b = i;
        this.d = messageObject;
    }

    public /* synthetic */ pq0(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ pq0(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}

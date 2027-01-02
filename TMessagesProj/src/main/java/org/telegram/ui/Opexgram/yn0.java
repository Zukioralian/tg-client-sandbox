package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.StoriesController;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class yn0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yn0(long j, MessagesController messagesController, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, StarGiftSheet starGiftSheet) {
        this.a = (byte) 6;
        this.d = starGiftSheet;
        this.e = tL_premium_boostsStatus;
        this.c = j;
        this.b = messagesController;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ChatEditActivity.m((ChatEditActivity) obj4, (AlertDialog) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.c, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 1:
                ((DialogStoriesCell) obj4).lambda$openStoryRecorder$14((AlertDialog) obj3, this.c, (DialogStoriesCell.StoryCell) obj2, (Boolean) obj);
                break;
            case 2:
                FactCheckController.i((FactCheckController) obj4, this.c, (ArrayList) obj3, (HashMap) obj2, (ArrayList) obj);
                break;
            case 3:
                ((GiftSheet) obj4).lambda$new$10((StarGiftSheet) obj3, this.c, (Utilities.Callback) obj2, (Browser.Progress) obj);
                break;
            case 4:
                MessagesController.o6((MessagesController) obj4, this.c, (boolean[]) obj3, (Runnable) obj2, (Boolean) obj);
                break;
            case 5:
                long j = this.c;
                Bitmap bitmap = (Bitmap) obj;
                PhotoViewer.T1(j, bitmap, (String) obj3, (MediaController.PhotoEntry) obj2, (PhotoViewer) obj4);
                break;
            case 6:
                ((StarGiftSheet) obj4).lambda$toggleWear$24((TL_stories.TL_premium_boostsStatus) obj2, this.c, (MessagesController) obj3, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 7:
                ((StoriesController) obj4).lambda$canSendStoryFor$32((Utilities.Callback) obj3, (MessagesController) obj2, this.c, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 8:
                ((StoriesController) obj4).lambda$canSendStoryFor$31((Utilities.Callback) obj3, this.c, (TL_stories.TL_premium_boostsStatus) obj2, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            default:
                TranslateController.L((TranslateController) obj4, (MessageObject) obj3, (String) obj2, this.c, (TLRPC.TL_textWithEntities) obj);
                break;
        }
    }

    public /* synthetic */ yn0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ yn0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ yn0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}

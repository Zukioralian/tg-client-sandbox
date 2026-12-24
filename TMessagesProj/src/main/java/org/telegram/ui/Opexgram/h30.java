package org.telegram.ui.Opexgram;

import android.graphics.Paint;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Premium.boosts.cells.HeaderCell;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.poll.attached.PollAttachedMediaLocation;
import org.telegram.ui.GradientHeaderActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.SelectAudioAlert;
import org.telegram.ui.bots.BotWebViewSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class h30 implements Utilities.CallbackReturn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.Utilities.CallbackReturn
    public final Object run(Object obj) {
        Bulletin lambda$showJustAddedBulletin$0;
        boolean needPlayMessage;
        Boolean lambda$createView$0;
        Paint lambda$new$0;
        Boolean lambda$openStickersView$22;
        Boolean lambda$setParams$8;
        Boolean lambda$processOnClickOrPress$86;
        Boolean lambda$cachedIsViewTypeShadow$4;
        boolean needPlayMessage2;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lambda$showJustAddedBulletin$0 = BotWebViewSheet.lambda$showJustAddedBulletin$0((String) obj2, (BulletinFactory) obj);
                return lambda$showJustAddedBulletin$0;
            case 1:
                needPlayMessage = ((ChatAttachAlertAudioLayout) obj2).needPlayMessage((MessageObject) obj);
                return Boolean.valueOf(needPlayMessage);
            case 2:
                return ((PollAttachedMediaLocation) obj2).createMessagePreviewDrawable((View) obj);
            case 3:
                lambda$createView$0 = ((GradientHeaderActivity) obj2).lambda$createView$0((View) obj);
                return lambda$createView$0;
            case 4:
                lambda$new$0 = ((HeaderCell) obj2).lambda$new$0((Integer) obj);
                return lambda$new$0;
            case 5:
                lambda$openStickersView$22 = ((LPhotoPaintView) obj2).lambda$openStickersView$22((Integer) obj);
                return lambda$openStickersView$22;
            case 6:
                lambda$setParams$8 = ((LoginActivity.LoginPayView) obj2).lambda$setParams$8((TLRPC.TL_error) obj);
                return lambda$setParams$8;
            case 7:
                lambda$processOnClickOrPress$86 = ((ProfileActivity) obj2).lambda$processOnClickOrPress$86((URLSpan) obj);
                return lambda$processOnClickOrPress$86;
            case 8:
                lambda$cachedIsViewTypeShadow$4 = RecyclerListView.lambda$cachedIsViewTypeShadow$4((SparseIntArray) obj2, (Integer) obj);
                return lambda$cachedIsViewTypeShadow$4;
            default:
                needPlayMessage2 = ((SelectAudioAlert) obj2).needPlayMessage((MessageObject) obj);
                return Boolean.valueOf(needPlayMessage2);
        }
    }
}

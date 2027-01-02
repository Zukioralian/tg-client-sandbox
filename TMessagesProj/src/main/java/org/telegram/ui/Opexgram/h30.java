package org.telegram.ui.Opexgram;

import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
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
        switch (this.a) {
            case 0:
                return BotWebViewSheet.e((String) this.b, (BulletinFactory) obj);
            case 1:
                return ChatAttachAlertAudioLayout.d((ChatAttachAlertAudioLayout) this.b, (MessageObject) obj);
            case 2:
                return ((PollAttachedMediaLocation) this.b).createMessagePreviewDrawable((View) obj);
            case 3:
                return GradientHeaderActivity.e((GradientHeaderActivity) this.b, (View) obj);
            case 4:
                return HeaderCell.c((HeaderCell) this.b, (Integer) obj);
            case 5:
                return LPhotoPaintView.P((LPhotoPaintView) this.b, (Integer) obj);
            case 6:
                return ((LoginActivity.LoginPayView) this.b).opex_lambda$setParams$8((TLRPC.TL_error) obj);
            case 7:
                return ProfileActivity.c1((ProfileActivity) this.b, (URLSpan) obj);
            case 8:
                return RecyclerListView.l((SparseIntArray) this.b, (Integer) obj);
            default:
                return SelectAudioAlert.o0((SelectAudioAlert) this.b, (MessageObject) obj);
        }
    }
}

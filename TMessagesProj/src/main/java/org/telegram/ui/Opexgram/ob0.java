package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class ob0 implements MessagesStorage.IntCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ob0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ChannelAdminLogActivity) obj).lambda$createView$11(i);
                break;
            case 1:
                ChatAttachAlertLocationLayout.A((ChatAttachAlertLocationLayout) obj, i);
                break;
            case 2:
                GiftOfferSheet.q0((GiftOfferSheet) obj, i);
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).lambda$createView$10(i);
                break;
            case 4:
                ((PhotoViewer) obj).lambda$setParentActivity$13(i);
                break;
            case 5:
                ((ProfileActivity) obj).lambda$onBlockContactClicked$54(i);
                break;
            default:
                StarGiftSheet.ResaleBuyTransferAlert.c((StarGiftSheet.ResaleBuyTransferAlert) obj, i);
                break;
        }
    }
}

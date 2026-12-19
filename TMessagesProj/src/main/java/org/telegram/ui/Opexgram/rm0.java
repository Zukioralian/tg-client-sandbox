package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.List;
import org.telegram.messenger.FirebasePhoneNumberVerificationHelper;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.StarGiftSheet;

public final /* synthetic */ class rm0 implements ChatAttachAlertLocationLayout.LocationActivityDelegate, AlertDialog.OnButtonClickListener, OnSuccessListener, OnFailureListener, m74, MessagesStorage.StringCallback, AlertsCreator.ScheduleDatePickerDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;

    public /* synthetic */ rm0(Utilities.Callback utilities$Callback, byte b) {
        this.a = b;
        this.b = utilities$Callback;
    }

    public final void d(String str, String str2) {
        this.b.run(str2);
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        this.b.run(Integer.valueOf(i));
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertLocationLayout.LocationActivityDelegate
    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ChatAttachAlertPollLayout.lambda$openPollAttachMenu$24(this.b, messageMedia, i, z, i2, j);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Utilities.Callback utilities$Callback = this.b;
        switch (b) {
            case 1:
                ChatUsersActivity.h(utilities$Callback, alertDialog, i);
                break;
            case 4:
                FolderBottomSheet.lambda$showForDeletion$3(utilities$Callback, alertDialog, i);
                break;
            case 6:
                ProfileActivity.p2(utilities$Callback, alertDialog, i);
                break;
            default:
                StarGiftSheet.M2(utilities$Callback, alertDialog, i);
                break;
        }
    }

    public final void onFailure(Exception exc) {
        FirebasePhoneNumberVerificationHelper.c(this.b, exc);
    }

    public final void onSuccess(Object obj) {
        byte b = this.a;
        Utilities.Callback utilities$Callback = this.b;
        switch (b) {
            case 2:
                FirebasePhoneNumberVerificationHelper.e(utilities$Callback, (List) obj);
                break;
            default:
                StickerMakerView.lambda$segment$7(utilities$Callback, (ha6) obj);
                break;
        }
    }

    public final void run(String str) {
        this.b.run(str);
    }
}

package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.Crop.CropView;
import org.telegram.ui.LinkManager;
import org.telegram.ui.bots.BotShareSheet;
import org.telegram.ui.community.CommunityUtils;
import org.telegram.ui.web.HttpGetFileTask;

public final /* synthetic */ class n10 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                BotShareSheet.u0((HttpGetFileTask) obj, dialogInterface);
                break;
            case 1:
                ((ChatActivity) obj).lambda$new$1(dialogInterface);
                break;
            case 2:
                ChatAttachAlert.P((ChatAttachAlert) obj, dialogInterface);
                break;
            case 3:
                ChatAttachAlertPollLayout.v((View) obj, dialogInterface);
                break;
            case 4:
                ChatAttachAlertPollLayout.i((ChatAttachAlertPollLayout) obj, dialogInterface);
                break;
            case 5:
                ((ChatEditActivity) obj).lambda$processDone$68(dialogInterface);
                break;
            case 6:
                ((ChatLinkActivity) obj).lambda$showLinkAlert$7(dialogInterface);
                break;
            case 7:
                CommunityUtils.PendingRequests.a((CommunityUtils.PendingRequests) obj, dialogInterface);
                break;
            case 8:
                CropView.b((CropView) obj, dialogInterface);
                break;
            case 9:
                ((LinkManager) obj).lambda$init$32(dialogInterface);
                break;
            case 10:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 11:
                ln3 ln3Var = (ln3) obj;
                AlertDialog alertDialog = ln3Var.b;
                ln3Var.b = null;
                if (alertDialog != null) {
                    try {
                        alertDialog.dismiss();
                        break;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            default:
                po4 po4Var = (po4) obj;
                if (!po4Var.g) {
                    po4Var.g = true;
                    oo4 oo4Var = po4Var.i;
                    po4Var.i = null;
                    if (oo4Var != null) {
                        oo4Var.a(null, true);
                        break;
                    }
                }
                break;
        }
    }
}

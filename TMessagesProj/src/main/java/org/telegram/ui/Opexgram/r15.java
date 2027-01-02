package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

public final /* synthetic */ class r15 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ r15(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    public final void run(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                profileActivity.opex_lambda$loadAccountAge$59((g74) obj);
                break;
            case 1:
                profileActivity.opex_lambda$setLoadingSpan$132((View) obj);
                break;
            case 2:
                profileActivity.opex_lambda$createView$23((Boolean) obj);
                break;
            case 3:
                profileActivity.opex_lambda$updatedPeerColor$121((View) obj);
                break;
            default:
                profileActivity.opex_lambda$createView$39((TLRPC.InputStickerSet) obj);
                break;
        }
    }
}

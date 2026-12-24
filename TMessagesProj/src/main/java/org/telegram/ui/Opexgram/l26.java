package org.telegram.ui.Opexgram;

import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.StarsController;

/* loaded from: classes4.dex */
public final /* synthetic */ class l26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ l26(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                StarsController.lambda$buyStarGift$127(profileActivity);
                break;
            default:
                profileActivity.lambda$onBlockContactClicked$57();
                break;
        }
    }
}

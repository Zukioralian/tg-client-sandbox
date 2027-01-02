package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileNotificationsActivity;
import org.telegram.ui.TopicsFragment;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class o34 implements DialogsActivity.DialogsActivityDelegate, AlertDialog.OnButtonClickListener, ProfileNotificationsActivity.ProfileNotificationsActivityDelegate {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ o34(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // org.telegram.ui.DialogsActivity.DialogsActivityDelegate
    public final boolean canSelectStories() {
        return false;
    }

    @Override // org.telegram.ui.ProfileNotificationsActivity.ProfileNotificationsActivityDelegate
    public final void didCreateNewException(NotificationsSettingsActivity.NotificationException notificationException) {
        this.a.lambda$createView$7(notificationException);
    }

    @Override // org.telegram.ui.ProfileNotificationsActivity.ProfileNotificationsActivityDelegate
    public final void didRemoveException(long j) {
    }

    @Override // org.telegram.ui.DialogsActivity.DialogsActivityDelegate
    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        boolean lambda$createView$8;
        lambda$createView$8 = this.a.lambda$createView$8(dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
        return lambda$createView$8;
    }

    @Override // org.telegram.ui.DialogsActivity.DialogsActivityDelegate
    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.lambda$createView$9(alertDialog, i);
    }
}

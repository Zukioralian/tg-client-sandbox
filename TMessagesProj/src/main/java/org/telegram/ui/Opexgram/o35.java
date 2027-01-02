package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.ProfileNotificationsActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class o35 implements AlertDialog.OnButtonClickListener, AlertsCreator.SoundFrequencyDelegate {
    public final /* synthetic */ ProfileNotificationsActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ o35(ProfileNotificationsActivity profileNotificationsActivity, String str) {
        this.a = profileNotificationsActivity;
        this.b = str;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.opex_lambda$createView$0(this.b, alertDialog, i);
    }

    @Override
    public void didSelectValues(int time, int minute) {
        this.a.opex_lambda$createView$4(this.b, time, minute);
    }
}

package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.SlideChooseView;
import org.telegram.ui.LinkEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class qv2 implements AlertsCreator.ScheduleDatePickerDelegate, AlertDialog.OnButtonClickListener, SlideChooseView.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkEditActivity b;

    public /* synthetic */ qv2(LinkEditActivity linkEditActivity, byte b) {
        this.a = b;
        this.b = linkEditActivity;
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        LinkEditActivity.r(this.b, z, i, i2);
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        LinkEditActivity.t(this.b, alertDialog, i);
    }

    @Override // org.telegram.ui.Components.SlideChooseView.Callback
    public final void onOptionSelected(int i) {
        byte b = this.a;
        LinkEditActivity linkEditActivity = this.b;
        switch (b) {
            case 2:
                LinkEditActivity.h(linkEditActivity, i);
                break;
            default:
                LinkEditActivity.q(linkEditActivity, i);
                break;
        }
    }

    @Override // org.telegram.ui.Components.SlideChooseView.Callback
    public final void onTouchEnd() {
        byte b = this.a;
    }
}

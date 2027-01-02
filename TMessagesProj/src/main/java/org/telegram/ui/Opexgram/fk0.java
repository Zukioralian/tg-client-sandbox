package org.telegram.ui.Opexgram;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.Components.poll.PollAttachedMediaPack;
import org.telegram.utils.glass.GlassEngine;

/* loaded from: classes2.dex */
public final /* synthetic */ class fk0 implements AlertDialog.OnButtonClickListener, jc5, RecyclerListView.OnItemLongClickListener, BlurredBackgroundProviderBuilder.ColorProvider, GlassEngine.GlassInvalidationListener, GlassEngine.CaptureSignatureWriter, GlassEngine.ThemedColorDelegate, ActionBarMenuItem.ActionBarMenuItemDelegate, ChatAttachAlertLocationLayout.LocationActivityDelegate, AlertsCreator.ScheduleDatePickerDelegate, AndroidUtilities.IntColorCallback, ChatAttachAlertPollLayout.PollCreateActivityDelegate, ChatAttachAlertAudioLayout.AudioSelectDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlert b;

    public /* synthetic */ fk0(ChatAttachAlert chatAttachAlert, byte b) {
        this.a = b;
        this.b = chatAttachAlert;
    }

    @Override // org.telegram.utils.glass.GlassEngine.CaptureSignatureWriter
    public final void write(org.telegram.utils.glass.GlassCaptureSignature out) {
        throw new AbstractMethodError();
    }

    @Override // org.telegram.messenger.AndroidUtilities.IntColorCallback
    public final void run(int i) {
        this.b.opex_lambda$dismiss$77(i);
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertAudioLayout.AudioSelectDelegate
    public final void didSelectAudio(ArrayList arrayList, CharSequence charSequence, boolean z, int i, int i2, long j, boolean z2, long j2) {
        this.b.opex_lambda$openAudioLayout$54(arrayList, charSequence, z, i, i2, j, z2, j2);
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        ChatAttachAlert chatAttachAlert = this.b;
        switch (b) {
            case 13:
                chatAttachAlert.opex_lambda$onWriteButtonPressed$39(z, i, i2);
                break;
            default:
                chatAttachAlert.opex_lambda$new$26(z, i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertLocationLayout.LocationActivityDelegate
    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        switch (this.a) {
            case 12:
                this.b.opex_lambda$init$68(messageMedia, i, z, i2, j);
                break;
            case 15:
                this.b.opex_lambda$new$5(messageMedia, i, z, i2, j);
                break;
            default:
                this.b.opex_lambda$openAttachLayoutForType$46(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder.ColorProvider
    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        int opex_lambda$new$35;
        int opex_lambda$new$36;
        int opex_lambda$new$37;
        int opex_lambda$new$38;
        byte b = this.a;
        ChatAttachAlert chatAttachAlert = this.b;
        switch (b) {
            case 4:
                opex_lambda$new$35 = chatAttachAlert.opex_lambda$new$35(resourcesProvider, z);
                return opex_lambda$new$35;
            case 5:
                opex_lambda$new$36 = chatAttachAlert.opex_lambda$new$36(resourcesProvider, z);
                return opex_lambda$new$36;
            case 6:
                opex_lambda$new$37 = chatAttachAlert.opex_lambda$new$37(resourcesProvider, z);
                return opex_lambda$new$37;
            default:
                opex_lambda$new$38 = chatAttachAlert.opex_lambda$new$38(resourcesProvider, z);
                return opex_lambda$new$38;
        }
    }

    @Override // org.telegram.utils.glass.GlassEngine.ThemedColorDelegate
    public final int getThemedColor() {
        int opex_lambda$new$0;
        opex_lambda$new$0 = this.b.opex_lambda$new$0();
        return opex_lambda$new$0;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        ChatAttachAlert chatAttachAlert = this.b;
        switch (b) {
            case 0:
                chatAttachAlert.opex_lambda$dismiss$73(alertDialog, i);
                break;
            default:
                chatAttachAlert.opex_lambda$dismiss$74(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.ui.Opexgram.jc5
    public final void onForceApplyChanges(kc5 kc5Var) {
    }

    @Override // org.telegram.utils.glass.GlassEngine.GlassInvalidationListener
    public final void onGlassInvalidated(int i) {
        this.b.invalidateBlurCaptures(i);
    }

    @Override // org.telegram.ui.Opexgram.jc5
    public final void onItemChanged(kc5 kc5Var) {
        this.b.onCurrentLayoutAnimatorChanged(kc5Var);
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
    public final boolean onItemClick(View view, int i) {
        boolean opex_lambda$new$11;
        opex_lambda$new$11 = this.b.opex_lambda$new$11(view, i);
        return opex_lambda$new$11;
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertPollLayout.PollCreateActivityDelegate
    public final void sendPoll(TLRPC.MessageMedia messageMedia, CharSequence charSequence, PollAttachedMediaPack pollAttachedMediaPack, ArrayList arrayList, boolean z, int i, long j) {
        switch (this.a) {
            case 16:
                this.b.opex_lambda$new$6(messageMedia, charSequence, pollAttachedMediaPack, arrayList, z, i, j);
                break;
            default:
                this.b.opex_lambda$showPollLayout$47(messageMedia, charSequence, pollAttachedMediaPack, arrayList, z, i, j);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.ActionBarMenuItem.ActionBarMenuItemDelegate
    public final void onItemClick(int i) {
        this.b.opex_lambda$new$1(i);
    }
}

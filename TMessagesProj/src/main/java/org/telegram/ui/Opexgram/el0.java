package org.telegram.ui.Opexgram;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertContactsLayout;
import org.telegram.ui.Components.RecyclerListView;

/* loaded from: classes2.dex */
public final /* synthetic */ class el0 implements RecyclerListView.OnItemLongClickListener, ChatAttachAlertContactsLayout.PhonebookShareAlertDelegate {
    public final /* synthetic */ ChatAttachAlertContactsLayout a;

    public /* synthetic */ el0(ChatAttachAlertContactsLayout chatAttachAlertContactsLayout) {
        this.a = chatAttachAlertContactsLayout;
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertContactsLayout.PhonebookShareAlertDelegate
    public final void didSelectContact(TLRPC.User user, boolean z, int i, long j, boolean z2, long j2) {
        this.a.opex_lambda$new$0(user, z, i, j, z2, j2);
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertContactsLayout.PhonebookShareAlertDelegate
    public final void didSelectContacts(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2, long j2) {
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
    public final boolean onItemClick(View view, int i) {
        boolean opex_lambda$new$2;
        opex_lambda$new$2 = this.a.opex_lambda$new$2(view, i);
        return opex_lambda$new$2;
    }
}

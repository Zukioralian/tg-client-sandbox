package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.RecyclerListView;

public final /* synthetic */ class um0 implements RecyclerListView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Theme.ResourcesProvider b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ um0(ChatAttachAlertPollLayout chatAttachAlertPollLayout, Theme.ResourcesProvider resourcesProvider, ChatAttachAlert chatAttachAlert, Context context) {
        this.a = 0;
        this.c = chatAttachAlertPollLayout;
        this.b = resourcesProvider;
        this.d = chatAttachAlert;
        this.e = context;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
    public final void onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((ChatAttachAlertPollLayout) obj3).opex_lambda$new$4(this.b, (ChatAttachAlert) obj2, (Context) obj, view, i);
                break;
            default:
                EmojiPacksAlert.s0((EmojiPacksAlert) obj3, (ArrayList) obj2, (BaseFragment) obj, this.b, view, i);
                break;
        }
    }

    public /* synthetic */ um0(EmojiPacksAlert emojiPacksAlert, ArrayList arrayList, BaseFragment baseFragment, Theme.ResourcesProvider resourcesProvider) {
        this.a = 1;
        this.c = emojiPacksAlert;
        this.d = arrayList;
        this.e = baseFragment;
        this.b = resourcesProvider;
    }
}

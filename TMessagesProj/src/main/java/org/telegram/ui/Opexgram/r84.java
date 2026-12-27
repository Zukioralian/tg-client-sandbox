package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.Components.FlickerLoadingView;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.RecyclerListView;

/* loaded from: classes3.dex */
public final class r84 extends RecyclerListView.SelectionAdapter {
    public final Context a;
    public final int b;
    public final Theme.ResourcesProvider c;
    public final ArrayList d = new ArrayList();
    public String e;
    public CharSequence f;
    public String h;
    public int l;
    public boolean n;

    public r84(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        this.a = context;
        this.b = i;
        this.c = resourcesProvider;
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemCount() {
        return (this.n ? 3 : this.d.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        return this.n ? 2 : 1;
    }

    @Override
    public final boolean isEnabled(RecyclerView.ViewHolder holder) {
        return holder.getItemViewType() == 1;
    }

    @Override // androidx.recyclerview.widget.i
    public final void onBindViewHolder(RecyclerView.ViewHolder qVar, int i) {
        MessageObject messageObject = null;
        if (qVar.getItemViewType() != 0) {
            if (qVar.getItemViewType() == 1) {
                int i2 = i - 1;
                ArrayList arrayList = this.d;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    messageObject = (MessageObject) arrayList.get(i2);
                }
                MessageObject messageObject2 = messageObject;
                if (messageObject2 != null) {
                    DialogCell dialogCell = (DialogCell) qVar.itemView;
                    dialogCell.useSeparator = i2 < arrayList.size() - 1;
                    long dialogId = messageObject2.getDialogId();
                    if (messageObject2.isOutOwner() || ChatObject.isMonoForum(this.b, dialogId)) {
                        dialogId = messageObject2.getFromChatId();
                    }
                    long j = dialogId;
                    TLRPC.Message message = messageObject2.messageOwner;
                    dialogCell.setDialog(j, messageObject2, message != null ? message.date : 0, true, false);
                    return;
                }
                return;
            }
            return;
        }
        s84 s84Var = (s84) qVar.itemView;
        if (this.n) {
            s84Var.setLoading(this.e);
            return;
        }
        if (!TextUtils.isEmpty(this.h)) {
            s84Var.setError(this.h);
            return;
        }
        CharSequence charSequence = this.f;
        int i3 = this.l;
        LinkSpanDrawable.LinksTextView linksTextView = s84Var.d;
        GraySectionCell graySectionCell = s84Var.b;
        int i4 = R.string.OpexgramAiSearchTitle;
        if (i3 > 0) {
            graySectionCell.setText(LocaleController.getString(i4), LocaleController.formatPluralString(li7.a(-22649383294504L), i3, new Object[0]), null);
        } else {
            graySectionCell.setText(LocaleController.getString(i4));
        }
        s84Var.c.setVisibility(8);
        linksTextView.setVisibility(0);
        linksTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, s84Var.a));
        if (charSequence == null) {
            charSequence = li7.a(-22752462509608L);
        }
        linksTextView.setText(Emoji.replaceEmoji(charSequence, linksTextView.getPaint().getFontMetricsInt(), false));
    }

    @Override // androidx.recyclerview.widget.i
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View dialogCell;
        Theme.ResourcesProvider resourcesProvider = this.c;
        Context context = this.a;
        if (i == 0) {
            dialogCell = new s84(context, resourcesProvider);
        } else if (i == 2) {
            FlickerLoadingView flickerLoadingView = new FlickerLoadingView(context, resourcesProvider);
            flickerLoadingView.setIsSingleCell(true);
            flickerLoadingView.setViewType(7);
            dialogCell = flickerLoadingView;
        } else {
            dialogCell = new DialogCell(null, this.a, false, true, this.b, this.c);
        }
        return x93.q(dialogCell, dialogCell, -1, -2);
    }
}

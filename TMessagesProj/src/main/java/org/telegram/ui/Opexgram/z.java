package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.MessageObject;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatActivityEnterView;

public final /* synthetic */ class z implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean opex_lambda$new$12;
        boolean opex_lambda$setEditingMessageObject$115;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                opex_lambda$new$12 = ((AIEditorAlert) obj3).opex_lambda$new$12((Theme.ResourcesProvider) obj2, (Context) obj, view);
                return opex_lambda$new$12;
            default:
                opex_lambda$setEditingMessageObject$115 = ((ChatActivityEnterView) obj3).opex_lambda$setEditingMessageObject$115((MessageObject) obj2, (MessageObject.GroupedMessages) obj, view);
                return opex_lambda$setEditingMessageObject$115;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.FlagSecureReason;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.ProfileActionsView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.StarRatingView;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.ProfileActivity;

public final /* synthetic */ class o15 implements FlagSecureReason.FlagSecureCondition, AlertDialog.OnButtonClickListener, b54, ProfileActionsView.OnActionClickListener, Utilities.Callback5, RecyclerListView.OnItemLongClickListener, gt1, GroupCreateActivity.ContactsAddActivityDelegate, MessagesStorage.BooleanCallback, StarRatingView.Delegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ o15(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    public final void a(float f, float f2, int i) {
        this.b.lambda$createView$19(i, f, f2);
    }

    @Override // org.telegram.ui.GroupCreateActivity.ContactsAddActivityDelegate
    public final void didSelectUsers(ArrayList arrayList, int i) {
        this.b.lambda$openAddMember$103(arrayList, i);
    }

    @Override // org.telegram.ui.GroupCreateActivity.ContactsAddActivityDelegate
    public final void needAddBot(TLRPC.User user) {
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 onApplyWindowInsets;
        onApplyWindowInsets = this.b.onApplyWindowInsets(view, l77Var);
        return onApplyWindowInsets;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                profileActivity.lambda$createView$34(alertDialog, i);
                break;
            case 2:
                profileActivity.lambda$createView$28(alertDialog, i);
                break;
            case 7:
                profileActivity.lambda$showDiscardReorderAlert$108(alertDialog, i);
                break;
            default:
                profileActivity.lambda$onBlockContactClicked$55(alertDialog, i);
                break;
        }
    }

    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        this.b.lambda$new$52(i, f, f2, ht1Var);
    }

    public final boolean onItemClick(View view, int i) {
        boolean lambda$createView$35;
        lambda$createView$35 = this.b.lambda$createView$35(view, i);
        return lambda$createView$35;
    }

    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.b.lambda$createView$20((Canvas) obj, (RectF) obj2, (Float) obj3, (Float) obj4, (Float) obj5);
    }

    public final void run(boolean z) {
        this.b.lambda$leaveChatPressed$92(z);
    }

    @Override // org.telegram.messenger.FlagSecureReason.FlagSecureCondition
    public final boolean run() {
        boolean lambda$setParentLayout$7;
        lambda$setParentLayout$7 = this.b.lambda$setParentLayout$7();
        return lambda$setParentLayout$7;
    }

    @Override // org.telegram.ui.Components.ProfileActionsView.OnActionClickListener
    public final void onClick(int key, float x, float y) {
        a(x, y, key);
    }

    @Override // org.telegram.ui.Components.StarRatingView.Delegate
    public final void onUpdateState(float f) {
        this.b.lambda$createView$42(f);
    }
}

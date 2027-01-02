package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.StealthModeAlert;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TopicsFragment;

/* loaded from: classes3.dex */
public final /* synthetic */ class ha implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ha(KeyEvent.Callback callback, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createPopupSelectDialog$216((int[]) obj3, i, (AlertDialog.Builder) obj2, (Runnable) obj, view);
                break;
            case 1:
                ((ChannelAdminLogActivity) obj3).opex_lambda$createMenu$13(i, (ArrayList) obj2, (Integer) obj, view);
                break;
            case 2:
                ((GroupCallActivity) obj3).opex_lambda$showMenuForCell$75(i, (ArrayList) obj2, (TLGen_GroupCallParticipant) obj, view);
                break;
            case 3:
                PasskeysActivity.opex_lambda$showLearnSheet$9((ButtonWithCounterView) obj3, (Context) obj2, i, (BottomSheet) obj, view);
                break;
            case 4:
                ((ProfileActivity) obj3).opex_lambda$processOnClickOrPress$91((AtomicReference) obj2, (String) obj, i, view);
                break;
            case 5:
                ((StealthModeAlert) obj3).opex_lambda$new$3((TLGen_User) obj2, i, (Theme.ResourcesProvider) obj, view);
                break;
            default:
                ((TopicsFragment) obj3).opex_lambda$showChatPreview$17((TLRPC.TL_forumTopic) obj2, (ActionBarPopupWindow.ActionBarPopupWindowLayout[]) obj, i, view);
                break;
        }
    }

    public /* synthetic */ ha(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ha(BaseFragment baseFragment, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = baseFragment;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}

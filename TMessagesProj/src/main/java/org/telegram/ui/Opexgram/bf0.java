package org.telegram.ui.Opexgram;

import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.MessagesStorage;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatGreetingsView;
import org.telegram.ui.Components.InstantCameraViewBase;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.chat.layouts.ButtonOnClickListener;
import org.telegram.ui.Components.chat.layouts.ButtonOnLongClickListener;
import org.telegram.ui.Components.chat.layouts.ChatActivityChannelButtonsLayout;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.Delegates.ChatActivityMemberRequestsDelegate;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.utils.glass.GlassEngine;

/* loaded from: classes3.dex */
public final /* synthetic */ class bf0 implements AlertDialog.OnButtonClickListener, MessagesStorage.BooleanCallback, ChatGreetingsView.Listener, InstantCameraViewBase.AnimationCallback, InstantCameraViewBase.TrimCallback, ReactedUsersListView.OnCustomEmojiSelectedListener, GlassEngine.GlassInvalidationListener, GroupCreateActivity.ContactsAddActivityDelegate, ContactAddActivity.ContactAddActivityDelegate, ResultCallback, ChatActivityMemberRequestsDelegate.ChangeVisibilityDelegate, ButtonOnClickListener, ButtonOnLongClickListener, RecyclerListView.OnItemLongClickListener, ChatActivityChannelButtonsLayout.OnButtonFullyVisibleListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ bf0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // org.telegram.ui.ContactAddActivity.ContactAddActivityDelegate
    public final void didAddToContacts() {
        this.b.opex_lambda$createTopPanel$99();
    }

    @Override // org.telegram.ui.GroupCreateActivity.ContactsAddActivityDelegate
    public final void didSelectUsers(ArrayList arrayList, int i) {
        this.b.opex_lambda$createTopPanel$98(arrayList, i);
    }

    @Override // org.telegram.ui.GroupCreateActivity.ContactsAddActivityDelegate
    public final void needAddBot(TLGen_User user) {
    }

    @Override // org.telegram.ui.Components.chat.layouts.ChatActivityChannelButtonsLayout.OnButtonFullyVisibleListener
    public final void onButtonFullyVisible(View view, int i, boolean z) {
        this.b.opex_lambda$createView$71(view, i, z);
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$createView$80(alertDialog, i);
                break;
            case 1:
            case 2:
            case 3:
            case 9:
            case 10:
            case 11:
            case 15:
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            case 20:
            default:
                chatActivity.opex_lambda$createPinnedMessageView$135(alertDialog, i);
                break;
            case 4:
                chatActivity.opex_lambda$openAnotherForward$137(alertDialog, i);
                break;
            case 5:
                chatActivity.opex_lambda$openAnotherForward$138(alertDialog, i);
                break;
            case 6:
                chatActivity.opex_lambda$showQuickRepliesRemoveAlert$408(alertDialog, i);
                break;
            case 7:
                chatActivity.opex_lambda$onFragmentCreate$16(alertDialog, i);
                break;
            case 8:
                chatActivity.opex_lambda$onFragmentCreate$17(alertDialog, i);
                break;
            case 12:
                chatActivity.opex_lambda$showGigagroupConvertAlert$233(alertDialog, i);
                break;
            case 13:
                chatActivity.opex_lambda$showGigagroupConvertAlert$234(alertDialog, i);
                break;
            case 14:
                chatActivity.opex_lambda$processSelectedOption$375(alertDialog, i);
                break;
            case 16:
                chatActivity.opex_lambda$showQuoteMessageUpdate$228(alertDialog, i);
                break;
            case 17:
                chatActivity.opex_lambda$showQuoteMessageUpdate$229(alertDialog, i);
                break;
            case 21:
                chatActivity.opex_lambda$createView$48(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        this.b.opex_lambda$setChatThemeEmoticon$445((EmojiThemes) obj);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // org.telegram.utils.glass.GlassEngine.GlassInvalidationListener
    public final void onGlassInvalidated(int i) {
        this.b.invalidateBlurCaptures(i);
    }

    @Override // org.telegram.ui.Components.ChatGreetingsView.Listener
    public final void onGreetings(TLRPC.Document document) {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 2:
                chatActivity.opex_lambda$createEmptyView$342(document);
                break;
            default:
                chatActivity.opex_lambda$createEmptyView$343(document);
                break;
        }
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
    public final boolean onItemClick(View view, int i) {
        boolean opex_lambda$createView$49;
        opex_lambda$createView$49 = this.b.opex_lambda$createView$49(view, i);
        return opex_lambda$createView$49;
    }

    @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
    public final void run(boolean z) {
        this.b.opex_lambda$createView$84(z);
    }

    @Override // org.telegram.ui.Delegates.ChatActivityMemberRequestsDelegate.ChangeVisibilityDelegate
    public final void setVisible(boolean z, boolean z2) {
        this.b.opex_lambda$createView$38(z, z2);
    }

    @Override // org.telegram.ui.Components.ReactedUsersListView.OnCustomEmojiSelectedListener
    public final void showCustomEmojiAlert(ReactedUsersListView reactedUsersListView, ArrayList arrayList) {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 11:
                chatActivity.opex_lambda$didPressReaction$517(reactedUsersListView, arrayList);
                break;
            default:
                chatActivity.opex_lambda$createMenu$296(reactedUsersListView, arrayList);
                break;
        }
    }

    @Override
    public final void onAnimation(boolean open, boolean fromPaused) {
        ChatActivity.N1(this.b, open, fromPaused);
    }

    @Override
    public final void onTrimChanged(float start, float end) {
        ChatActivity.i4(this.b, start, end);
    }

    @Override
    public final boolean onLongClick(int buttonId, View view) {
        return ChatActivity.p(this.b, buttonId, view);
    }

    @Override // org.telegram.ui.Components.chat.layouts.ButtonOnClickListener
    public final void onClick(int i, View view) {
        this.b.onSideControlButtonOnClick(i, view);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }
}

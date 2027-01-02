package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Cells.BotHelpCell;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BackButtonMenu;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;

/* loaded from: classes2.dex */
public final /* synthetic */ class oc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oc(ActionBarPopupWindow actionBarPopupWindow, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, BaseFragment baseFragment, Theme.ResourcesProvider resourcesProvider) {
        this.a = (byte) 10;
        this.c = actionBarPopupWindow;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = baseFragment;
        this.f = resourcesProvider;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createThemeCreateDialog$242((BaseFragment) obj5, (AlertsCreator.ThemedCursorEditText) obj4, (Theme.ThemeAccent) obj3, (Theme.ThemeInfo) obj2, (AlertDialog) obj, view);
                break;
            case 1:
                BackButtonMenu.opex_lambda$show$0((AtomicReference) obj4, (BackButtonMenu.PulledDialog) obj3, (INavigationLayout) obj2, (TLRPC.TL_forumTopic) obj, (BaseFragment) obj5, view);
                break;
            case 2:
                CallLogActivity.opex_lambda$showCallLinkSheet$28((Context) obj5, (String) obj4, (String[]) obj3, (Theme.ResourcesProvider) obj2, (BottomSheet) obj, view);
                break;
            case 3:
                ((ChatActivity) obj5).opex_lambda$updateBotHelpCellClick$448((String) obj4, (String) obj3, (CharSequence) obj2, (BotHelpCell) obj, view);
                break;
            case 4:
                ((ChatActivity) obj5).opex_lambda$updateBotHelpCellClick$446((String) obj4, (String) obj3, (CharSequence) obj2, (Runnable[]) obj, view);
                break;
            case 5:
                ChatAttachAlertRichLayout.opex_lambda$showEditLatexSheet$36((ButtonWithCounterView) obj5, (boolean[]) obj4, (Utilities.Callback) obj3, (String[]) obj2, (BottomSheet) obj, view);
                break;
            case 6:
                LiveCommentsView.opex_lambda$openDeleteMessage$22((CheckBoxCell) obj5, (CheckBoxCell) obj4, (CheckBoxCell) obj3, (Utilities.Callback3) obj2, (BottomSheet) obj, view);
                break;
            case 7:
                ((LoginActivity.LoginPayView) obj5).opex_lambda$setParams$25((n15) obj4, (TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) obj3, (String) obj2, (TLMethod_payments_canPurchaseStore) obj, view);
                break;
            case 8:
                throw new UnsupportedOperationException();
            case 9:
                ((PeerStoriesView) obj5).opex_lambda$new$8((Theme.ResourcesProvider) obj4, (StoryViewer) obj3, (Context) obj2, (PeerStoriesView.SharedResources) obj, view);
                break;
            case 10:
                StickersDialogs.opex_lambda$showAddStickerDialog$12((ActionBarPopupWindow) obj4, (ArrayList) obj3, (TLRPC.TL_messages_stickerSet) obj2, (BaseFragment) obj5, (Theme.ResourcesProvider) obj, view);
                break;
            default:
                ((TranslateButton) obj5).opex_lambda$onMenuClick$8((String) obj4, (TranslateController) obj3, (String) obj2, (ActionBarPopupWindow) obj, view);
                break;
        }
    }

    public /* synthetic */ oc(AtomicReference atomicReference, BackButtonMenu.PulledDialog pulledDialog, INavigationLayout iNavigationLayout, TLRPC.TL_forumTopic tL_forumTopic, BaseFragment baseFragment) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = pulledDialog;
        this.e = iNavigationLayout;
        this.f = tL_forumTopic;
        this.b = baseFragment;
    }

    public /* synthetic */ oc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}

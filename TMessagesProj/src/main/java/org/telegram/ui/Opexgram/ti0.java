package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.PushListenerController;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.Cells.DialogsHintCell;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAvatarContainer;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.CreateRtmpStreamBottomSheet;
import org.telegram.ui.Components.CustomPhoneKeyboardView;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.DownloadsInfoBottomSheet;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.FragmentSearchField;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.ColorPickerBottomSheet;
import org.telegram.ui.Components.Premium.boosts.cells.ChatCell;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.DialogCacheBottomSheet;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Storage.CacheModel;
import org.telegram.ui.community.sheet.CommunityInviteOnlySheet;

public final /* synthetic */ class ti0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ti0(ChatThemeBottomSheet chatThemeBottomSheet, ChatActivity chatActivity) {
        this.a = (byte) 9;
        this.c = chatThemeBottomSheet;
        this.b = chatActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ChatActivity) obj2).opex_lambda$createView$85((Context) obj, view);
                break;
            case 1:
                ChatActivityEnterView.z((ChatActivityEnterView) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 2:
                ChatAttachAlertLocationLayout.v((ChatAttachAlertLocationLayout) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 3:
                ChatAvatarContainer.g((ChatAvatarContainer) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 4:
                ChatCell.a((ChatCell) obj2, (TLRPC.Chat) obj, view);
                break;
            case 5:
                ((ChatEditActivity) obj2).opex_lambda$createView$22((Context) obj, view);
                break;
            case 6:
                ((ChatEditActivity) obj2).opex_lambda$createView$27((FrameLayout) obj, view);
                break;
            case 7:
                yp0 yp0Var = (yp0) obj2;
                new AlertDialog.Builder((Activity) obj, yp0Var.c).setTitle(LocaleController.getString(R.string.OpexgramExportStopTitle)).setMessage(LocaleController.getString(R.string.OpexgramExportStopInfo)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.Stop), new d10(yp0Var, (byte) 26)).makeRed(-1).show();
                break;
            case 8:
                ((ChatRightsEditActivity) obj2).opex_lambda$createView$5((BottomSheet.Builder) obj, view);
                break;
            case 9:
                ChatThemeBottomSheet.q0((ChatThemeBottomSheet) obj, (ChatActivity) obj2, view);
                break;
            case 10:
                ((ChatbotSheet) obj2).opex_lambda$new$7((TL_account.TL_connectedBot) obj, view);
                break;
            case 11:
                ColorPickerBottomSheet.l0((ColorPickerBottomSheet) obj2, (Context) obj, view);
                break;
            case 12:
                ((CommunityInviteOnlySheet) obj2).opex_lambda$new$1((Runnable) obj, view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ContactAddActivity) obj2).opex_lambda$createView$14((TLRPC.User) obj, view);
                break;
            case 14:
                CreateRtmpStreamBottomSheet.z0((CreateRtmpStreamBottomSheet) obj2, (TLRPC.Peer) obj, view);
                break;
            case 15:
                CustomPhoneKeyboardView.b((CustomPhoneKeyboardView) obj2, (String) obj, view);
                break;
            case 16:
                DeleteMessagesBottomSheet.s0((DeleteMessagesBottomSheet) obj2, (UniversalAdapter) obj, view);
                break;
            case 17:
                ((DialogCacheBottomSheet) obj2).opex_lambda$new$0((CacheModel) obj, view);
                break;
            case 18:
                ((DialogsActivity) obj2).opex_lambda$showItemOptions$187((ItemOptions) obj, view);
                break;
            case 19:
                ((DialogsActivity) obj2).opex_lambda$createView$32((AlertDialog[]) obj, view);
                break;
            case 20:
                DialogsActivity.opex_lambda$showChatPreview$102((ActionBarPopupWindow.ActionBarPopupWindowLayout[]) obj2, (int[]) obj, view);
                break;
            case 21:
                ((DialogsActivity) obj2).opex_lambda$showChatPreview$110((ArrayList) obj, view);
                break;
            case 22:
                ((DialogsActivity) obj2).opex_lambda$updateDialogsHint$48((BirthdayController.BirthdayState) obj, view);
                break;
            case 23:
                ((DialogsActivity) obj2).opex_lambda$updateDialogsHint$69((String) obj, view);
                break;
            case 24:
                ((DialogsHintCell) obj2).opex_lambda$setOnClickListener$0((View.OnClickListener) obj, view);
                break;
            case 25:
                DownloadsInfoBottomSheet.k0((DownloadsInfoBottomSheet) obj2, (BaseFragment) obj, view);
                break;
            case 26:
                EmojiPacksAlert.k0((EmojiPacksAlert) obj2, (AnimatedEmojiSpan) obj, view);
                break;
            case 27:
                ((FeedPromptCell) obj2).opex_lambda$apply$5((FeedPromptCell.ChipSpec) obj, view);
                break;
            case 28:
                FragmentContextView.b((FragmentContextView) obj2, (float[]) obj, view);
                break;
            default:
                FragmentSearchField.b((FragmentSearchField) obj2, (ActionBarMenuItem.SearchFilterView) obj, view);
                break;
        }
    }

    public /* synthetic */ ti0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

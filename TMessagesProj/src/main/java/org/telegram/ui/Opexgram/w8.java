package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.AndroidUtilities;

import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.SimpleActionBarMenu;
import org.telegram.ui.ActionBar.SimpleActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.RadioColorCell;
import org.telegram.ui.Cells.UnconfirmedAuthHintCell;
import org.telegram.ui.Cells.WallpaperCell;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.HorizontalRoundTabsLayout;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Paint.Brush;
import org.telegram.ui.Components.Paint.Views.PaintToolsView;
import org.telegram.ui.Components.PhonebookShareAlert;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.WearAuthSheet;
import org.telegram.ui.web.WebBrowserSettings;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.MessagesStorage;
public final /* synthetic */ class w8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w8(int i, AtomicReference atomicReference, View view) {
        this.a = (byte) 23;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createBirthdayPickerDialog$153((NumberPicker) obj2, i, (t8) obj, view);
                break;
            case 1:
                ChannelMonetizationLayout.x((ChannelMonetizationLayout) obj2, i, (BaseFragment) obj, view);
                break;
            case 2:
                ChatActivity.h0((ChatActivity) obj2, (ActionBarPopupWindow.ActionBarPopupWindowLayout) obj, i, view);
                break;
            case 3:
                ChatActivity.z7((ChatActivity) obj2, i, (ArrayList) obj, view);
                break;
            case 4:
                ChatAttachAlertGramLayout.E((ChatAttachAlertGramLayout) obj2, (Theme.ResourcesProvider) obj, i, view);
                break;
            case 5:
                ((DeleteMessagesBottomSheet) obj2).opex_lambda$fillItems$11(i, (UniversalAdapter) obj, view);
                break;
            case 6:
                DialogsActivity.m0((DialogsActivity) obj2, i, (ItemOptions) obj, view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((HorizontalRoundTabsLayout) obj2).opex_lambda$setTabs$2(i, (MessagesStorage.IntCallback) obj, view);
                break;
            case 8:
                MainTabsActivity.j((MainTabsActivity) obj2, i, (ItemOptions) obj, view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                NotificationsCustomSettingsActivity.j((boolean[]) obj2, i, (RadioColorCell[]) obj, view);
                break;
            case 10:
                ((PaintToolsView) obj2).opex_lambda$new$1(i, (Brush) obj, view);
                break;
            case 11:
                ((PhonebookShareAlert) obj2).opex_lambda$new$2(i, (View) obj, view);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ProfileGiftsContainer.d((StarsController.GiftsList) obj2, i, (Runnable) obj, view);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ProfileGiftsContainer.p((ProfileGiftsContainer) obj2, (BaseFragment) obj, i, view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                fh5 fh5Var = (fh5) obj2;
                kc4 kc4Var = (kc4) obj;
                if (fh5Var.l != i) {
                    AndroidUtilities.vibrateCursor(fh5Var);
                    kc4Var.run(Integer.valueOf(i));
                    break;
                }
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                SaveToGallerySettingsActivity.j((SaveToGallerySettingsActivity) obj2, (ActionBarPopupWindow) obj, i, view);
                break;
            case 16:
                SimpleActionBarMenu.b((SimpleActionBarMenu) obj2, (SimpleActionBarMenuItem) obj, i, view);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                StarsIntroActivity.H0((Context) obj2, i, (TL_stars.TL_starGiftUnique) obj, view);
                break;
            case 18:
                TranslateButton.opex_lambda$onMenuClick$6((ta2) obj2, (ActionBarPopupWindow.ActionBarPopupWindowLayout) obj, i, view);
                break;
            case 19:
                UnconfirmedAuthHintCell.f((UnconfirmedAuthHintCell) obj2, i, (ArrayList) obj, view);
                break;
            case 20:
                WalletActivity.TabsView.c((WalletActivity.TabsView) obj2, (Utilities.Callback) obj, i, view);
                break;
            case 21:
                WallpaperCell.b((WallpaperCell) obj2, (WallpaperCell.WallpaperView) obj, i, view);
                break;
            case 22:
                WearAuthSheet.j((ButtonWithCounterView) obj2, i, (BottomSheet) obj, view);
                break;
            default:
                WebBrowserSettings.n(i, (View) obj2, (AtomicReference) obj, view);
                break;
        }
    }

    public /* synthetic */ w8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ w8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

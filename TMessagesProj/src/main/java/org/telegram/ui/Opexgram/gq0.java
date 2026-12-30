package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Cells.DialogsEmptyCell;
import org.telegram.ui.Cells.FeaturedStickerSetCell2;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ChatGreetingsView;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.EmojiTabsStrip;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Paint.ColorPickerBottomSheet;
import org.telegram.ui.Components.Premium.boosts.adapters.GiftInfoAdapter;
import org.telegram.ui.Components.Reactions.CustomEmojiReactionsWindow;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DialogCacheBottomSheet;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Stars.ExplainStarsSheet;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.recorder.DownloadButton;
import org.telegram.ui.community.CommunityEditActivity;
import org.telegram.ui.community.sheet.CommunityInviteOnlySheet;

public final /* synthetic */ class gq0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatGreetingsView.b((ChatGreetingsView) obj, view);
                break;
            case 1:
                ((ColorPickerBottomSheet) obj).dismiss();
                break;
            case 2:
                CommunityEditActivity.p((CommunityEditActivity) obj, view);
                break;
            case 3:
                ((CommunityInviteOnlySheet) obj).lambda$new$0(view);
                break;
            case 4:
                ContactsActivity.i((ContactsActivity) obj, view);
                break;
            case 5:
                ((r31) obj).run();
                break;
            case 6:
                ((CustomEmojiReactionsWindow) obj).lambda$new$0(view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                TextCheckCell textCheckCell = ((TextCheckCell[]) obj)[0];
                textCheckCell.setChecked(!textCheckCell.isChecked());
                break;
            case 8:
                ((BottomSheet.Builder) obj).getDismissRunnable().run();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((DeleteMessagesBottomSheet) obj).lambda$new$1(view);
                break;
            case 10:
                DialogCacheBottomSheet.o0((DialogCacheBottomSheet) obj, view);
                break;
            case 11:
                ActionBarPopupWindow.ActionBarPopupWindowLayout popupLayout = ((ActionBarPopupWindow.ActionBarPopupWindowLayout[]) obj)[0];
                if (popupLayout != null) {
                    popupLayout.getSwipeBack().closeForeground();
                }
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                if (org.telegram.messenger.ApplicationLoader.applicationLoaderInstance != null) {
                    org.telegram.messenger.ApplicationLoader.applicationLoaderInstance.onSuggestionClick((String) obj);
                }
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                DialogsAdapter.d((DialogsAdapter) obj, view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                DialogsEmptyCell.c((DialogsEmptyCell) obj, view);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                DownloadButton.c((DownloadButton) obj, view);
                break;
            case 16:
                ((EmojiPacksAlert) obj).showPremiumAlert();
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((EmojiTabsStrip) obj).lambda$updateClickListeners$3(view);
                break;
            case 18:
                ((ExplainStarsSheet) obj).dismiss();
                break;
            case 19:
                ((FeaturedStickerSetCell2) obj).onPremiumButtonClick();
                break;
            case 20:
                ((FilesMigrationService.FilesMigrationBottomSheet) obj).migrateOldFolder();
                break;
            case 21:
                FilterCreateActivity.FilterInvitesBottomSheet.m0((FilterCreateActivity.FilterInvitesBottomSheet) obj, view);
                break;
            case 22:
                FilterCreateActivity.HintInnerCell.a((FilterCreateActivity.HintInnerCell) obj, view);
                break;
            case 23:
                FiltersSetupActivity.FilterCell.b((FiltersSetupActivity.FilterCell) obj, view);
                break;
            case 24:
                FiltersSetupActivity.HintInnerCell.a((FiltersSetupActivity.HintInnerCell) obj, view);
                break;
            case 25:
                wz1 wz1Var = (wz1) obj;
                if (wz1Var.t && wz1Var.u) {
                    boolean z = wz1Var.y;
                    wz1Var.y = !z;
                    if (!z) {
                        for (int i = 0; i < wz1Var.d.length; i++) {
                            if (wz1Var.j[i] == 4) {
                                wz1Var.l(i, false);
                            }
                        }
                        wz1Var.b();
                    }
                    if (wz1Var.B == null) {
                        gy5 gy5Var = new gy5(new sy1(wz1Var.z));
                        hy5 hy5Var = new hy5();
                        hy5Var.b(450.0f);
                        hy5Var.a(0.78f);
                        gy5Var.u = hy5Var;
                        gy5Var.e(0.002f);
                        gy5Var.b(new wn(wz1Var, (byte) 5));
                        gy5Var.a(new u40(wz1Var, (byte) 6));
                        wz1Var.B = gy5Var;
                    }
                    wz1Var.A = true;
                    wz1Var.a();
                    wz1Var.B.g(wz1Var.y ? 1.0f : 0.0f);
                    wz1Var.c.requestLayout();
                    mn1 mn1Var = wz1Var.o;
                    if (mn1Var != null) {
                        mn1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                ((FolderBottomSheet) obj).lambda$init$5(view);
                break;
            case 27:
                ((GiftInfoAdapter) obj).lambda$onBindViewHolder$3(view);
                break;
            case 28:
                GiftOfferSheet.u0((GiftOfferSheet) obj, view);
                break;
            default:
                GiftRecipientSheet.y0((GiftRecipientSheet) obj, view);
                break;
        }
    }
}

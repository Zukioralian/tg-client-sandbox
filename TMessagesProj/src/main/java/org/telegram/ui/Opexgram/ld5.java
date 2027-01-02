package org.telegram.ui.Opexgram;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Business.TimezoneSelector;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.Gifts.SelectGiftsBottomSheet;
import org.telegram.ui.RevenueSharingAdsInfoBottomSheet;
import org.telegram.ui.SearchAdsInfoBottomSheet;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.SelectStoriesBottomSheet;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.StakedDiceSheet;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.recorder.StoryLinkSheet;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.bots.SuggestedAffiliateProgramsFragment;
import org.telegram.ui.iv.RichAIComposeSheet;
import org.telegram.ui.iv.RichEditorListView;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class ld5 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ld5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ResaleGiftsFragment.O((ResaleGiftsFragment) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 1:
                ResaleGiftsFragment.SelectGiftSheet.x0((ResaleGiftsFragment.SelectGiftSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 2:
                ((RevenueSharingAdsInfoBottomSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 3:
                RichAIComposeSheet.m0((RichAIComposeSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 4:
                RichEditorListView.opex_lambda$new$0((RichEditorListView[]) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 5:
                RichEditorListView.X0((RichEditorListView) obj3, ((Integer) obj).intValue(), (ArrayList) obj2);
                break;
            case 6:
                gk5 gk5Var = (gk5) obj3;
                ArrayList arrayList = (ArrayList) obj;
                int i2 = gk5Var.a;
                om4 om4Var = gk5Var.b;
                if (om4Var != null) {
                    ArrayList arrayList2 = new ArrayList(om4Var.c);
                    Collections.sort(arrayList2, new oo3((byte) 19));
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            mm4 mm4Var = (mm4) obj4;
                            (mm4Var.l == 2 ? arrayList4 : arrayList3).add(mm4Var);
                        }
                        boolean z = (arrayList4.isEmpty() || arrayList3.isEmpty()) ? false : true;
                        if (z) {
                            arrayList.add(UItem.asHeader(-100, LocaleController.getString(R.string.OpexgramScheduledGiftsWaiting)));
                        }
                        int size2 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj5 = arrayList3.get(i4);
                            i4++;
                            arrayList.add(ek5.a(i2, (mm4) obj5));
                        }
                        if (!arrayList4.isEmpty()) {
                            if (z) {
                                arrayList.add(UItem.asHeader(-101, LocaleController.getString(R.string.OpexgramScheduledGiftsAttention)));
                            }
                            int size3 = arrayList4.size();
                            while (i < size3) {
                                Object obj6 = arrayList4.get(i);
                                i++;
                                arrayList.add(ek5.a(i2, (mm4) obj6));
                            }
                        }
                        w80.q(R.string.OpexgramScheduledGiftsInfo, arrayList);
                        break;
                    } else {
                        arrayList.add(UItem.asSpace(AndroidUtilities.dp(32.0f)));
                        arrayList.add(UItem.asCenterShadow(LocaleController.getString(R.string.OpexgramScheduledGiftsEmpty)));
                        arrayList.add(UItem.asSpace(AndroidUtilities.dp(32.0f)));
                        break;
                    }
                }
                break;
            case 7:
                ((SearchAdsInfoBottomSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 8:
                SecretMediaViewer.f((SecretMediaViewer) obj3, (ClickableSpan) obj, (TextView) obj2);
                break;
            case 9:
                SelectChatUserSheet.l0((SelectChatUserSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 10:
                SelectGiftsBottomSheet.n0((SelectGiftsBottomSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 11:
                SelectStoriesBottomSheet.m0((SelectStoriesBottomSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 12:
                SendMessagesHelper.M1((SendMessagesHelper) obj3, (TLRPC.Updates) obj, (TL_error) obj2);
                break;
            case 13:
                SettingsActivity.m((SettingsActivity) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 14:
                StakedDiceSheet.o0((StakedDiceSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 15:
                StarGiftPreviewSheet.s0((StarGiftPreviewSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((StarsIntroActivity) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 17:
                ((StarsIntroActivity.GiftStarsSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 18:
                ((StarsIntroActivity.StarsNeededSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 19:
                ((StarsIntroActivity.StarsOptionsSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 20:
                StarsIntroActivity.StarsTransactionsLayout.Page.b((StarsIntroActivity.StarsTransactionsLayout.Page) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 21:
                z46 z46Var = (z46) obj3;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = z46Var.c;
                if (arrayList6 != null) {
                    arrayList5.add(UItem.asLargeHeader(z46Var.a));
                    arrayList5.add(UItem.asHeader(z46Var.b));
                    int size4 = arrayList6.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj7 = arrayList6.get(i5);
                        i5++;
                        arrayList5.add(StarsIntroActivity.StarsTransactionView.Factory.asTransaction((TL_stars.StarsTransaction) obj7, false));
                    }
                    arrayList5.add(UItem.asShadow((CharSequence) null));
                    break;
                }
                break;
            case 22:
                StickersAlert.X0((StickersAlert) obj3, (CharSequence) obj, (Utilities.Callback) obj2);
                break;
            case 23:
                ((StoryLinkSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 24:
                ((StoryRecorder) obj3).opex_lambda$onNavigateStart$81((Boolean) obj, (Float) obj2);
                break;
            case 25:
                ((SuggestedAffiliateProgramsFragment) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 26:
                ((TONIntroActivity) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 27:
                ((TONIntroActivity.StarsNeededSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 28:
                TimezoneSelector.e((TimezoneSelector) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            default:
                TranslateAlert2.r0((TranslateAlert2) obj3, (String) obj, (Boolean) obj2);
                break;
        }
    }
}

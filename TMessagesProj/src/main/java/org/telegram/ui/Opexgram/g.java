package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import java.util.ArrayList;
import org.telegram.messenger.AiTonesController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;
import org.telegram.ui.Business.AwayMessagesActivity;
import org.telegram.ui.Business.BusinessIntroActivity;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AdminLogFilterAlert2;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.Reactions.ChatCustomReactionsEditActivity;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Gifts.AcquiredGiftsSheet;
import org.telegram.ui.Gifts.ActiveAuctionsSheet;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Gifts.AuctionWearingSheet;
import org.telegram.ui.Stories.recorder.CaptionContainerView;
import org.telegram.ui.bots.AffiliateProgramFragment;
import org.telegram.ui.bots.BotBiometrySettings;
import org.telegram.ui.bots.BotDownloads;
import org.telegram.ui.bots.BotShareSheet;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.web.AddressBarList;

public final /* synthetic */ class g implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(Object obj, Object obj2) {
        String a;
        String string;
        String str;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((AIEditorAlert) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 1:
                ((AIEditorAlert.AiStyleAlert) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 2:
                ((AIEditorAlert.CreateAiStyleAlert) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 3:
                AcquiredGiftsSheet.o0((AcquiredGiftsSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 4:
                ActiveAuctionsSheet.l0((ActiveAuctionsSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 5:
                ((AddressBarList) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 6:
                ((AdminLogFilterAlert2) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((AffiliateProgramFragment) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 8:
                AiTonesController.a((AiTonesController) obj3, (TLGen_aicompose_Tones) obj, (TLRPC.TL_error) obj2);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                AuctionBidSheet.t0((AuctionBidSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 10:
                AuctionJoinSheet.D0((AuctionJoinSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 11:
                AuctionWearingSheet.p0((AuctionWearingSheet) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                AwayMessagesActivity.l((AwayMessagesActivity) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                BotBiometrySettings.f((BotBiometrySettings) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                BotDownloads.b((AnimatedTextView) obj3, (String) obj, (Long) obj2);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((BotShareSheet) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 16:
                BotWebViewSheet.O((BotWebViewSheet) obj3, (TLGen_WebViewResult) obj, (TLRPC.TL_error) obj2);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                BusinessIntroActivity.h((BusinessIntroActivity) obj3, (String) obj, (TLGen_InputDocument) obj2);
                break;
            case 18:
                CallLogActivity.z((CallLogActivity) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 19:
                CaptionContainerView.d((CaptionContainerView) obj3, (Canvas) obj, (Runnable) obj2);
                break;
            case 20:
                ((ChannelAffiliateProgramsFragment) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 21:
                ChannelMonetizationLayout.Z((ChannelMonetizationLayout) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 22:
                ChannelMonetizationLayout.ChannelTransactionsView.Page.a((ChannelMonetizationLayout.ChannelTransactionsView.Page) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 23:
                ((ChatActivityEnterView) obj3).drawMessageEditText((Canvas) obj, (Utilities.Callback0Return) obj2);
                break;
            case 24:
                ((ChatAttachAlertAudioLayout) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 25:
                ((ChatAttachAlertPhotoLayout) obj3).opex_lambda$onMenuItemClick$29((Long) obj, (Runnable) obj2);
                break;
            case 26:
                ChatAttachAlertRichLayout.l((String) obj, (String[]) obj3, (Utilities.Callback2) obj2);
                break;
            case 27:
                ((ChatCustomReactionsEditActivity) obj3).fillItems((ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case 28:
                ChatEditActivity.V((ChatEditActivity) obj3, (TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                final mo0 mo0Var = (mo0) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (mo0Var.b != null) {
                    arrayList.add(UItem.asCustomShadow(mo0Var.c));
                    x93.s(R.string.OpexgramExportOptions, arrayList);
                    String string2 = LocaleController.getString(R.string.OpexgramExportFormat);
                    int i = mo0Var.f;
                    if (i == 3) {
                        a = LocaleController.getString(R.string.OpexgramExportFormatBoth);
                    } else {
                        a = li7.a(i == 2 ? -53968284816936L : -53989759653416L);
                    }
                    arrayList.add(UItem.asButton(100, string2, a));
                    String string3 = LocaleController.getString(R.string.OpexgramExportCount);
                    int i2 = mo0Var.s;
                    if (i2 > 0) {
                        string = LocaleController.formatNumber(i2, ' ');
                    } else {
                        int i3 = aq0.j[mo0Var.r];
                        string = i3 == 0 ? LocaleController.getString(R.string.OpexgramExportCountAll) : LocaleController.formatNumber(i3, ' ');
                    }
                    arrayList.add(UItem.asButton(101, string3, string));
                    String string4 = LocaleController.getString(R.string.OpexgramExportRange);
                    int i4 = mo0Var.v;
                    if (i4 == 0 && mo0Var.w == 0) {
                        str = LocaleController.getString(R.string.OpexgramExportRangeAll);
                    } else if (mo0Var.w == 0) {
                        str = LocaleController.getString(R.string.OpexgramExportFrom) + " " + ((Object) mo0.m0(mo0Var.v));
                    } else if (i4 == 0) {
                        str = LocaleController.getString(R.string.OpexgramExportTill) + " " + ((Object) mo0.m0(mo0Var.w));
                    } else {
                        str = ((Object) mo0.m0(mo0Var.v)) + " \u2014 " + ((Object) mo0.m0(mo0Var.w));
                    }
                    arrayList.add(UItem.asButton(102, string4, str));
                    arrayList.add(UItem.asButtonCheck(103, LocaleController.getString(R.string.OpexgramExportTakeout), LocaleController.getString(R.string.OpexgramExportTakeoutSub)).wrapSubtext().setChecked(mo0Var.t).onBind(new zy((byte) 5)));
                    w80.q(R.string.OpexgramExportFormatInfo, arrayList);
                    x93.s(R.string.OpexgramExportMediaTypes, arrayList);
                    final byte b2 = 1;
                    arrayList.add(UItem.asExpandableSwitch(200, LocaleController.getString(R.string.OpexgramExportMediaDownload), Integer.bitCount(mo0Var.h) + "/" + 7).setChecked(mo0Var.h != 0).setCollapsed(!mo0Var.n).setClickCallback(new lo0(mo0Var, (byte) 1)));
                    if (mo0Var.n) {
                        int i5 = 0;
                        while (true) {
                            int[] iArr = mo0.z;
                            if (i5 < 7) {
                                int i6 = i5 + 210;
                                int i7 = iArr[i5];
                                arrayList.add(UItem.asRoundCheckbox(i6, i7 != 1 ? i7 != 2 ? i7 != 4 ? i7 != 8 ? i7 != 16 ? i7 != 32 ? LocaleController.getString(R.string.OpexgramExportFiles) : LocaleController.getString(R.string.OpexgramExportGifs) : LocaleController.getString(R.string.OpexgramExportStickers) : LocaleController.getString(R.string.OpexgramExportRoundVideo) : LocaleController.getString(R.string.OpexgramExportVoice) : LocaleController.getString(R.string.OpexgramExportVideos) : LocaleController.getString(R.string.OpexgramExportPhotos)).setChecked((mo0Var.h & iArr[i5]) != 0).setPad(1));
                                i5++;
                            }
                        }
                    }
                    if (mo0Var.h != 0) {
                        String string5 = LocaleController.getString(R.string.OpexgramExportSizeLimit);
                        int i8 = mo0Var.p;
                        arrayList.add(bo4.a(230, string5, 0, 7, 1, i8, i8 != 1, new m7((byte) 5), new Utilities.Callback() { // from class: ko0
                            /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
                            @Override // org.telegram.messenger.Utilities.Callback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run(Object obj4) {
                                int i9;
                                byte b3 = b2;
                                mo0 mo0Var2 = mo0Var;
                                switch (b3) {
                                    case 0:
                                        String str2 = (String) obj4;
                                        if (str2 != null) {
                                            String replaceAll = str2.replaceAll("[^0-9]", "");
                                            if (!replaceAll.isEmpty()) {
                                                i9 = replaceAll.length() > 9 ? Integer.MAX_VALUE : Integer.parseInt(replaceAll);
                                                if (i9 <= 0) {
                                                    mo0Var2.s = i9;
                                                    int i10 = 0;
                                                    while (true) {
                                                        if (i10 < 8) {
                                                            if (aq0.j[i10] == i9) {
                                                                mo0Var2.r = i10;
                                                                mo0Var2.s = 0;
                                                                break;
                                                            } else {
                                                                i10++;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                    mo0Var2.e.update(true);
                                                    break;
                                                }
                                            }
                                        }
                                        i9 = 0;
                                        if (i9 <= 0) {
                                        }
                                        break;
                                    default:
                                        mo0Var2.p = Math.max(0, Math.min(7, ((Integer) obj4).intValue()));
                                        break;
                                }
                            }
                        }, (Runnable) null));
                    }
                    arrayList.add(UItem.asShadow(mo0Var.d));
                    break;
                }
                break;
        }
    }
}

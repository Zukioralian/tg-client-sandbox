package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Collections;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.PhonebookShareAlert;
import org.telegram.ui.Components.Premium.boosts.ReassignBoostBottomSheet;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Components.ViewPagerFixed;
import org.telegram.ui.Components.poll.PollAddOptionFieldLayout;
import org.telegram.ui.Components.poll.PollAttachedMedia;
import org.telegram.ui.Components.quickforward.QuickShareSelectorDrawable;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.PeerColorActivity;
import org.telegram.ui.PostSuggestionsEditActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.QrShare.QrShareView;
import org.telegram.ui.Stories.RtcLivePlayer;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Stories.recorder.PreviewView;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.iv.RichEditor;
import org.telegram.ui.iv.RichEditorListView;

public final /* synthetic */ class kc4 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kc4(lc4 lc4Var, ic4 ic4Var) {
        this.a = (byte) 0;
        this.b = ic4Var;
    }

    private final void a(Object obj) {
        cp4 cp4Var = (cp4) this.b;
        int intValue = ((Integer) obj).intValue() * 10;
        LinkedHashMap linkedHashMap = yo4.a;
        synchronized (yo4.class) {
            yo4.c();
            int max = Math.max(50, Math.min(250, intValue));
            if (yo4.g != max) {
                yo4.g = max;
                yo4.i();
            }
        }
        cp4Var.f();
    }

    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                ic4 ic4Var = (ic4) this.b;
                View textCell = (View) obj;
                String str = ic4Var.f;
                if (TextUtils.isEmpty(str)) {
                    int i = ic4Var.e;
                    str = i != 0 ? LocaleController.formatString(R.string.OpexgramBotEventMessage, Integer.valueOf(i)) : null;
                }
                if (textCell instanceof TextCell) {
                    TextCell textCell2 = (TextCell) textCell;
                    textCell2.setPrioritizeTitleOverValue(true);
                    textCell2.setSubtitle(str);
                    return;
                }
                return;
            case 1:
                ah4 ah4Var = (ah4) this.b;
                vg4 vg4Var = (vg4) obj;
                if (vg4Var.a != 0) {
                    if (((BaseFragment) ah4Var).fragmentView != null) {
                        BulletinFactory of = BulletinFactory.of(ah4Var);
                        int i2 = R.raw.error;
                        byte b = vg4Var.a;
                        of.createSimpleBulletin(i2, b != 2 ? b != 3 ? b != 4 ? b != 5 ? LocaleController.getString(R.string.OpexgramFontErrorInvalid) : LocaleController.getString(R.string.OpexgramFontErrorNoLetters) : LocaleController.formatString(R.string.OpexgramFontErrorTooBig, 30) : LocaleController.getString(R.string.OpexgramFontErrorWeb) : LocaleController.getString(R.string.OpexgramFontErrorCollection)).show();
                        return;
                    }
                    return;
                }
                rg4 rg4Var = vg4Var.b;
                boolean z = sg4.a;
                synchronized (sg4.class) {
                    sg4.b();
                    ArrayList arrayList = new ArrayList(sg4.c);
                    arrayList.add(rg4Var);
                    sg4.c = Collections.unmodifiableList(arrayList);
                    try {
                        sg4.a().apply();
                    } catch (Throwable unused) {
                    }
                }
                if (((BaseFragment) ah4Var).fragmentView != null) {
                    String str2 = vg4Var.b.a;
                    sg4.d(str2);
                    zg4 zg4Var = ah4Var.a;
                    if (zg4Var != null) {
                        zg4Var.a(str2, true);
                    }
                    UniversalRecyclerView universalRecyclerView = ah4Var.listView;
                    if (universalRecyclerView != null) {
                        universalRecyclerView.adapter.update(true);
                    }
                    ah4Var.f(LocaleController.formatString(R.string.OpexgramFontAdded, vg4Var.b.b), LocaleController.getString(vg4Var.c ? R.string.OpexgramFontRestartHint : R.string.OpexgramFontNoCyrillic));
                    return;
                }
                return;
            case 2:
                kj4 kj4Var = (kj4) this.b;
                SharedConfig.setMd3MediaLoaderWaveSpeed(((Integer) obj).intValue());
                kj4Var.h();
                return;
            case 3:
                eo4 eo4Var = (eo4) this.b;
                int intValue = ((Integer) obj).intValue();
                if (uf4.M() != intValue) {
                    uf4.z(uf4.b(intValue, 0, 1), "slider_style");
                    uf4.e();
                    eo4Var.f();
                    return;
                }
                return;
            case 4:
                BulletinFactory bulletinFactory = (BulletinFactory) this.b;
                Integer num = (Integer) obj;
                if (num.intValue() < 0) {
                    ro4.f(bulletinFactory);
                    return;
                }
                int intValue2 = num.intValue();
                if (bulletinFactory != null) {
                    x93.t(intValue2 == 1 ? R.string.OpexgramStickerSavedToDownloads : R.string.OpexgramStickerSavedToGallery, bulletinFactory, R.raw.ic_download);
                    return;
                }
                return;
            case 5:
                po4 po4Var = (po4) this.b;
                if (((Integer) obj).intValue() >= 0) {
                    po4Var.k++;
                }
                po4Var.b();
                return;
            case 6:
                a(obj);
                return;
            case 7:
                ((PaintView) this.b).opexAudioSelected((MessageObject) obj);
                return;
            case 8:
                ((PasscodeView) this.b).opexKeyboardHeightChanged((Integer) obj);
                return;
            case 9:
                PeerColorActivity.opexEmptyGiftListUpdated(this.b, (Boolean) obj);
                return;
            case 10:
                ((PhonebookShareAlert) this.b).opexConfirmPaidContact((Long) obj);
                return;
            case 11:
                ((PollAddOptionFieldLayout) this.b).opexSetAttachedMedia((PollAttachedMedia) obj);
                return;
            case 12:
                ((ViewPagerFixed) this.b).scrollToPosition(((Integer) obj).intValue());
                return;
            case 13:
                Bitmap[] bitmapArr = (Bitmap[]) this.b;
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    boolean isCurrentThemeDark = Theme.isCurrentThemeDark();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(isCurrentThemeDark ? 2.0f : 3.0f);
                    if (!isCurrentThemeDark) {
                        AndroidUtilities.adjustBrightnessColorMatrix(colorMatrix, -0.07f);
                    }
                    Bitmap applyColorMatrix = AndroidUtilities.applyColorMatrix(bitmap, colorMatrix);
                    bitmapArr[0] = applyColorMatrix;
                    applyColorMatrix.setHasAlpha(false);
                    bitmap.recycle();
                    return;
                }
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((PostSuggestionsEditActivity) this.b).opexStarsCountChanged((Integer) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((PreviewView) this.b).opexSetHDRInfo((StoryEntry.HDRInfo) obj);
                return;
            case 16:
                ((PrivacySettingsActivity) this.b).opexBiometryBotsLoaded((ArrayList) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ProfileActivity.opexUpdateRatingPreview((LinkSpanDrawable.LinksTextView[]) this.b, (Boolean) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((QrEmojiPanel) this.b).opexPresetsLoaded((TLRPC.TL_messages_stickerSet) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((QrShareView) this.b).opexDogStickerSetLoaded((TLRPC.TL_messages_stickerSet) obj);
                return;
            case 20:
                ((QuickRepliesActivity) this.b).opexOpenNewReply((String) obj);
                return;
            case 21:
                AndroidUtilities.hideKeyboard((EditTextBoldCursor) this.b);
                AndroidUtilities.runOnUIThread((Runnable) obj, 80);
                return;
            case 22:
                ((QuickShareSelectorDrawable) this.b).opexBlurBitmapReady((Bitmap) obj);
                return;
            case 23:
                ((ReactionsContainerLayout) this.b).opexResetReactionView((View) obj);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((ReassignBoostBottomSheet) this.b).opexBoostFailed((TLRPC.TL_error) obj);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((ResaleGiftsFragment.SelectGiftSheet.State) this.b).opexNotifyUpdated(((Boolean) obj).booleanValue());
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((RichEditor) this.b).opexAddRichMessage((TL_iv.RichMessage) obj);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((RichEditorListView) this.b).opexAddLatex((String) obj);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((gh5) this.b).f(((Integer) obj).intValue());
                return;
            default:
                ((RtcLivePlayer) this.b).opexContinueStreaming((Boolean) obj);
                return;
        }
    }

    public /* synthetic */ kc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

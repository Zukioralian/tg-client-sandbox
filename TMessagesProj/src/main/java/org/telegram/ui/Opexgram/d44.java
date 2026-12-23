package org.telegram.ui.Opexgram;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.R;

import org.telegram.ui.Cells.PhotoEditRadioCell;
import org.telegram.ui.Cells.PhotoPickerAlbumsCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.OverlayActionBarLayoutDialog;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.Components.PhotoFilterView;
import org.telegram.ui.Components.PillMenu;
import org.telegram.ui.Components.PollVotesAlert;
import org.telegram.ui.Components.Premium.PremiumPreviewBottomSheet;
import org.telegram.ui.Components.Premium.boosts.PremiumPreviewGiftLinkBottomSheet;
import org.telegram.ui.Components.Premium.boosts.PremiumPreviewGiftSentBottomSheet;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialog;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialogNew;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PhotoAlbumPickerActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoryViewer;

public final /* synthetic */ class d44 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CharSequence coerceToText;
        byte b = this.a;
        String str = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                OAuthSheet.lambda$handle$2((TextCheckCell) obj, view);
                break;
            case 1:
                f84 f84Var = (f84) obj;
                f84Var.v0(f84Var.w.getText().toString());
                break;
            case 2:
                j84 j84Var = (j84) obj;
                if (!j84Var.d) {
                    if (!p74.k()) {
                        x93.t(R.string.OpexgramAiNotConfigured, BulletinFactory.of(j84Var), R.raw.error);
                        break;
                    } else {
                        j84Var.d = true;
                        j84Var.g();
                        o74.e("You are a connection test. Answer with the single word OK.", "ping", new rm0(new lo1(j84Var, SystemClock.elapsedRealtime(), (byte) 1), (byte) 5));
                        break;
                    }
                }
                break;
            case 3:
                ((y84) obj).dismiss();
                break;
            case 4:
                i94 i94Var = (i94) obj;
                if (!i94Var.J) {
                    d94.c = null;
                    d94.b = null;
                    d94.a = 0L;
                    if (!i94Var.K) {
                        i94Var.x0();
                        break;
                    } else {
                        i94Var.u0();
                        break;
                    }
                }
                break;
            case 5:
                wc4 wc4Var = (wc4) obj;
                EditTextBoldCursor editTextBoldCursor = wc4Var.h;
                Context context = wc4Var.getContext();
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0 && (coerceToText = primaryClip.getItemAt(0).coerceToText(context)) != null) {
                        str = coerceToText.toString();
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(str)) {
                    editTextBoldCursor.setText(tc4.a(str));
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    break;
                }
                break;
            case 6:
                ((kk4) obj).b.dismiss();
                break;
            case 7:
                zd7 zd7Var = ((ll4) obj).c;
                if (zd7Var != null) {
                    ((ol4) zd7Var.a).h();
                    break;
                }
                break;
            case 8:
                OverlayActionBarLayoutDialog.b((OverlayActionBarLayoutDialog) obj, view);
                break;
            case 9:
                ((PasscodeActivity) obj).lambda$createView$13(view);
                break;
            case 10:
                ((PasskeysActivity) obj).openMenu(view);
                break;
            case 11:
                ((PassportActivity.PhoneConfirmationView) obj).lambda$new$0(view);
                break;
            case 12:
                PeerStoriesView.M0((StoryViewer) obj, view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                PermanentLinkBottomSheet.o0((PermanentLinkBottomSheet) obj, view);
                break;
            case 14:
                ((PhotoAlbumPickerActivity) obj).lambda$createView$4(view);
                break;
            case 15:
                PhotoEditRadioCell.a((PhotoEditRadioCell) obj, view);
                break;
            case 16:
                PhotoFilterView.ToolsAdapter.a((PhotoFilterView.ToolsAdapter) obj, view);
                break;
            case 17:
                ((PhotoPickerActivity) obj).lambda$createView$5(view);
                break;
            case 18:
                ((PhotoPickerAlbumsCell) obj).lambda$new$0(view);
                break;
            case 19:
                PhotoViewer.CaptionTextView.lambda$new$2((PhotoViewer.CaptionScrollView) obj, view);
                break;
            case 20:
                PillMenu.a((PillMenu) obj, view);
                break;
            case 21:
                ((PollCreateActivity) obj).deleteItem(view);
                break;
            case 22:
                ((PollItemMenu) obj).lambda$new$0(view);
                break;
            case 23:
                PollVotesAlert.SectionCell.a((PollVotesAlert.SectionCell) obj, view);
                break;
            case 24:
                PremiumPreviewBottomSheet.s0((PremiumPreviewBottomSheet) obj, view);
                break;
            case 25:
                PremiumPreviewGiftLinkBottomSheet.z0((PremiumPreviewGiftLinkBottomSheet) obj, view);
                break;
            case 26:
                PremiumPreviewGiftSentBottomSheet.w0((PremiumPreviewGiftSentBottomSheet) obj, view);
                break;
            case 27:
                ((PrivacySettingsActivity) obj).lambda$createView$15(view);
                break;
            case 28:
                PrivateVideoPreviewDialog.b((PrivateVideoPreviewDialog) obj, view);
                break;
            default:
                PrivateVideoPreviewDialogNew.b((PrivateVideoPreviewDialogNew) obj, view);
                break;
        }
    }
}

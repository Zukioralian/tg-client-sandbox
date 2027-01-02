package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Cells.SharedPhotoVideoCell;
import org.telegram.ui.Components.Crop.CropRotationWheel;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.PhotoAlbumPickerActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.iv.RichEditText;
import org.telegram.ui.iv.RichEditor;
import org.telegram.ui.iv.RichEditorToolbar;

/* loaded from: classes3.dex */
public final /* synthetic */ class zi implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean opex_lambda$setParentActivity$32;
        boolean opex_lambda$new$1;
        boolean opex_lambda$createPlaybackSpeedButton$13;
        boolean opex_lambda$onAddButtonPressed$36;
        boolean opex_lambda$onAddButtonPressed$45;
        boolean opex_lambda$new$3;
        boolean opex_lambda$createView$8;
        boolean opex_lambda$createView$9;
        boolean opex_lambda$setParentActivity$67;
        boolean opex_lambda$createView$41;
        boolean opex_lambda$new$12;
        boolean onSendLongClick;
        boolean onSendLongClick2;
        boolean opex_lambda$new$2;
        boolean opex_lambda$new$19;
        boolean opex_lambda$new$13;
        boolean opex_lambda$initViews$25;
        boolean opex_lambda$show$8;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                opex_lambda$setParentActivity$32 = ((ArticleViewer) obj).opex_lambda$setParentActivity$32(view);
                return opex_lambda$setParentActivity$32;
            case 1:
                opex_lambda$new$1 = ((CropRotationWheel) obj).opex_lambda$new$1(view);
                return opex_lambda$new$1;
            case 2:
                opex_lambda$createPlaybackSpeedButton$13 = ((FragmentContextView) obj).opex_lambda$createPlaybackSpeedButton$13(view);
                return opex_lambda$createPlaybackSpeedButton$13;
            case 3:
                opex_lambda$onAddButtonPressed$36 = ((LPhotoPaintView) obj).opex_lambda$onAddButtonPressed$36(view);
                return opex_lambda$onAddButtonPressed$36;
            case 4:
                opex_lambda$onAddButtonPressed$45 = ((PaintView) obj).opex_lambda$onAddButtonPressed$45(view);
                return opex_lambda$onAddButtonPressed$45;
            case 5:
                opex_lambda$new$3 = ((PasscodeView) obj).opex_lambda$new$3(view);
                return opex_lambda$new$3;
            case 6:
                opex_lambda$createView$8 = ((PhotoAlbumPickerActivity) obj).opex_lambda$createView$8(view);
                return opex_lambda$createView$8;
            case 7:
                opex_lambda$createView$9 = ((PhotoPickerActivity) obj).opex_lambda$createView$9(view);
                return opex_lambda$createView$9;
            case 8:
                opex_lambda$setParentActivity$67 = ((PhotoViewer) obj).opex_lambda$setParentActivity$67(view);
                return opex_lambda$setParentActivity$67;
            case 9:
                opex_lambda$createView$41 = ((ProfileActivity) obj).opex_lambda$createView$41(view);
                return opex_lambda$createView$41;
            case 10:
                opex_lambda$new$12 = ((RichEditText) obj).opex_lambda$new$1(view);
                return opex_lambda$new$12;
            case 11:
                onSendLongClick = ((RichEditor) obj).onSendLongClick(view);
                return onSendLongClick;
            case 12:
                onSendLongClick2 = ((RichEditorToolbar.Delegate) obj).onSendLongClick(view);
                return onSendLongClick2;
            case 13:
                opex_lambda$new$2 = ((SelectAnimatedEmojiDialog) obj).opex_lambda$new$2(view);
                return opex_lambda$new$2;
            case 14:
                opex_lambda$new$19 = ((ShareAlert) obj).opex_lambda$new$19(view);
                return opex_lambda$new$19;
            case 15:
                opex_lambda$new$13 = ((SharedPhotoVideoCell) obj).opex_lambda$new$1(view);
                return opex_lambda$new$13;
            case 16:
                opex_lambda$initViews$25 = ((StoryRecorder) obj).opex_lambda$initViews$25(view);
                return opex_lambda$initViews$25;
            default:
                opex_lambda$show$8 = VideoAds.opex_lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return opex_lambda$show$8;
        }
    }
}

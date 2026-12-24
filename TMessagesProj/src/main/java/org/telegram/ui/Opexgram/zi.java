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
        boolean lambda$setParentActivity$32;
        boolean lambda$new$1;
        boolean lambda$createPlaybackSpeedButton$13;
        boolean lambda$onAddButtonPressed$36;
        boolean lambda$onAddButtonPressed$45;
        boolean lambda$new$3;
        boolean lambda$createView$8;
        boolean lambda$createView$9;
        boolean lambda$setParentActivity$67;
        boolean lambda$createView$41;
        boolean lambda$new$12;
        boolean onSendLongClick;
        boolean onSendLongClick2;
        boolean lambda$new$2;
        boolean lambda$new$19;
        boolean lambda$new$13;
        boolean lambda$initViews$25;
        boolean lambda$show$8;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lambda$setParentActivity$32 = ((ArticleViewer) obj).lambda$setParentActivity$32(view);
                return lambda$setParentActivity$32;
            case 1:
                lambda$new$1 = ((CropRotationWheel) obj).lambda$new$1(view);
                return lambda$new$1;
            case 2:
                lambda$createPlaybackSpeedButton$13 = ((FragmentContextView) obj).lambda$createPlaybackSpeedButton$13(view);
                return lambda$createPlaybackSpeedButton$13;
            case 3:
                lambda$onAddButtonPressed$36 = ((LPhotoPaintView) obj).lambda$onAddButtonPressed$36(view);
                return lambda$onAddButtonPressed$36;
            case 4:
                lambda$onAddButtonPressed$45 = ((PaintView) obj).lambda$onAddButtonPressed$45(view);
                return lambda$onAddButtonPressed$45;
            case 5:
                lambda$new$3 = ((PasscodeView) obj).lambda$new$3(view);
                return lambda$new$3;
            case 6:
                lambda$createView$8 = ((PhotoAlbumPickerActivity) obj).lambda$createView$8(view);
                return lambda$createView$8;
            case 7:
                lambda$createView$9 = ((PhotoPickerActivity) obj).lambda$createView$9(view);
                return lambda$createView$9;
            case 8:
                lambda$setParentActivity$67 = ((PhotoViewer) obj).lambda$setParentActivity$67(view);
                return lambda$setParentActivity$67;
            case 9:
                lambda$createView$41 = ((ProfileActivity) obj).lambda$createView$41(view);
                return lambda$createView$41;
            case 10:
                lambda$new$12 = ((RichEditText) obj).lambda$new$1(view);
                return lambda$new$12;
            case 11:
                onSendLongClick = ((RichEditor) obj).onSendLongClick(view);
                return onSendLongClick;
            case 12:
                onSendLongClick2 = ((RichEditorToolbar.Delegate) obj).onSendLongClick(view);
                return onSendLongClick2;
            case 13:
                lambda$new$2 = ((SelectAnimatedEmojiDialog) obj).lambda$new$2(view);
                return lambda$new$2;
            case 14:
                lambda$new$19 = ((ShareAlert) obj).lambda$new$19(view);
                return lambda$new$19;
            case 15:
                lambda$new$13 = ((SharedPhotoVideoCell) obj).lambda$new$1(view);
                return lambda$new$13;
            case 16:
                lambda$initViews$25 = ((StoryRecorder) obj).lambda$initViews$25(view);
                return lambda$initViews$25;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}

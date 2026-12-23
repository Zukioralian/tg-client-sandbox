package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaController;

import org.telegram.messenger.VideoEditedInfo;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.utils.settings.SharedSettings;

public final /* synthetic */ class vl4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ VideoEditedInfo c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Long h;
    public final /* synthetic */ SpannableStringBuilder l;

    public /* synthetic */ vl4(int i, String str, VideoEditedInfo videoEditedInfo, ChatActivity chatActivity, int i2, long j, Long l, SpannableStringBuilder spannableStringBuilder) {
        this.d = str;
        this.c = videoEditedInfo;
        this.b = chatActivity;
        this.e = i2;
        this.f = j;
        this.h = l;
        this.l = spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        VideoEditedInfo videoEditedInfo;
        long j;
        long j2;
        long j3;
        switch (this.a) {
            case 0:
                int[] iArr = new int[11];
                String str2 = this.d;
                AnimatedFileNative.getVideoInfo(str2, iArr, 0L);
                int i = iArr[1];
                int i2 = iArr[2];
                long j4 = iArr[4];
                int min = Math.min(i, i2);
                if (iArr[0] == 0 || min < 16 || j4 <= 0) {
                    str = str2;
                    videoEditedInfo = null;
                } else {
                    int i3 = iArr[8];
                    boolean z = i3 == 90 || i3 == 270;
                    int[] iArr2 = pe4.a;
                    int max = Math.max(16, (Math.min(min, SharedSettings.roundVideoOutputResolution.get().getSize()) / 16) << 4);
                    float f = min;
                    float f2 = max / f;
                    VideoEditedInfo videoEditedInfo2 = this.c;
                    if (videoEditedInfo2 != null) {
                        long j5 = videoEditedInfo2.startTime;
                        if (j5 > 0) {
                            j = j5 / 1000;
                            j2 = j;
                            if (videoEditedInfo2 != null) {
                                long j6 = videoEditedInfo2.endTime;
                                if (j6 > 0) {
                                    j3 = Math.min(j6 / 1000, j4);
                                    if (j3 <= j2) {
                                        j3 = j4;
                                        j2 = 0;
                                    }
                                    str = str2;
                                    long min2 = Math.min(j3, j2 + 60000);
                                    VideoEditedInfo videoEditedInfo3 = new VideoEditedInfo();
                                    videoEditedInfo3.roundVideo = true;
                                    videoEditedInfo3.originalPath = str;
                                    videoEditedInfo3.originalWidth = i;
                                    videoEditedInfo3.originalHeight = i2;
                                    videoEditedInfo3.rotationValue = i3;
                                    videoEditedInfo3.resultWidth = Math.round((i * f2) / 2.0f) << 1;
                                    videoEditedInfo3.resultHeight = Math.round((i2 * f2) / 2.0f) << 1;
                                    int i4 = iArr[7];
                                    videoEditedInfo3.framerate = i4 > 0 ? Math.min(i4, 30) : 30;
                                    int i5 = SharedSettings.roundVideoVideoBitrate.get();
                                    videoEditedInfo3.bitrate = i5;
                                    videoEditedInfo3.originalDuration = j4 * 1000;
                                    videoEditedInfo3.startTime = j2 > 0 ? j2 * 1000 : -1L;
                                    videoEditedInfo3.endTime = min2 < j4 ? min2 * 1000 : -1L;
                                    long j7 = min2 - j2;
                                    videoEditedInfo3.estimatedDuration = j7;
                                    videoEditedInfo3.estimatedSize = Math.max(1L, (((i5 + 64000) / 8) * j7) / 1000);
                                    videoEditedInfo3.filterState = videoEditedInfo2 != null ? videoEditedInfo2.filterState : null;
                                    MediaController.CropState cropState = new MediaController.CropState();
                                    cropState.cropPw = f / (z ? i2 : i);
                                    if (!z) {
                                        i = i2;
                                    }
                                    cropState.cropPh = f / i;
                                    cropState.transformWidth = max;
                                    cropState.transformHeight = max;
                                    videoEditedInfo3.cropState = cropState;
                                    videoEditedInfo = videoEditedInfo3;
                                }
                            }
                            j3 = j4;
                            if (j3 <= j2) {
                            }
                            str = str2;
                            long min22 = Math.min(j3, j2 + 60000);
                            VideoEditedInfo videoEditedInfo32 = new VideoEditedInfo();
                            videoEditedInfo32.roundVideo = true;
                            videoEditedInfo32.originalPath = str;
                            videoEditedInfo32.originalWidth = i;
                            videoEditedInfo32.originalHeight = i2;
                            videoEditedInfo32.rotationValue = i3;
                            videoEditedInfo32.resultWidth = Math.round((i * f2) / 2.0f) << 1;
                            videoEditedInfo32.resultHeight = Math.round((i2 * f2) / 2.0f) << 1;
                            int i42 = iArr[7];
                            videoEditedInfo32.framerate = i42 > 0 ? Math.min(i42, 30) : 30;
                            int i52 = SharedSettings.roundVideoVideoBitrate.get();
                            videoEditedInfo32.bitrate = i52;
                            videoEditedInfo32.originalDuration = j4 * 1000;
                            videoEditedInfo32.startTime = j2 > 0 ? j2 * 1000 : -1L;
                            videoEditedInfo32.endTime = min22 < j4 ? min22 * 1000 : -1L;
                            long j72 = min22 - j2;
                            videoEditedInfo32.estimatedDuration = j72;
                            videoEditedInfo32.estimatedSize = Math.max(1L, (((i52 + 64000) / 8) * j72) / 1000);
                            videoEditedInfo32.filterState = videoEditedInfo2 != null ? videoEditedInfo2.filterState : null;
                            MediaController.CropState cropState2 = new MediaController.CropState();
                            cropState2.cropPw = f / (z ? i2 : i);
                            if (!z) {
                            }
                            cropState2.cropPh = f / i;
                            cropState2.transformWidth = max;
                            cropState2.transformHeight = max;
                            videoEditedInfo32.cropState = cropState2;
                            videoEditedInfo = videoEditedInfo32;
                        }
                    }
                    j = 0;
                    j2 = j;
                    if (videoEditedInfo2 != null) {
                    }
                    j3 = j4;
                    if (j3 <= j2) {
                    }
                    str = str2;
                    long min222 = Math.min(j3, j2 + 60000);
                    VideoEditedInfo videoEditedInfo322 = new VideoEditedInfo();
                    videoEditedInfo322.roundVideo = true;
                    videoEditedInfo322.originalPath = str;
                    videoEditedInfo322.originalWidth = i;
                    videoEditedInfo322.originalHeight = i2;
                    videoEditedInfo322.rotationValue = i3;
                    videoEditedInfo322.resultWidth = Math.round((i * f2) / 2.0f) << 1;
                    videoEditedInfo322.resultHeight = Math.round((i2 * f2) / 2.0f) << 1;
                    int i422 = iArr[7];
                    videoEditedInfo322.framerate = i422 > 0 ? Math.min(i422, 30) : 30;
                    int i522 = SharedSettings.roundVideoVideoBitrate.get();
                    videoEditedInfo322.bitrate = i522;
                    videoEditedInfo322.originalDuration = j4 * 1000;
                    videoEditedInfo322.startTime = j2 > 0 ? j2 * 1000 : -1L;
                    videoEditedInfo322.endTime = min222 < j4 ? min222 * 1000 : -1L;
                    long j722 = min222 - j2;
                    videoEditedInfo322.estimatedDuration = j722;
                    videoEditedInfo322.estimatedSize = Math.max(1L, (((i522 + 64000) / 8) * j722) / 1000);
                    videoEditedInfo322.filterState = videoEditedInfo2 != null ? videoEditedInfo2.filterState : null;
                    MediaController.CropState cropState22 = new MediaController.CropState();
                    cropState22.cropPw = f / (z ? i2 : i);
                    if (!z) {
                    }
                    cropState22.cropPh = f / i;
                    cropState22.transformWidth = max;
                    cropState22.transformHeight = max;
                    videoEditedInfo322.cropState = cropState22;
                    videoEditedInfo = videoEditedInfo322;
                }
                AndroidUtilities.runOnUIThread(new vl4(this.b, videoEditedInfo, str, this.e, this.f, this.h, this.l));
                break;
            default:
                ChatActivity chatActivity = this.b;
                if (chatActivity.getParentActivity() != null) {
                    VideoEditedInfo videoEditedInfo4 = this.c;
                    if (videoEditedInfo4 != null) {
                        chatActivity.opexgramSendRound(this.d, videoEditedInfo4, this.e, this.f, this.h.longValue());
                        ChatActivityEnterView chatActivityEnterView = chatActivity.getChatActivityEnterView();
                        if (chatActivityEnterView != null) {
                            chatActivityEnterView.setFieldText(this.l);
                            break;
                        }
                    } else {
                        w80.w(BulletinFactory.of(chatActivity), R.string.OpexgramSendAsRoundFailed);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vl4(ChatActivity chatActivity, VideoEditedInfo videoEditedInfo, String str, int i, long j, Long l, SpannableStringBuilder spannableStringBuilder) {
        this.b = chatActivity;
        this.c = videoEditedInfo;
        this.d = str;
        this.e = i;
        this.f = j;
        this.h = l;
        this.l = spannableStringBuilder;
    }
}

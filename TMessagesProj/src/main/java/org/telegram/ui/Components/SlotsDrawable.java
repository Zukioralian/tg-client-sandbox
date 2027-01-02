package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.text.TextUtils;

import androidx.annotation.WorkerThread;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Cells.ChatMessageCell;

import java.io.File;
import org.telegram.ui.Opexgram.b25;
import org.telegram.ui.Opexgram.iw5;
import org.telegram.ui.Opexgram.jw5;
import org.telegram.ui.Opexgram.m11;
import org.telegram.ui.Opexgram.r9;
import java.lang.ref.WeakReference;

public final class SlotsDrawable extends RLottieDiceDrawable {

    private enum ReelValue {
        bar,
        berries,
        lemon,
        seven,
        sevenWin
    }

    private ReelValue left;
    private ReelValue center;
    private ReelValue right;

    private Bitmap backgroundBitmapTmp;
    private final RLottieNative[] lottieNatives = new RLottieNative[5];
    private final int[] frameCounts = new int[5];
    private final int[] frameNums = new int[5];

    private final RLottieNative[] secondLottieNatives = new RLottieNative[3];
    private final int[] secondFrameCounts = new int[3];
    private final int[] secondFrameNums = new int[3];

    private boolean playWinAnimation;

    public SlotsDrawable(String diceEmoji, int w, int h) {
        super(diceEmoji, w, h);
    }

    @Override
    @WorkerThread
    protected int beforeLoadFrameImpl() {
        if (isRecycled) {
            return LOAD_FRAME_RESULT_RECYCLED;
        }
        if (nativePtr == null || isDice == 2 && secondNativePtr == null) {
            return LOAD_FRAME_RESULT_ERROR;
        }
        return LOAD_FRAME_RESULT_OK;
    }

    @Override
    @WorkerThread
    protected int loadFrameRunnableImpl(Bitmap bitmap, boolean needClearBitmap) {
        if (backgroundBitmapTmp == null) {
            try {
                backgroundBitmapTmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            } catch (Throwable e) {
                FileLog.e(e);
                return LOAD_FRAME_RESULT_ERROR;
            }
        }


        int result;
        if (isDice == 1) {
            result = -1;
            for (int a = 0; a < lottieNatives.length; a++) {
                result = lottieNatives[a].getFrame(frameNums[a], backgroundBitmapTmp, a == 0);
                if (a == 0) {
                    continue;
                }
                if (frameNums[a] + 1 < frameCounts[a]) {
                    frameNums[a]++;
                } else if (a != 4) {
                    frameNums[a] = 0;
                    nextFrameIsLast = false;
                    if (secondNativePtr != null) {
                        isDice = 2;
                    }
                }
            }
        } else {
            if (setLastFrame) {
                for (int a = 0; a < secondFrameNums.length; a++) {
                    secondFrameNums[a] = secondFrameCounts[a] - 1;
                }
            }
            if (playWinAnimation) {
                if (frameNums[0] + 1 < frameCounts[0]) {
                    frameNums[0]++;
                } else {
                    frameNums[0] = -1;
                }
            }

            lottieNatives[0].getFrame(Math.max(frameNums[0], 0), backgroundBitmapTmp, true);
            for (int a = 0; a < secondLottieNatives.length; a++) {
                secondLottieNatives[a].getFrame(secondFrameNums[a] >= 0 ? secondFrameNums[a] : (secondFrameCounts[a] - 1), backgroundBitmapTmp, false);
                if (!nextFrameIsLast) {
                    if (secondFrameNums[a] + 1 < secondFrameCounts[a]) {
                        secondFrameNums[a]++;
                    } else {
                        secondFrameNums[a] = -1;
                    }
                }
            }
            result = lottieNatives[4].getFrame(frameNums[4], backgroundBitmapTmp, false);
            if (frameNums[4] + 1 < frameCounts[4]) {
                frameNums[4]++;
            }
            if (secondFrameNums[0] == -1 && secondFrameNums[1] == -1 && secondFrameNums[2] == -1) {
                nextFrameIsLast = true;
                autoRepeatPlayCount++;
            }
            if (left == right && right == center) {
                if (secondFrameNums[0] == secondFrameCounts[0] - 100) {
                    playWinAnimation = true;
                    if (left == ReelValue.sevenWin) {
                        Runnable runnable = onFinishCallback == null ? null : onFinishCallback.get();
                        if (runnable != null) {
                            AndroidUtilities.runOnUIThread(runnable);
                        }
                    }
                }
            } else {
                frameNums[0] = -1;
            }
        }
        if (result < 0) {
            return LOAD_FRAME_RESULT_ERROR;
        }
        Utilities.copyBitmaps(backgroundBitmapTmp, bitmap);
        return LOAD_FRAME_RESULT_OK;
    }

    @Override
    @WorkerThread
    protected void afterLoadFrameImpl() {

    }

    private ReelValue reelValue(int rawValue) {
        switch (rawValue) {
            case 0:
                return ReelValue.bar;
            case 1:
                return ReelValue.berries;
            case 2:
                return ReelValue.lemon;
            case 3:
            default:
                return ReelValue.seven;
        }
    }

    private void init(int rawValue) {
        rawValue--;

        int leftRawValue = rawValue & 3;
        int centerRawValue = rawValue >> 2 & 3;
        int rightRawValue = rawValue >> 4;

        ReelValue leftReelValue = reelValue(leftRawValue);
        ReelValue centerReelValue = reelValue(centerRawValue);
        ReelValue rightReelValue = reelValue(rightRawValue);

        if (leftReelValue == ReelValue.seven && centerReelValue == ReelValue.seven && rightReelValue == ReelValue.seven) {
            leftReelValue = ReelValue.sevenWin;
            centerReelValue = ReelValue.sevenWin;
            rightReelValue = ReelValue.sevenWin;
        }

        left = leftReelValue;
        center = centerReelValue;
        right = rightReelValue;
    }

    private boolean is777() {
        return left == ReelValue.sevenWin && center == ReelValue.sevenWin && right == ReelValue.sevenWin;
    }

    public boolean setBaseDice(ChatMessageCell messageCell, TLRPC.TL_messages_stickerSet stickerSet) {
        if (nativePtr != null || loadingInBackground) {
            return true;
        }
        loadingInBackground = true;
        MessageObject currentMessageObject = messageCell.getMessageObject();
        int account = messageCell.getMessageObject().currentAccount;
        Utilities.globalQueue.postRunnable(() -> {
            if (destroyAfterLoading) {
                AndroidUtilities.runOnUIThread(() -> {
                    loadingInBackground = false;
                    if (!secondLoadingInBackground && destroyAfterLoading) {
                        recycle(true);
                    }
                });
                return;
            }
            boolean loading = false;
            for (int a = 0; a < lottieNatives.length; a++) {
                if (lottieNatives[a] != null) {
                    continue;
                }
                int num;
                if (a == 0) {
                    num = 1;
                } else if (a == 1) {
                    num = 8;
                } else if (a == 2) {
                    num = 14;
                } else if (a == 3) {
                    num = 20;
                } else {
                    num = 2;
                }
                if (num >= stickerSet.documents.size()) {
                    continue;
                }
                TLRPC.Document document = stickerSet.documents.get(num);
                File path = FileLoader.getInstance(UserConfig.selectedAccount).getPathToAttach(document, true);
                String json = AndroidUtilities.readRes(path, 0);
                if (TextUtils.isEmpty(json)) {
                    loading = true;
                    AndroidUtilities.runOnUIThread(() -> {
                        String fileName = FileLoader.getAttachFileName(document);
                        DownloadController.getInstance(account).addLoadingFileObserver(fileName, currentMessageObject, messageCell);
                        FileLoader.getInstance(account).loadFile(document, stickerSet, FileLoader.PRIORITY_NORMAL, 1);
                    });
                } else {
                    final RLottieNative lottieNative = RLottieNative.createFromRawJson(json, metaData);
                    lottieNatives[a] = lottieNative;
                    frameCounts[a] = metaData[0];
                }
            }
            if (loading) {
                AndroidUtilities.runOnUIThread(() -> loadingInBackground = false);
                return;
            }
            AndroidUtilities.runOnUIThread(() -> {
                loadingInBackground = false;
                if (!secondLoadingInBackground && destroyAfterLoading) {
                    recycle(true);
                    return;
                }
                nativePtr = lottieNatives[0];
                checkChoreographer();
                DownloadController.getInstance(account).removeLoadingFileObserver(messageCell);
                scheduleNextGetFrame();
                invalidateInternal();
            });
        });

        return true;
    }

    public boolean setDiceNumber(ChatMessageCell messageCell, int number, TLRPC.TL_messages_stickerSet stickerSet, boolean instant) {
        if (secondNativePtr != null || secondLoadingInBackground) {
            return true;
        }
        init(number);
        MessageObject currentMessageObject = messageCell.getMessageObject();
        int account = messageCell.getMessageObject().currentAccount;

        secondLoadingInBackground = true;
        Utilities.globalQueue.postRunnable(() -> {
            if (destroyAfterLoading) {
                AndroidUtilities.runOnUIThread(() -> {
                    secondLoadingInBackground = false;
                    if (!loadingInBackground && destroyAfterLoading) {
                        recycle(true);
                    }
                });
                return;
            }

            boolean loading = false;
            for (int a = 0; a < secondLottieNatives.length + 2; a++) {
                int num;
                if (a <= 2) {
                    if (secondLottieNatives[a] != null) {
                        continue;
                    }
                    if (a == 0) {
                        if (left == ReelValue.bar) {
                            num = 5;
                        } else if (left == ReelValue.berries) {
                            num = 6;
                        } else if (left == ReelValue.lemon) {
                            num = 7;
                        } else if (left == ReelValue.seven) {
                            num = 4;
                        } else {
                            num = 3;
                        }
                    } else if (a == 1) {
                        if (center == ReelValue.bar) {
                            num = 11;
                        } else if (center == ReelValue.berries) {
                            num = 12;
                        } else if (center == ReelValue.lemon) {
                            num = 13;
                        } else if (center == ReelValue.seven) {
                            num = 10;
                        } else {
                            num = 9;
                        }
                    } else {
                        if (right == ReelValue.bar) {
                            num = 17;
                        } else if (right == ReelValue.berries) {
                            num = 18;
                        } else if (right == ReelValue.lemon) {
                            num = 19;
                        } else if (right == ReelValue.seven) {
                            num = 16;
                        } else {
                            num = 15;
                        }
                    }
                } else {
                    if (lottieNatives[a] != null) {
                        continue;
                    }
                    if (a == 3) {
                        num = 1;
                    } else {
                        num = 2;
                    }
                }
                TLRPC.Document document = stickerSet.documents.get(num);
                File path = FileLoader.getInstance(UserConfig.selectedAccount).getPathToAttach(document, true);
                String json = AndroidUtilities.readRes(path, 0);
                if (TextUtils.isEmpty(json)) {
                    loading = true;
                    AndroidUtilities.runOnUIThread(() -> {
                        String fileName = FileLoader.getAttachFileName(document);
                        DownloadController.getInstance(account).addLoadingFileObserver(fileName, currentMessageObject, messageCell);
                        FileLoader.getInstance(account).loadFile(document, stickerSet, FileLoader.PRIORITY_NORMAL, 1);
                    });
                } else {
                    final RLottieNative lottieNative = RLottieNative.createFromRawJson(json, metaData);
                    if (a <= 2) {
                        secondLottieNatives[a] = lottieNative;
                        secondFrameCounts[a] = metaData[0];
                    } else {
                        lottieNatives[a == 3 ? 0 : 4] = lottieNative;
                        frameCounts[a == 3 ? 0 : 4] = metaData[0];
                    }
                }
            }
            if (loading) {
                AndroidUtilities.runOnUIThread(() -> secondLoadingInBackground = false);
                return;
            }
            AndroidUtilities.runOnUIThread(() -> {
                if (instant && bothRenderingBitmapsAreNull() && loadFrameTask == null) {
                    isDice = 2;
                    setLastFrame = true;
                }
                secondLoadingInBackground = false;
                if (!loadingInBackground && destroyAfterLoading) {
                    recycle(true);
                    return;
                }
                secondNativePtr = secondLottieNatives[0];
                DownloadController.getInstance(account).removeLoadingFileObserver(messageCell);
                scheduleNextGetFrame();
                invalidateInternal();
            });
        });
        return true;
    }

    @Override
    public void recycle(boolean uiThread) {
        isRunning = false;
        isRecycled = true;
        checkRunningTasks();
        checkChoreographer();
        if (loadingInBackground || secondLoadingInBackground) {
            destroyAfterLoading = true;
        } else if (loadFrameTask == null) {
            recycleInternal(true);
            recycleResources();
        } else {
            destroyWhenDone = true;
        }
    }

    @Override
    protected void decodeFrameFinishedInternal() {
        if (destroyWhenDone) {
            checkRunningTasks();
            if (loadFrameTask == null) {
                recycleInternal(false);
            }
        }
        if (nativePtr == null && secondNativePtr == null) {
            recycleResources();
            return;
        }
        waitingForNextTask = true;
        if (!hasParentView()) {
            stop();
        }
        scheduleNextGetFrame();
    }

    private void recycleInternal(boolean resetParent) {
        for (int a = 0; a < lottieNatives.length; a++) {
            if (lottieNatives[a] != null) {
                if (resetParent && lottieNatives[a] == nativePtr) {
                    nativePtr = null;
                }
                lottieNatives[a].recycle();
                lottieNatives[a] = null;
            }
        }
        for (int a = 0; a < secondLottieNatives.length; a++) {
            if (secondLottieNatives[a] != null) {
                if (resetParent && secondLottieNatives[a] == secondNativePtr) {
                    secondNativePtr = null;
                }
                secondLottieNatives[a].recycle();
                secondLottieNatives[a] = null;
            }
        }
    }


        public /* synthetic */ void opex_lambda$setBaseDice$4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, MessageObject messageObject, ChatMessageCell chatMessageCell) {
        byte b;
        byte b2 = 2;
        if (this.destroyAfterLoading) {
            AndroidUtilities.runOnUIThread(new iw5(this, b2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            RLottieNative[] rLottieNativeArr = this.lottieNatives;
            b = 3;
            if (i2 >= rLottieNativeArr.length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                int i3 = i2 == 0 ? 1 : i2 == 1 ? 8 : i2 == 2 ? 14 : i2 == 3 ? 20 : 2;
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    String readRes = AndroidUtilities.readRes(FileLoader.getInstance(UserConfig.selectedAccount).getPathToAttach(document, true), 0);
                    if (TextUtils.isEmpty(readRes)) {
                        AndroidUtilities.runOnUIThread(new jw5(document, i, messageObject, chatMessageCell, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        this.lottieNatives[i2] = RLottieNative.createFromRawJson(readRes, this.metaData);
                        this.frameCounts[i2] = this.metaData[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            AndroidUtilities.runOnUIThread(new iw5(this, b));
        } else {
            AndroidUtilities.runOnUIThread(new b25((Object) this, i, (Object) chatMessageCell, (byte) 12));
        }
    }


        public /* synthetic */ void opex_lambda$setDiceNumber$8(boolean z, int i, ChatMessageCell chatMessageCell) {
        if (z && bothRenderingBitmapsAreNull() && this.loadFrameTask == null) {
            this.isDice = 2;
            this.setLastFrame = true;
        }
        this.secondLoadingInBackground = false;
        if (!this.loadingInBackground && this.destroyAfterLoading) {
            recycle(true);
            return;
        }
        this.secondNativePtr = this.secondLottieNatives[0];
        DownloadController.getInstance(i).removeLoadingFileObserver(chatMessageCell);
        scheduleNextGetFrame();
        invalidateInternal();
    }


public static void x(org.telegram.ui.Components.SlotsDrawable p0, org.telegram.tgnet.TLRPC.TL_messages_stickerSet p1, int p2, org.telegram.messenger.MessageObject p3, org.telegram.ui.Cells.ChatMessageCell p4, boolean p5) {
        p0.opex_lambda$setDiceNumber$9(p1, p2, p3, p4, p5);
    }


public static void s(org.telegram.ui.Components.SlotsDrawable p0, int p1, org.telegram.ui.Cells.ChatMessageCell p2) {
        p0.opex_lambda$setBaseDice$3(p1, p2);
    }


    public static /* synthetic */ void opex_lambda$setBaseDice$1(TLRPC.Document document, int i, MessageObject messageObject, ChatMessageCell chatMessageCell, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        DownloadController.getInstance(i).addLoadingFileObserver(FileLoader.getAttachFileName(document), messageObject, chatMessageCell);
        FileLoader.getInstance(i).loadFile(document, tL_messages_stickerSet, 1, 1);
    }


    public static /* synthetic */ void opex_lambda$setDiceNumber$6(TLRPC.Document document, int i, MessageObject messageObject, ChatMessageCell chatMessageCell, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        DownloadController.getInstance(i).addLoadingFileObserver(FileLoader.getAttachFileName(document), messageObject, chatMessageCell);
        FileLoader.getInstance(i).loadFile(document, tL_messages_stickerSet, 1, 1);
    }


    public /* synthetic */ void opex_lambda$setDiceNumber$9(org.telegram.tgnet.TLRPC.TL_messages_stickerSet r17, int r18, org.telegram.messenger.MessageObject r19, org.telegram.ui.Cells.ChatMessageCell r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.SlotsDrawable.lambda$setDiceNumber$9(org.telegram.tgnet.TLRPC$TL_messages_stickerSet, int, org.telegram.messenger.MessageObject, org.telegram.ui.Cells.ChatMessageCell, boolean):void");
    }


    public /* synthetic */ void opex_lambda$setBaseDice$3(int i, ChatMessageCell chatMessageCell) {
        this.loadingInBackground = false;
        if (!this.secondLoadingInBackground && this.destroyAfterLoading) {
            recycle(true);
            return;
        }
        this.nativePtr = this.lottieNatives[0];
        checkChoreographer();
        DownloadController.getInstance(i).removeLoadingFileObserver(chatMessageCell);
        scheduleNextGetFrame();
        invalidateInternal();
    }


    public /* synthetic */ void opex_lambda$setDiceNumber$5() {
        this.secondLoadingInBackground = false;
        if (this.loadingInBackground || !this.destroyAfterLoading) {
            return;
        }
        recycle(true);
    }


    public /* synthetic */ void opex_lambda$setBaseDice$2() {
        this.loadingInBackground = false;
    }


    public /* synthetic */ void opex_lambda$setDiceNumber$7() {
        this.secondLoadingInBackground = false;
    }


    public /* synthetic */ void opex_lambda$setBaseDice$0() {
        this.loadingInBackground = false;
        if (this.secondLoadingInBackground || !this.destroyAfterLoading) {
            return;
        }
        recycle(true);
    }
}

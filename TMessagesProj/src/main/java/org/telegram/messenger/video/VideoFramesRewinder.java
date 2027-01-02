package org.telegram.messenger.video;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.AnimatedFileNative;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.Opexgram.gr6;
import org.telegram.ui.Opexgram.nv1;
import org.telegram.ui.Opexgram.ou6;

public class VideoFramesRewinder {

    private int maxFramesCount;
    private int maxFrameSide;

    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private View parentView;
    int w, h;

    public VideoFramesRewinder() {
        switch (SharedConfig.getDevicePerformanceClass()) {
            case SharedConfig.PERFORMANCE_CLASS_HIGH:
                maxFramesCount = 400;
                maxFrameSide = 720;
                break;
            case SharedConfig.PERFORMANCE_CLASS_AVERAGE:
                maxFramesCount = 200;
                maxFrameSide = 580;
                break;
            default:
                maxFramesCount = 100;
                maxFrameSide = 480;
                break;
        }
    }

    public void draw(Canvas canvas, int w, int h) {
        this.w = w;
        this.h = h;
        if (mDecoder != null && currentFrame != null) {
            canvas.save();
            canvas.scale(w / (float) currentFrame.bitmap.getWidth(), h / (float) currentFrame.bitmap.getHeight());
            canvas.drawBitmap(currentFrame.bitmap, 0, 0, paint);
            canvas.restore();
        }
    }

    private AnimatedFileNative mDecoder;
    private final int[] meta = new int[8];

    public boolean isReady() {
        return mDecoder != null;
    }

    public void setup(File file) {
        if (file == null) {
            release();
            return;
        }
        stop.set(false);
        mDecoder = AnimatedFileNative.createDecoderFrom(file.getAbsolutePath(), meta, UserConfig.selectedAccount, 0, null, true);
    }

    private final ArrayList<Frame> freeFrames = new ArrayList<>();
    private final TreeSet<Frame> frames = new TreeSet<Frame>((a, b) -> {
        return (int) (a.position - b.position);
    });
    private Frame currentFrame;

    private class Frame {
        long position;
        Bitmap bitmap;
    }

    private AtomicBoolean stop = new AtomicBoolean(false);
    private AtomicLong until = new AtomicLong(0);
    private boolean isPreparing;
    private long lastSeek;
    private float lastSpeed = 1.0f;
    private long prepareToMs;
    private float prepareWithSpeed;
    private boolean destroyAfterPrepare;
    private Runnable prepareRunnable = () -> {
        final ArrayList<Frame> newFrames = new ArrayList<>();

        final long start = System.currentTimeMillis();

        final int fps = meta[4];
        int w = Math.min(this.w / 4, meta[0]), h = Math.min(this.h / 4, meta[1]);
        if (w > maxFrameSide || h > maxFrameSide) {
            final float scale = (float) maxFrameSide / Math.max(w, h);
            w = (int) (w * scale);
            h = (int) (h * scale);
        }
        final long toMs = prepareToMs;
        mDecoder.seekToMs(toMs - (long) (350 * prepareWithSpeed), false);
        long ms = meta[3];
        int triesCount = 0;
        for (int i = 0; meta[3] <= until.get() && i < maxFramesCount && !stop.get(); ++i) {
            long nextms = (long) (ms + (1000.0f / fps) * prepareWithSpeed);
            Frame frame;
            if (!freeFrames.isEmpty()) {
                frame = freeFrames.remove(0);
            } else {
                frame = new Frame();
            }
            if (frame.bitmap == null || frame.bitmap.getWidth() != w || frame.bitmap.getHeight() != h) {
                AndroidUtilities.recycleBitmap(frame.bitmap);
                try {
                    frame.bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError e) {
                    FileLog.d("[VideoFramesRewinder] failed to create bitmap: out of memory");
                    break;
                }
            }
            while (meta[3] + (long) Math.ceil(1000.0f / fps) < nextms) {
                mDecoder.getVideoFrame(null, true, 0, meta[4], false);
            }
            if (0 == mDecoder.getVideoFrame(frame.bitmap, true, 0, meta[4], false)) {
                triesCount++;
                if (triesCount > 6) break;
                continue;
            }
            ms = frame.position = meta[3];
            newFrames.add(frame);
        }

        AndroidUtilities.runOnUIThread(() -> {
            FileLog.d("[VideoFramesRewinder] total prepare of " + newFrames.size() + " took " + (System.currentTimeMillis() - start) + "ms");
            if (!newFrames.isEmpty()) {
                FileLog.d("[VideoFramesRewinder] prepared from " + newFrames.get(0).position + "ms to " + newFrames.get(newFrames.size() - 1).position + "ms (requested up to "+prepareToMs+"ms)");
            }
            isPreparing = false;
            final Iterator<Frame> i = frames.iterator();
            while (i.hasNext()) {
                final Frame f = i.next();
                if (currentFrame != f && f.position > lastSeek) {
                    if (freeFrames.size() > 20) {
                        AndroidUtilities.recycleBitmap(f.bitmap);
                    } else {
                        freeFrames.add(f);
                    }
                    i.remove();
                }
            }
            while (!newFrames.isEmpty() && frames.size() < maxFramesCount) {
                frames.add(newFrames.remove(newFrames.size() - 1));
            }
            if (newFrames.size() > 0) {
                FileLog.d("[VideoFramesRewinder] prepared "+newFrames.size()+" more frames than I could fit :(");
            }

            if (destroyAfterPrepare) {
                release();
                stop.set(false);
            }
        });
    };
    private void prepare(long toMs) {
        if (isPreparing) {
            return;
        }
        FileLog.d("[VideoFramesRewinder] starting preparing " + toMs + "ms");
        isPreparing = true;
        prepareToMs = toMs;
        prepareWithSpeed = lastSpeed;
        Utilities.themeQueue.postRunnable(prepareRunnable);
    }

    public void seek(long position, float currentSpeed) {
        if (mDecoder == null) return;

        lastSeek = position;
        lastSpeed = currentSpeed;
        until.set(position);

        final Iterator<Frame> i = frames.iterator();
        final ArrayList<Long> pastPositions = new ArrayList<>();
        while (i.hasNext()) {
            final Frame f = i.next();
            pastPositions.add(f.position);
            if (Math.abs(f.position - position) < 25 * currentSpeed) {
                if (currentFrame != f) {
                    FileLog.d("[VideoFramesRewinder] found a frame " + f.position + "ms to fit to "+position+"ms from " + frames.size() + " frames");
                    currentFrame = f;
                    invalidate();

                    int deleted = 0;
                    while (i.hasNext()) {
                        i.next();
                        i.remove();
                        deleted++;
                    }
                    if (deleted > 0) {
                        FileLog.d("[VideoFramesRewinder] also deleted " + deleted + " frames after this frame");
                    }
                }
                for (int j = pastPositions.size() - 2; j >= 0; --j) {
                    final long next = pastPositions.get(j + 1);
                    final long pos = pastPositions.get(j);
                    if (Math.abs(next - pos) > 25 * currentSpeed) {
                        prepare(pos);
                        return;
                    }
                }
                prepare(Math.max(0, frames.first().position - 20));
                return;
            }
        }
        FileLog.d("[VideoFramesRewinder] didn't find a frame, wanting to prepare " + position + "ms");
        prepare(Math.max(0, position));
    }

    public void clearCurrent() {
        if (currentFrame != null) {
            currentFrame = null;
            invalidate();
        }
    }

    public void release() {
        if (isPreparing) {
            stop.set(true);
            destroyAfterPrepare = true;
            return;
        }
        if (mDecoder != null) {
            mDecoder.recycle();
            mDecoder = null;
        }
        destroyAfterPrepare = false;
        clearCurrent();
        until.set(0);

        for (Frame f : frames) {
            AndroidUtilities.recycleBitmap(f.bitmap);
        }
        frames.clear();
        for (Frame f : freeFrames) {
            AndroidUtilities.recycleBitmap(f.bitmap);
        }
        freeFrames.clear();
    }

    public void setParentView(View view) {
        parentView = view;
    }

    private void invalidate() {
        if (parentView != null) {
            parentView.invalidate();
        }
    }


    public /* synthetic */ void opex_lambda$new$1(ArrayList arrayList, long j) {
        FileLog.d("[VideoFramesRewinder] total prepare of " + arrayList.size() + " took " + (System.currentTimeMillis() - j) + "ms");
        if (!arrayList.isEmpty()) {
            FileLog.d("[VideoFramesRewinder] prepared from " + ((Frame) arrayList.get(0)).position + "ms to " + ((Frame) arrayList.get(arrayList.size() - 1)).position + "ms (requested up to " + this.prepareToMs + "ms)");
        }
        this.isPreparing = false;
        Iterator<Frame> it = this.frames.iterator();
        while (it.hasNext()) {
            Frame next = it.next();
            if (this.currentFrame != next && next.position > this.lastSeek) {
                if (this.freeFrames.size() > 20) {
                    AndroidUtilities.recycleBitmap(next.bitmap);
                } else {
                    this.freeFrames.add(next);
                }
                it.remove();
            }
        }
        while (!arrayList.isEmpty() && this.frames.size() < this.maxFramesCount) {
            this.frames.add((Frame) nv1.h(1, arrayList));
        }
        if (arrayList.size() > 0) {
            FileLog.d("[VideoFramesRewinder] prepared " + arrayList.size() + " more frames than I could fit :(");
        }
        if (this.destroyAfterPrepare) {
            release();
            this.stop.set(false);
        }
    }


public static void b(org.telegram.messenger.video.VideoFramesRewinder p0) {
        p0.opex_lambda$new$2();
    }


    public /* synthetic */ void opex_lambda$new$2() {
        char c;
        int i;
        int i2;
        AnimatedFileNative animatedFileNative;
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        int[] iArr = this.meta;
        char c2 = 4;
        int i3 = iArr[4];
        int i4 = 0;
        int min = Math.min(this.w / 4, iArr[0]);
        int min2 = Math.min(this.h / 4, this.meta[1]);
        int i5 = this.maxFrameSide;
        if (min > i5 || min2 > i5) {
            float max = i5 / Math.max(min, min2);
            min = (int) (min * max);
            min2 = (int) (min2 * max);
        }
        this.mDecoder.seekToMs(this.prepareToMs - ((long) (this.prepareWithSpeed * 350.0f)), false);
        char c3 = 3;
        long j = this.meta[3];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            char c4 = c2;
            if (this.meta[c3] > this.until.get() || i6 >= this.maxFramesCount || this.stop.get()) {
                break;
            }
            float f = 1000.0f / i3;
            char c5 = c3;
            long j2 = j;
            long j3 = (long) ((this.prepareWithSpeed * f) + j);
            Frame remove = !this.freeFrames.isEmpty() ? this.freeFrames.remove(i4) : new Frame();
            Bitmap bitmap = remove.bitmap;
            if (bitmap == null || bitmap.getWidth() != min || remove.bitmap.getHeight() != min2) {
                AndroidUtilities.recycleBitmap(remove.bitmap);
                try {
                    remove.bitmap = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError unused) {
                    FileLog.d("[VideoFramesRewinder] failed to create bitmap: out of memory");
                }
            }
            while (true) {
                c = c5;
                i = i3;
                i2 = i6;
                long ceil = this.meta[c5] + ((long) Math.ceil(f));
                animatedFileNative = this.mDecoder;
                if (ceil >= j3) {
                    break;
                }
                animatedFileNative.getVideoFrame(null, true, 0.0f, this.meta[c4], false);
                i3 = i;
                c5 = c;
                i6 = i2;
            }
            if (animatedFileNative.getVideoFrame(remove.bitmap, true, 0.0f, this.meta[c4], false) == 0) {
                i7++;
                if (i7 > 6) {
                    break;
                } else {
                    j = j2;
                }
            } else {
                long j4 = this.meta[c];
                remove.position = j4;
                arrayList.add(remove);
                j = j4;
            }
            i6 = i2 + 1;
            c2 = c4;
            i3 = i;
            c3 = c;
            i4 = 0;
        }
        AndroidUtilities.runOnUIThread(new ou6((Object) this, (Object) arrayList, currentTimeMillis, (byte) 2));
    }
}

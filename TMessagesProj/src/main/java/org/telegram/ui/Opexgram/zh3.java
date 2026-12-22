package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

public abstract class zh3 {
    wh3 mCallbackHandler;
    private boolean mMediaPlayPausePendingOnHandler;
    final Object mLock = new Object();
    final MediaSession.Callback mCallbackFwk = new xh3(this, (byte) 0);
    WeakReference<ai3> mSessionImpl = new WeakReference<>(null);

    public void handleMediaPlayPauseIfPendingOnHandler(ai3 ai3Var, Handler handler) {
        if (this.mMediaPlayPausePendingOnHandler) {
            this.mMediaPlayPausePendingOnHandler = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompat = ((bi3) ai3Var).f;
            long j = playbackStateCompat == null ? 0L : playbackStateCompat.e;
            boolean z = playbackStateCompat != null && playbackStateCompat.a == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    onPause();
                }
            } else if (z2) {
                onPlay();
            }
        }
    }

    public boolean onMediaButtonEvent(Intent intent) {
        ai3 ai3Var;
        wh3 wh3Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.mLock) {
                ai3Var = this.mSessionImpl.get();
                wh3Var = this.mCallbackHandler;
            }
            if (ai3Var != null && wh3Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                rj3 b = ai3Var.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    handleMediaPlayPauseIfPendingOnHandler(ai3Var, wh3Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    handleMediaPlayPauseIfPendingOnHandler(ai3Var, wh3Var);
                    return true;
                }
                if (!this.mMediaPlayPausePendingOnHandler) {
                    this.mMediaPlayPausePendingOnHandler = true;
                    wh3Var.sendMessageDelayed(wh3Var.obtainMessage(1, b), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                wh3Var.removeMessages(1);
                this.mMediaPlayPausePendingOnHandler = false;
                PlaybackStateCompat playbackStateCompat = ((bi3) ai3Var).f;
                if (((playbackStateCompat == null ? 0L : playbackStateCompat.e) & 32) != 0) {
                    onSkipToNext();
                }
                return true;
            }
        }
        return false;
    }

    public void setSessionImpl(ai3 ai3Var, Handler handler) {
        synchronized (this.mLock) {
            this.mSessionImpl = new WeakReference<>(ai3Var);
            wh3 wh3Var = this.mCallbackHandler;
            wh3 wh3Var2 = null;
            if (wh3Var != null) {
                wh3Var.removeCallbacksAndMessages(null);
            }
            if (ai3Var != null && handler != null) {
                wh3Var2 = new wh3(this, handler.getLooper());
            }
            this.mCallbackHandler = wh3Var2;
        }
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
    }

    public void onSetRating(RatingCompat ratingCompat, Bundle bundle) {
    }

    public void onFastForward() {
    }

    public void onPause() {
    }

    public void onPlay() {
    }

    public void onPrepare() {
    }

    public void onRewind() {
    }

    public void onSkipToNext() {
    }

    public void onSkipToPrevious() {
    }

    public void onStop() {
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    public void onSeekTo(long j) {
    }

    public void onSetCaptioningEnabled(boolean z) {
    }

    public void onSetPlaybackSpeed(float f) {
    }

    public void onSetRating(RatingCompat ratingCompat) {
    }

    public void onSetRepeatMode(int i) {
    }

    public void onSetShuffleMode(int i) {
    }

    public void onSkipToQueueItem(long j) {
    }

    public void onCustomAction(String str, Bundle bundle) {
    }

    /* renamed from: onPlayFromMediaId */
    public void lambda$onPlayFromMediaId$1(String str, Bundle bundle) {
    }

    public void onPlayFromSearch(String str, Bundle bundle) {
    }

    public void onPlayFromUri(Uri uri, Bundle bundle) {
    }

    public void onPrepareFromMediaId(String str, Bundle bundle) {
    }

    public void onPrepareFromSearch(String str, Bundle bundle) {
    }

    public void onPrepareFromUri(Uri uri, Bundle bundle) {
    }

    public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}

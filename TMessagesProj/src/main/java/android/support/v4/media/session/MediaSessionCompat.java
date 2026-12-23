package android.support.v4.media.session;
import org.telegram.ui.Opexgram.ji3;
import androidx.versionedparcelable.VersionedParcelable;
import org.telegram.ui.Opexgram.th2;
import org.telegram.ui.Opexgram.bq2;
import org.telegram.ui.Opexgram.x93;
import org.telegram.ui.Opexgram.oi3;
import org.telegram.ui.Opexgram.pr1;
import org.telegram.ui.Opexgram.zh3;
import android.app.PendingIntent;
import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import java.util.ArrayList;
import java.util.List;

public class MediaSessionCompat {
    public static final int FLAG_HANDLES_MEDIA_BUTTONS = 1;
    public static final int FLAG_HANDLES_TRANSPORT_CONTROLS = 2;

    public static abstract class Callback extends zh3 {
    }

    private final oi3 impl;

    public MediaSessionCompat(Context context, String str) {
        this.impl = new oi3(context, str, null, null);
    }

    public void setFlags(int i) {
        this.impl.a.a.setFlags(i);
    }

    public void setSessionActivity(PendingIntent pendingIntent) {
        this.impl.a.a.setSessionActivity(pendingIntent);
    }

    public void setExtras(Bundle bundle) {
        this.impl.a.a.setExtras(bundle);
    }

    public void setCallback(Callback callback) {
        this.impl.c(callback, null);
    }

    public void setCallback(Callback callback, Handler handler) {
        this.impl.c(callback, handler);
    }

    public void setActive(boolean z) {
        this.impl.b(z);
    }

    public void setPlaybackState(PlaybackStateCompat playbackStateCompat) {
        this.impl.e(playbackStateCompat);
    }

    public void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        this.impl.d(mediaMetadataCompat);
    }

    public void setQueue(List<QueueItem> list) {
        this.impl.f(list == null ? null : new ArrayList(list));
    }

    public void setQueueTitle(CharSequence charSequence) {
        this.impl.a.a.setQueueTitle(charSequence);
    }

    public void setRepeatMode(int i) {
        this.impl.g(i);
    }

    public void setShuffleMode(int i) {
        this.impl.h(i);
    }

    public void setMediaButtonReceiver(PendingIntent pendingIntent) {
        this.impl.a.a.setMediaButtonReceiver(pendingIntent);
    }

    public Token getSessionToken() {
        return this.impl.a.c;
    }

    public MediaControllerCompat getController() {
        return new MediaControllerCompat(this.impl.b);
    }

    public boolean isActive() {
        return this.impl.a.a.isActive();
    }

    public void release() {
        this.impl.a.a.release();
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new ji3((byte) 3);
        public final Parcelable b;
        public th2 c;
        public final Object a = new Object();
        public VersionedParcelable d = null;

        public Token(Parcelable parcelable, d dVar) {
            this.b = parcelable;
            this.c = dVar;
        }

        public Object getToken() {
            return this.b;
        }

        public final th2 a() {
            th2 th2Var;
            synchronized (this.a) {
                th2Var = this.c;
            }
            return th2Var;
        }

        public final void b(th2 th2Var) {
            synchronized (this.a) {
                this.c = th2Var;
            }
        }

        public final void c(VersionedParcelable token2) {
            synchronized (this.a) {
                this.d = token2;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Parcelable parcelable = ((Token) obj).b;
            Parcelable parcelable2 = this.b;
            if (parcelable2 == null) {
                return parcelable == null;
            }
            if (parcelable == null) {
                return false;
            }
            return parcelable2.equals(parcelable);
        }

        public final int hashCode() {
            Parcelable parcelable = this.b;
            if (parcelable == null) {
                return 0;
            }
            return parcelable.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.b, i);
        }
    }

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new ji3((byte) 1);
        public final MediaDescriptionCompat a;
        public final long b;
        public MediaSession.QueueItem c;

        public QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat == null) {
                bq2.j("Description cannot be null");
                throw null;
            }
            if (j == -1) {
                bq2.j("Id cannot be QueueItem.UNKNOWN_ID");
                throw null;
            }
            this.a = mediaDescriptionCompat;
            this.b = j;
            this.c = queueItem;
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j) {
            this(mediaDescriptionCompat == null ? null : new MediaSession.QueueItem(mediaDescriptionCompat.b(), j), mediaDescriptionCompat, j);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
            sb.append(this.a);
            sb.append(", Id=");
            return x93.i(this.b, " }", sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
            parcel.writeLong(this.b);
        }

        public QueueItem(Parcel parcel) {
            this.a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.b = parcel.readLong();
        }
    }

    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new e();
        public ResultReceiver a;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
        }
    }
}

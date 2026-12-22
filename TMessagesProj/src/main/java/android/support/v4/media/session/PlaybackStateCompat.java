package android.support.v4.media.session;
import org.telegram.ui.Opexgram.ji3;
import org.telegram.ui.Opexgram.kx4;
import org.telegram.ui.Opexgram.lx4;
import org.telegram.ui.Opexgram.oi3;
import org.telegram.ui.Opexgram.x93;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;
import android.os.SystemClock;

public final class PlaybackStateCompat implements Parcelable {
    public static final int STATE_NONE = 0;
    public static final int STATE_STOPPED = 1;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_PLAYING = 3;
    public static final int STATE_FAST_FORWARDING = 4;
    public static final int STATE_REWINDING = 5;
    public static final int STATE_BUFFERING = 6;
    public static final int STATE_ERROR = 7;
    public static final int STATE_CONNECTING = 8;
    public static final int STATE_SKIPPING_TO_PREVIOUS = 9;
    public static final int STATE_SKIPPING_TO_NEXT = 10;
    public static final int STATE_SKIPPING_TO_QUEUE_ITEM = 11;
    public static final long ACTION_STOP = 1L;
    public static final long ACTION_PAUSE = 2L;
    public static final long ACTION_PLAY = 4L;
    public static final long ACTION_REWIND = 8L;
    public static final long ACTION_SKIP_TO_PREVIOUS = 16L;
    public static final long ACTION_SKIP_TO_NEXT = 32L;
    public static final long ACTION_FAST_FORWARD = 64L;
    public static final long ACTION_SET_RATING = 128L;
    public static final long ACTION_SEEK_TO = 256L;
    public static final long ACTION_PLAY_PAUSE = 512L;
    public static final long ACTION_PLAY_FROM_MEDIA_ID = 1024L;
    public static final long ACTION_PLAY_FROM_SEARCH = 2048L;
    public static final long ACTION_SKIP_TO_QUEUE_ITEM = 4096L;
    public static final long ACTION_PLAY_FROM_URI = 8192L;
    public static final long ACTION_PREPARE = 16384L;
    public static final long ACTION_PREPARE_FROM_MEDIA_ID = 32768L;
    public static final long ACTION_PREPARE_FROM_SEARCH = 65536L;
    public static final long ACTION_PREPARE_FROM_URI = 131072L;
    public static final long ACTION_SET_REPEAT_MODE = 262144L;
    public static final long ACTION_SET_SHUFFLE_MODE = 524288L;
    public static final long ACTION_SET_CAPTIONING_ENABLED = 1048576L;
    public static final long ACTION_SET_PLAYBACK_SPEED = 2097152L;
    public static final int REPEAT_MODE_NONE = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_GROUP = 3;
    public static final int SHUFFLE_MODE_NONE = 0;
    public static final int SHUFFLE_MODE_ALL = 1;
    public static final int SHUFFLE_MODE_GROUP = 2;
    public static final long PLAYBACK_POSITION_UNKNOWN = -1L;

    public static final class Builder {
        private int a;
        private long b;
        private long c;
        private float d;
        private long e;
        private int f;
        private CharSequence h;
        private long l;
        private final ArrayList n = new ArrayList();
        private long p = -1L;
        private Bundle r;

        public Builder() {
        }

        public Builder setState(int i, long j, float f) {
            return setState(i, j, f, SystemClock.elapsedRealtime());
        }

        public Builder setState(int i, long j, float f, long j2) {
            this.a = i;
            this.b = j;
            this.d = f;
            this.l = j2;
            return this;
        }

        public Builder setBufferedPosition(long j) {
            this.c = j;
            return this;
        }

        public Builder setActions(long j) {
            this.e = j;
            return this;
        }

        public Builder addCustomAction(CustomAction customAction) {
            if (customAction == null) {
                throw new IllegalArgumentException("You may not add a null CustomAction to PlaybackStateCompat");
            }
            this.n.add(customAction);
            return this;
        }

        public Builder addCustomAction(String str, String str2, int i) {
            return addCustomAction(new CustomAction(str, str2, i, null));
        }

        public Builder setErrorMessage(int i, CharSequence charSequence) {
            this.f = i;
            this.h = charSequence;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.r = bundle;
            return this;
        }

        public Builder setActiveQueueItemId(long j) {
            this.p = j;
            return this;
        }

        public PlaybackStateCompat build() {
            return new PlaybackStateCompat(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r);
        }
    }
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new ji3((byte) 10);
    public final int a;
    public final long b;
    public final long c;
    public final float d;
    public final long e;
    public final int f;
    public final CharSequence h;
    public final long l;
    public final ArrayList n;
    public final long p;
    public final Bundle r;
    public PlaybackState s;

    public PlaybackStateCompat(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readLong();
        this.d = parcel.readFloat();
        this.l = parcel.readLong();
        this.c = parcel.readLong();
        this.e = parcel.readLong();
        this.h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.n = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.p = parcel.readLong();
        this.r = parcel.readBundle(oi3.class.getClassLoader());
        this.f = parcel.readInt();
    }

    public static PlaybackStateCompat a(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> j = kx4.j(playbackState);
        if (j != null) {
            ArrayList arrayList2 = new ArrayList(j.size());
            for (PlaybackState.CustomAction customAction2 : j) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle l = kx4.l(customAction3);
                    oi3.a(l);
                    customAction = new CustomAction(kx4.f(customAction3), kx4.o(customAction3), kx4.m(customAction3), l);
                    customAction.e = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle a = lx4.a(playbackState);
        oi3.a(a);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(kx4.r(playbackState), kx4.q(playbackState), kx4.i(playbackState), kx4.p(playbackState), kx4.g(playbackState), 0, kx4.k(playbackState), kx4.n(playbackState), arrayList, kx4.h(playbackState), a);
        playbackStateCompat.s = playbackState;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", buffered position=");
        sb.append(this.c);
        sb.append(", speed=");
        sb.append(this.d);
        sb.append(", updated=");
        sb.append(this.l);
        sb.append(", actions=");
        sb.append(this.e);
        sb.append(", error code=");
        sb.append(this.f);
        sb.append(", error message=");
        sb.append(this.h);
        sb.append(", custom actions=");
        sb.append(this.n);
        sb.append(", active item id=");
        return x93.i(this.p, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeLong(this.b);
        parcel.writeFloat(this.d);
        parcel.writeLong(this.l);
        parcel.writeLong(this.c);
        parcel.writeLong(this.e);
        TextUtils.writeToParcel(this.h, parcel, i);
        parcel.writeTypedList(this.n);
        parcel.writeLong(this.p);
        parcel.writeBundle(this.r);
        parcel.writeInt(this.f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new g();
        public final String a;
        public final CharSequence b;
        public final int c;
        public final Bundle d;
        public PlaybackState.CustomAction e;

        public CustomAction(Parcel parcel) {
            this.a = parcel.readString();
            this.b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.c = parcel.readInt();
            this.d = parcel.readBundle(oi3.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.b) + ", mIcon=" + this.c + ", mExtras=" + this.d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            TextUtils.writeToParcel(this.b, parcel, i);
            parcel.writeInt(this.c);
            parcel.writeBundle(this.d);
        }

        public CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.a = str;
            this.b = charSequence;
            this.c = i;
            this.d = bundle;
        }

        public static final class Builder {
            private final String a;
            private final CharSequence b;
            private final int c;
            private Bundle d;

            public Builder(String str, CharSequence charSequence, int i) {
                if (str == null) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction.");
                }
                if (charSequence == null) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction.");
                }
                if (i == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction.");
                }
                this.a = str;
                this.b = charSequence;
                this.c = i;
            }

            public Builder setExtras(Bundle bundle) {
                this.d = bundle;
                return this;
            }

            public CustomAction build() {
                return new CustomAction(this.a, this.b, this.c, this.d);
            }
        }
    }

    public PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = f;
        this.e = j3;
        this.f = i2;
        this.h = charSequence;
        this.l = j4;
        this.n = new ArrayList(arrayList);
        this.p = j5;
        this.r = bundle;
    }

    public int getState() {
        return this.a;
    }

    public long getPosition() {
        return this.b;
    }

    public long getBufferedPosition() {
        return this.c;
    }

    public float getPlaybackSpeed() {
        return this.d;
    }

    public long getActions() {
        return this.e;
    }

    public ArrayList getCustomActions() {
        return this.n;
    }

    public CharSequence getErrorMessage() {
        return this.h;
    }

    public long getLastPositionUpdateTime() {
        return this.l;
    }

    public long getActiveQueueItemId() {
        return this.p;
    }

    public Bundle getExtras() {
        return this.r;
    }
}

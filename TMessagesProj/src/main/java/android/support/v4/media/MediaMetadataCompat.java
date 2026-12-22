package android.support.v4.media;
import org.telegram.ui.Opexgram.d50;
import org.telegram.ui.Opexgram.oi3;
import org.telegram.ui.Opexgram.qi;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final String METADATA_KEY_ALBUM = "android.media.metadata.ALBUM";
    public static final String METADATA_KEY_ALBUM_ART = "android.media.metadata.ALBUM_ART";
    public static final String METADATA_KEY_ALBUM_ARTIST = "android.media.metadata.ALBUM_ARTIST";
    public static final String METADATA_KEY_ART = "android.media.metadata.ART";
    public static final String METADATA_KEY_ARTIST = "android.media.metadata.ARTIST";
    public static final String METADATA_KEY_AUTHOR = "android.media.metadata.AUTHOR";
    public static final String METADATA_KEY_COMPILATION = "android.media.metadata.COMPILATION";
    public static final String METADATA_KEY_COMPOSER = "android.media.metadata.COMPOSER";
    public static final String METADATA_KEY_DATE = "android.media.metadata.DATE";
    public static final String METADATA_KEY_DISC_NUMBER = "android.media.metadata.DISC_NUMBER";
    public static final String METADATA_KEY_DISPLAY_DESCRIPTION = "android.media.metadata.DISPLAY_DESCRIPTION";
    public static final String METADATA_KEY_DISPLAY_ICON = "android.media.metadata.DISPLAY_ICON";
    public static final String METADATA_KEY_DISPLAY_ICON_URI = "android.media.metadata.DISPLAY_ICON_URI";
    public static final String METADATA_KEY_DISPLAY_SUBTITLE = "android.media.metadata.DISPLAY_SUBTITLE";
    public static final String METADATA_KEY_DISPLAY_TITLE = "android.media.metadata.DISPLAY_TITLE";
    public static final String METADATA_KEY_DURATION = "android.media.metadata.DURATION";
    public static final String METADATA_KEY_GENRE = "android.media.metadata.GENRE";
    public static final String METADATA_KEY_MEDIA_ID = "android.media.metadata.MEDIA_ID";
    public static final String METADATA_KEY_MEDIA_URI = "android.media.metadata.MEDIA_URI";
    public static final String METADATA_KEY_NUM_TRACKS = "android.media.metadata.NUM_TRACKS";
    public static final String METADATA_KEY_RATING = "android.media.metadata.RATING";
    public static final String METADATA_KEY_TITLE = "android.media.metadata.TITLE";
    public static final String METADATA_KEY_TRACK_NUMBER = "android.media.metadata.TRACK_NUMBER";
    public static final String METADATA_KEY_WRITER = "android.media.metadata.WRITER";
    public static final String METADATA_KEY_YEAR = "android.media.metadata.YEAR";

    public static final class Builder {
        private final Bundle a = new Bundle();

        public Builder() {
        }

        public Builder putString(String str, String str2) {
            this.a.putString(str, str2);
            return this;
        }

        public Builder putText(String str, CharSequence charSequence) {
            this.a.putCharSequence(str, charSequence);
            return this;
        }

        public Builder putLong(String str, long j) {
            this.a.putLong(str, j);
            return this;
        }

        public Builder putBitmap(String str, Bitmap bitmap) {
            this.a.putParcelable(str, bitmap);
            return this;
        }

        public MediaMetadataCompat build() {
            return new MediaMetadataCompat(this.a);
        }
    }
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public static final qi d;
    public static final String[] e;
    public static final String[] f;
    public static final String[] h;
    public final Bundle a;
    public MediaMetadata b;
    public MediaDescriptionCompat c;

    static {
        qi qiVar = new qi(0);
        d = qiVar;
        qiVar.put("android.media.metadata.TITLE", 1);
        qiVar.put("android.media.metadata.ARTIST", 1);
        qiVar.put("android.media.metadata.DURATION", 0);
        qiVar.put("android.media.metadata.ALBUM", 1);
        qiVar.put("android.media.metadata.AUTHOR", 1);
        qiVar.put("android.media.metadata.WRITER", 1);
        qiVar.put("android.media.metadata.COMPOSER", 1);
        qiVar.put("android.media.metadata.COMPILATION", 1);
        qiVar.put("android.media.metadata.DATE", 1);
        qiVar.put("android.media.metadata.YEAR", 0);
        qiVar.put("android.media.metadata.GENRE", 1);
        qiVar.put("android.media.metadata.TRACK_NUMBER", 0);
        qiVar.put("android.media.metadata.NUM_TRACKS", 0);
        qiVar.put("android.media.metadata.DISC_NUMBER", 0);
        qiVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        qiVar.put("android.media.metadata.ART", 2);
        qiVar.put("android.media.metadata.ART_URI", 1);
        qiVar.put("android.media.metadata.ALBUM_ART", 2);
        qiVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        qiVar.put("android.media.metadata.USER_RATING", 3);
        qiVar.put("android.media.metadata.RATING", 3);
        qiVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        qiVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        qiVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        qiVar.put("android.media.metadata.DISPLAY_ICON", 2);
        qiVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        qiVar.put("android.media.metadata.MEDIA_ID", 1);
        qiVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        qiVar.put("android.media.metadata.MEDIA_URI", 1);
        qiVar.put("android.media.metadata.ADVERTISEMENT", 0);
        qiVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        e = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        h = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new d50((byte) 29);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.a = parcel.readBundle(oi3.class.getClassLoader());
    }

    public final MediaDescriptionCompat a() {
        Bitmap bitmap;
        Uri uri;
        String str;
        Uri uri2;
        MediaDescriptionCompat mediaDescriptionCompat = this.c;
        if (mediaDescriptionCompat != null) {
            return mediaDescriptionCompat;
        }
        Bundle bundle = this.a;
        CharSequence charSequence = bundle.getCharSequence("android.media.metadata.MEDIA_ID");
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        CharSequence[] charSequenceArr = new CharSequence[3];
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(charSequence3)) {
            int i = 0;
            int i2 = 0;
            while (i < 3) {
                String[] strArr = e;
                if (i2 >= strArr.length) {
                    break;
                }
                int i3 = i2 + 1;
                CharSequence charSequence4 = bundle.getCharSequence(strArr[i2]);
                if (!TextUtils.isEmpty(charSequence4)) {
                    charSequenceArr[i] = charSequence4;
                    i++;
                }
                i2 = i3;
            }
        } else {
            charSequenceArr[0] = charSequence3;
            charSequenceArr[1] = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceArr[2] = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        }
        int i4 = 0;
        while (true) {
            String[] strArr2 = f;
            if (i4 >= strArr2.length) {
                bitmap = null;
                break;
            }
            try {
                bitmap = (Bitmap) bundle.getParcelable(strArr2[i4]);
            } catch (Exception e2) {
                Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e2);
                bitmap = null;
            }
            if (bitmap != null) {
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            String[] strArr3 = h;
            if (i5 >= strArr3.length) {
                uri = null;
                break;
            }
            CharSequence charSequence5 = bundle.getCharSequence(strArr3[i5]);
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : null;
            if (!TextUtils.isEmpty(charSequence6)) {
                uri = Uri.parse(charSequence6);
                break;
            }
            i5++;
        }
        CharSequence charSequence7 = bundle.getCharSequence("android.media.metadata.MEDIA_URI");
        String charSequence8 = charSequence7 != null ? charSequence7.toString() : null;
        Uri parse = !TextUtils.isEmpty(charSequence8) ? Uri.parse(charSequence8) : null;
        CharSequence charSequence9 = charSequenceArr[0];
        CharSequence charSequence10 = charSequenceArr[1];
        CharSequence charSequence11 = charSequenceArr[2];
        Bundle bundle2 = new Bundle();
        if (bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            str = charSequence2;
            uri2 = uri;
            bundle2.putLong("android.media.extra.BT_FOLDER_TYPE", bundle.getLong("android.media.metadata.BT_FOLDER_TYPE", 0L));
        } else {
            str = charSequence2;
            uri2 = uri;
        }
        if (bundle.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle2.putLong("android.media.extra.DOWNLOAD_STATUS", bundle.getLong("android.media.metadata.DOWNLOAD_STATUS", 0L));
        }
        MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(str, charSequence9, charSequence10, charSequence11, bitmap, uri2, !bundle2.isEmpty() ? bundle2 : null, parse);
        this.c = mediaDescriptionCompat2;
        return mediaDescriptionCompat2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.a = bundle2;
        oi3.a(bundle2);
    }
}

package android.support.v4.media;
import org.telegram.ui.Opexgram.d50;
import org.telegram.ui.Opexgram.fd3;
import org.telegram.ui.Opexgram.gd3;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final class Builder {
        private String a;
        private CharSequence b;
        private CharSequence c;
        private CharSequence d;
        private Bitmap e;
        private Uri f;
        private Bundle h;
        private Uri l;

        public Builder setMediaId(String str) {
            this.a = str;
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.b = charSequence;
            return this;
        }

        public Builder setSubtitle(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public Builder setDescription(CharSequence charSequence) {
            this.d = charSequence;
            return this;
        }

        public Builder setIconBitmap(Bitmap bitmap) {
            this.e = bitmap;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.f = uri;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.h = bundle;
            return this;
        }

        public Builder setMediaUri(Uri uri) {
            this.l = uri;
            return this;
        }

        public MediaDescriptionCompat build() {
            return new MediaDescriptionCompat(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l);
        }
    }
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new d50((byte) 27);
    public final String a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final Bitmap e;
    public final Uri f;
    public final Bundle h;
    public final Uri l;
    public MediaDescription n;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.a = str;
        this.b = charSequence;
        this.c = charSequence2;
        this.d = charSequence3;
        this.e = bitmap;
        this.f = uri;
        this.h = bundle;
        this.l = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaDescriptionCompat a(java.lang.Object r13) {
        /*
            r0 = 0
            if (r13 == 0) goto L5b
            android.media.MediaDescription r13 = (android.media.MediaDescription) r13
            java.lang.String r2 = org.telegram.ui.Opexgram.fd3.g(r13)
            java.lang.CharSequence r3 = org.telegram.ui.Opexgram.fd3.i(r13)
            java.lang.CharSequence r4 = org.telegram.ui.Opexgram.fd3.h(r13)
            java.lang.CharSequence r5 = org.telegram.ui.Opexgram.fd3.c(r13)
            android.graphics.Bitmap r6 = org.telegram.ui.Opexgram.fd3.e(r13)
            android.net.Uri r7 = org.telegram.ui.Opexgram.fd3.f(r13)
            android.os.Bundle r1 = org.telegram.ui.Opexgram.fd3.d(r13)
            if (r1 == 0) goto L27
            android.os.Bundle r1 = org.telegram.ui.Opexgram.oi3.i(r1)
        L27:
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            if (r1 == 0) goto L32
            android.os.Parcelable r9 = r1.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            goto L33
        L32:
            r9 = r0
        L33:
            if (r9 == 0) goto L4c
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r1.containsKey(r10)
            if (r11 == 0) goto L46
            int r11 = r1.size()
            r12 = 2
            if (r11 != r12) goto L46
            r8 = r0
            goto L4d
        L46:
            r1.remove(r8)
            r1.remove(r10)
        L4c:
            r8 = r1
        L4d:
            if (r9 != 0) goto L53
            android.net.Uri r9 = org.telegram.ui.Opexgram.gd3.a(r13)
        L53:
            android.support.v4.media.MediaDescriptionCompat r1 = new android.support.v4.media.MediaDescriptionCompat
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.n = r13
            return r1
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.a(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    public final MediaDescription b() {
        MediaDescription mediaDescription = this.n;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder b = fd3.b();
        fd3.n(b, this.a);
        fd3.p(b, this.b);
        fd3.o(b, this.c);
        fd3.j(b, this.d);
        fd3.l(b, this.e);
        fd3.m(b, this.f);
        fd3.k(b, this.h);
        gd3.b(b, this.l);
        MediaDescription a = fd3.a(b);
        this.n = a;
        return a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.b) + ", " + ((Object) this.c) + ", " + ((Object) this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        b().writeToParcel(parcel, i);
    }
}

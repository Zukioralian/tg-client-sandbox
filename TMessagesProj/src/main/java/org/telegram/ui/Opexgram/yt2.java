package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

public abstract class yt2 {
    public static final /* synthetic */ int a = 0;

    static {
        ek2.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                bq2.j(rq5.o(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static ie3 b(he3 he3Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        w72 w72Var = new w72((byte) 20);
        w72Var.X("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = he3Var.a;
        Bundle bundle = he3Var.K;
        Integer num = he3Var.q;
        Uri uri2 = he3Var.n;
        if (charSequence != null) {
            w72Var.Y(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = he3Var.e;
        if (charSequence2 != null) {
            w72Var.Y(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = he3Var.f;
        if (charSequence3 != null) {
            w72Var.Y(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = he3Var.g;
        if (charSequence4 != null) {
            w72Var.Y(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = he3Var.b;
        if (charSequence5 != null) {
            w72Var.Y(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = he3Var.c;
        if (charSequence6 != null) {
            w72Var.Y(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = he3Var.d;
        if (charSequence7 != null) {
            w72Var.Y(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (he3Var.u != null) {
            w72Var.V(he3Var.u.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = he3Var.A;
        if (charSequence8 != null) {
            w72Var.Y(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = he3Var.B;
        if (charSequence9 != null) {
            w72Var.Y(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            w72Var.X("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            w72Var.X("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            w72Var.X("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            w72Var.X("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            w72Var.U("android.media.metadata.DISPLAY_ICON", bitmap);
            w72Var.U("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            w72Var.V(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = he3Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        w72Var.V(j, "android.media.metadata.DURATION");
        h85 d = d(he3Var.i);
        if (d != null) {
            w72Var.W("android.media.metadata.USER_RATING", d);
        }
        h85 d2 = d(he3Var.j);
        if (d2 != null) {
            w72Var.W("android.media.metadata.RATING", d2);
        }
        if (he3Var.J != null) {
            w72Var.V(he3Var.J.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    w72Var.Y((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    w72Var.V(((Number) obj).longValue(), str2);
                }
            }
        }
        return new ie3((Bundle) w72Var.b);
    }

    public static f85 c(h85 h85Var) {
        if (h85Var == null) {
            return null;
        }
        float f = h85Var.b;
        int i = h85Var.a;
        switch (i) {
            case 1:
                if (h85Var.b()) {
                    return new pe2(i == 1 && f == 1.0f);
                }
                return new pe2();
            case 2:
                if (h85Var.b()) {
                    return new yf6(i == 2 && f == 1.0f);
                }
                return new yf6();
            case 3:
                return h85Var.b() ? new z06(3, h85Var.a()) : new z06(3);
            case 4:
                return h85Var.b() ? new z06(4, h85Var.a()) : new z06(4);
            case 5:
                return h85Var.b() ? new z06(5, h85Var.a()) : new z06(5);
            case 6:
                if (!h85Var.b()) {
                    return new su4();
                }
                if (i != 6 || !h85Var.b()) {
                    f = -1.0f;
                }
                return new su4(f);
            default:
                return null;
        }
    }

    public static h85 d(f85 f85Var) {
        if (f85Var != null) {
            int e = e(f85Var);
            if (!f85Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new h85(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new h85(1, ((pe2) f85Var).c ? 1.0f : 0.0f);
                case 2:
                    return new h85(2, ((yf6) f85Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return h85.d(((z06) f85Var).c, e);
                case 6:
                    return h85.c(((su4) f85Var).b);
            }
        }
        return null;
    }

    public static int e(f85 f85Var) {
        if (f85Var instanceof pe2) {
            return 1;
        }
        if (f85Var instanceof yf6) {
            return 2;
        }
        if (!(f85Var instanceof z06)) {
            return f85Var instanceof su4 ? 6 : 0;
        }
        int i = ((z06) f85Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}

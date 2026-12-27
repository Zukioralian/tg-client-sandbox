package org.telegram.ui.Opexgram;
import android.support.v4.media.MediaBrowserCompat;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.view.View;
import android.support.v4.media.MediaBrowserCompat.MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import java.util.Objects;
import java.util.ArrayList;

public final class d50 implements Parcelable.Creator {
    public static final d50 b = new d50((byte) 1);
    public final /* synthetic */ byte a;

    public /* synthetic */ d50(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        wx0 wx0Var = null;
        boolean bool1 = false;
        Bundle bundle2 = null;
        Uri uri = null;
        Bundle bundle3 = null;
        ArrayList arrayList = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        String str = null;
        PendingIntent pendingIntent = null;
        switch (this.a) {
            case 0:
                Bundle readBundle = parcel.readBundle(d50.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new e50(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return df.d;
                }
                int z = b09.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        wx0Var = (wx0) b09.g(parcel, readInt, wx0.CREATOR);
                    } else if (c != 2) {
                        b09.y(parcel, readInt);
                    } else {
                        bool1 = b09.n(parcel, readInt);
                    }
                }
                b09.m(parcel, z);
                return new df(wx0Var, bool1);
            case 2:
                return new d6(parcel);
            case 3:
                zg zgVar = new zg((Parcelable) View.BaseSavedState.CREATOR.createFromParcel(parcel));
                zgVar.a = parcel.readByte() != 0;
                return zgVar;
            case 4:
                return new ys(parcel);
            case 5:
                return new zs(parcel);
            case 6:
                boolean bool6 = false;
                int z2 = b09.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b09.y(parcel, readInt2);
                    } else {
                        bool6 = b09.n(parcel, readInt2);
                    }
                }
                b09.m(parcel, z2);
                return new vt0(bool6);
            case 7:
                int z3 = b09.z(parcel);
                while (parcel.dataPosition() < z3) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z3);
                return new yt0();
            case 8:
                boolean bool8 = false;
                int z4 = b09.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        b09.y(parcel, readInt3);
                    } else {
                        bool8 = b09.n(parcel, readInt3);
                    }
                }
                b09.m(parcel, z4);
                return new zt0(bool8);
            case 9:
                boolean bool9 = false;
                int z5 = b09.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        b09.y(parcel, readInt4);
                    } else {
                        bool9 = b09.n(parcel, readInt4);
                    }
                }
                b09.m(parcel, z5);
                return new bu0(bool9);
            case 10:
                int z6 = b09.z(parcel);
                a41 a41Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) b09.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        b09.y(parcel, readInt5);
                    } else {
                        a41Var = (a41) b09.g(parcel, readInt5, a41.CREATOR);
                    }
                }
                b09.m(parcel, z6);
                return new v31(pendingIntent, a41Var);
            case 11:
                int z7 = b09.z(parcel);
                String str2 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                String str3 = null;
                String str4 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z7) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str2 = b09.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = b09.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = b09.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = b09.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = b09.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) b09.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt6);
                            break;
                    }
                }
                b09.m(parcel, z7);
                return new y31(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = b09.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = b09.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        b09.y(parcel, readInt7);
                    } else {
                        bundle8 = b09.a(parcel, readInt7);
                    }
                }
                b09.m(parcel, z8);
                return new a41(str, bundle8);
            case 13:
                int z9 = b09.z(parcel);
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                String str8 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str5 = b09.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = b09.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = b09.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = b09.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = b09.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = b09.h(parcel, readInt8);
                            break;
                        default:
                            b09.y(parcel, readInt8);
                            break;
                    }
                }
                b09.m(parcel, z9);
                return new c51(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = b09.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        b09.y(parcel, readInt9);
                    } else {
                        bundle5 = b09.a(parcel, readInt9);
                    }
                }
                b09.m(parcel, z10);
                return new z51(bundle5);
            case 15:
                return new bl1(parcel);
            case 16:
                return new al1(parcel);
            case 17:
                int z11 = b09.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        b09.y(parcel, readInt10);
                    } else {
                        bundle4 = b09.a(parcel, readInt10);
                    }
                }
                b09.m(parcel, z11);
                return new ms1(bundle4);
            case 18:
                i22 i22Var = new i22();
                i22Var.a = parcel.readString();
                i22Var.b = parcel.readInt();
                return i22Var;
            case 19:
                n22 n22Var = new n22();
                n22Var.e = null;
                n22Var.f = new ArrayList();
                n22Var.h = new ArrayList();
                n22Var.a = parcel.createStringArrayList();
                n22Var.b = parcel.createStringArrayList();
                n22Var.c = (ys[]) parcel.createTypedArray(ys.CREATOR);
                n22Var.d = parcel.readInt();
                n22Var.e = parcel.readString();
                n22Var.f = parcel.createStringArrayList();
                n22Var.h = parcel.createTypedArrayList(zs.CREATOR);
                n22Var.l = parcel.createTypedArrayList(i22.CREATOR);
                return n22Var;
            case 20:
                return new s22(parcel);
            case 21:
                int z12 = b09.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = b09.l(parcel, readInt11, c51.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = b09.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = b09.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        b09.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) b09.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                b09.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = b09.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        b09.y(parcel, readInt12);
                    } else {
                        bundle3 = b09.a(parcel, readInt12);
                    }
                }
                b09.m(parcel, z13);
                return new fk2(bundle3);
            case 23:
                return new xl2(parcel);
            case 24:
                iv2 iv2Var = new iv2();
                iv2Var.a = parcel.readInt();
                iv2Var.b = parcel.readInt();
                iv2Var.c = parcel.readInt() == 1;
                return iv2Var;
            case 25:
                return new MediaBrowserCompat.MediaItem(parcel);
            case 26:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle o = et6.o(mediaDescription.getExtras());
                if (o != null) {
                    try {
                        Bundle bundle12 = new Bundle(o);
                        Uri uri2 = (Uri) bundle12.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri2 != null) {
                            if (!bundle12.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle12.size() != 2) {
                                bundle12.remove("android.support.v4.media.description.MEDIA_URI");
                                bundle12.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            bundle = bundle2;
                            uri = uri2;
                        }
                        bundle2 = bundle12;
                        bundle = bundle2;
                        uri = uri2;
                    } catch (RuntimeException e) {
                        ak7.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                hd3 hd3Var = new hd3(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                hd3Var.p = mediaDescription;
                return hd3Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new ie3(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e50[i];
            case 1:
                return new df[i];
            case 2:
                return new d6[i];
            case 3:
                return new zg[i];
            case 4:
                return new ys[i];
            case 5:
                return new zs[i];
            case 6:
                return new vt0[i];
            case 7:
                return new yt0[i];
            case 8:
                return new zt0[i];
            case 9:
                return new bu0[i];
            case 10:
                return new v31[i];
            case 11:
                return new y31[i];
            case 12:
                return new a41[i];
            case 13:
                return new c51[i];
            case 14:
                return new z51[i];
            case 15:
                return new bl1[i];
            case 16:
                return new al1[i];
            case 17:
                return new ms1[i];
            case 18:
                return new i22[i];
            case 19:
                return new n22[i];
            case 20:
                return new s22[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new fk2[i];
            case 23:
                return new xl2[i];
            case 24:
                return new iv2[i];
            case 25:
                return new MediaBrowserCompat.MediaItem[i];
            case 26:
                return new hd3[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new ie3[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}

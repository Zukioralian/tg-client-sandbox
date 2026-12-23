package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Map;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.PhotoAlbumPickerActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PostSuggestionsEditActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.RtcLivePlayer;
import org.telegram.utils.gallery.GallerySnapshot;
import org.telegram.utils.gallery.GalleryStore;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;

public final /* synthetic */ class eu4 implements NativeLifecycleLock.NativePointerRunnable, AlertDialog.OnButtonClickListener, GalleryStore.Handler, Utilities.Callback2Return, GenericProvider, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, at1, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ eu4(byte b) {
        this.a = b;
    }

    public static android.media.metrics.LogSessionId e() {
        return android.media.metrics.LogSessionId.LOG_SESSION_ID_NONE;
    }

    public static /* synthetic */ void f() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new vx0(str + obj + obj2);
    }

    public final xs1[] b(Uri uri, Map map) {
        return RtmpStreamPlayer.b();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        switch (this.a) {
            case 27:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 28:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            default:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
        }
    }

    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 1:
                alertDialog.dismiss();
                break;
            case 2:
                alertDialog.dismiss();
                break;
            case 3:
            case 5:
            case 6:
            default:
                QuickRepliesActivity.p(alertDialog, i);
                break;
            case 4:
                PhotoViewer.I0(alertDialog, i);
                break;
            case 7:
                ProfileActivity.A2(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.utils.gallery.GalleryStore.Handler
    public final void onGalleryUpdate(Object obj, GallerySnapshot gallerySnapshot, int[] iArr) {
        PhotoAlbumPickerActivity.i((PhotoAlbumPickerActivity) obj, gallerySnapshot, iArr);
    }

    public final Object provide(Object obj) {
        Integer lambda$new$23;
        lambda$new$23 = ResaleGiftsFragment.SelectGiftSheet.lambda$new$23((Integer) obj);
        return lambda$new$23;
    }

    public final Object run(Object obj, Object obj2) {
        return PostSuggestionsEditActivity.i((Integer) obj, (Integer) obj2);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        RtcLivePlayer.q(iArr, fArr, zArr);
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.BlendMode;
import android.os.Bundle;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import org.telegram.messenger.GalleryPhotoPool;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.Stories.recorder.GalleryListView;
import org.telegram.utils.gallery.GallerySnapshot;
import org.telegram.utils.gallery.GalleryStore;

public final /* synthetic */ class h12 implements GalleryPhotoPool.Keep, GalleryStore.Handler, GenericProvider, u72, Continuation, NumberPicker.Formatter, ji2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ h12(ag agVar) {
        this.a = (byte) 11;
    }

    public static /* bridge */ /* synthetic */ BlendMode c(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void d() {
        throw new AssertionError();
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // ji2
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 16:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    public final String format(int i) {
        switch (this.a) {
            case 13:
                return GroupCallActivity.A0(i);
            default:
                return GroupCallActivity.l1(i);
        }
    }

    public final int getColor(int i) {
        return Theme.getColor(i);
    }

    @Override // org.telegram.messenger.GalleryPhotoPool.Keep
    public final boolean keep(MediaController.PhotoEntry photoEntry) {
        switch (this.a) {
            case 5:
                return GalleryListView.j(photoEntry);
            default:
                return GalleryListView.g(photoEntry);
        }
    }

    public final void onGalleryUpdate(Object obj, GallerySnapshot gallerySnapshot, int[] iArr) {
        GalleryListView.e((GalleryListView) obj, gallerySnapshot, iArr);
    }

    @Override // org.telegram.messenger.GenericProvider
    public final Object provide(Object obj) {
        switch (this.a) {
            case 8:
                return GalleryListView.h((Integer) obj);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return IntroActivity.EGLThread.b((Void) obj);
            default:
                return IntroActivity.EGLThread.d((Void) obj);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            cn1.f("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            cn1.f("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            cn1.f(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        cn1.f("SERVICE_NOT_AVAILABLE");
        return null;
    }
}

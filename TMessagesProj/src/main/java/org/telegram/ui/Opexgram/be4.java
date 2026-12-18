package org.telegram.ui.Opexgram;

import android.graphics.BlendMode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.OutlineTextContainerView;
import org.telegram.ui.Components.Paint.PaintTypeface;
import org.telegram.ui.Components.PaintingOverlay;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.PasscodeViewDialog;
import org.telegram.ui.Components.SimpleFloatPropertyCompat;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.PasscodeActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class be4 implements Vector.TLDeserializer, b54, SimpleFloatPropertyCompat.Getter, SimpleFloatPropertyCompat.Setter, PaintTypeface.LazyTypeface.LazyTypefaceLoader, ImageReceiver.ImageReceiverDelegate, NumberPicker.Formatter, BlurredBackgroundProviderBuilder.ColorProvider, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ be4(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode a() {
        return BlendMode.SOFT_LIGHT;
    }

    public static /* bridge */ /* synthetic */ Font b(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ void c() {
        throw new ClassCastException();
    }

    @Override
    public Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.Message.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.ReactionCount.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        PaintingOverlay.a(imageReceiver, z, z2, z3);
    }

    @Override
    public void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override
    public void dispose(long j) {
        switch (this.a) {
            case 27:
                PeerConnection.y(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public String format(int i) {
        return PasscodeActivity.l(i);
    }

    @Override
    public float get(Object obj) {
        OutlineTextContainerView outlineTextContainerView = (OutlineTextContainerView) obj;
        switch (this.a) {
            case 8:
                return OutlineTextContainerView.a(outlineTextContainerView);
            case 9:
            default:
                return OutlineTextContainerView.e(outlineTextContainerView);
            case 10:
                return OutlineTextContainerView.f(outlineTextContainerView);
        }
    }

    @Override
    public int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return PasscodeView.c(resourcesProvider, z);
    }

    @Override
    public Typeface load() {
        switch (this.a) {
            case 15:
                return PaintTypeface.e();
            case 16:
                return PaintTypeface.h();
            case 17:
                return PaintTypeface.b();
            case 18:
                return PaintTypeface.d();
            case 19:
                return PaintTypeface.c();
            default:
                return PaintTypeface.a();
        }
    }

    @Override
    public void onAnimationReady(ImageReceiver imageReceiver) {
    }

    @Override
    public l77 onApplyWindowInsets(View view, l77 l77Var) {
        switch (this.a) {
            case 3:
                return l77.b;
            default:
                return PasscodeViewDialog.a(view, l77Var);
        }
    }

    @Override
    public void set(Object obj, float f) {
        OutlineTextContainerView outlineTextContainerView = (OutlineTextContainerView) obj;
        switch (this.a) {
            case 9:
                OutlineTextContainerView.b(outlineTextContainerView, f);
                return;
            case 10:
            default:
                OutlineTextContainerView.d(outlineTextContainerView, f);
                return;
            case 11:
                OutlineTextContainerView.c(outlineTextContainerView, f);
                return;
        }
    }
}

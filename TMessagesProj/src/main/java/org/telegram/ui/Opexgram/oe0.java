package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.RadialGradient;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.text.style.LineHeightSpan;
import android.view.View;
import android.view.WindowInsets;
import java.io.File;
import java.nio.ByteBuffer;
import org.telegram.ui.Components.blur3.Blur3HashImpl;

public abstract /* synthetic */ class oe0 {
    public static void a(Blur3HashImpl blur3HashImpl, View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            blur3HashImpl.add(view.getUniqueDrawingId());
        } else {
            blur3HashImpl.unsupported();
        }
    }

    public static /* synthetic */ RadialGradient b(float f, float f2, float f3, long[] jArr, float[] fArr) {
        return new RadialGradient(f, f2, f3, jArr, fArr, Shader.TileMode.CLAMP);
    }

    public static /* synthetic */ RenderNode c() {
        return new RenderNode("WebViewSwipeContainer");
    }

    public static /* synthetic */ RenderNode d(String str) {
        return new RenderNode(str);
    }

    public static /* synthetic */ Font.Builder e(File file) {
        return new Font.Builder(file);
    }

    public static /* synthetic */ Font.Builder f(ByteBuffer byteBuffer) {
        return new Font.Builder(byteBuffer);
    }

    public static /* synthetic */ FontFamily.Builder g(Font font) {
        return new FontFamily.Builder(font);
    }

    public static /* synthetic */ MediaSession h(Context context, String str) {
        return new MediaSession(context, str, null);
    }

    public static /* synthetic */ MediaSession i(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    public static /* synthetic */ LineHeightSpan.Standard j(int i) {
        return new LineHeightSpan.Standard(i);
    }

    public static /* synthetic */ WindowInsets.Builder k() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder l(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ RenderNode n() {
        return new RenderNode(null);
    }

    public static /* synthetic */ RenderNode o(String str) {
        return new RenderNode(str);
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ RenderNode q() {
        return new RenderNode("debug");
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ RenderNode s() {
        return new RenderNode("glass-fade-overlay-only");
    }

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ RenderNode u() {
        return new RenderNode("glass-fade-content");
    }

    public static /* synthetic */ void v() {
    }

    public static /* synthetic */ RenderNode w() {
        return new RenderNode("photo viewer");
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.FlagSecureReason;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheetTabsOverlay;
import org.telegram.ui.BotProfileWidgetActivity;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.CacheChatsExceptionsFragment;
import org.telegram.ui.CachedMediaLayout;
import org.telegram.ui.CameraScanActivity;
import org.telegram.ui.Cells.BotHelpCell;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertDocumentLayout;
import org.telegram.ui.Components.Paint.Views.CaptionsView;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.RecyclerAnimationScrollHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.quickforward.BlurVisibilityDrawable;
import org.telegram.ui.Stories.recorder.CaptionStory;
import org.telegram.ui.web.BotWebViewContainer;
import org.telegram.utils.glass.GlassEngine;

public final /* synthetic */ class d10 implements b54, b57, PasscodeView.PasscodeViewDelegate, BlurVisibilityDrawable.DrawRunnable, RecyclerListView.OnItemClickListenerExtended, SiblingRecyclerPagerLayout.Pages, RecyclerAnimationScrollHelper.ScrollListener, CameraView.CameraViewDelegate, AlertDialog.OnButtonClickListener, CaptionsView.PendingProvider, ma1, Utilities.Callback5, ImageReceiver.ImageReceiverDelegate, LanguageDetector.ExceptionCallback, BotHelpCell.BotHelpCellDelegate, on3, u72, RecyclerListView.OnItemLongClickListener, ChatAttachAlert.LayoutTopFadeView.GlassBottom, FlagSecureReason.FlagSecureCondition, ResultCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didPressUrl(String url) {
        if (url == null) {
            return;
        }
        Object target = this.b;
        if (target instanceof org.telegram.ui.ChatActivity) {
            org.telegram.messenger.browser.Browser.openUrl(((org.telegram.ui.ChatActivity) target).getParentActivity(), url);
        }
    }

    @Override // b57
    public final void a(WebView webView, j47 j47Var, Uri uri, boolean z, fo2 fo2Var) {
        BotWebViewContainer.k0((BotWebViewContainer.MyWebView) this.b, webView, j47Var, uri, z, fo2Var);
    }

    @Override // ma1
    public final void b(na1 na1Var) {
        gb0 gb0Var = (gb0) this.b;
        fb0 fb0Var = (fb0) na1Var;
        fb0Var.clear();
        gb0Var.b.add(fb0Var);
    }

    public final va0 c(di diVar) {
        wa0 wa0Var = (wa0) this.b;
        URL url = (URL) diVar.b;
        String c = yt8.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = openConnection(url);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        setRequestMethod(httpURLConnection, "POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) diVar.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    w72 w72Var = wa0Var.a;
                    dr drVar = (dr) diVar.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    pp2 pp2Var = (pp2) w72Var.b;
                    aq2 aq2Var = new aq2(bufferedWriter, pp2Var.a, pp2Var.b, pp2Var.c, pp2Var.d);
                    aq2Var.e(drVar);
                    aq2Var.g();
                    aq2Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = yt8.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    yt8.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    yt8.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new va0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new va0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            va0 va0Var = new va0(responseCode, null, pr.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return va0Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            yt8.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new va0(500, null, 0L);
        } catch (UnknownHostException e) {
            yt8.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new va0(500, null, 0L);
        } catch (IOException e) {
            yt8.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new va0(400, null, 0L);
        } catch (mp1 e) {
            yt8.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new va0(400, null, 0L);
        }
    }

    private static HttpURLConnection openConnection(URL url) {
        try {
            return (HttpURLConnection) url.openConnection();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void setRequestMethod(HttpURLConnection connection, String method) {
        try {
            connection.setRequestMethod(method);
        } catch (java.net.ProtocolException e) {
            throw new RuntimeException(e);
        }
    }

    public final void d(String str) {
        ChatActivity.ChatActivityAdapter.b((ChatActivity.ChatActivityAdapter) this.b, str);
    }

    public final void didAcceptedPassword(PasscodeView passcodeView) {
        BubbleActivity.f((BubbleActivity) this.b, passcodeView);
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ChatActionCell.t((ChatActionCell) this.b, imageReceiver, z, z2, z3);
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    public final void draw(Canvas canvas, int i) {
        ((Bulletin.Layout) this.b).dispatchDrawImplBlur(canvas, i);
    }

    public final float get() {
        return ((ChatAttachAlert.AttachSearchField) this.b).getBottom();
    }

    public final int getColor(int i) {
        return ChatActivity.ThemeDelegate.j((ChatActivity.ThemeDelegate) this.b, i);
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    @Override // b54
    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return BotProfileWidgetActivity.l((BotProfileWidgetActivity) obj, view, l77Var);
            case 1:
            default:
                return Bulletin.BulletinWindow.a((Bulletin.BulletinWindow) obj, view, l77Var);
            case 2:
                return BottomSheetTabsOverlay.h((BottomSheetTabsOverlay) obj, view, l77Var);
        }
    }

    public final void onCameraInit() {
        CameraScanActivity.m((CameraScanActivity) this.b);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                CaptionStory.v((CaptionStory) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ChannelCreateActivity.t((ChannelCreateActivity) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ChatActivity.i7((rg0) obj, alertDialog, i);
                break;
            case 23:
                ((Runnable) obj).run();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                yp0 yp0Var = (yp0) obj;
                yp0Var.b.b();
                yp0Var.b();
                break;
            default:
                ChatLinkActivity.h((ChatLinkActivity) obj, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ChatThemeController.a((ChatThemeController) this.b, (Pair) obj);
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public final boolean onItemClick(View view, int i) {
        return ChatAttachAlertDocumentLayout.e((ChatAttachAlertDocumentLayout) this.b, view, i);
    }

    public final void onScroll() {
        ((GlassEngine) this.b).invalidate();
    }

    public final RecyclerView recyclerView(View view) {
        return ((CachedMediaLayout) this.b).getPageListView(view);
    }

    public final /* synthetic */ void resetToStart(RecyclerView recyclerView) {
        rq5.e(recyclerView);
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    /* renamed from: run */
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ChannelMonetizationLayout.ChannelTransactionsView.Page.b((ChannelMonetizationLayout.ChannelTransactionsView.Page) this.b, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
    }

    public final float scrollOffset(RecyclerView recyclerView) {
        return SiblingRecyclerPagerLayout.getStartOffset(recyclerView);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        CacheChatsExceptionsFragment.e((CacheChatsExceptionsFragment) this.b, view, i, f, f2);
    }

    @Override // org.telegram.messenger.LanguageDetector.ExceptionCallback
    public final void run(Exception exc) {
        ((BotHelpCell) this.b).setClickable(false);
    }

    public final boolean run() {
        return ChatMessageCell.m((ChatMessageCell) this.b);
    }
}

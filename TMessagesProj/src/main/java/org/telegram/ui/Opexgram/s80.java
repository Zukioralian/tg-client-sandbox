package org.telegram.ui.Opexgram;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.GalleryPhotoPool;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.chromecast.ChromecastFileServer;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.CodeNumberField;
import org.telegram.ui.Components.ChatAttachAlertDocumentLayout;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.SimpleFloatPropertyCompat;
import org.telegram.ui.Components.chat.ViewPositionWatcher;
import org.telegram.ui.bots.ChatActivityBotWebViewButton;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;
import org.telegram.utils.code.highlight.PrismaHighlightingService;

public final /* synthetic */ class s80 implements xb5, SiblingRecyclerPagerLayout.Pages, ViewPositionWatcher.OnChangedListener, RecyclerListView.OnInterceptTouchListener, SimpleFloatPropertyCompat.Getter, SimpleFloatPropertyCompat.Setter, GenericProvider, GalleryPhotoPool.Keep, AlertDialog.OnButtonClickListener, IMapsProvider.OnMarkerClickListener, q81, PrismaHighlightingService.Factory, PrismaHighlightingService.FailureHandler {
    public final /* synthetic */ byte a;

    public final void call() {
        throw null;
    }

    public final s81 createDataSource() {
        return ChromecastFileServer.b();
    }

    @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Getter
    public final float get(Object obj) {
        float f;
        switch (this.a) {
            case 5:
                f = ((ChatActivityBotWebViewButton) obj).progress;
                return f;
            case 8:
                return ChatAttachAlertBotWebViewLayout.WebProgressView.a((ChatAttachAlertBotWebViewLayout.WebProgressView) obj);
            case 10:
                return ((ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer) obj).getSwipeOffsetY();
            case 22:
                return CodeNumberField.p((CodeNumberField) obj);
            case 24:
                return CodeNumberField.q((CodeNumberField) obj);
            case 26:
                return CodeNumberField.r((CodeNumberField) obj);
            default:
                return CodeNumberField.s((CodeNumberField) obj);
        }
    }

    public final boolean keep(MediaController.PhotoEntry photoEntry) {
        boolean lambda$new$1;
        boolean lambda$applyGallery$18;
        switch (this.a) {
            case VoIPService.STATE_WAITING /* 13 */:
                lambda$new$1 = ChatAttachAlertDocumentLayout.lambda$new$1(photoEntry);
                return lambda$new$1;
            default:
                lambda$applyGallery$18 = ChatAttachAlertPhotoLayout.lambda$applyGallery$18(photoEntry);
                return lambda$applyGallery$18;
        }
    }

    public final boolean onClick(IMapsProvider.IMarker iMarker) {
        boolean lambda$onMapInit$25;
        lambda$onMapInit$25 = ChatAttachAlertLocationLayout.lambda$onMapInit$25(iMarker);
        return lambda$onMapInit$25;
    }

    @Override // org.telegram.ui.Components.chat.ViewPositionWatcher.OnChangedListener
    public final void onPositionChanged(View view, RectF rectF) {
        ChatActivity.e(view, rectF);
    }

    public final Object provide(Object obj) {
        Paint lambda$new$0;
        Void r1 = (Void) obj;
        switch (this.a) {
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                return ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer.a(r1);
            default:
                lambda$new$0 = CheckBoxBase.lambda$new$0(r1);
                return lambda$new$0;
        }
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final RecyclerView recyclerView(View view) {
        return ChannelMonetizationLayout.X(view);
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final /* synthetic */ void resetToStart(RecyclerView recyclerView) {
        rq5.e(recyclerView);
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final float scrollOffset(RecyclerView recyclerView) {
        return SiblingRecyclerPagerLayout.getStartOffset(recyclerView);
    }

    @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Setter
    public final void set(Object obj, float f) {
        switch (this.a) {
            case 6:
                ((ChatActivityBotWebViewButton) obj).setProgress(f);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((ChatAttachAlertBotWebViewLayout.WebProgressView) obj).setLoadProgress(f);
                break;
            case 11:
                ((ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer) obj).setSwipeOffsetY(f);
                break;
            case 23:
                CodeNumberField.t((CodeNumberField) obj, f);
                break;
            case 25:
                CodeNumberField.o((CodeNumberField) obj, f);
                break;
            case 27:
                CodeNumberField.v((CodeNumberField) obj, f);
                break;
            default:
                CodeNumberField.w((CodeNumberField) obj, f);
                break;
        }
    }

    public /* synthetic */ s80(byte b) {
        this.a = b;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        ChatAttachAlertGramLayout.d(alertDialog, i);
    }
}

package org.telegram.ui.Opexgram;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.GalleryPhotoPool;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.CodeNumberField;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.SimpleFloatPropertyCompat;
import org.telegram.ui.Components.chat.ViewPositionWatcher;
import org.telegram.ui.bots.ChatActivityBotWebViewButton;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class s80 implements xb5, SiblingRecyclerPagerLayout.Pages, ViewPositionWatcher.OnChangedListener, SimpleFloatPropertyCompat.Getter, SimpleFloatPropertyCompat.Setter, GenericProvider, GalleryPhotoPool.Keep, AlertDialog.OnButtonClickListener, IMapsProvider.OnMarkerClickListener, q81 {
    public final /* synthetic */ byte a;

    @Override
    public final void mo71call() {
        throw null;
    }

    public final s81 createDataSource() {
        return new tk(ApplicationLoader.applicationContext);
    }

    @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Getter
    public final float get(Object obj) {
        float f;
        switch (this.a) {
            case 5:
                f = ((ChatActivityBotWebViewButton) obj).getProgress();
                return f;
            case 8:
                return ((ChatAttachAlertBotWebViewLayout.WebProgressView) obj).getLoadProgress();
            case 10:
                return ((ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer) obj).getSwipeOffsetY();
            case 22:
                return ((CodeNumberField) obj).getFocusedProgress();
            case 24:
                return ((CodeNumberField) obj).getErrorProgress();
            case 26:
                return ((CodeNumberField) obj).getSuccessProgress();
            default:
                return ((CodeNumberField) obj).getSuccessScaleProgress();
        }
    }

    public final boolean keep(MediaController.PhotoEntry photoEntry) {
        boolean opex_lambda$new$1;
        boolean opex_lambda$applyGallery$18;
        switch (this.a) {
            case VoIPService.STATE_WAITING /* 13 */:
                opex_lambda$new$1 = false;
                return opex_lambda$new$1;
            default:
                opex_lambda$applyGallery$18 = ChatAttachAlertPhotoLayout.selectedPhotos.containsValue(photoEntry);
                return opex_lambda$applyGallery$18;
        }
    }

    public final boolean onClick(IMapsProvider.IMarker iMarker) {
        return true;
    }

    @Override // org.telegram.ui.Components.chat.ViewPositionWatcher.OnChangedListener
    public final void onPositionChanged(View view, RectF rectF) {
        view.invalidate();
    }

    public final Object provide(Object obj) {
        Paint opex_lambda$new$0;
        Void r1 = (Void) obj;
        switch (this.a) {
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                return Boolean.FALSE;
            default:
                opex_lambda$new$0 = CheckBoxBase.opexCirclePaint(r1);
                return opex_lambda$new$0;
        }
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final RecyclerView recyclerView(View view) {
        return ((ChannelMonetizationLayout.ChannelTransactionsView.Page) view).listView;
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
                CodeNumberField.opexSetFocusedProgress((CodeNumberField) obj, f);
                break;
            case 25:
                CodeNumberField.opexSetErrorProgress((CodeNumberField) obj, f);
                break;
            case 27:
                CodeNumberField.opexSetSuccessProgress((CodeNumberField) obj, f);
                break;
            default:
                CodeNumberField.opexSetSuccessScaleProgress((CodeNumberField) obj, f);
                break;
        }
    }

    public /* synthetic */ s80(byte b) {
        this.a = b;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        alertDialog.dismiss();
    }
}

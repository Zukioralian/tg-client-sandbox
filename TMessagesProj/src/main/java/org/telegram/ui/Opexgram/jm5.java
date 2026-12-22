package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Iterator;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.ui.Cells.SharedPhotoVideoCell2;
import org.telegram.ui.Components.Premium.GLIcon.GLIconTextureView;
import org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorCountryCell;
import org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorSearchCell;
import org.telegram.ui.Components.SeekBarWaveform;
import org.telegram.ui.Components.SeekSpeedDrawable;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.SmoothScroller;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stars.SellGiftEnterPriceSheet;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.SelfStoryViewsPage;
import org.telegram.ui.Stories.StealthModeAlert;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class jm5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jm5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((SeekBarWaveform) obj).invalidate();
                return;
            case 1:
                SeekSpeedDrawable.a((SeekSpeedDrawable) obj);
                return;
            case 2:
                SelectAnimatedEmojiDialog.SearchBox.b((SelectAnimatedEmojiDialog.SearchBox) obj);
                return;
            case 3:
                SelectChatUserSheet.y0((SelectChatUserSheet) obj);
                return;
            case 4:
                SelectorCountryCell.a((SelectorCountryCell) obj);
                return;
            case 5:
                SelectorSearchCell.SpansContainer.a((SelectorSearchCell.SpansContainer) obj);
                return;
            case 6:
                ((SelfStoryViewsPage) obj).showPremiumAlert();
                return;
            case 7:
                SellGiftEnterPriceSheet.l0((SellGiftEnterPriceSheet) obj);
                return;
            case 8:
                SendMessagesHelper.t1((MessagesStorage.StringCallback) obj);
                return;
            case 9:
                SendMessagesHelper.G((SendMessagesHelper) obj);
                return;
            case 10:
                SendMessagesHelper.LocationProvider.a((SendMessagesHelper.LocationProvider) obj);
                return;
            case 11:
                SessionsActivity.z((SessionsActivity) obj);
                return;
            case 12:
                ShareTopView.b((ShareTopView.Layout) obj);
                return;
            case 13:
                ShareTopView.a((ShareTopView) obj);
                return;
            case 14:
                SharedPhotoVideoCell2.d((SharedPhotoVideoCell2) obj);
                return;
            case 15:
                pw3 pw3Var = (pw3) obj;
                synchronized (((ArrayDeque) pw3Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) pw3Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) pw3Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                SizeNotifierFrameLayout.c((SizeNotifierFrameLayout) obj);
                return;
            case 17:
                ((SmoothScroller) obj).runOnEnd();
                return;
            case 18:
                ((StarGiftPreviewSheet) obj).onBackPressed();
                return;
            case 19:
                ((StarGiftSheet.WalletColorDelegate) obj).toggle();
                return;
            case 20:
                ((StarGiftSheet.WalletCardDelegate) obj).toggle();
                return;
            case 21:
                StarGiftSheet.CraftTopView.i((StarGiftSheet.CraftTopView) obj);
                return;
            case 22:
                StarGiftSheet.TopView.e((StarGiftSheet.TopView) obj);
                return;
            case 23:
                StarsIntroActivity.P((SellGiftEnterPriceSheet[]) obj);
                return;
            case 24:
                StarsIntroActivity.Y((GLIconTextureView) obj);
                return;
            case 25:
                StarsIntroActivity.StarsNeededSheet.l0((StarsIntroActivity.StarsNeededSheet) obj);
                return;
            case 26:
                StarsIntroActivity.StarsOptionsSheet.m0((StarsIntroActivity.StarsOptionsSheet) obj);
                return;
            case 27:
                y46 y46Var = (y46) obj;
                if (TextUtils.equals(y46Var.d, y46Var.a())) {
                    return;
                }
                y46Var.b.run();
                return;
            case 28:
                StatisticActivity.s((StatisticActivity) obj);
                return;
            default:
                StealthModeAlert.n0((StealthModeAlert) obj);
                return;
        }
    }
}
